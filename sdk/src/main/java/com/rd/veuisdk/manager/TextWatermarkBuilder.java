package com.rd.veuisdk.manager;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.rd.vecore.models.WatermarkBuilder;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;

public class TextWatermarkBuilder extends WatermarkBuilder {
    private Context This;
    private String thing;
    private int of;
    private int darkness;
    private int I;

    public TextWatermarkBuilder(Context var1, String var2) {
        this.setPath(var2);
        this.This = var1;
        this.darkness = this.This.getResources().getColor(color.white);
        this.I = 0;
    }

    public View getView() {
        View var1 = LayoutInflater.from(this.This).inflate(layout.layout_watermark, (ViewGroup)null);
        TextView var2 = (TextView)var1.findViewById(id.tvWatermarkContent);
        var2.setText(this.thing);
        var2.setTextSize((float)this.of);
        var2.setTextColor(this.darkness);
        var2.setShadowLayer(5.0F, 0.0F, 0.0F, this.I);
        return var1;
    }

    public void setTextSize(int var1) {
        this.of = var1;
    }

    public int getTextSize() {
        return this.of;
    }

    public int getTextColor() {
        return this.darkness;
    }

    public void setTextColor(int var1) {
        this.darkness = var1;
    }

    public int getTextShadowColor() {
        return this.I;
    }

    public void setTextShadowColor(int var1) {
        this.I = var1;
    }

    public void setWatermarkContent(String var1) {
        this.thing = var1;
    }
}
