package com.rd.veuisdk.ui;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager.LayoutParams;
import android.widget.TextView;

import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.style;

public class forr extends Dialog {
    private TextView This;
    private CircleProgressBar thing;
    private String of;
    private boolean darkness;
    private int I = 100;
    private int acknowledge = 0;

    public forr(Context var1) {
        super(var1, style.dialog);
    }

    public forr(Context var1, int var2) {
        super(var1, var2);
    }

    protected void onCreate(Bundle var1) {
        LayoutInflater var2 = LayoutInflater.from(this.getContext());
        View var3 = var2.inflate(layout.rdveuisdk_progress_dialog, (ViewGroup) null);
        this.This = (TextView) var3.findViewById(id.tvMessage);
        this.thing = (CircleProgressBar) var3.findViewById(id.pbProgress);
        this.This(this.of);
        this.setContentView(var3);
        this.This(this.darkness);
        if (!this.darkness) {
            this.thing(this.acknowledge);
        }

        super.onCreate(var1);
        LayoutParams var4 = this.getWindow().getAttributes();
        var4.gravity = 17;
        this.onWindowAttributesChanged(var4);
    }

    @SuppressLint("WrongConstant")
    public void This(String var1) {
        this.of = var1;
        if (null != this.This) {
            this.This.setText(var1);
            this.This.setVisibility(TextUtils.isEmpty(var1) ? 8 : 0);
        }

    }

    public void This(boolean var1) {
        this.darkness = var1;
        if (this.thing != null) {
            this.thing.This(var1);
        }

    }

    public void This(int var1) {
        this.I = var1;
        this.thing(this.acknowledge);
    }

    public void thing(int var1) {
        var1 = Math.min(this.I, var1);
        var1 = Math.max(0, var1);
        this.acknowledge = var1;
        if (this.thing != null) {
            this.thing.This(this.I);
            this.thing.thing(this.acknowledge);
        }

    }
}
