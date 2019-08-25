package com.rd.veuisdk.fragment.dooo;

import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.View.OnClickListener;

import com.rd.veuisdk.R.id;

public class iff {
    private iff.doo This;
    private OnClickListener thing = new OnClickListener() {
        public void onClick(View var1) {
            if (null != iff.this.This) {
                iff.this.This.This(var1.getId());
            }

        }
    };

    public iff() {
    }

    public void This(View var1, iff.doo var2) {
        this.This = var2;
        View var3 = var1.findViewById(id.ivSubtitleLeft);
        View var4 = var1.findViewById(id.ivSubtitleRight);
        View var5 = var1.findViewById(id.ivSubtitleTop);
        View var6 = var1.findViewById(id.ivSubtitleBottom);
        View var7 = var1.findViewById(id.ivSubtitleVertMid);
        View var8 = var1.findViewById(id.ivSubtitleHoriMid);
        var3.setOnClickListener(this.thing);
        var4.setOnClickListener(this.thing);
        var5.setOnClickListener(this.thing);
        var6.setOnClickListener(this.thing);
        var7.setOnClickListener(this.thing);
        var8.setOnClickListener(this.thing);
    }

    public PointF This(RectF var1, int var2) {
        PointF var3 = new PointF();
        if (var2 == id.ivSubtitleLeft) {
            var3.set(var1.centerX() - var1.left, var1.centerY());
        } else if (var2 == id.ivSubtitleRight) {
            var3.set(var1.centerX() + (1.0F - var1.right), var1.centerY());
        } else if (var2 == id.ivSubtitleTop) {
            var3.set(var1.centerX(), var1.centerY() - var1.top);
        } else if (var2 == id.ivSubtitleBottom) {
            var3.set(var1.centerX(), var1.centerY() + (1.0F - var1.bottom));
        } else if (var2 == id.ivSubtitleVertMid) {
            var3.set(var1.centerX(), 0.5F);
        } else if (var2 == id.ivSubtitleHoriMid) {
            var3.set(0.5F, var1.centerY());
        } else {
            var3.set(0.5F, 0.5F);
        }

        return var3;
    }

    public interface doo {
        void This(int var1);
    }
}
