package com.rd.vecore.exception;

public class InvalidArgumentException extends Exception {
    public InvalidArgumentException(String var1) {
        super(var1);
    }

    public InvalidArgumentException(String var1, Throwable var2) {
        super(var1, var2);
    }

    public InvalidArgumentException() {
    }

    public InvalidArgumentException(Throwable var1) {
        super(var1);
    }
}
