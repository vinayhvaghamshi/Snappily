package com.rd.veuisdk.model;

import com.rd.vecore.models.MediaObject;
import com.rd.veuisdk.ae.model.AETextLayerInfo;

public class doo {
    private com.rd.veuisdk.model.doo.dooo This;
    private AETextLayerInfo thing;
    private float of;
    private float darkness;
    private MediaObject I;
    private String acknowledge;
    private String mine;
    private int From;

    public void This(MediaObject var1) {
        this.I = var1;
    }

    public MediaObject This() {
        return this.I;
    }

    public com.rd.veuisdk.model.doo.dooo thing() {
        return this.This;
    }

    public doo(com.rd.veuisdk.model.doo.dooo var1, float var2, float var3, MediaObject var4) {
        this.This = com.rd.veuisdk.model.doo.dooo.This;
        this.of = 1.0F;
        this.darkness = 1.0F;
        this.This = var1;
        this.of = var2;
        this.darkness = var3;
        this.I = var4;
    }

    public doo(AETextLayerInfo var1, com.rd.veuisdk.model.doo.dooo var2, float var3, float var4, MediaObject var5) {
        this(var2, var3, var4, var5);
        this.thing = var1;
    }

    public AETextLayerInfo of() {
        return this.thing;
    }

    public float darkness() {
        return this.of;
    }

    public float I() {
        return this.darkness;
    }

    public String acknowledge() {
        return this.acknowledge;
    }

    public void This(String var1) {
        this.acknowledge = var1;
    }

    public String mine() {
        return this.mine;
    }

    public void This(String var1, int var2) {
        this.mine = var1;
        this.From = var2;
    }

    public int From() {
        return this.From;
    }

    public static enum dooo {
        This,
        thing,
        of;

        private dooo() {
        }
    }
}
