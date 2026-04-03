package com.github.hugoftf.API.Controle.Financeiro.dto;

import org.springframework.http.HttpStatus;

import java.util.List;

public record ErroResponse(int status, String messagem, List<ErroField> erroFieldList ) {


    public static ErroResponse standard(String menssage){
        return new ErroResponse(HttpStatus.BAD_REQUEST.value(), menssage, List.of());
    }

    public static ErroResponse conflict(String messagem){
        return new ErroResponse(HttpStatus.CONFLICT.value(), messagem, List.of());
    }
}
