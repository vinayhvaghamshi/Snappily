package com.rd.lib.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.GradientDrawable.Orientation;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.View.MeasureSpec;
import android.widget.AbsListView;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SectionIndexer;
import android.widget.AbsListView.LayoutParams;
import android.widget.AbsListView.OnScrollListener;
import android.widget.AdapterView.OnItemClickListener;

public class PinnedSectionListView extends ListView {
    private final Rect I = new Rect();
    private final PointF acknowledge = new PointF();
    private int mine;
    private View From;
    private MotionEvent The;
    private GradientDrawable Tempest;
    private int V;
    private int i;
    OnScrollListener This;
    PinnedSectionListView.doo thing;
    PinnedSectionListView.doo of;
    int darkness;
    private OnScrollListener Though;
    private DataSetObserver thiss;

    public PinnedSectionListView(Context var1, AttributeSet var2) {
        super(var1, var2);
        PinnedSectionListView.this.Though = new NamelessClass_2();
        PinnedSectionListView.this.thiss = new NamelessClass_1();
        PinnedSectionListView.this.of();
    }

    public PinnedSectionListView(Context var1, AttributeSet var2, int var3) {
        super(var1, var2, var3);
        PinnedSectionListView.this.Though = new NamelessClass_2();
        PinnedSectionListView.this.thiss = new NamelessClass_1();
        PinnedSectionListView.this.of();
    }

    private class NamelessClass_1 extends DataSetObserver {
        NamelessClass_1() {
        }

        public void onChanged() {
            PinnedSectionListView.this.thing();
        }

        public void onInvalidated() {
            PinnedSectionListView.this.thing();
        }
    }

    private class NamelessClass_2 implements OnScrollListener {
        NamelessClass_2() {
        }

        public void onScrollStateChanged(AbsListView var1, int var2) {
            if (PinnedSectionListView.this.This != null) {
                PinnedSectionListView.this.This.onScrollStateChanged(var1, var2);
            }

        }

        public void onScroll(AbsListView var1, int var2, int var3, int var4) {
            if (PinnedSectionListView.this.This != null) {
                PinnedSectionListView.this.This.onScroll(var1, var2, var3, var4);
            }

            ListAdapter var5 = PinnedSectionListView.this.getAdapter();
            if (var5 != null && var3 != 0) {
                boolean var6 = PinnedSectionListView.isItemViewTypePinned(var5, var5.getItemViewType(var2));
                if (var6) {
                    View var7 = PinnedSectionListView.this.getChildAt(0);
                    if (var7.getTop() == PinnedSectionListView.this.getPaddingTop()) {
                        PinnedSectionListView.this.This();
                    } else {
                        PinnedSectionListView.this.This(var2, var2, var3);
                    }
                } else {
                    int var8 = PinnedSectionListView.this.thing(var2);
                    if (var8 > -1) {
                        PinnedSectionListView.this.This(var8, var2, var3);
                    } else {
                        PinnedSectionListView.this.This();
                    }
                }

            }
        }
    }

    private void of() {
        PinnedSectionListView.this.setOnScrollListener(PinnedSectionListView.this.Though);
        PinnedSectionListView.this.mine = ViewConfiguration.get(PinnedSectionListView.this.getContext()).getScaledTouchSlop();
        PinnedSectionListView.this.initShadow(false);
    }

    public void setShadowVisible(boolean var1) {
        PinnedSectionListView.this.initShadow(var1);
        if (PinnedSectionListView.this.of != null) {
            View var2 = PinnedSectionListView.this.of.This;
            PinnedSectionListView.this.invalidate(var2.getLeft(), var2.getTop(), var2.getRight(), var2.getBottom() + PinnedSectionListView.this.i);
        }

    }

    public void initShadow(boolean var1) {
        if (var1) {
            if (PinnedSectionListView.this.Tempest == null) {
                PinnedSectionListView.this.Tempest = new GradientDrawable(Orientation.TOP_BOTTOM, new int[]{Color.parseColor("#ffa0a0a0"), Color.parseColor("#50a0a0a0"), Color.parseColor("#00a0a0a0")});
                PinnedSectionListView.this.i = (int) (8.0F * PinnedSectionListView.this.getResources().getDisplayMetrics().density);
            }
        } else if (PinnedSectionListView.this.Tempest != null) {
            PinnedSectionListView.this.Tempest = null;
            PinnedSectionListView.this.i = 0;
        }

    }

    void This(int var1) {
        PinnedSectionListView.doo var2 = PinnedSectionListView.this.thing;
        PinnedSectionListView.this.thing = null;
        if (var2 == null) {
            var2 = new PinnedSectionListView.doo();
        }

        View var3 = PinnedSectionListView.this.getAdapter().getView(var1, var2.This, PinnedSectionListView.this);
        LayoutParams var4 = (LayoutParams) var3.getLayoutParams();
        if (var4 == null) {
            var4 = (LayoutParams) PinnedSectionListView.this.generateDefaultLayoutParams();
            var3.setLayoutParams(var4);
        }

        int var5 = MeasureSpec.getMode(var4.height);
        int var6 = MeasureSpec.getSize(var4.height);
        if (var5 == 0) {
            var5 = 1073741824;
        }

        int var7 = PinnedSectionListView.this.getHeight() - PinnedSectionListView.this.getListPaddingTop() - PinnedSectionListView.this.getListPaddingBottom();
        if (var6 > var7) {
            var6 = var7;
        }

        @SuppressLint("WrongConstant") int var8 = MeasureSpec.makeMeasureSpec(PinnedSectionListView.this.getWidth() - PinnedSectionListView.this.getListPaddingLeft() - PinnedSectionListView.this.getListPaddingRight(), 1073741824);
        int var9 = MeasureSpec.makeMeasureSpec(var6, var5);
        var3.measure(var8, var9);
        var3.layout(0, 0, var3.getMeasuredWidth(), var3.getMeasuredHeight());
        PinnedSectionListView.this.darkness = 0;
        var2.This = var3;
        var2.thing = var1;
        var2.of = PinnedSectionListView.this.getAdapter().getItemId(var1);
        PinnedSectionListView.this.of = var2;
    }

    void This() {
        if (PinnedSectionListView.this.of != null) {
            PinnedSectionListView.this.thing = PinnedSectionListView.this.of;
            PinnedSectionListView.this.of = null;
        }

    }

    void This(int var1, int var2, int var3) {
        if (var3 < 2) {
            PinnedSectionListView.this.This();
        } else {
            if (PinnedSectionListView.this.of != null && PinnedSectionListView.this.of.thing != var1) {
                PinnedSectionListView.this.This();
            }

            if (PinnedSectionListView.this.of == null) {
                PinnedSectionListView.this.This(var1);
            }

            int var4 = var1 + 1;
            if (var4 < PinnedSectionListView.this.getCount()) {
                int var5 = PinnedSectionListView.this.This(var4, var3 - (var4 - var2));
                if (var5 > -1) {
                    View var6 = PinnedSectionListView.this.getChildAt(var5 - var2);
                    if (null != var6) {
                        int var7 = PinnedSectionListView.this.of.This.getBottom() + PinnedSectionListView.this.getPaddingTop();
                        PinnedSectionListView.this.V = var6.getTop() - var7;
                        if (PinnedSectionListView.this.V < 0) {
                            PinnedSectionListView.this.darkness = PinnedSectionListView.this.V;
                        } else {
                            PinnedSectionListView.this.darkness = 0;
                        }
                    } else {
                        PinnedSectionListView.this.darkness = 0;
                        PinnedSectionListView.this.V = 2147483647;
                    }

                    if (PinnedSectionListView.this.V < 0) {
                        PinnedSectionListView.this.darkness = PinnedSectionListView.this.V;
                    } else {
                        PinnedSectionListView.this.darkness = 0;
                    }
                } else {
                    PinnedSectionListView.this.darkness = 0;
                    PinnedSectionListView.this.V = 2147483647;
                }
            }

        }
    }

    int This(int var1, int var2) {
        ListAdapter var3 = PinnedSectionListView.this.getAdapter();
        int var4 = var3.getCount();
        if (PinnedSectionListView.this.getLastVisiblePosition() >= var4) {
            return -1;
        } else {
            if (var1 + var2 >= var4) {
                var2 = var4 - var1;
            }

            for (int var5 = 0; var5 < var2; ++var5) {
                int var6 = var1 + var5;
                int var7 = var3.getItemViewType(var6);
                if (isItemViewTypePinned(var3, var7)) {
                    return var6;
                }
            }

            return -1;
        }
    }

    int thing(int var1) {
        ListAdapter var2 = PinnedSectionListView.this.getAdapter();
        if (var1 >= var2.getCount()) {
            return -1;
        } else {
            int var4;
            if (var2 instanceof SectionIndexer) {
                SectionIndexer var3 = (SectionIndexer) var2;
                var4 = var3.getSectionForPosition(var1);
                int var5 = var3.getPositionForSection(var4);
                int var6 = var2.getItemViewType(var5);
                if (isItemViewTypePinned(var2, var6)) {
                    return var5;
                }
            }

            for (int var7 = var1; var7 >= 0; --var7) {
                var4 = var2.getItemViewType(var7);
                if (isItemViewTypePinned(var2, var4)) {
                    return var7;
                }
            }

            return -1;
        }
    }

    void thing() {
        PinnedSectionListView.this.This();
        ListAdapter var1 = PinnedSectionListView.this.getAdapter();
        if (var1 != null && var1.getCount() > 0) {
            int var2 = PinnedSectionListView.this.getFirstVisiblePosition();
            int var3 = PinnedSectionListView.this.thing(var2);
            if (var3 == -1) {
                return;
            }

            PinnedSectionListView.this.This(var3, var2, PinnedSectionListView.this.getLastVisiblePosition() - var2);
        }

    }

    public void setOnScrollListener(OnScrollListener var1) {
        if (var1 == PinnedSectionListView.this.Though) {
            super.setOnScrollListener(var1);
        } else {
            PinnedSectionListView.this.This = var1;
        }

    }

    public void onRestoreInstanceState(Parcelable var1) {
        super.onRestoreInstanceState(var1);
        PinnedSectionListView.this.post(new Runnable() {
            public void run() {
                PinnedSectionListView.this.thing();
            }
        });
    }

    public void setAdapter(ListAdapter var1) {
        ListAdapter var2 = PinnedSectionListView.this.getAdapter();
        if (var2 != null) {
            var2.unregisterDataSetObserver(PinnedSectionListView.this.thiss);
        }

        if (var1 != null) {
            var1.registerDataSetObserver(PinnedSectionListView.this.thiss);
        }

        if (var2 != var1) {
            PinnedSectionListView.this.This();
        }

        super.setAdapter(var1);
    }

    protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
        super.onLayout(var1, var2, var3, var4, var5);
        if (PinnedSectionListView.this.of != null) {
            int var6 = var4 - var2 - PinnedSectionListView.this.getPaddingLeft() - PinnedSectionListView.this.getPaddingRight();
            int var7 = PinnedSectionListView.this.of.This.getWidth();
            if (var6 != var7) {
                PinnedSectionListView.this.thing();
            }
        }

    }

    protected void dispatchDraw(Canvas var1) {
        super.dispatchDraw(var1);
        if (PinnedSectionListView.this.of != null) {
            int var2 = PinnedSectionListView.this.getListPaddingLeft();
            int var3 = PinnedSectionListView.this.getListPaddingTop();
            View var4 = PinnedSectionListView.this.of.This;
            var1.save();
            int var5 = var4.getHeight() + (PinnedSectionListView.this.Tempest == null ? 0 : Math.min(PinnedSectionListView.this.i, PinnedSectionListView.this.V));
            var1.clipRect(var2, var3, var2 + var4.getWidth(), var3 + var5);
            var1.translate((float) var2, (float) (var3 + PinnedSectionListView.this.darkness));
            PinnedSectionListView.this.drawChild(var1, PinnedSectionListView.this.of.This, PinnedSectionListView.this.getDrawingTime());
            if (PinnedSectionListView.this.Tempest != null && PinnedSectionListView.this.V > 0) {
                PinnedSectionListView.this.Tempest.setBounds(PinnedSectionListView.this.of.This.getLeft(), PinnedSectionListView.this.of.This.getBottom(), PinnedSectionListView.this.of.This.getRight(), PinnedSectionListView.this.of.This.getBottom() + PinnedSectionListView.this.i);
                PinnedSectionListView.this.Tempest.draw(var1);
            }

            var1.restore();
        }

    }

    public boolean dispatchTouchEvent(MotionEvent var1) {
        float var2 = var1.getX();
        float var3 = var1.getY();
        int var4 = var1.getAction();
        if (var4 == 0 && PinnedSectionListView.this.From == null && PinnedSectionListView.this.of != null && PinnedSectionListView.this.This(PinnedSectionListView.this.of.This, var2, var3)) {
            PinnedSectionListView.this.From = PinnedSectionListView.this.of.This;
            PinnedSectionListView.this.acknowledge.x = var2;
            PinnedSectionListView.this.acknowledge.y = var3;
            PinnedSectionListView.this.The = MotionEvent.obtain(var1);
        }

        if (PinnedSectionListView.this.From != null) {
            if (PinnedSectionListView.this.This(PinnedSectionListView.this.From, var2, var3)) {
                PinnedSectionListView.this.From.dispatchTouchEvent(var1);
            }

            if (var4 == 1) {
                super.dispatchTouchEvent(var1);
                PinnedSectionListView.this.I();
                PinnedSectionListView.this.darkness();
            } else if (var4 == 3) {
                PinnedSectionListView.this.darkness();
            } else if (var4 == 2 && Math.abs(var3 - PinnedSectionListView.this.acknowledge.y) > (float) PinnedSectionListView.this.mine) {
                MotionEvent var5 = MotionEvent.obtain(var1);
                var5.setAction(3);
                PinnedSectionListView.this.From.dispatchTouchEvent(var5);
                var5.recycle();
                super.dispatchTouchEvent(PinnedSectionListView.this.The);
                super.dispatchTouchEvent(var1);
                PinnedSectionListView.this.darkness();
            }

            return true;
        } else {
            return super.dispatchTouchEvent(var1);
        }
    }

    private boolean This(View var1, float var2, float var3) {
        var1.getHitRect(PinnedSectionListView.this.I);
        Rect var10000 = PinnedSectionListView.this.I;
        var10000.top += PinnedSectionListView.this.darkness;
        var10000 = PinnedSectionListView.this.I;
        var10000.bottom += PinnedSectionListView.this.darkness + PinnedSectionListView.this.getPaddingTop();
        var10000 = PinnedSectionListView.this.I;
        var10000.left += PinnedSectionListView.this.getPaddingLeft();
        var10000 = PinnedSectionListView.this.I;
        var10000.right -= PinnedSectionListView.this.getPaddingRight();
        return PinnedSectionListView.this.I.contains((int) var2, (int) var3);
    }

    private void darkness() {
        PinnedSectionListView.this.From = null;
        if (PinnedSectionListView.this.The != null) {
            PinnedSectionListView.this.The.recycle();
            PinnedSectionListView.this.The = null;
        }

    }

    private boolean I() {
        if (PinnedSectionListView.this.of == null) {
            return false;
        } else {
            OnItemClickListener var1 = PinnedSectionListView.this.getOnItemClickListener();
            if (var1 != null && PinnedSectionListView.this.getAdapter().isEnabled(PinnedSectionListView.this.of.thing)) {
                View var2 = PinnedSectionListView.this.of.This;
                PinnedSectionListView.this.playSoundEffect(0);
                if (var2 != null) {
                    var2.sendAccessibilityEvent(1);
                }

                var1.onItemClick(PinnedSectionListView.this, var2, PinnedSectionListView.this.of.thing, PinnedSectionListView.this.of.of);
                return true;
            } else {
                return false;
            }
        }
    }

    public static boolean isItemViewTypePinned(ListAdapter var0, int var1) {
        if (var0 instanceof HeaderViewListAdapter) {
            var0 = ((HeaderViewListAdapter) var0).getWrappedAdapter();
        }

        return ((PinnedSectionListView.PinnedSectionListAdapter) var0).isItemViewTypePinned(var1);
    }

    static class doo {
        public View This;
        public int thing;
        public long of;

        doo() {
        }
    }

    public interface PinnedSectionListAdapter extends ListAdapter {
        boolean isItemViewTypePinned(int var1);
    }
}
