package com.rd.veuisdk.model;

import com.rd.gallery.IImage;

public class charr {
    public IImage This;
    public boolean thing = false;
    public int of;

    public charr(IImage var1) {
        this.This = var1;
        this.of = var1.getDataPath().hashCode();
    }
}
