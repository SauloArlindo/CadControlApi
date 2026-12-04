package com.saulo.cadcontrol.exceptions;


public class ClientInvalidInputExeption extends RuntimeException{

    public ClientInvalidInputExeption(){
        super(" Cadastro(s) Invalido(s)");
    }
    public ClientInvalidInputExeption(String message){
        super(message);
    }

}
