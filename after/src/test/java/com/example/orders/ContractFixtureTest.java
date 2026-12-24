package com.example.orders;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureTestRestTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

/** Compares the real response with a stored fixture. Field order is deliberately not part of the contract. */
@AutoConfigureTestRestTemplate
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ContractFixtureTest {

    @Autowired TestRestTemplate rest;
    @Autowired JsonMapper mapper;

    @Test
    void orderOneMatchesFixtureIgnoringFieldOrderAndVolatileFields() throws Exception {
        String actual = rest.withBasicAuth("alice", "alice-pw").getForObject("/orders/1", String.class);
        JsonNode expected = mapper.readTree(Files.readString(Path.of("src/test/resources/fixtures/order-1.json")));
        JsonNode node = mapper.readTree(actual);
        ((tools.jackson.databind.node.ObjectNode) node).remove("createdAt");
        assertThat(node).isEqualTo(expected);
    }
}
