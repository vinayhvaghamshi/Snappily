package com.rd.vecore.graphics;

import com.rd.vecore.graphics.PorterDuff.Mode;

public class PorterDuffColorFilter extends ColorFilter {
    private int This;
    private Mode thing;

    public PorterDuffColorFilter(int var1, Mode var2) {
        this.This = var1;
        this.thing = var2;
        this.This();
    }

    public int getColor() {
        return this.This;
    }

    public void setColor(int var1) {
        this.This = var1;
        this.This();
    }

    public Mode getMode() {
        return this.thing;
    }

    public void setMode(Mode var1) {
        this.thing = var1;
        this.This();
    }

    private void This() {
        destroyFilter(this.nativePtr);
        this.nativePtr = native_CreatePorterDuffFilter(this.This, this.thing.nativeInt);
    }

    public boolean equals(Object var1) {
        if (this == var1) {
            return true;
        } else if (var1 != null && this.getClass() == var1.getClass()) {
            PorterDuffColorFilter var2 = (PorterDuffColorFilter)var1;
            return this.This == var2.This && this.thing == var2.thing;
        } else {
            return false;
        }
    }

    public int hashCode() {
        return 31 * this.thing.hashCode() + this.This;
    }

    private static native long native_CreatePorterDuffFilter(int var0, int var1);
}
