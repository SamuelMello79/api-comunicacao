package com.luizalebs.comunicacao_api.infraestructure.expcetion;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }
}
