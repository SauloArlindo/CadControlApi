package com.saulo.cadcontrol.services;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.saulo.cadcontrol.dtos.ClientRequestDto;
import com.saulo.cadcontrol.dtos.ClientResponseDto;
import com.saulo.cadcontrol.dtos.ClientUpdateDto;
import com.saulo.cadcontrol.exceptions.ClientNotFoundException;
import com.saulo.cadcontrol.models.ClientModel;
import com.saulo.cadcontrol.repository.ClientRepository;

@ExtendWith(MockitoExtension.class)
public class ClientServiceTest {


    @Mock
    private ClientRepository clientRepository;
    
    @Mock
    private VerificaCpfCnpj verificaCpfCnpj;

    @InjectMocks
    private ClientService clientService;

    


    @Test
    
    void testClientCad() {
        ClientRequestDto c1 = new ClientRequestDto("Joao",LocalDate.of(2000, 10, 02), "12390220690");
        ClientModel client = new ClientModel();
        when(verificaCpfCnpj.validarCnpjCpf(c1.cpfCnpj())).thenReturn(true);

        client.setId(1L);
        client.setAniversario(c1.aniversario());
        client.setName(c1.name());
        client.setCpfCnpj(c1.cpfCnpj());
        
        when(clientRepository.save(any(ClientModel.class))).thenReturn(client);

        ClientResponseDto client2 = clientService.clientCad(c1);
        verify(clientRepository).save(any(ClientModel.class));

        assertEquals(1L , client2.id());
        assertEquals("Joao" , client2.name());
        assertEquals("99999999999" , client2.cpfCnpj());
        assertEquals(LocalDate.of(2000, 10, 02), client2.aniversario());

    }
    @Test
    void testClientCadFail() {
        ClientRequestDto c1 = new ClientRequestDto("Joao",LocalDate.of(2000, 10, 02), "12390220670");
        ClientModel client = new ClientModel();
        when(verificaCpfCnpj.validarCnpjCpf(c1.cpfCnpj())).thenReturn(false);

        client.setId(1L);
        client.setAniversario(c1.aniversario());
        client.setName(c1.name());
        client.setCpfCnpj(null);
        
        when(clientRepository.save(any(ClientModel.class))).thenReturn(client);

        ClientResponseDto client2 = clientService.clientCad(c1);
        verify(clientRepository).save(any(ClientModel.class));

        assertEquals(1L , client2.id());
        assertEquals("Joao" , client2.name());
        assertNull(client2.cpfCnpj());
        assertEquals(LocalDate.of(2000, 10, 02), client2.aniversario());

    }

    @Test
    void testClientDeleteId() {
        ClientModel client = new ClientModel();
        client.setId(1L);
        client.setAniversario(LocalDate.of(2000,10,05));
        client.setName("Carlos");
        client.setCpfCnpj("99999999999");
        
        when(clientRepository.findById(1L)).thenReturn(Optional.of(client));
        
        clientService.clientDeleteId(1L);
        
        verify(clientRepository).deleteById(1L);

    }

    @Test
    void testClientDeleteIdFail() {
        ClientModel client = new ClientModel();
        client.setId(1L);
        client.setAniversario(LocalDate.of(2000,10,05));
        client.setName("Carlos");
        client.setCpfCnpj("99999999999");

        when(clientRepository.findById(1l)).thenReturn(Optional.empty());

        assertThrows(ClientNotFoundException.class, () -> {clientService.clientDeleteId(1L);});

        verify(clientRepository, never()).deleteById(1L);
    }

    @Test
    void testClientUpdateId() {
        ClientModel c1 = new ClientModel();
        c1.setId(1L);
        c1.setName("Joao");
        c1.setAniversario(LocalDate.of(2005, 10, 02));
        c1.setCpfCnpj("99999999999");

        ClientUpdateDto c2 = new ClientUpdateDto("Maria",LocalDate.of(2008, 12, 18), "06534984628");
        when(verificaCpfCnpj.validarCnpjCpf(c2.cpfCnpj())).thenReturn(true);    

        when(clientRepository.findById(1L)).thenReturn(java.util.Optional.of(c1));
        when(clientRepository.save(any(ClientModel.class))).thenAnswer(invocation -> invocation.getArgument(0));
        
        ClientResponseDto client = clientService.clientUpdateId(c2, 1L);
        assertEquals("Maria", client.name());
        assertEquals("06534984628", client.cpfCnpj());
        assertEquals(LocalDate.of(2008, 12, 18), client.aniversario());
    }

    @Test
    
    void testClientfindAll() {
        ClientModel c1 = new ClientModel();
        c1.setId(1L);
        c1.setName("Joao");
        c1.setAniversario(LocalDate.of(2005, 10, 02));
        c1.setCpfCnpj("99999999999");
        ClientModel c2 = new ClientModel();
        c2.setId(2l);
        c2.setName("Maria");
        c2.setAniversario(LocalDate.of(2008, 12, 18));
        c2.setCpfCnpj("06534984628");
        List<ClientModel> clients = new ArrayList<ClientModel>();
        clients.addAll(List.of(c1,c2));
        when(clientRepository.findAll()).thenReturn(clients);
        List<ClientResponseDto> clientsTeste = clientService.clientfindAll();

        assertEquals(2, clientsTeste.size());
        assertEquals("Joao", clientsTeste.get(0).name());
        assertEquals("Maria", clientsTeste.get(1).name());
        
    }


    @Test
    void testClientfindbyid() {
        ClientModel c1 = new ClientModel();
        c1.setId(1L);
        c1.setName("Joao");
        c1.setAniversario(LocalDate.of(2005, 10, 02));
        c1.setCpfCnpj("99999999999");
        when(clientRepository.findById(1L)).thenReturn(java.util.Optional.of(c1));
        
        ClientResponseDto client = clientService.clientfindbyid(1L);

        assertEquals("Joao" , client.name());
        assertEquals("99999999999" , client.cpfCnpj());
        assertEquals(LocalDate.of(2005, 10, 02), client.aniversario());


    }
}
