package com.saulo.cadcontrol.dtos;

import java.time.LocalDate;

public record ClientResponseDto(
    Long id,
    String name,
    LocalDate aniversario,
    String cpfCnpj
    
) {}
