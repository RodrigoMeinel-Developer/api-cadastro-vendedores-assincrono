package com.casasbahia.desafio.vendedores;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class VendedoresApiIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void deveCriarVendedorEProcessarErroAssincronoParaPJComCPF() throws Exception {

        // POST payload (parece correto, mas é inválido)
        String payload = """
            {
              "nome": "Empresa XPTO",
              "dataNascimento": "1990-05-10",
              "documento": "11144477735",
              "email": "empresa@xpto.com",
              "tipoContratacao": "PESSOA_JURIDICA",
              "filialId": 1
            }
            """;

        // POST -> 202 Accepted
        String response = mockMvc.perform(post("/vendedores")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isAccepted())
                .andExpect(jsonPath("$.matricula").exists())
                .andReturn()
                .getResponse()
                .getContentAsString();

        String matricula = objectMapper.readTree(response).get("matricula").asText();

        // espera o processamento assíncrono
        Thread.sleep(600);

        // GET -> ERRO
        mockMvc.perform(get("/vendedores/{matricula}", matricula))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("ERRO"))
                .andExpect(jsonPath("$.erro", containsString("CNPJ")));
    }
}
