-- =====================================================================
-- GROCERY / HOUSEHOLD PURCHASE TRACKER — v4
-- Postgres schema
-- =====================================================================

-- ---------------------------------------------------------------------
-- HOUSEHOLD_ROLE
-- ---------------------------------------------------------------------
CREATE TABLE HOUSEHOLD_ROLE (
  HOUSEHOLD_ROLE_ID INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
  HOUSEHOLD_ROLE_NAME VARCHAR(50) NOT NULL
);

SELECT * FROM HOUSEHOLD_ROLE;
TRUNCATE TABLE HOUSEHOLD_ROLE RESTART IDENTITY CASCADE;
-- ---------------------------------------------------------------------
-- HOUSEHOLD_MEMBER
-- ---------------------------------------------------------------------
CREATE TABLE HOUSEHOLD_MEMBER (
                                  MEMBER_ID INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                  MEMBER_USERNAME VARCHAR(100) UNIQUE NOT NULL,
                                  MEMBER_NAME VARCHAR(100) NOT NULL,
                                  MEMBER_SURNAME VARCHAR(100) NOT NULL,
                                  MEMBER_PWD VARCHAR(255) NOT NULL,
                                  IS_ACTIVE BOOLEAN NOT NULL DEFAULT TRUE,
                                  HOUSEHOLD_ROLE_ID INTEGER REFERENCES HOUSEHOLD_ROLE (HOUSEHOLD_ROLE_ID),

                                  CREATED_AT TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                                  CREATED_BY INTEGER REFERENCES HOUSEHOLD_MEMBER (MEMBER_ID),
                                  UPDATED_AT TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                                  UPDATED_BY INTEGER REFERENCES HOUSEHOLD_MEMBER (MEMBER_ID)
);

-- ---------------------------------------------------------------------
-- STORE_ADDRESS
-- Normalized location for a store branch. STREET holds the street
-- name only (no exterior/interior number, per your call). METRO_AREA
-- is a free-text grouping label (e.g. 'ZMG') so you can roll up
-- Guadalajara / Zapopan / Tlaquepaque / El Salto together in reports
-- without needing a separate geographic hierarchy table — it's
-- nullable since a one-off city like Poza Rica isn't part of any
-- metro grouping you care about.
-- ---------------------------------------------------------------------
CREATE TABLE STORE_ADDRESS (
                               ADDRESS_ID INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                               STREET VARCHAR(200) NOT NULL,
                               CITY VARCHAR(100) NOT NULL,
                               STATE VARCHAR(100) NOT NULL,
                               POSTAL_CODE VARCHAR(10),
                               METRO_AREA VARCHAR(100),               -- e.g. 'ZMG', nullable
                               COUNTRY VARCHAR(100) NOT NULL DEFAULT 'MÉXICO',

                               CREATED_AT TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                               CREATED_BY INTEGER REFERENCES HOUSEHOLD_MEMBER (MEMBER_ID),
                               UPDATED_AT TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                               UPDATED_BY INTEGER REFERENCES HOUSEHOLD_MEMBER (MEMBER_ID)
);

-- Indexed for the analytics you mentioned: "spend by city", "spend
-- by state", "spend in ZMG vs elsewhere".
CREATE INDEX IDX_STORE_ADDRESS_CITY ON STORE_ADDRESS (CITY);
CREATE INDEX IDX_STORE_ADDRESS_STATE ON STORE_ADDRESS (STATE);
CREATE INDEX IDX_STORE_ADDRESS_METRO_AREA ON STORE_ADDRESS (METRO_AREA);


-- ---------------------------------------------------------------------
-- STORE_BRAND
-- The retailer identity, independent of location: WALMART, COSTCO,
-- SORIANA, CHEDRAUI, your corner store's name, etc. One row per brand,
-- no matter how many branches of it you shop at.
-- ---------------------------------------------------------------------
CREATE TABLE STORE_BRAND (
                       BRAND_ID INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                       BRAND_NAME VARCHAR(100) NOT NULL,

                       CREATED_AT TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                       CREATED_BY INTEGER REFERENCES HOUSEHOLD_MEMBER (MEMBER_ID),
                       UPDATED_AT TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                       UPDATED_BY INTEGER REFERENCES HOUSEHOLD_MEMBER (MEMBER_ID),

                       CONSTRAINT UQ_BRAND_NAME UNIQUE (BRAND_NAME)
);


-- ---------------------------------------------------------------------
-- STORE
-- A specific BRANCH of a store brand. BRANCH_LABEL is just a plain nickname
-- you pick — 'Rafael Sanzio', 'Revolución', 'the one by the gym' —
-- there's no naming convention to follow, since the brand identity
-- already lives on BRAND and the location already lives on
-- STORE_ADDRESS. This column exists purely so a dropdown showing
-- three "WALMART" rows is still readable to a human.
-- ---------------------------------------------------------------------
CREATE TABLE STORE (
                       STORE_ID INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                       BRAND_ID INTEGER NOT NULL REFERENCES STORE_BRAND (BRAND_ID),
                       STORE_LABEL VARCHAR(150) NOT NULL,
                       ADDRESS_ID INTEGER REFERENCES STORE_ADDRESS (ADDRESS_ID),
                       CHANNEL VARCHAR(20) NOT NULL DEFAULT 'BOTH'
                           CHECK (CHANNEL IN ('ONLINE', 'IN-STORE', 'BOTH')),
                       IS_ACTIVE BOOLEAN NOT NULL DEFAULT TRUE,

                       CREATED_AT TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                       CREATED_BY INTEGER REFERENCES HOUSEHOLD_MEMBER (MEMBER_ID),
                       UPDATED_AT TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                       UPDATED_BY INTEGER REFERENCES HOUSEHOLD_MEMBER (MEMBER_ID),

    -- Stops you from inserting the same brand at the same address twice;
    -- doesn't touch BRANCH_LABEL at all, so labels can repeat freely.
                       CONSTRAINT UQ_BRAND_ADDRESS UNIQUE (BRAND_ID, ADDRESS_ID)
);

CREATE INDEX IDX_STORE_BRAND ON STORE (BRAND_ID);
CREATE INDEX IDX_STORE_ADDRESS_ID ON STORE (ADDRESS_ID);


-- ---------------------------------------------------------------------
-- V_STORE_DISPLAY
-- Composes the human-friendly name instead of you ever typing it by
-- hand. Also flattens in city/state/metro for quick reference.
-- ---------------------------------------------------------------------
CREATE OR REPLACE VIEW V_STORE_DISPLAY AS
SELECT
    S.STORE_ID,
    B.BRAND_NAME,
    S.BRANCH_LABEL,
    B.BRAND_NAME || ' - ' || S.BRANCH_LABEL AS DISPLAY_NAME,
    SA.CITY,
    SA.STATE,
    SA.METRO_AREA
FROM STORE S
         JOIN STORE_BRAND B ON B.BRAND_ID = S.BRAND_ID
         LEFT JOIN STORE_ADDRESS SA ON SA.ADDRESS_ID = S.ADDRESS_ID;

-- Example: WALMART has three branches, Costco has one
-- INSERT INTO BRAND (BRAND_NAME) VALUES ('WALMART'), ('COSTCO');
-- INSERT INTO STORE (BRAND_ID, BRANCH_LABEL, ADDRESS_ID)
-- VALUES (1, 'Rafael Sanzio', 10), (1, 'Revolución', 11), (1, 'Poza Rica', 12), (2, 'Zapopan', 13);
-- SELECT * FROM V_STORE_DISPLAY;
--   -> 'WALMART - Rafael Sanzio', 'WALMART - Revolución', 'WALMART - Poza Rica', 'COSTCO - Zapopan'


-- ---------------------------------------------------------------------
-- ITEM
-- BARCODE is nullable + unique: not every product has one (loose
-- produce, homemade goods, unbranded corner-store items), but when
-- it exists it's the most reliable way to confirm two listings across
-- different stores are truly the same physical product.
-- ---------------------------------------------------------------------
CREATE TABLE ITEM (
                      ITEM_ID INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                      ITEM_NAME VARCHAR(150) NOT NULL,
                      BRAND VARCHAR(100) NOT NULL,
                      CATEGORY VARCHAR(100) NOT NULL,
                      UNIT_OF_MEASURE VARCHAR(20) NOT NULL,      -- e.g. 'EA', 'KG', 'L', 'PACK'
                      BARCODE VARCHAR(20),                        -- UPC-A(12) / EAN-13 / EAN-8...

                      CREATED_AT TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                      CREATED_BY INTEGER REFERENCES HOUSEHOLD_MEMBER (MEMBER_ID),
                      UPDATED_AT TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                      UPDATED_BY INTEGER REFERENCES HOUSEHOLD_MEMBER (MEMBER_ID),

                      CONSTRAINT UQ_ITEM_BARCODE UNIQUE (BARCODE)
);

CREATE INDEX IDX_ITEM_NAME ON ITEM (ITEM_NAME);
-- UQ_ITEM_BARCODE already creates a unique index, so BARCODE lookups
-- are fast without needing a separate CREATE INDEX statement.


-- ---------------------------------------------------------------------
-- STORE_ITEM
-- ---------------------------------------------------------------------
CREATE TABLE STORE_ITEM (
                            STORE_ITEM_ID INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                            STORE_ID INTEGER NOT NULL REFERENCES STORE (STORE_ID),
                            ITEM_ID INTEGER NOT NULL REFERENCES ITEM (ITEM_ID),
                            STORE_SKU VARCHAR(50),

                            CREATED_AT TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                            CREATED_BY INTEGER REFERENCES HOUSEHOLD_MEMBER (MEMBER_ID),
                            UPDATED_AT TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                            UPDATED_BY INTEGER REFERENCES HOUSEHOLD_MEMBER (MEMBER_ID),

                            CONSTRAINT UQ_STORE_ITEM UNIQUE (STORE_ID, ITEM_ID)
);

CREATE INDEX IDX_STORE_ITEM_STORE ON STORE_ITEM (STORE_ID);
CREATE INDEX IDX_STORE_ITEM_ITEM ON STORE_ITEM (ITEM_ID);


-- ---------------------------------------------------------------------
-- STORE_ITEM_PRICE  (historical regular pricing)
-- ---------------------------------------------------------------------
CREATE TABLE STORE_ITEM_PRICE (
                                  PRICE_ID INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                  STORE_ITEM_ID INTEGER NOT NULL REFERENCES STORE_ITEM (STORE_ITEM_ID),
                                  REGULAR_PRICE NUMERIC(10, 2) NOT NULL CHECK (REGULAR_PRICE >= 0),
                                  EFFECTIVE_FROM DATE NOT NULL DEFAULT CURRENT_DATE,
                                  EFFECTIVE_TO DATE DEFAULT NULL,

                                  CREATED_AT TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                                  CREATED_BY INTEGER REFERENCES HOUSEHOLD_MEMBER (MEMBER_ID),
                                  UPDATED_AT TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                                  UPDATED_BY INTEGER REFERENCES HOUSEHOLD_MEMBER (MEMBER_ID),

                                  CONSTRAINT CHK_PRICE_DATE_ORDER
                                      CHECK (EFFECTIVE_TO IS NULL OR EFFECTIVE_TO >= EFFECTIVE_FROM)

);

CREATE INDEX IDX_PRICE_STORE_ITEM ON STORE_ITEM_PRICE (STORE_ITEM_ID);

CREATE UNIQUE INDEX UQ_ONE_ACTIVE_PRICE_PER_STORE_ITEM
    ON STORE_ITEM_PRICE (STORE_ITEM_ID)
    WHERE EFFECTIVE_TO IS NULL;


-- ---------------------------------------------------------------------
-- STORE_ITEM_PROMOTION  (special/discount pricing, date-ranged)
-- ---------------------------------------------------------------------
CREATE TABLE STORE_ITEM_PROMOTION (
                                      PROMO_ID INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                      STORE_ITEM_ID INTEGER NOT NULL REFERENCES STORE_ITEM (STORE_ITEM_ID),
                                      PROMO_NAME VARCHAR(150),
                                      PROMO_PRICE NUMERIC(10, 2) NOT NULL CHECK (PROMO_PRICE >= 0),
                                      START_DATE DATE NOT NULL,
                                      END_DATE DATE NOT NULL,

                                      CREATED_AT TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                                      CREATED_BY INTEGER REFERENCES HOUSEHOLD_MEMBER (MEMBER_ID),
                                      UPDATED_AT TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                                      UPDATED_BY INTEGER REFERENCES HOUSEHOLD_MEMBER (MEMBER_ID),

                                      CONSTRAINT CHK_PROMO_DATE_ORDER CHECK (END_DATE >= START_DATE)
);

CREATE INDEX IDX_PROMO_STORE_ITEM ON STORE_ITEM_PROMOTION (STORE_ITEM_ID);
CREATE INDEX IDX_PROMO_DATE_RANGE ON STORE_ITEM_PROMOTION (START_DATE, END_DATE);


-- ---------------------------------------------------------------------
-- PAYMENT_CARD
-- ---------------------------------------------------------------------
CREATE TABLE PAYMENT_CARD (
                              CARD_ID INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                              MEMBER_ID INTEGER REFERENCES HOUSEHOLD_MEMBER (MEMBER_ID),
                              CARD_NICKNAME VARCHAR(100) NOT NULL,
                              LAST_FOUR CHAR(4) NOT NULL CHECK (LAST_FOUR ~ '^[0-9]{4}$'),
	CARD_TYPE VARCHAR(20) NOT NULL CHECK (CARD_TYPE IN ('CREDIT', 'DEBIT')),
	NETWORK VARCHAR(20),
	IS_ACTIVE BOOLEAN NOT NULL DEFAULT TRUE,

	CREATED_AT TIMESTAMPTZ NOT NULL DEFAULT NOW(),
	CREATED_BY INTEGER REFERENCES HOUSEHOLD_MEMBER (MEMBER_ID),
	UPDATED_AT TIMESTAMPTZ NOT NULL DEFAULT NOW(),
	UPDATED_BY INTEGER REFERENCES HOUSEHOLD_MEMBER (MEMBER_ID),

	CONSTRAINT UQ_CARD_NICKNAME_LAST_FOUR UNIQUE (CARD_NICKNAME, LAST_FOUR)
);

CREATE INDEX IDX_PAYMENT_CARD_MEMBER ON PAYMENT_CARD (MEMBER_ID);


-- ---------------------------------------------------------------------
-- PURCHASE  (the receipt / shopping trip)
-- ---------------------------------------------------------------------
CREATE TABLE PURCHASE (
                          PURCHASE_ID INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                          STORE_ID INTEGER REFERENCES STORE (STORE_ID),
                          MEMBER_ID INTEGER REFERENCES HOUSEHOLD_MEMBER (MEMBER_ID),
                          PURCHASE_DATE DATE NOT NULL DEFAULT CURRENT_DATE,

                          PAYMENT_TYPE VARCHAR(20) NOT NULL DEFAULT 'CARD'
                              CHECK (PAYMENT_TYPE IN ('CASH', 'CARD', 'TRANSFER', 'OTHER')),
                          CARD_ID INTEGER REFERENCES PAYMENT_CARD (CARD_ID),

                          NOTES VARCHAR(500),

                          CREATED_AT TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                          CREATED_BY INTEGER REFERENCES HOUSEHOLD_MEMBER (MEMBER_ID),
                          UPDATED_AT TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                          UPDATED_BY INTEGER REFERENCES HOUSEHOLD_MEMBER (MEMBER_ID)
);

CREATE INDEX IDX_PURCHASE_STORE ON PURCHASE (STORE_ID);
CREATE INDEX IDX_PURCHASE_DATE ON PURCHASE (PURCHASE_DATE);
CREATE INDEX IDX_PURCHASE_CARD ON PURCHASE (CARD_ID);


-- ---------------------------------------------------------------------
-- PURCHASE_ITEM  (the actual purchased item, price, and quantity)
-- ---------------------------------------------------------------------
CREATE TABLE PURCHASE_ITEM (
                               PURCHASE_ITEM_ID INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                               PURCHASE_ID INTEGER NOT NULL REFERENCES PURCHASE (PURCHASE_ID) ON DELETE CASCADE,
                               STORE_ITEM_ID INTEGER NOT NULL REFERENCES STORE_ITEM (STORE_ITEM_ID),
                               QUANTITY NUMERIC(10, 3) NOT NULL DEFAULT 1 CHECK (QUANTITY > 0),
                               UNIT_PRICE_PAID NUMERIC(10, 2) NOT NULL CHECK (UNIT_PRICE_PAID >= 0),

                               LINE_TOTAL NUMERIC(12, 2) GENERATED ALWAYS AS (QUANTITY * UNIT_PRICE_PAID) STORED,

                               PROMO_ID INTEGER REFERENCES STORE_ITEM_PROMOTION (PROMO_ID),

                               CREATED_AT TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                               CREATED_BY INTEGER REFERENCES HOUSEHOLD_MEMBER (MEMBER_ID),
                               UPDATED_AT TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                               UPDATED_BY INTEGER REFERENCES HOUSEHOLD_MEMBER (MEMBER_ID)
);

CREATE INDEX IDX_PURCHASE_ITEM_PURCHASE ON PURCHASE_ITEM (PURCHASE_ID);
CREATE INDEX IDX_PURCHASE_ITEM_STORE_ITEM ON PURCHASE_ITEM (STORE_ITEM_ID);


-- ---------------------------------------------------------------------
-- PURCHASE_ITEM_EXPIRATION
-- One PURCHASE_ITEM can split into several "batches" with different
-- expiration dates (common with bulk packs from Costco/Sam's Club).
-- QUANTITY here is how many units of the parent PURCHASE_ITEM this
-- specific batch/date covers.
--
-- STATUS only records what a person did — ACTIVE / CONSUMED / DISCARDED.
-- "Currently expired" is NOT stored here; it's derived from today's
-- date vs EXPIRATION_DATE (see V_ITEM_EXPIRATION_STATUS below), so
-- nothing needs a scheduled job to keep it accurate.
-- ---------------------------------------------------------------------
CREATE TABLE PURCHASE_ITEM_EXPIRATION (
                                          EXPIRATION_ID INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                          PURCHASE_ITEM_ID INTEGER NOT NULL REFERENCES PURCHASE_ITEM (PURCHASE_ITEM_ID) ON DELETE CASCADE,
                                          QUANTITY NUMERIC(10, 3) NOT NULL CHECK (QUANTITY > 0),
                                          EXPIRATION_DATE DATE NOT NULL,

                                          STATUS VARCHAR(20) NOT NULL DEFAULT 'ACTIVE'
                                              CHECK (STATUS IN ('ACTIVE', 'CONSUMED', 'DISCARDED')),
                                          RESOLVED_AT TIMESTAMPTZ,                     -- when it was eaten/thrown out
                                          RESOLVED_BY INTEGER REFERENCES HOUSEHOLD_MEMBER (MEMBER_ID),

                                          CREATED_AT TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                                          CREATED_BY INTEGER REFERENCES HOUSEHOLD_MEMBER (MEMBER_ID),
                                          UPDATED_AT TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                                          UPDATED_BY INTEGER REFERENCES HOUSEHOLD_MEMBER (MEMBER_ID),

                                          CONSTRAINT CHK_RESOLVED_CONSISTENCY CHECK (
                                              (STATUS = 'ACTIVE' AND RESOLVED_AT IS NULL)
                                                  OR (STATUS IN ('CONSUMED', 'DISCARDED') AND RESOLVED_AT IS NOT NULL)
                                              )
);

CREATE INDEX IDX_EXPIRATION_PURCHASE_ITEM ON PURCHASE_ITEM_EXPIRATION (PURCHASE_ITEM_ID);

-- Speeds up "what's expiring soon" — only indexes rows still sitting
-- in the fridge/pantry, which is the only case that query cares about.
CREATE INDEX IDX_EXPIRATION_ACTIVE_DATE ON PURCHASE_ITEM_EXPIRATION (EXPIRATION_DATE)
    WHERE STATUS = 'ACTIVE';

-- NOTE: this does NOT enforce that SUM(QUANTITY) across a PURCHASE_ITEM's
-- batches stays within PURCHASE_ITEM.QUANTITY — that's a cross-row
-- aggregate check, which Postgres CHECK constraints can't express
-- directly. It would need a trigger. Left out for now since it's
-- extra machinery for something you can just be careful about when
-- entering data by hand; say the word if you want it added later.


-- ---------------------------------------------------------------------
-- V_ITEM_EXPIRATION_STATUS
-- Convenience view: everything still ACTIVE, with expiration computed
-- on the fly instead of stored.
-- ---------------------------------------------------------------------
CREATE OR REPLACE VIEW V_ITEM_EXPIRATION_STATUS AS
SELECT
    PIE.EXPIRATION_ID,
    PIE.PURCHASE_ITEM_ID,
    I.ITEM_NAME,
    PIE.QUANTITY,
    PIE.EXPIRATION_DATE,
    (PIE.EXPIRATION_DATE < CURRENT_DATE) AS IS_EXPIRED,
    (PIE.EXPIRATION_DATE - CURRENT_DATE) AS DAYS_UNTIL_EXPIRATION
FROM PURCHASE_ITEM_EXPIRATION PIE
         JOIN PURCHASE_ITEM PI ON PI.PURCHASE_ITEM_ID = PIE.PURCHASE_ITEM_ID
         JOIN STORE_ITEM SI ON SI.STORE_ITEM_ID = PI.STORE_ITEM_ID
         JOIN ITEM I ON I.ITEM_ID = SI.ITEM_ID
WHERE PIE.STATUS = 'ACTIVE';

-- Example: what's expiring in the next 3 days?
-- SELECT * FROM V_ITEM_EXPIRATION_STATUS
-- WHERE DAYS_UNTIL_EXPIRATION <= 3
-- ORDER BY DAYS_UNTIL_EXPIRATION;


-- =====================================================================
-- AUDIT LOG
-- =====================================================================
-- One generic table + one trigger function, attached to whichever
-- tables need history. This avoids hand-maintaining a parallel
-- "_AUDIT" table per table (which drifts out of sync every time you
-- alter a column somewhere).
--
-- OLD_DATA / NEW_DATA store the full row as JSON:
--   INSERT -> OLD_DATA is NULL, NEW_DATA is the new row
--   UPDATE -> both are populated, so you can diff them
--   DELETE -> NEW_DATA is NULL, OLD_DATA is the row that was removed
-- ---------------------------------------------------------------------
CREATE TABLE AUDIT_LOG (
                           AUDIT_ID BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                           TABLE_NAME VARCHAR(100) NOT NULL,
                           RECORD_ID INTEGER,
                           OPERATION VARCHAR(10) NOT NULL CHECK (OPERATION IN ('INSERT', 'UPDATE', 'DELETE')),
                           OLD_DATA JSONB,
                           NEW_DATA JSONB,
                           CHANGED_BY INTEGER REFERENCES HOUSEHOLD_MEMBER (MEMBER_ID),
                           CHANGED_AT TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX IDX_AUDIT_LOG_TABLE_RECORD ON AUDIT_LOG (TABLE_NAME, RECORD_ID);
CREATE INDEX IDX_AUDIT_LOG_CHANGED_AT ON AUDIT_LOG (CHANGED_AT);

-- ---------------------------------------------------------------------
-- FN_AUDIT_TRIGGER
-- Looks up each table's real primary-key column from the catalog
-- (rather than assuming a naming pattern, since PRICE_ID / PROMO_ID /
-- CARD_ID don't all follow "<TABLE>_ID"), then logs the row.
--
-- CHANGED_BY is read from a Postgres session variable. From your app,
-- run this once per connection/transaction before writing:
--     SET LOCAL APP.CURRENT_MEMBER_ID = '2';
-- If it's never set, CHANGED_BY is simply left NULL.
-- ---------------------------------------------------------------------
CREATE OR REPLACE FUNCTION FN_AUDIT_TRIGGER() RETURNS TRIGGER AS $$
DECLARE
V_PK_COLUMN TEXT;
	V_ROW JSONB;
	V_RECORD_ID INTEGER;
BEGIN
SELECT KCU.COLUMN_NAME INTO V_PK_COLUMN
FROM INFORMATION_SCHEMA.TABLE_CONSTRAINTS TC
         JOIN INFORMATION_SCHEMA.KEY_COLUMN_USAGE KCU
              ON TC.CONSTRAINT_NAME = KCU.CONSTRAINT_NAME
                  AND TC.TABLE_SCHEMA = KCU.TABLE_SCHEMA
WHERE TC.TABLE_NAME = TG_TABLE_NAME
  AND TC.CONSTRAINT_TYPE = 'PRIMARY KEY';

V_ROW := CASE WHEN TG_OP = 'DELETE' THEN to_jsonb(OLD) ELSE to_jsonb(NEW) END;
	V_RECORD_ID := (V_ROW ->> V_PK_COLUMN)::INTEGER;

INSERT INTO AUDIT_LOG (TABLE_NAME, RECORD_ID, OPERATION, OLD_DATA, NEW_DATA, CHANGED_BY)
VALUES (
           TG_TABLE_NAME,
           V_RECORD_ID,
           TG_OP,
           CASE WHEN TG_OP IN ('UPDATE', 'DELETE') THEN to_jsonb(OLD) ELSE NULL END,
           CASE WHEN TG_OP IN ('UPDATE', 'INSERT') THEN to_jsonb(NEW) ELSE NULL END,
           NULLIF(current_setting('APP.CURRENT_MEMBER_ID', TRUE), '')::INTEGER
       );

RETURN COALESCE(NEW, OLD);
END;
$$ LANGUAGE plpgsql;

-- Attach the trigger to every table you want a history for.
-- (Left out HOUSEHOLD_ROLE / HOUSEHOLD_MEMBER since those change rarely
-- and aren't as sensitive as price/purchase data — add them the same
-- way if you'd like full coverage.)

CREATE TRIGGER TRG_AUDIT_STORE_BRAND
    AFTER INSERT OR UPDATE OR DELETE ON STORE_BRAND
    FOR EACH ROW EXECUTE FUNCTION FN_AUDIT_TRIGGER();

CREATE TRIGGER TRG_AUDIT_STORE_ADDRESS
    AFTER INSERT OR UPDATE OR DELETE ON STORE_ADDRESS
    FOR EACH ROW EXECUTE FUNCTION FN_AUDIT_TRIGGER();

CREATE TRIGGER TRG_AUDIT_STORE
    AFTER INSERT OR UPDATE OR DELETE ON STORE
    FOR EACH ROW EXECUTE FUNCTION FN_AUDIT_TRIGGER();

CREATE TRIGGER TRG_AUDIT_ITEM
    AFTER INSERT OR UPDATE OR DELETE ON ITEM
    FOR EACH ROW EXECUTE FUNCTION FN_AUDIT_TRIGGER();

CREATE TRIGGER TRG_AUDIT_STORE_ITEM_PRICE
    AFTER INSERT OR UPDATE OR DELETE ON STORE_ITEM_PRICE
    FOR EACH ROW EXECUTE FUNCTION FN_AUDIT_TRIGGER();

CREATE TRIGGER TRG_AUDIT_STORE_ITEM_PROMOTION
    AFTER INSERT OR UPDATE OR DELETE ON STORE_ITEM_PROMOTION
    FOR EACH ROW EXECUTE FUNCTION FN_AUDIT_TRIGGER();

CREATE TRIGGER TRG_AUDIT_PAYMENT_CARD
    AFTER INSERT OR UPDATE OR DELETE ON PAYMENT_CARD
    FOR EACH ROW EXECUTE FUNCTION FN_AUDIT_TRIGGER();

CREATE TRIGGER TRG_AUDIT_PURCHASE
    AFTER INSERT OR UPDATE OR DELETE ON PURCHASE
    FOR EACH ROW EXECUTE FUNCTION FN_AUDIT_TRIGGER();

CREATE TRIGGER TRG_AUDIT_PURCHASE_ITEM
    AFTER INSERT OR UPDATE OR DELETE ON PURCHASE_ITEM
    FOR EACH ROW EXECUTE FUNCTION FN_AUDIT_TRIGGER();

CREATE TRIGGER TRG_AUDIT_PURCHASE_ITEM_EXPIRATION
    AFTER INSERT OR UPDATE OR DELETE ON PURCHASE_ITEM_EXPIRATION
    FOR EACH ROW EXECUTE FUNCTION FN_AUDIT_TRIGGER();