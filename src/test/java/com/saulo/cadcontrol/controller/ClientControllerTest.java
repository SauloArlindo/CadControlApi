
package com.saulo.cadcontrol.controller;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.springframework.transaction.annotation.Transactional;

import com.saulo.cadcontrol.models.ClientModel;
import com.saulo.cadcontrol.repository.ClientRepository;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class ClientControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ClientRepository clientRepository;

    // CADASTRAR CLIENTE
    @Test
    void testClientCad() throws Exception {

        String json = """
            {
                "name": "Carlos",
                "aniversario": "2000-10-02",
                "cpfCnpj": "12390220690"
            }
            """;

        mockMvc.perform(post("/clients")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.name").value("Carlos"))
                .andExpect(jsonPath("$.cpfCnpj").value("99999999999"));
    }

    // BUSCAR CLIENTE POR ID
    @Test
    void testClientFindById() throws Exception {

        ClientModel client = new ClientModel();
        client.setName("Carlos");
        client.setAniversario(LocalDate.of(2000, 10, 02));
        client.setCpfCnpj("99999999999");

        ClientModel saved = clientRepository.saveAndFlush(client);

        mockMvc.perform(get("/clients/" + saved.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Carlos"));
    }

    // LISTAR CLIENTES
    @Test
    void testClientFindAll() throws Exception {

        ClientModel client = new ClientModel();
        client.setName("Carlos");
        client.setAniversario(LocalDate.of(2000, 10, 02));
        client.setCpfCnpj("99999999999");

        clientRepository.saveAndFlush(client);

        mockMvc.perform(get("/clients"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Carlos"));
    }

    // ATUALIZAR CLIENTE
    @Test
    void testClientUpdate() throws Exception {

        ClientModel client = new ClientModel();
        client.setName("Carlos");
        client.setAniversario(LocalDate.of(2000, 10, 02));
        client.setCpfCnpj("99999999999");

        ClientModel saved = clientRepository.saveAndFlush(client);

        String json = """
            {
                "name": "Carlos Atualizado",
                "aniversario": "2001-10-02",
                "cpfCnpj": "06534984628"
            }
            """;

        mockMvc.perform(patch("/clients/" + saved.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Carlos Atualizado"));
    }

    // EXCLUIR CLIENTE
    @Test
    void testClientDelete() throws Exception {

        ClientModel client = new ClientModel();
        client.setName("Carlos");
        client.setAniversario(LocalDate.of(2000, 10, 02));
        client.setCpfCnpj("99999999999");

        ClientModel saved = clientRepository.saveAndFlush(client);

        mockMvc.perform(delete("/clients/" + saved.getId()))
                .andExpect(status().isOk())
                .andExpect(content().string(
                    "Cliente de id : " + saved.getId() + " Deletado com Sucesso"
                ));

        assertTrue(clientRepository.findById(saved.getId()).isEmpty());
    }
}
