package com.luizalebs.comunicacao_api.infraestructure.expcetion;

public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}
