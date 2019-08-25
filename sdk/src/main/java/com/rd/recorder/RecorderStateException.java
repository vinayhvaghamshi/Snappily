package com.rd.recorder;

import android.os.RemoteException;

public class RecorderStateException extends RemoteException {
    private int This;

    public int getResult() {
        return this.This;
    }

    public RecorderStateException(RemoteException var1) {
        super(var1.getMessage());
        this.This = -1;
        this.initCause(var1.getCause());
        if (var1 instanceof RecorderStateException) {
            this.This = ((RecorderStateException)var1).getResult();
        }

    }

    public RecorderStateException(int var1, String var2, Throwable var3) {
        super(var2);
        this.This = -1;
        this.This = var1;
        this.initCause(var3);
    }

    public RecorderStateException(int var1, String var2) {
        this(var1, var2, (Throwable)null);
    }

    public RecorderStateException(String var1) {
        this(-1, var1, (Throwable)null);
    }
}
