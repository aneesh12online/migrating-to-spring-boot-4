package com.example.features;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.web.servlet.client.RestTestClient;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class FeaturesTest {

    @LocalServerPort int port;
    @Autowired FlakyGateway gateway;

    RestTestClient client() {
        return RestTestClient.bindToServer().baseUrl("http://localhost:" + port).build();
    }

    @Test
    void headerSelectsApiVersion() {
        client().get().uri("/greeting").header("X-API-Version", "1").exchange()
                .expectStatus().isOk().expectBody().jsonPath("$.language").doesNotExist();
        client().get().uri("/greeting").header("X-API-Version", "2").exchange()
                .expectStatus().isOk().expectBody().jsonPath("$.language").isEqualTo("en");
    }

    @Test
    void unsupportedVersionIsRejected() {
        client().get().uri("/greeting").header("X-API-Version", "9").exchange()
                .expectStatus().isBadRequest();
    }

    @Test
    void handlersRunOnVirtualThreads() {
        client().get().uri("/thread").exchange().expectBody(String.class).isEqualTo("virtual");
    }

    @Test
    void retryableRecoversFromTransientFailures() {
        assertThat(gateway.call()).isEqualTo("ok after 3 calls");
    }

    @Test
    void httpServiceClientCallsRemoteApi() {
        RestClient.Builder builder = RestClient.builder().baseUrl("https://prices.example.test");
        MockRestServiceServer server = MockRestServiceServer.bindTo(builder).build();
        server.expect(requestTo("https://prices.example.test/prices/abc")).andRespond(withSuccess("9.99", org.springframework.http.MediaType.TEXT_PLAIN));
        PriceClient proxy = HttpServiceProxyFactory.builderFor(RestClientAdapter.create(builder.build()))
                .build().createClient(PriceClient.class);
        assertThat(proxy.price("abc")).isEqualTo("9.99");
        server.verify();
    }
}
