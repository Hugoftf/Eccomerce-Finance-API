package com.github.hugoftf.API.Controle.Financeiro.common;


import com.github.hugoftf.API.Controle.Financeiro.dto.ErroField;
import com.github.hugoftf.API.Controle.Financeiro.dto.ErroResponse;
import com.github.hugoftf.API.Controle.Financeiro.exceptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobaExceptionHandler {


    @ExceptionHandler
    @ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
    public ErroResponse handlerMethodArgumentNotValidException(MethodArgumentNotValidException e){
       
        List<FieldError> fieldList = e.getFieldErrors();
        List<ErroField> lista = fieldList.stream().map(fieldError -> new ErroField(fieldError.getField(),
                fieldError.getDefaultMessage())).collect(Collectors.toList());

        return new ErroResponse(HttpStatus.UNPROCESSABLE_ENTITY.value(), "Error de Validação",
        lista);
    }

    @ExceptionHandler(DuplicadeExceptions.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErroResponse handlerDuplicateExceptions(DuplicadeExceptions e){


        return ErroResponse.conflict(e.getMessage());
    }

    @ExceptionHandler(NotAllowedException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErroResponse handlerNotAllowedException(NotAllowedException e){
        return new ErroResponse(HttpStatus.NOT_FOUND.value(), "Não Encontrado", List.of());
    }

    @ExceptionHandler(RuntimeException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ErroResponse handleCommonErrs(RuntimeException e){

        return new ErroResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Ocorreu um error inesperado", List.of());
    }

    @ExceptionHandler(NotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErroResponse handlerNotFoundException(NotFoundException e){
        return new ErroResponse(HttpStatus.NOT_FOUND.value(), "Não Encontrado", List.of());
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(ResourceNotFoundException.class)
    public ErroResponse handlerResourceNotFoundException(ResourceNotFoundException e){
        return new ErroResponse(HttpStatus.NOT_FOUND.value(),
                "Category não encontrado", List.of());
    }

    @ExceptionHandler(BusinessException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErroResponse handlerBussinessException(BusinessException e){

        return new ErroResponse(HttpStatus.CONFLICT.value(), e.getMessage(), List.of());
    }
}
