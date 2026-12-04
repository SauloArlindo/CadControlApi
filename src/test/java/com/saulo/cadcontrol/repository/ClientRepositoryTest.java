package com.saulo.cadcontrol.repository;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import com.saulo.cadcontrol.models.ClientModel;



@DataJpaTest
public class ClientRepositoryTest {

    @Autowired
    private ClientRepository clientRepository;

    @Test
    public void clientSaveTest() {
        // Test logic for saving a client
        ClientModel client = new ClientModel();
        client.setName("Carlos");
        client.setAniversario(LocalDate.of(2000, 10, 02));
        client.setCpfCnpj("99999999999");
        clientRepository.save(client);
        
        assertNotNull(client.getId());
        assertEquals("Carlos", client.getName());
        assertEquals(LocalDate.of(2000, 10, 02), client.getAniversario());
        assertEquals("99999999999", client.getCpfCnpj());
        
    }
    @Test
    public void clientFindByIdTest() {
        // Test logic for finding a client by ID
        ClientModel client = new ClientModel();
        client.setName("Carlos");
        client.setAniversario(LocalDate.of(2000, 10, 02));
        client.setCpfCnpj("99999999999");
        clientRepository.save(client);
        
        ClientModel foundClient = clientRepository.findById(client.getId()).orElse(null);
        
        assertNotNull(foundClient);
        assertEquals("Carlos", foundClient.getName());
        assertEquals(LocalDate.of(2000, 10, 02), foundClient.getAniversario());
        assertEquals("99999999999", foundClient.getCpfCnpj());
    }
    @Test
    public void clientDeleteTest() {
        // Test logic for deleting a client
        ClientModel client = new ClientModel();
        client.setName("Carlos");
        client.setAniversario(LocalDate.of(2000, 10, 02));
        client.setCpfCnpj("99999999999");
        clientRepository.save(client);
        
        clientRepository.delete(client);
        
        ClientModel deletedClient = clientRepository.findById(client.getId()).orElse(null);
        
        assertNull(deletedClient);
    }
    @Test
    public void clientUpdateTest() {
        // Test logic for updating a client
        ClientModel client = new ClientModel();
        client.setName("Carlos");
        client.setAniversario(LocalDate.of(2000, 10, 02));
        client.setCpfCnpj("99999999999");
        clientRepository.save(client);
        
        client.setName("Carlos Updated");
        clientRepository.save(client);
        
        ClientModel updatedClient = clientRepository.findById(client.getId()).orElse(null);
        
        assertNotNull(updatedClient);
        assertEquals("Carlos Updated", updatedClient.getName());
    }
    @Test
    public void clientFindAllTest() {
        // Test logic for finding all clients
        ClientModel client1 = new ClientModel();
        client1.setName("Carlos");
        client1.setAniversario(LocalDate.of(2000, 10, 02));
        client1.setCpfCnpj("99999999999");
        clientRepository.save(client1);
        
        ClientModel client2 = new ClientModel();
        client2.setName("Maria");
        client2.setAniversario(LocalDate.of(1995, 05, 15));
        client2.setCpfCnpj("99999999999");
        clientRepository.save(client2);
        
        assertEquals(2, clientRepository.findAll().size());
    }
    @Test
    public void clientFindByidNotFoundTest() {
        // Test logic for finding a client by ID that does not exist
        ClientModel foundClient = clientRepository.findById(999L).orElse(null);
        
        assertNull(foundClient);
    }
}
