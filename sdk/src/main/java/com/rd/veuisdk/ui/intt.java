package com.rd.veuisdk.ui;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.view.WindowManager.LayoutParams;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.rd.veuisdk.R;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.style;

import java.math.BigDecimal;

public class intt extends Dialog {
    private TextView This;
    private ProgressBar thing;
    private ImageView of;
    private TextView darkness;
    private String I;
    private boolean acknowledge;
    private int mine = 100;
    private int From = 0;
    private intt.doo The = null;

    public intt(Context var1) {
        super(var1, style.dialog);
    }

    protected void onCreate(Bundle var1) {
        LayoutInflater var2 = LayoutInflater.from(this.getContext());
        View var3 = var2.inflate(R.layout.rdveuisdk_horizontal_progress_dialog, (ViewGroup) null);
        this.This = (TextView) var3.findViewById(id.tvMessage);
        this.thing = (ProgressBar) var3.findViewById(id.horiProgress);
        this.darkness = (TextView) var3.findViewById(id.tvExportProgress);
        this.of = (ImageView) var3.findViewById(id.ivCancelExport);
        this.of.setOnClickListener(new android.view.View.OnClickListener() {
            public void onClick(View var1) {
                if (intt.this.The != null) {
                    intt.this.The.This();
                }

            }
        });
        this.This(this.I);
        this.setContentView(var3);
        this.This(this.acknowledge);
        if (!this.acknowledge) {
            this.thing(this.From);
        }

        super.onCreate(var1);
        LayoutParams var4 = this.getWindow().getAttributes();
        var4.gravity = 17;
        this.onWindowAttributesChanged(var4);
    }

    public void This(intt.doo var1) {
        this.The = var1;
    }

    public void onBackPressed() {
        if (this.The != null) {
            this.The.This();
        } else {
            super.onBackPressed();
        }
    }

    @SuppressLint("WrongConstant")
    public void This(String var1) {
        this.I = var1;
        if (null != this.This) {
            this.This.setText(var1);
            this.This.setVisibility(TextUtils.isEmpty(var1) ? 8 : 0);
        }

    }

    public void This(boolean var1) {
        this.acknowledge = var1;
        if (this.thing != null) {
            this.thing.setIndeterminate(var1);
        }

    }

    public void This(int var1) {
        this.mine = var1;
        this.thing(this.From);
    }

    public void thing(int var1) {
        var1 = Math.min(this.mine, var1);
        var1 = Math.max(0, var1);
        this.From = var1;
        if (this.thing != null) {
            this.thing.setMax(this.mine);
            this.thing.setProgress(this.From);
            BigDecimal var2 = new BigDecimal((double) var1 / (double) this.mine * 100.0D);
            double var3 = var2.setScale(1, 4).doubleValue();
            this.darkness.setText(var3 + "%");
        }
    }

    public interface doo {
        void This();
    }
}
