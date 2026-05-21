package com.sky.exception;

/**
 * 账号存在异常
 */
public class AccountFoundException extends BaseException {

    public AccountFoundException() {
    }

    public AccountFoundException(String msg) {
        super(msg);
    }

}
