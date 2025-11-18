package br.com.emmanuel.dashboard_boteco.exception;

public class BusinessException extends RuntimeException {
    public BusinessException(String message) {
        super(message);
    }
}
