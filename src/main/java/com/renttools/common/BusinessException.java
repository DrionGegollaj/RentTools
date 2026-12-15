package com.renttools.common;

/**
 * Hidhet kur shkelet një rregull biznesi (p.sh. njësia nuk është e lirë).
 */
public class BusinessException extends RuntimeException {

    public BusinessException(String message) {
        super(message);
    }
}
