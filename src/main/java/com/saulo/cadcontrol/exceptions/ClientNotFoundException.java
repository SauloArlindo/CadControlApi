package com.saulo.cadcontrol.exceptions;

public class ClientNotFoundException extends RuntimeException{

    public ClientNotFoundException(){
        super(" Cadastro(s) Nao Encontrado");
    }
    public ClientNotFoundException(String message){
        super(message);
    }
}
