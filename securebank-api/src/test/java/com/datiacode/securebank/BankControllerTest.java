package com.datiacode.securebank;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import java.util.List;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BankController.class)
class BankControllerTest {
    @Autowired MockMvc mvc;
    @MockitoBean BankRepository repository;

    @Test void health() throws Exception {
        mvc.perform(get("/api/health")).andExpect(status().isOk()).andExpect(jsonPath("$.status").value("UP"));
    }

    @Test void invalidCustomerIsRejected() throws Exception {
        mvc.perform(post("/api/customers").contentType("application/json")
                .content("{\"name\":\"\",\"email\":\"not-an-email\"}")).andExpect(status().isBadRequest());
        verifyNoInteractions(repository);
    }

    @Test void customersDoNotExposeInternalNote() throws Exception {
        when(repository.customers()).thenReturn(List.of(new BankRepository.Customer(1L,"Ana Demo","ana@example.invalid")));
        mvc.perform(get("/api/customers")).andExpect(status().isOk())
            .andExpect(jsonPath("$[0].name").value("Ana Demo"))
            .andExpect(jsonPath("$[0].internal_note").doesNotExist());
    }
}
