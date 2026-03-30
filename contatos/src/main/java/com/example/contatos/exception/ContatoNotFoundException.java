package com.example.contatos.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ContatoNotFoundException extends RuntimeException {

    public ContatoNotFoundException(Long id) {
        super("Contato não encontrado com ID: " + id);
    }

    public ContatoNotFoundException(String mensagem) {
        super(mensagem);
    }
}
