package com.rd.veuisdk.manager;

import android.text.TextUtils;
import java.io.File;
import java.io.Serializable;

public class FaceInfo implements Serializable {
    private String This;
    private String thing;
    private String of;
    private String darkness;

    public String getUrl() {
        return this.darkness;
    }

    public void setUrl(String var1) {
        this.darkness = var1;
    }

    public boolean isExists() {
        if (!TextUtils.isEmpty(this.This)) {
            try {
                File var1 = new File(this.This);
                return var1.exists() && var1.length() > 0L;
            } catch (Exception var2) {
                var2.printStackTrace();
            }
        }

        return false;
    }

    public FaceInfo(String var1, String var2, String var3, String var4) {
        this.This = var1;
        this.thing = var2;
        this.of = var3;
        this.darkness = var4;
    }

    public FaceInfo(String var1, String var2, String var3) {
        this.This = var1;
        this.thing = var3;
        this.of = var2;
    }

    public String getPath() {
        return this.This;
    }

    public FaceInfo setPath(String var1) {
        this.This = var1;
        return this;
    }

    public String getTitle() {
        return this.thing;
    }

    public FaceInfo setTitle(String var1) {
        this.thing = var1;
        return this;
    }

    public String getIcon() {
        return this.of;
    }

    public FaceInfo setIcon(String var1) {
        this.of = var1;
        return this;
    }
}
