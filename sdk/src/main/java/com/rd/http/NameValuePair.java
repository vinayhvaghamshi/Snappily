package com.rd.http;

public class NameValuePair {
    private String This;
    private String thing;

    public NameValuePair(String var1, String var2) {
        this.This = var1;
        this.thing = var2;
    }

    public String getKey() {
        return String.valueOf(this.This);
    }

    public String getValue() {
        return String.valueOf(this.thing);
    }
}
