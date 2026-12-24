package com.example.orders;

import static org.mockito.Mockito.verify;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class SpyAndMockMvcTest {

    @Autowired MockMvc mvc;
    @MockitoSpyBean OrderService service;

    @Test
    void realServiceIsCalledAndObserved() throws Exception {
        mvc.perform(get("/orders/1").with(httpBasic("alice", "alice-pw"))).andExpect(status().isOk());
        verify(service).get(1);
    }
}
