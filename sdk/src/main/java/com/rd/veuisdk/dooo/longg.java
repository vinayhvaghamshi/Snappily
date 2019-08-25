package com.rd.veuisdk.dooo;

import androidx.viewpager.widget.PagerAdapter;
import android.view.View;
import android.view.ViewGroup;

import java.util.List;

public class longg extends PagerAdapter {
    private List<View> This;

    public longg(List<View> var1) {
        this.This = var1;
    }

    public int getCount() {
        return this.This != null ? this.This.size() : 0;
    }

    public boolean isViewFromObject(View var1, Object var2) {
        return var1 == var2;
    }

    public Object instantiateItem(ViewGroup var1, int var2) {
        var1.addView((View) this.This.get(var2));
        return this.This.get(var2);
    }

    public void destroyItem(ViewGroup var1, int var2, Object var3) {
        var1.removeView((View) var3);
    }
}
