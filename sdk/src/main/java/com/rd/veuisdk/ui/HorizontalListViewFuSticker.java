package com.rd.veuisdk.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;

import com.rd.cache.ImageResizer;
import com.rd.lib.ui.Rotatable;
import com.rd.lib.ui.RotateImageView;
import com.rd.lib.utils.CoreUtils;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;

public class HorizontalListViewFuSticker extends HorizontalScrollView implements Rotatable {
    private boolean thing = true;
    private int of;
    private int darkness;
    private LayoutInflater I;
    private LinearLayout acknowledge;
    private SparseArray<HorizontalListViewFuSticker.doo> mine;
    private HorizontalListViewFuSticker.doo From;
    private HorizontalListViewFuSticker.iff The;
    private int Tempest = -1;
    private boolean V = false;
    int This;
    private boolean i;
    private boolean Though;
    private long thiss;

    @SuppressLint("WrongConstant")
    public HorizontalListViewFuSticker(Context var1, AttributeSet var2) {
        super(var1, var2);
        HorizontalListViewFuSticker.this.This = layout.camera_filter_list_item;
        HorizontalListViewFuSticker.this.i = false;
        HorizontalListViewFuSticker.this.Though = false;
        HorizontalListViewFuSticker.this.I = (LayoutInflater) var1.getSystemService("layout_inflater");
        HorizontalListViewFuSticker.this.mine = new SparseArray();
        HorizontalListViewFuSticker.this.thing = CoreUtils.hasJELLY_BEAN_MR2();
        HorizontalListViewFuSticker.this.This = layout.record_fu_sticker_list_item_land;
        Resources var3 = var1.getResources();
        HorizontalListViewFuSticker.this.of = var3.getColor(color.record_menu_txtcolor_n);
        HorizontalListViewFuSticker.this.darkness = var3.getColor(color.main_orange);
    }

    public void setEnabled(boolean var1) {
        for (int var3 = 0; var3 < HorizontalListViewFuSticker.this.mine.size(); ++var3) {
            HorizontalListViewFuSticker.doo var2 = (HorizontalListViewFuSticker.doo) HorizontalListViewFuSticker.this.mine.valueAt(var3);
            var2.darkness().setEnabled(var1);
        }

        super.setEnabled(var1);
    }

    protected void onFinishInflate() {
        super.onFinishInflate();
        HorizontalListViewFuSticker.this.acknowledge = (LinearLayout) HorizontalListViewFuSticker.this.findViewById(id.llfiltersContainer);
    }

    public void This() {
        HorizontalListViewFuSticker.this.acknowledge.removeAllViews();
        HorizontalListViewFuSticker.this.mine.clear();
    }

    public void thing() {
        HorizontalListViewFuSticker.this.This();
        HorizontalListViewFuSticker.this.acknowledge = null;
        HorizontalListViewFuSticker.this.mine = null;
        HorizontalListViewFuSticker.this.I = null;
        HorizontalListViewFuSticker.this.From = null;
        HorizontalListViewFuSticker.this.The = null;
    }

    public void This(int var1, int var2) {
        HorizontalListViewFuSticker.doo var3 = (HorizontalListViewFuSticker.doo) HorizontalListViewFuSticker.this.mine.get(var1);
        if (null == var3) {
            var3 = new HorizontalListViewFuSticker.doo(var1, var2);
            HorizontalListViewFuSticker.this.mine.put(var1, var3);
        } else {
            var3.This(var2);
        }

    }

    public void This(int var1, String var2, ImageResizer var3) {
        HorizontalListViewFuSticker.doo var4 = (HorizontalListViewFuSticker.doo) HorizontalListViewFuSticker.this.mine.get(var1);
        if (null == var4) {
            var4 = new HorizontalListViewFuSticker.doo(var1, var2, var3);
            HorizontalListViewFuSticker.this.mine.put(var1, var4);
        } else {
            var4.This(var2, var3);
        }

    }

    public void This(int var1, boolean var2) {
        HorizontalListViewFuSticker.doo var3 = (HorizontalListViewFuSticker.doo)
                HorizontalListViewFuSticker.this.mine.get(var1);
        if (null != var3 && HorizontalListViewFuSticker.this.isEnabled()) {
            boolean var4 = false;
            if (null != HorizontalListViewFuSticker.this.From) {
                var4 = HorizontalListViewFuSticker.this.From.This() == var1;
                HorizontalListViewFuSticker.this.From.This(false);
            }

            var3.This(true);
            if (null != HorizontalListViewFuSticker.this.The && (!var4 || var4 && HorizontalListViewFuSticker.this.V) && !HorizontalListViewFuSticker.this.The.This(HorizontalListViewFuSticker.this.From != null ? HorizontalListViewFuSticker.this.From.darkness() : null, HorizontalListViewFuSticker.this.From != null ? HorizontalListViewFuSticker.this.From.This() : -1)) {
                HorizontalListViewFuSticker.this.The.This(var3.darkness(), var1, var2);
            }

            HorizontalListViewFuSticker.this.Tempest = var1;
            HorizontalListViewFuSticker.this.From = var3;
            int var5 = HorizontalListViewFuSticker.this.getScrollX();
            int var6 = var3.thing() - HorizontalListViewFuSticker.this.acknowledge.getPaddingLeft();
            int var7 = var3.of() - HorizontalListViewFuSticker.this.getWidth() + HorizontalListViewFuSticker.this.acknowledge.getPaddingRight();
            if (var6 < var5) {
                HorizontalListViewFuSticker.this.smoothScrollTo(var6, HorizontalListViewFuSticker.this.getScrollY());
            } else if (var7 > var5) {
                HorizontalListViewFuSticker.this.smoothScrollTo(var7, HorizontalListViewFuSticker.this.getScrollY());
            }
        }

    }

    public void setOrientation(int var1) {
        for (int var2 = 0; var2 < HorizontalListViewFuSticker.this.mine.size(); ++var2) {
            ((HorizontalListViewFuSticker.doo) HorizontalListViewFuSticker.this.mine.valueAt(var2)).setOrientation(var1);
        }

    }

    public void This(HorizontalListViewFuSticker.iff var1) {
        HorizontalListViewFuSticker.this.The = var1;
    }

    private void This(HorizontalListViewFuSticker.doo var1) {
        if (!HorizontalListViewFuSticker.this.of() || !HorizontalListViewFuSticker.this.i) {
            HorizontalListViewFuSticker.this.This(var1.This(), true);
        }
    }

    private boolean of() {
        long var1 = System.currentTimeMillis();
        long var3 = var1 - HorizontalListViewFuSticker.this.thiss;
        if (0L < var3 && var3 < 1500L) {
            return true;
        } else {
            HorizontalListViewFuSticker.this.thiss = var1;
            return false;
        }
    }

    public boolean onInterceptTouchEvent(MotionEvent var1) {
        return var1.getPointerCount() > 1 ? true : super.onInterceptTouchEvent(var1);
    }

    @SuppressLint("WrongConstant")
    public void thing(int var1, boolean var2) {
        HorizontalListViewFuSticker.doo var3 = (HorizontalListViewFuSticker.doo) HorizontalListViewFuSticker.this.mine.get(var1);
        if (null != var3) {
            if (var2) {
                var3.of.setVisibility(8);
            } else {
                var3.of.setVisibility(0);
                var3.darkness.setVisibility(0);
                var3.I.setVisibility(8);
                var3.I.This(0);
            }
        }

    }

    @SuppressLint("WrongConstant")
    public void This(int var1) {
        HorizontalListViewFuSticker.doo var2 = (HorizontalListViewFuSticker.doo) HorizontalListViewFuSticker.this.mine.get(var1);
        if (null != var2) {
            var2.of.setVisibility(0);
            var2.darkness.setVisibility(8);
            var2.I.setVisibility(0);
            var2.I.This(0);
        }

    }

    @SuppressLint("WrongConstant")
    public void thing(int var1, int var2) {
        HorizontalListViewFuSticker.doo var3 = (HorizontalListViewFuSticker.doo) HorizontalListViewFuSticker.this.mine.get(var1);
        if (null != var3) {
            var3.of.setVisibility(0);
            var3.darkness.setVisibility(8);
            var3.I.setVisibility(0);
            var3.I.This(var2);
        }

    }

    @SuppressLint("WrongConstant")
    public void thing(int var1) {
        HorizontalListViewFuSticker.doo var2 = (HorizontalListViewFuSticker.doo) HorizontalListViewFuSticker.this.mine.get(var1);
        if (null != var2) {
            var2.of.setVisibility(8);
        }

    }

    @SuppressLint("WrongConstant")
    public void of(int var1) {
        HorizontalListViewFuSticker.doo var2 = (HorizontalListViewFuSticker.doo) HorizontalListViewFuSticker.this.mine.get(var1);
        if (null != var2 && null != var2.of) {
            var2.of.setVisibility(0);
            var2.darkness.setVisibility(0);
            var2.I.setVisibility(8);
            var2.I.This(0);
        }

    }

    private class doo implements Rotatable {
        private RotateImageView thing;
        private View of;
        private ImageView darkness;
        private CircleProgressBarView I;
        private View acknowledge;
        private int mine;
        private int From = 0;

        public int This() {
            return this.mine;
        }

        public int thing() {
            return this.acknowledge.getLeft();
        }

        public int of() {
            return this.acknowledge.getRight();
        }

        public View darkness() {
            return this.acknowledge;
        }

        public doo(int var2, int var3) {
            this.thing(var2);
            this.thing.setImageResource(var3);
        }

        private void thing(int var1) {
            this.acknowledge = HorizontalListViewFuSticker.this.I.inflate(HorizontalListViewFuSticker.this.This, (ViewGroup) null);
            HorizontalListViewFuSticker.this.acknowledge.addView(this.acknowledge);
            this.mine = var1;
            this.thing = (RotateImageView) this.acknowledge.findViewById(id.ivItemImage);
            this.I = (CircleProgressBarView) this.acknowledge.findViewById(id.down_pbar);
            this.darkness = (ImageView) this.acknowledge.findViewById(id.down_state);
            this.of = this.acknowledge.findViewById(id.down_item_layout);
            this.acknowledge.setClickable(true);
            this.acknowledge.setOnClickListener(new OnClickListener() {
                public void onClick(View var1) {
                    HorizontalListViewFuSticker.this.This(doo.this);
                }
            });
        }

        public doo(int var2, String var3, ImageResizer var4) {
            this.thing(var2);
            var4.loadImage(var3, this.thing);
        }

        public void setOrientation(int var1) {
            this.thing.setOrientation(var1);
        }

        public void This(int var1) {
            this.thing.setImageResource(var1);
        }

        public void This(String var1, ImageResizer var2) {
            var2.loadImage(var1, this.thing);
        }

        public void This(boolean var1) {
            ((ExtSquareImageView) this.thing).setChecked(var1);
        }
    }

    public interface iff {
        boolean This(View var1, int var2);

        void This(View var1, int var2, boolean var3);
    }
}
