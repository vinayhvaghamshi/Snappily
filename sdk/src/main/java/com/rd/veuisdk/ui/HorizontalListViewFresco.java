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
import android.widget.LinearLayout;
import android.widget.TextView;

import com.rd.lib.ui.Rotatable;
import com.rd.veuisdk.R;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.dimen;
import com.rd.veuisdk.R.id;

public class HorizontalListViewFresco extends HorizontalScrollView implements Rotatable {
    private int This;
    private int thing;
    private final String of = "HorizontalListViewFresco";
    private LayoutInflater darkness;
    private LinearLayout I;
    private SparseArray<HorizontalListViewFresco.doo> acknowledge;
    private HorizontalListViewFresco.doo mine;
    private HorizontalListViewFresco.iff From;
    private int The = -1;
    private boolean Tempest = false;
    private int V;
    private boolean i;
    private boolean Though;
    private long thiss;
    private boolean be;

    @SuppressLint("WrongConstant")
    public HorizontalListViewFresco(Context var1, AttributeSet var2) {
        super(var1, var2);
//        HorizontalListViewFresco.this.V = R.layout.filter_list_item;
        HorizontalListViewFresco.this.i = false;
        HorizontalListViewFresco.this.Though = false;
        HorizontalListViewFresco.this.be = false;
        HorizontalListViewFresco.this.darkness = (LayoutInflater) var1.getSystemService("layout_inflater");
        HorizontalListViewFresco.this.acknowledge = new SparseArray<>();
        HorizontalListViewFresco.this.V = R.layout.fresco_list_item;
        Resources var3 = var1.getResources();
        HorizontalListViewFresco.this.This = var3.getColor(color.borderline_color);
        HorizontalListViewFresco.this.thing = var3.getColor(color.main_orange);
    }

    public void This(boolean var1) {
        HorizontalListViewFresco.this.i = var1;
    }

    public void setEnabled(boolean var1) {
        for (int var3 = 0; var3 < HorizontalListViewFresco.this.acknowledge.size(); ++var3) {
            HorizontalListViewFresco.doo var2 = (HorizontalListViewFresco.doo) HorizontalListViewFresco.this.acknowledge.valueAt(var3);
            var2.darkness().setEnabled(var1);
        }

        super.setEnabled(var1);
    }

    public void thing(boolean var1) {
        HorizontalListViewFresco.this.Tempest = var1;
    }

    protected void onFinishInflate() {
        super.onFinishInflate();
        HorizontalListViewFresco.this.I = (LinearLayout) HorizontalListViewFresco.this.findViewById(id.llfiltersContainer);
    }

    public void This() {
        HorizontalListViewFresco.this.I.removeAllViews();
        HorizontalListViewFresco.this.acknowledge.clear();
        HorizontalListViewFresco.this.of();
    }

    public void thing() {
        HorizontalListViewFresco.this.This();
        HorizontalListViewFresco.this.I = null;
        HorizontalListViewFresco.this.acknowledge = null;
        HorizontalListViewFresco.this.darkness = null;
        HorizontalListViewFresco.this.mine = null;
        HorizontalListViewFresco.this.From = null;
    }

    public void This(int var1, int var2, String var3) {
        HorizontalListViewFresco.doo var4 = (HorizontalListViewFresco.doo) HorizontalListViewFresco.this.acknowledge.get(var1);
        if (null == var4) {
            var4 = new HorizontalListViewFresco.doo(var1, var2);
            HorizontalListViewFresco.this.acknowledge.put(var1, var4);
            var4.thing(var3);
        } else {
            var4.This(var2);
            var4.thing(var3);
        }
    }

    public void This(int var1, String var2, String var3) {
        HorizontalListViewFresco.doo var4 = (HorizontalListViewFresco.doo) HorizontalListViewFresco.this.acknowledge.get(var1);
        if (null == var4) {
            var4 = new HorizontalListViewFresco.doo(var1, var2);
            HorizontalListViewFresco.this.acknowledge.put(var1, var4);
            var4.thing(var3);
        } else {
            var4.This(var2);
            var4.thing(var3);
        }
    }

    public void This(int var1) {
        HorizontalListViewFresco.this.This(var1, false);
    }

    public void thing(int var1) {
        HorizontalListViewFresco.doo var2 = (HorizontalListViewFresco.doo) HorizontalListViewFresco.this.acknowledge.get(var1);
        if (null != var2) {
            var2.This(false);
            var2.of.setTextColor(HorizontalListViewFresco.this.This);
        }

    }

    public void This(int var1, boolean var2) {
        HorizontalListViewFresco.doo var3 = (HorizontalListViewFresco.doo) HorizontalListViewFresco.this.acknowledge.get(var1);
        boolean var4 = false;
        if (null != var3 && HorizontalListViewFresco.this.isEnabled()) {
            boolean var5 = false;
            if (null != HorizontalListViewFresco.this.mine) {
                var5 = HorizontalListViewFresco.this.mine.This() == var1;
                var4 = var1 == 0 && HorizontalListViewFresco.this.be;
                if (!var4) {
                    HorizontalListViewFresco.this.mine.This(false);
                    HorizontalListViewFresco.this.mine.of.setTextColor(HorizontalListViewFresco.this.This);
                }
            }

            var3.This(true);
            if (null != HorizontalListViewFresco.this.From && (!var5 || var5 && HorizontalListViewFresco.this.Tempest)) {
                if (!var4) {
                    HorizontalListViewFresco.this.mine = var3;
                    HorizontalListViewFresco.this.mine.of.setTextColor(HorizontalListViewFresco.this.thing);
                }

                if (!HorizontalListViewFresco.this.From.This(HorizontalListViewFresco.this.mine != null ? HorizontalListViewFresco.this.mine.darkness() : null, HorizontalListViewFresco.this.mine != null ? HorizontalListViewFresco.this.mine.This() : -1)) {
                    HorizontalListViewFresco.this.From.This(var3.darkness(), var1, var2);
                }
            }

            HorizontalListViewFresco.this.The = var1;
            int var6 = HorizontalListViewFresco.this.getScrollX();
            int var7 = var3.thing() - HorizontalListViewFresco.this.I.getPaddingLeft();
            int var8 = var3.of() - HorizontalListViewFresco.this.getWidth() + HorizontalListViewFresco.this.I.getPaddingRight();
            if (var7 < var6) {
                HorizontalListViewFresco.this.smoothScrollTo(var7, HorizontalListViewFresco.this.getScrollY());
            } else if (var8 > var6) {
                HorizontalListViewFresco.this.smoothScrollTo(var8, HorizontalListViewFresco.this.getScrollY());
            }
        }

    }

    public void of() {
        HorizontalListViewFresco.this.mine = null;
        HorizontalListViewFresco.this.The = -1;
    }

    public void This(String var1) {
        HorizontalListViewFresco.this.This(HorizontalListViewFresco.this.The, var1);
    }

    public void This(int var1, String var2) {
        HorizontalListViewFresco.doo var3 = (HorizontalListViewFresco.doo) HorizontalListViewFresco.this.acknowledge.get(var1, (HorizontalListViewFresco.doo) null);
        if (null != var3) {
            var3.of.setText(var2);
        }

    }

    public void This(int var1, int var2, int var3) {
        HorizontalListViewFresco.doo var4 = (HorizontalListViewFresco.doo) HorizontalListViewFresco.this.acknowledge.get(var1, (HorizontalListViewFresco.doo) null);
        if (null != var4) {
            if (HorizontalListViewFresco.this.Though) {
                var4.thing.setChecked(true);
            }

            var4.thing.setImageResource(var2);
            var4.of.setText(var3);
        }

    }

    public void setOrientation(int var1) {
        for (int var2 = 0; var2 < HorizontalListViewFresco.this.acknowledge.size(); ++var2) {
            ((HorizontalListViewFresco.doo) HorizontalListViewFresco.this.acknowledge.valueAt(var2)).
                    setOrientation(var1);
        }

    }

    public void This(HorizontalListViewFresco.iff var1) {
        HorizontalListViewFresco.this.From = var1;
    }

    private void This(HorizontalListViewFresco.doo var1) {
        if (!HorizontalListViewFresco.this.i || !HorizontalListViewFresco.this.I()) {
            HorizontalListViewFresco.this.This(var1.This(), true);
        }
    }

    private boolean I() {
        long var1 = System.currentTimeMillis();
        long var3 = var1 - HorizontalListViewFresco.this.thiss;
        if (0L < var3 && var3 < 10L) {
            return true;
        } else {
            HorizontalListViewFresco.this.thiss = var1;
            return false;
        }
    }

    public boolean onInterceptTouchEvent(MotionEvent var1) {
        return var1.getPointerCount() > 1 ? true : super.onInterceptTouchEvent(var1);
    }

    public void thing(int var1, boolean var2) {
        HorizontalListViewFresco.doo var3 = (HorizontalListViewFresco.doo) HorizontalListViewFresco.this.acknowledge.get(var1);
        if (null != var3) {
            if (!var2) {
                var3.thing.This(0);
            }

            var3.of.setTextColor(HorizontalListViewFresco.this.This);
        }

    }

    public void of(int var1) {
        HorizontalListViewFresco.doo var2 = (HorizontalListViewFresco.doo) HorizontalListViewFresco.this.acknowledge.get(var1);
        if (null != var2) {
            var2.of.setTextColor(HorizontalListViewFresco.this.thing);
        }

    }

    public void darkness(int var1) {
        HorizontalListViewFresco.doo var2 = (HorizontalListViewFresco.doo) HorizontalListViewFresco.this.acknowledge.get(var1);
        if (null != var2 && null != var2.thing) {
            var2.thing.This(1);
        }

    }

    public void This(int var1, int var2) {
        HorizontalListViewFresco.doo var3 = (HorizontalListViewFresco.doo) HorizontalListViewFresco.this.acknowledge.get(var1);
        if (null != var3 && null != var3.thing) {
            var3.thing.This(var2);
        }

    }

    public void I(int var1) {
        HorizontalListViewFresco.doo var2 = (HorizontalListViewFresco.doo) HorizontalListViewFresco.this.acknowledge.get(var1);
        if (null != var2 && null != var2 && null != var2.thing) {
            var2.thing.This(100);
        }
    }

    public void acknowledge(int var1) {
        HorizontalListViewFresco.doo var2 = (HorizontalListViewFresco.doo) HorizontalListViewFresco.this.acknowledge.get(var1);
        if (null != var2 && null != var2.thing) {
            var2.thing.This(0);
        }
    }

    public void mine(int var1) {
        HorizontalListViewFresco.doo var2 = (HorizontalListViewFresco.doo) HorizontalListViewFresco.this.acknowledge.get(var1);
        if (null != var2) {
            HorizontalListViewFresco.this.thing(var2.This());
        }
    }

    public void darkness() {
        HorizontalListViewFresco.this.be = true;
    }

    private class doo implements Rotatable {
        private ExtCircleSimpleDraweeView thing;
        private TextView of;
        private View darkness;
        private int I;
        private int acknowledge = 0;

        public int This() {
            return this.I;
        }

        public int thing() {
            return this.darkness.getLeft();
        }

        public int of() {
            return this.darkness.getRight();
        }

        public View darkness() {
            return this.darkness;
        }

        private doo(int var2, int var3) {
            this.thing(var2);
            this.thing.setImageResource(var3);
        }

        private void thing(int var1) {
            this.darkness = HorizontalListViewFresco.this.darkness.inflate(HorizontalListViewFresco.this.V, (ViewGroup) null);
            HorizontalListViewFresco.this.I.addView(this.darkness);
            this.I = var1;
            this.thing = (ExtCircleSimpleDraweeView) this.darkness.findViewById(R.id.ivItemImage);
            this.thing.thing((int) HorizontalListViewFresco.this.getResources().getDimension(dimen.circlebuttonborderwidth));
            this.of = (TextView) this.darkness.findViewById(id.tvItemCaption);
            this.darkness.setClickable(true);
            this.darkness.setOnClickListener(new OnClickListener() {
                public void onClick(View var1) {
                    HorizontalListViewFresco.this.This(doo.this);
                }
            });
        }

        private doo(int var2, String var3) {
            this.thing(var2);
            casee.This(this.thing, var3);
        }

        public void setOrientation(int var1) {
        }

        public void This(int var1) {
            this.thing.setImageResource(var1);
        }

        public void This(String var1) {
            casee.This(this.thing, var1);
        }

        public void thing(String var1) {
            if (null != this.of) {
                this.of.setText(var1);
            }

        }

        public void This(boolean var1) {
            if (HorizontalListViewFresco.this.be && this.I == 0) {
                this.thing.setChecked(false);
            } else {
                this.thing.setChecked(var1);
            }
        }
    }

    public interface iff {
        boolean This(View var1, int var2);

        void This(View var1, int var2, boolean var3);
    }
}
