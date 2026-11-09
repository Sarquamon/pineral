/* Piña Industries (C) 2026 */
package org.sarquamon.pineral.grocerytracker.config.openfoodfacts;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;

@Slf4j
@Configuration
public class OpenFoodFactsRestClient {

  @Value("${openFoodFacts.openFoodFactsUrl}")
  String openFoodFactsApiUrl;

  @Bean
  @Qualifier("openFoodFactApi") public RestClient openFoodFactsApi(RestClient.Builder restClientBuilder) {
    return restClientBuilder
        .baseUrl(openFoodFactsApiUrl)
        .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
        .defaultHeader(HttpHeaders.USER_AGENT, "pineral/1.0 (salo711@hotmail.com)")
        .build();
  }
}
