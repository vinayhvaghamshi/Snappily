package com.rd.dooo.newww;

public class intt {
    private float This;
    private int thing;

    public intt() {
    }

    public void This(float var1) {
        this.This += var1;
        ++this.thing;
        if (this.thing == 2147483647) {
            this.This /= 2.0F;
            this.thing /= 2;
        }

    }
}
