package com.example.orders;

import static org.mockito.BDDMockito.given;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.math.BigDecimal;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(OrderController.class)
@Import({SecurityConfig.class, JacksonConfig.class})
class OrderControllerTest {

    @Autowired MockMvc mvc;
    @MockitoBean OrderService service;

    @Test
    void returnsOrderWithMoneyAsText() throws Exception {
        given(service.get(1)).willReturn(new Order("acme", new Money(new BigDecimal("120.5"), "EUR")));
        mvc.perform(get("/orders/1").with(httpBasic("alice", "alice-pw")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.customer").value("acme"))
                .andExpect(jsonPath("$.total").value("120.50 EUR"))
                .andExpect(jsonPath("$.status").value("NEW"));
    }

    @Test
    void unknownOrderIs404() throws Exception {
        given(service.get(99)).willThrow(new NoSuchElementException("Order 99"));
        mvc.perform(get("/orders/99").with(httpBasic("alice", "alice-pw")))
                .andExpect(status().isNotFound());
    }

    @Test
    void rejectsBlankCustomer() throws Exception {
        mvc.perform(post("/orders").with(httpBasic("alice", "alice-pw"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"customer\":\"\",\"total\":\"10.00 EUR\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void rejectsUnknownProperty() throws Exception {
        mvc.perform(post("/orders").with(httpBasic("alice", "alice-pw"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"customer\":\"x\",\"total\":\"10.00 EUR\",\"bogus\":1}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void anonymousIsUnauthorized() throws Exception {
        mvc.perform(get("/orders")).andExpect(status().isUnauthorized());
    }
}
