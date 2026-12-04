package com.saulo.cadcontrol.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.saulo.cadcontrol.dtos.ClientRequestDto;
import com.saulo.cadcontrol.dtos.ClientResponseDto;
import com.saulo.cadcontrol.dtos.ClientUpdateDto;
import com.saulo.cadcontrol.services.ClientService;

import jakarta.validation.Valid;

@RestController 
@RequestMapping("clients")
public class ClientController {

    @Autowired
    private ClientService clientService;

    @GetMapping
    public List<ClientResponseDto> clientFindAll(){
        return clientService.clientfindAll();
    }
    @GetMapping("/{id}")
    public ClientResponseDto clientFindId(@PathVariable Long id) {
        return clientService.clientfindbyid(id);
    }
    
    @PostMapping
    public ClientResponseDto clientCad(@RequestBody @Valid ClientRequestDto dto ){
        return clientService.clientCad(dto);
    }

    @DeleteMapping("/{id}")
    public String clientDeleteId(@PathVariable Long id){
        clientService.clientDeleteId(id);
        return "Cliente de id : " + id + " Deletado com Sucesso";
    }
    @PatchMapping("/{id}")
    public ClientResponseDto  clientUpdateId(@RequestBody ClientUpdateDto client , @PathVariable Long id){
        return clientService.clientUpdateId(client, id);
    }
    

}
