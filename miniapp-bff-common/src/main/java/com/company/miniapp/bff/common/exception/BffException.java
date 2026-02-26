package com.company.miniapp.bff.common.exception;

public class BffException extends RuntimeException {

    private final String code;

    public BffException(String code, String message) {
        super(message);
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
