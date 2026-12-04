package com.saulo.cadcontrol.dtos;

import java.time.LocalDate;

public record ClientUpdateDto( 
    String name,
    LocalDate aniversario,
    String cpfCnpj
 
){}
