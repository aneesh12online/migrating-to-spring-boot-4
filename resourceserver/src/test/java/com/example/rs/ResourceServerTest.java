package com.example.rs;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class ResourceServerTest {

    @Autowired MockMvc mvc;
    @MockitoBean JwtDecoder decoder;   // keeps the test from contacting the issuer

    @Test
    void tokenWithScopeIsAccepted() throws Exception {
        mvc.perform(get("/reports/summary").with(jwt().jwt(j -> j.subject("alice").claim("scope", "reports.read"))
                        .authorities(new org.springframework.security.core.authority.SimpleGrantedAuthority("SCOPE_reports.read"))))
                .andExpect(status().isOk())
                .andExpect(content().string("report for alice"));
    }

    @Test
    void tokenWithoutScopeIsForbidden() throws Exception {
        mvc.perform(get("/reports/summary").with(jwt().jwt(j -> j.subject("bob"))))
                .andExpect(status().isForbidden());
    }

    @Test
    void noTokenIsUnauthorized() throws Exception {
        mvc.perform(get("/reports/summary")).andExpect(status().isUnauthorized());
    }
}
