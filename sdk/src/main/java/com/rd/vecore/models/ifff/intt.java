package com.rd.vecore.models.ifff;

import android.graphics.Rect;
import com.rd.xpk.editor.EnhanceVideoEditor;
import com.rd.xpk.editor.modal.ImageObject;
import com.rd.xpk.editor.modal.M;

class intt {
private String This;
private int thing;
private int of;
private String darkness;
private boolean I;
private boolean acknowledge;
private int mine;

        intt() {
        }

public boolean This() {
        return this.I;
        }

public void This(boolean var1) {
        this.I = var1;
        }

public void This(String var1) {
        this.This = var1;
        }

public void This(int var1) {
        this.thing = var1;
        }

public int thing() {
        return this.of;
        }

public void thing(int var1) {
        this.of = var1;
        }

public void thing(String var1) {
        this.darkness = var1;
        }

public void of(int var1) {
        this.mine = var1;
        }

public String toString() {
        return "ThemeVideoInfo [src=" + this.This + ", begintime=" + this.thing + ", duration=" + this.of + ", music=" + this.darkness + "]";
        }

public boolean of() {
        return this.acknowledge;
        }

public void thing(boolean var1) {
        this.acknowledge = var1;
        }

public M darkness() {
        ImageObject var1 = (ImageObject)EnhanceVideoEditor.createMediaObject(this.This);
        var1.setFilterDisable(true);
        var1.setLayoutMode(2);
        if (this.acknowledge) {
        var1.setTimelineRange(this.thing, this.thing + this.of);
        }

        var1.setTimeRange(this.thing, this.thing + this.of);
        Rect var2;
        if (this.mine == 1) {
        var2 = new Rect(0, 0, var1.getWidth() / 2, var1.getHeight());
        var1.setClipRectangle(var2, var2);
        } else if (this.mine == 2) {
        var2 = new Rect(var1.getWidth() / 2, 0, var1.getWidth(), var1.getHeight());
        var1.setClipRectangle(var2, var2);
        }

        return var1;
        }
        }
