package io.github.johnatan99.libraryapi.exceptions;

import lombok.Getter;

public class CampoInvalidoExcption extends RuntimeException{

    @Getter
    private String campo;

    public CampoInvalidoExcption(String campo, String mensagem){
        super(mensagem);
        this.campo = campo;
    }
}
