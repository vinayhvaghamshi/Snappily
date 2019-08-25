package com.rd.veuisdk.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;

import com.rd.lib.ui.Rotatable;
import com.rd.lib.ui.RotateImageView;
import com.rd.lib.utils.CoreUtils;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;

public class HorizontalListViewCamera extends HorizontalScrollView implements Rotatable {
    private boolean thing = true;
    private int of;
    private int darkness;
    private LayoutInflater I;
    private LinearLayout acknowledge;
    private SparseArray<HorizontalListViewCamera.doo> mine;
    private int From = -1;
    private boolean The = false;
    int This;
    private boolean Tempest;
    private boolean V;

    @SuppressLint("WrongConstant")
    public HorizontalListViewCamera(Context var1, AttributeSet var2) {
        super(var1, var2);
        this.This = layout.camera_filter_list_item;
        this.Tempest = false;
        this.V = false;
        this.I = (LayoutInflater) var1.getSystemService("layout_inflater");
        this.mine = new SparseArray();
        this.thing = CoreUtils.hasJELLY_BEAN_MR2();
        this.This(true);
        Resources var3 = var1.getResources();
        this.of = var3.getColor(color.record_menu_txtcolor_n);
        this.darkness = var3.getColor(color.main_orange);
    }

    public void This(boolean var1) {
        if (this.thing) {
            if (var1) {
                this.This = layout.record_filter_list_item;
            } else {
                this.This = layout.record_filter_list_item_land;
            }
        } else if (var1) {
            this.This = layout.camera_filter_list_item;
        } else {
            this.This = layout.camera_filter_list_item_land;
        }

    }

    public void setEnabled(boolean var1) {
        for (int var3 = 0; var3 < this.mine.size(); ++var3) {
            HorizontalListViewCamera.doo var2 = (HorizontalListViewCamera.doo) this.mine.valueAt(var3);
            var2.This().setEnabled(var1);
        }

        super.setEnabled(var1);
    }

    protected void onFinishInflate() {
        super.onFinishInflate();
        this.acknowledge = (LinearLayout) this.findViewById(id.llfiltersContainer);
    }

    public void setOrientation(int var1) {
        for (int var2 = 0; var2 < this.mine.size(); ++var2) {
            ((HorizontalListViewCamera.doo) this.mine.valueAt(var2)).setOrientation(var1);
        }

    }

    public boolean onInterceptTouchEvent(MotionEvent var1) {
        return var1.getPointerCount() > 1 ? true : super.onInterceptTouchEvent(var1);
    }

    private class doo implements Rotatable {
        private RotateImageView This;
        private ImageView thing;
        private View of;

        public View This() {
            return this.of;
        }

        public void setOrientation(int var1) {
            if (this.thing instanceof Rotatable) {
                ((Rotatable) this.thing).setOrientation(var1);
            }

            this.This.setOrientation(var1);
        }
    }
}
