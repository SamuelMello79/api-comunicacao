package com.luizalebs.comunicacao_api.infraestructure.expcetion;

public class ConflictException extends RuntimeException {
    public ConflictException(String message) {
        super(message);
    }
}
