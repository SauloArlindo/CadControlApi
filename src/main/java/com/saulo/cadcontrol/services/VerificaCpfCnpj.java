package com.saulo.cadcontrol.services;

import org.springframework.stereotype.Service;

import com.saulo.cadcontrol.exceptions.ClientInvalidInputExeption;

@Service
public class VerificaCpfCnpj {

    public boolean verCpf(String cpf){
        String cpfVerify = cpf.replaceAll("[^0-9]","");
        int resultado = 0;
        for (int i = 0; i < 9; i++) {
            int numero = cpfVerify.charAt(i) - '0';
            resultado += numero * (10 - i);
        }
        int resto = resultado % 11;
        int ver1 = resto < 2 ? 0 : 11 - resto;
        resultado = 0;
        for (int i = 0; i < 10; i++) {
            int numero = cpfVerify.charAt(i) - '0';
            resultado += numero * (11 - i);
        }
        int resto2 = resultado % 11;
        int ver2 = resto2 < 2 ? 0 : 11 - resto2;
        return ver1 == cpfVerify.charAt(9) - '0' &&  ver2 == cpfVerify.charAt(10) - '0';
    }

    public boolean verCnpj(String cnpj){
        String cnpjVerify = cnpj.replaceAll("[^0-9]","");
        int resultado = 0;
        int[] calver1 = {5,4,3,2,9,8,7,6,5,4,3,2};
        int[] calver2 = {6,5,4,3,2,9,8,7,6,5,4,3,2};
            
        for (int i = 0; i < calver1.length; i++) {
            int numero = cnpjVerify.charAt(i) - '0';
            resultado += numero * calver1[i];
        }
        int resto = resultado % 11;
        int ver1 = resto < 2 ? 0 : 11 - resto;
        resultado = 0;
        for (int i = 0; i < calver2.length; i++) {
            int numero = cnpjVerify.charAt(i) - '0';
            resultado += numero * calver2[i];
        }
        int resto2 = resultado % 11;
        int ver2 = resto2 < 2 ? 0 : 11 - resto2;
        return ver1 == cnpjVerify.charAt(12) - '0' &&  ver2 == cnpjVerify.charAt(13) - '0';
    }

    public boolean validarCnpjCpf(String cpfcnpj){
        String cpfcnpjLimpo = cpfcnpj.replaceAll("[^0-9]", "");
        if (cpfcnpjLimpo.length() == 11){
             if(verCpf(cpfcnpj)){
                return true;
             }
        }
        if (cpfcnpjLimpo.length() == 14){
            if(verCnpj(cpfcnpj)){
                return true;
            }
        }
       throw new ClientInvalidInputExeption("Cpf ou Cnpj Invalido");
    }


}
