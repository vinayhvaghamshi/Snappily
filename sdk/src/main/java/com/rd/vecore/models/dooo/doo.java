package com.rd.vecore.models.dooo;

import android.content.Context;

import com.rd.dooo.intt;
import com.rd.vecore.graphics.Canvas;
import com.rd.vecore.models.AEFragmentInfo;
import com.rd.vecore.utils.dooo.elsee;
import com.rd.xpk.editor.modal.AudioObject;
import com.rd.xpk.editor.modal.MGroup;

import java.util.ArrayList;
import java.util.List;

public class doo implements forr {
    private String of = "AEFragTimeLineInfo";
    private boolean darkness;
    public final iff This;
    private final float I;
    private float acknowledge = 1.0F;
    private float mine;
    public final boolean thing;
    private List<MGroup> From;
    private List<elsee> The;
    private List<elsee> Tempest;
    private intt V;
    private List<AudioObject> i;

    public AEFragmentInfo This() {
        return this.This;
    }

    public doo(iff var1, float var2, float var3, boolean var4) {
        this.thing = var4;
        this.This = var1;
        this.I = var2;
        this.From = new ArrayList();
        this.The = new ArrayList();
        this.Tempest = new ArrayList();
        this.i = new ArrayList();
        if (var3 > 0.0F) {
            this.mine = Math.min(var3, this.The());
            this.acknowledge = this.mine / this.The();
        } else {
            this.mine = this.The();
        }

    }

    public List<MGroup> thing() {
        return this.From;
    }

    public List<AudioObject> of() {
        return this.i;
    }

    public void This(MGroup var1) {
        this.From.add(var1);
    }

    public void This(AudioObject var1) {
        this.i.add(var1);
    }

    public void darkness() {
        this.From.clear();
        this.i.clear();
        this.darkness = false;
    }

    public void This(boolean var1) {
        this.darkness = var1;
    }

    public boolean I() {
        return this.darkness;
    }

    public List<elsee> acknowledge() {
        return this.The;
    }

    public List<elsee> mine() {
        return this.Tempest;
    }

    public void This(Canvas var1, float var2) {
        if (this.V != null) {
            this.V.thing(var2 * this.acknowledge);
            this.V.This(var1);
        }

    }

    public float From() {
        return this.mine;
    }

    public float The() {
        return this.This.getDuration();
    }

    public void Tempest() {
        this.From.clear();
        this.The.clear();
        this.Tempest.clear();
        this.acknowledge = 0.0F;
        if (null != this.V) {
            this.V.darkness();
            this.V = null;
        }

    }

    public intt V() {
        return this.V;
    }

    public void i() {
        this.V.This(this.The, this.Tempest);
    }

    public void This(Context var1) {
        if (null == this.V) {
            this.V = new intt(var1);
            this.V.This(this.This.I());
        }

    }

    public doo This(float var1) {
        this.acknowledge = var1;
        this.mine = this.acknowledge * this.This.getDuration();
        return this;
    }

    public float getStartTime() {
        return this.I;
    }

    public float getEndTime() {
        return this.I + this.From();
    }

    public void Though() {
        if (this.V != null) {
            this.V.This();
        }

    }
}
