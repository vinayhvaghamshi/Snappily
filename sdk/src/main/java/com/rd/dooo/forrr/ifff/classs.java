package com.rd.dooo.forrr.ifff;

import com.rd.dooo.forrr.forrr.doo;
import com.rd.dooo.intt;
import com.rd.dooo.dooo.dooo.constt;

public class classs implements iff {
    private final String This;
    private final classs.doo thing;
    private final com.rd.dooo.forrr.dooo.iff of;
    private final com.rd.dooo.forrr.dooo.iff darkness;
    private final com.rd.dooo.forrr.dooo.iff I;

    public classs(String var1, classs.doo var2, com.rd.dooo.forrr.dooo.iff var3, com.rd.dooo.forrr.dooo.iff var4, com.rd.dooo.forrr.dooo.iff var5) {
        this.This = var1;
        this.thing = var2;
        this.of = var3;
        this.darkness = var4;
        this.I = var5;
    }

    public String This() {
        return this.This;
    }

    public classs.doo thing() {
        return this.thing;
    }

    public com.rd.dooo.forrr.dooo.iff of() {
        return this.darkness;
    }

    public com.rd.dooo.forrr.dooo.iff darkness() {
        return this.of;
    }

    public com.rd.dooo.forrr.dooo.iff I() {
        return this.I;
    }

    @Override
    public com.rd.dooo.dooo.dooo.iff This(intt var1, com.rd.dooo.forrr.forrr.doo var2) {
        return new constt(var2, this);
    }

    public String toString() {
        return "Trim Path: {start: " + this.of + ", end: " + this.darkness + ", offset: " + this.I + "}";
    }

    public static enum doo {
        Simultaneously,
        Individually;

        private doo() {
        }

        public static classs.doo forId(int var0) {
            switch (var0) {
                case 1:
                    return Simultaneously;
                case 2:
                    return Individually;
                default:
                    throw new IllegalArgumentException("Unknown trim path type " + var0);
            }
        }
    }
}
