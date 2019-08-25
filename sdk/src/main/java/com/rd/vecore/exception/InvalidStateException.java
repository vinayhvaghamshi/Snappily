package com.rd.vecore.exception;

public class InvalidStateException extends Exception {
    public InvalidStateException() {
    }

    public InvalidStateException(String var1) {
        super(var1);
    }

    public InvalidStateException(String var1, Throwable var2) {
        super(var1, var2);
    }

    public InvalidStateException(Throwable var1) {
        super(var1);
    }
}
