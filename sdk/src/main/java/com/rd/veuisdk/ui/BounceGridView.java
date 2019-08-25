package com.rd.veuisdk.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.GridView;

public class BounceGridView extends GridView {
    public BounceGridView(Context var1) {
        super(var1);
        this.This();
    }

    public BounceGridView(Context var1, AttributeSet var2) {
        super(var1, var2);
        this.This();
    }

    public BounceGridView(Context var1, AttributeSet var2, int var3) {
        super(var1, var2, var3);
        this.This();
    }

    @SuppressLint({"NewApi"})
    private void This() {
        this.setFadingEdgeLength(0);
        this.setOverScrollMode(0);
    }

    @SuppressLint({"NewApi"})
    protected boolean overScrollBy(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9) {
        return super.overScrollBy(var1, var2, var3, var4, var5, var6, var7, Math.abs(var4) + 20 / ((Math.abs(var4) + 20) / 20), var9);
    }

    @SuppressLint({"NewApi"})
    protected void onOverScrolled(int var1, int var2, boolean var3, boolean var4) {
        super.onOverScrolled(var1, var2, var3, var4);
    }

    public void requestChildFocus(View var1, View var2) {
        super.requestChildFocus(var1, var2);
    }

    public boolean requestChildRectangleOnScreen(View var1, Rect var2, boolean var3) {
        var2.offset(var1.getLeft() - var1.getScrollX(), var1.getTop() - var1.getScrollY());
        return super.requestChildRectangleOnScreen(var1, var2, var3);
    }
}
