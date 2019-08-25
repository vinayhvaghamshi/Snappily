package com.rd.veuisdk.utils;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager.LayoutParams;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.AdapterView.OnItemClickListener;

import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.style;

class doo extends Dialog {
    private TextView This;
    private String thing;
    private String of;
    private OnClickListener darkness;
    private OnClickListener I;
    private String acknowledge;
    private String mine;
    private boolean From = false;
    private View The;
    private CharSequence[] Tempest;
    private ListView V;
    private OnClickListener i;

    public doo(Context var1) {
        super(var1, style.dialog);
        this.setCanceledOnTouchOutside(true);
    }

    protected void onCreate(Bundle var1) {
        LayoutInflater var2 = LayoutInflater.from(this.getContext());
        this.The = var2.inflate(layout.rdveuisdk_alert_dialog, (ViewGroup) null);
        this.setContentView(this.The);
        this.This = (TextView) this.The.findViewById(id.tvMessage);
        Button var3 = (Button) this.The.findViewById(id.btnNegative);
        this.of(this.mine);
        var3.setOnClickListener(new android.view.View.OnClickListener() {
            public void onClick(View var1) {
                doo.this.This(-2);
            }
        });
        var3 = (Button) this.The.findViewById(id.btnPositive);
        this.thing(this.acknowledge);
        var3.setOnClickListener(new android.view.View.OnClickListener() {
            public void onClick(View var1) {
                doo.this.This(-1);
            }
        });
        this.setTitle(this.of);
        this.This(this.thing);
        this.V = (ListView) this.The.findViewById(id.lvItems);
        this.V.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
                if (doo.this.i != null) {
                    doo.this.i.onClick(doo.this, var3);
                }

                doo.this.dismiss();
            }
        });
        if (null != this.Tempest && this.i != null) {
            this.This(this.Tempest, this.i);
        }

        LayoutParams var4 = this.getWindow().getAttributes();
        var4.gravity = 17;
        this.onWindowAttributesChanged(var4);
        this.This();
        this.From = true;
    }

    @SuppressLint("WrongConstant")
    public void This(CharSequence[] var1, OnClickListener var2) {
        this.Tempest = var1;
        this.i = var2;
        if (null != this.V) {
            this.V.setAdapter(new ArrayAdapter(this.getContext(), layout.alert_listview_dialog_item, id.tvDialogItem, var1));
            this.V.setVisibility(0);
            this.The.findViewById(id.llButtons).setVisibility(8);
        }

    }

    @SuppressLint("WrongConstant")
    public void This(String var1) {
        this.thing = var1;
        if (null != this.This) {
            if (!TextUtils.isEmpty(var1)) {
                this.This.setText(var1);
                this.This.setVisibility(0);
            } else {
                this.This.setVisibility(8);
            }
        }

    }

    public void This(String var1, OnClickListener var2) {
        this.darkness = var2;
        this.acknowledge = var1;
        if (this.From) {
            this.thing(var1);
        }

    }

    @SuppressLint("WrongConstant")
    private void thing(String var1) {
        Button var2 = (Button) this.findViewById(id.btnPositive);
        if (TextUtils.isEmpty(var1)) {
            var2.setVisibility(8);
        } else {
            var2.setText(var1);
            var2.setVisibility(0);
        }

    }

    public void thing(String var1, OnClickListener var2) {
        this.I = var2;
        this.mine = var1;
        if (this.From) {
            this.of(var1);
        }

    }

    @SuppressLint("WrongConstant")
    private void of(String var1) {
        Button var2 = (Button) this.findViewById(id.btnNegative);
        if (TextUtils.isEmpty(var1)) {
            var2.setVisibility(8);
        } else {
            var2.setText(var1);
            var2.setVisibility(0);
        }

    }

    @SuppressLint("WrongConstant")
    private void This() {
        Button var1 = (Button) this.findViewById(id.btnPositive);
        Button var2 = (Button) this.findViewById(id.btnNegative);
        ImageView var3;
        if (var1.getVisibility() == 8) {
            var3 = (ImageView) this.findViewById(id.ivInterval);
            var3.setVisibility(8);
        } else if (var2.getVisibility() == 8) {
            var3 = (ImageView) this.findViewById(id.ivInterval);
            var3.setVisibility(8);
        }

    }

    protected void This(int var1) {
        if (var1 == -1) {
            if (this.darkness != null) {
                this.darkness.onClick(this, var1);
            }

            this.cancel();
        } else if (var1 == -2) {
            if (this.I != null) {
                this.I.onClick(this, var1);
            }

            this.cancel();
        }

    }
}
