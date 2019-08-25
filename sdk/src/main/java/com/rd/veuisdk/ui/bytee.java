package com.rd.veuisdk.ui;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.View.OnClickListener;
import android.view.WindowManager.LayoutParams;
import android.widget.ImageView;
import android.widget.LinearLayout;

import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;

public class bytee extends AlertDialog implements OnClickListener {
    private LinearLayout thing;
    private LinearLayout of;
    private LinearLayout darkness;
    private LinearLayout I;
    private ImageView acknowledge;
    private ImageView mine;
    private ImageView From;
    private ImageView The;
    public int This = -1;

    public bytee(Context var1) {
        super(var1);
    }

    protected void onCreate(Bundle var1) {
        super.onCreate(var1);
        this.setContentView(layout.more_orientation);
        this.thing = (LinearLayout) this.findViewById(id.llOrientationSquare);
        this.I = (LinearLayout) this.findViewById(id.llOrientationAuto);
        this.of = (LinearLayout) this.findViewById(id.llOrientationLandscape);
        this.darkness = (LinearLayout) this.findViewById(id.llOrientationPortrait);
        this.acknowledge = (ImageView) this.findViewById(id.ivOrientationSquare);
        this.mine = (ImageView) this.findViewById(id.ivOrientationLandscape);
        this.From = (ImageView) this.findViewById(id.ivOrientationPortrait);
        this.The = (ImageView) this.findViewById(id.ivOrientationAuto);
        this.thing.setOnClickListener(this);
        this.I.setOnClickListener(this);
        this.darkness.setOnClickListener(this);
        this.of.setOnClickListener(this);
        this.I.setBackgroundResource(drawable.orientation_bg);
        this.The.setImageResource(drawable.edit_more_orientation_auto_p);
        Window var2 = this.getWindow();
        LayoutParams var3 = var2.getAttributes();
        var2.setBackgroundDrawable(new ColorDrawable());
        var2.setGravity(48);
        var3.x = 0;
        var3.y = 200;
        var2.setAttributes(var3);
    }

    @SuppressLint({"NewApi"})
    public void onClick(View var1) {
        this.This();
        int var2 = var1.getId();
        if (var2 == id.llOrientationSquare) {
            this.This = 1;
        } else if (var2 == id.llOrientationLandscape) {
            this.This = 2;
        } else if (var2 == id.llOrientationPortrait) {
            this.This = 3;
        } else if (var2 == id.llOrientationAuto) {
            this.This = 0;
        }

        this.dismiss();
    }

    public void This() {
        this.thing.setBackground((Drawable) null);
        this.I.setBackground((Drawable) null);
        this.darkness.setBackground((Drawable) null);
        this.of.setBackground((Drawable) null);
        this.acknowledge.setImageResource(drawable.edit_more_orientation_1_1);
        this.The.setImageResource(drawable.edit_more_orientation_auto);
        this.mine.setImageResource(drawable.edit_more_orientation_landscape);
        this.From.setImageResource(drawable.edit_more_orientation_portrait);
        if (this.This == 1) {
            this.thing.setBackgroundResource(drawable.orientation_bg);
            this.acknowledge.setImageResource(drawable.edit_more_orientation_1_1_p);
        } else if (this.This == 0) {
            this.I.setBackgroundResource(drawable.orientation_bg);
            this.The.setImageResource(drawable.edit_more_orientation_auto_p);
        } else if (this.This == 2) {
            this.of.setBackgroundResource(drawable.orientation_bg);
            this.mine.setImageResource(drawable.edit_more_orientation_landscape_p);
        } else if (this.This == 3) {
            this.darkness.setBackgroundResource(drawable.orientation_bg);
            this.From.setImageResource(drawable.edit_more_orientation_portrait_p);
        }

        this.This = -1;
    }
}
