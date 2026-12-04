package com.saulo.cadcontrol.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.saulo.cadcontrol.dtos.ClientRequestDto;
import com.saulo.cadcontrol.dtos.ClientResponseDto;
import com.saulo.cadcontrol.dtos.ClientUpdateDto;
import com.saulo.cadcontrol.exceptions.ClientNotFoundException;
import com.saulo.cadcontrol.models.ClientModel;
import com.saulo.cadcontrol.repository.ClientRepository;

@Service
public class ClientService {


    @Autowired 
    private ClientRepository clientRepository;
    
    @Autowired 
    private VerificaCpfCnpj verificaCpfCnpj;
    
    public List<ClientResponseDto> clientfindAll(){
        return clientRepository.findAll().stream().map(client -> new ClientResponseDto(client.getId(),client.getName(),client.getAniversario(),client.getCpfCnpj())).toList();       

    }
    
    public ClientResponseDto clientfindbyid(Long id){
        return clientRepository.findById(id).map(client -> new ClientResponseDto(client.getId(),client.getName(),client.getAniversario(),client.getCpfCnpj()))
        .orElseThrow(() -> new ClientNotFoundException(" Cliente Nao Encontrado com o id : " + id));

    }
    
    public ClientResponseDto clientCad(ClientRequestDto dto){
        
        ClientModel client = new ClientModel();
        

        client.setName(dto.name());
        client.setAniversario(dto.aniversario());
        client.setCpfCnpj(verificaCpfCnpj.validarCnpjCpf(dto.cpfCnpj()) ? dto.cpfCnpj() : null);
        
        

        ClientModel savedClient = clientRepository.save(client);

        return new ClientResponseDto(
            savedClient.getId(),
            savedClient.getName(),
            savedClient.getAniversario(),
            savedClient.getCpfCnpj()
            
        );

    }

    public void clientDeleteId(Long id){
        clientRepository.findById(id).orElseThrow(() -> new ClientNotFoundException(" Cliente Nao Encontrado com o id : " + id));
        clientRepository.deleteById(id);
    }

    public ClientResponseDto clientUpdateId(ClientUpdateDto clientUpdated , Long id){

        
        Optional<ClientModel> clienttest = clientRepository.findById(id);
        if (clienttest.isEmpty()){
            throw new ClientNotFoundException(" Cliente Nao Encontrado com o id : " + id);
        }
        
        ClientModel client = clienttest.get();

        if (clientUpdated.aniversario() != null){
            client.setAniversario(clientUpdated.aniversario());
        }
        
        if (clientUpdated.name() != null){
            client.setName(clientUpdated.name());
        }
        
        if (clientUpdated.cpfCnpj() != null){
            client.setCpfCnpj(verificaCpfCnpj.validarCnpjCpf(clientUpdated.cpfCnpj()) ? clientUpdated.cpfCnpj() : null);
        }
        clientRepository.save(client);
        return clientfindbyid(id);
    }


}
