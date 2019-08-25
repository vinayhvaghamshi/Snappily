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
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.LinearLayout.LayoutParams;

import com.rd.lib.utils.CoreUtils;
import com.rd.veuisdk.R.dimen;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.style;
import com.rd.veuisdk.utils.returnn.doo;

class iff extends Dialog {
    private doo This;
    private String thing;
    private CharSequence[] of;
    private OnClickListener darkness;
    private boolean I;

    public iff(Context var1, String var2, CharSequence[] var3, OnClickListener var4) {
        this(var1, var2, var3, var4, false);
    }

    public iff(Context var1, String var2, CharSequence[] var3, OnClickListener var4, boolean var5) {
        super(var1, var5 ? style.selectDialog : style.listviewDialog);
        this.setCanceledOnTouchOutside(true);
        this.darkness = var4;
        this.of = var3;
        this.thing = var2;
        this.I = var5;
    }

    @SuppressLint("WrongConstant")
    protected void onCreate(Bundle var1) {
        LayoutInflater var2 = LayoutInflater.from(this.getContext());
        View var3 = var2.inflate(layout.alert_listview_dialog, (ViewGroup) null);
        var3.setMinimumWidth(10000);
        TextView var4 = (TextView) var3.findViewById(id.tvTitle);
        if (!TextUtils.isEmpty(this.thing)) {
            var4.setVisibility(0);
            var4.setText(this.thing);
        }

        ListView var5 = (ListView) var3.findViewById(id.lvContent);
        var5.setAdapter(new ArrayAdapter(this.getContext(), layout.alert_listview_dialog_item, this.of));
        if (null != this.darkness) {
            var5.setOnItemClickListener(new OnItemClickListener() {
                public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
                    iff.this.cancel();
                    iff.this.darkness.onClick(iff.this, var3);
                }
            });
        }

        var5.setFooterDividersEnabled(false);
        LayoutParams var6 = (LayoutParams) var5.getLayoutParams();
        int var7 = CoreUtils.dip2px(this.getContext(), 1.0F);
        var6.height = (this.getContext().getResources().getDimensionPixelSize(dimen.alert_listview_dialog_item_height) + var7) * var5.getCount() - var7;
        Button var8 = (Button) var3.findViewById(id.btnAlertCancel);
        if (this.I) {
            var8.setVisibility(8);
        }

        var8.setOnClickListener(new android.view.View.OnClickListener() {
            public void onClick(View var1) {
                iff.this.cancel();
                if (null != iff.this.This) {
                    iff.this.This.This();
                }

            }
        });
        if (this.I) {
            var3.findViewById(id.tvTitle).setPadding(10, 10, 10, 10);
        }

        this.setContentView(var3);
        android.view.WindowManager.LayoutParams var9 = this.getWindow().getAttributes();
        var9.gravity = this.I ? 16 : 80;
        this.onWindowAttributesChanged(var9);
    }
}
