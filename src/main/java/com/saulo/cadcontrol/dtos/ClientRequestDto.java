package com.saulo.cadcontrol.dtos;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;


public record ClientRequestDto(
    @NotBlank(message="O campo nome é obrigatório")
    String name,
    LocalDate aniversario,
    String cpfCnpj
){}
