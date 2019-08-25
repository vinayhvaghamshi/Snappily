package com.rd.veuisdk.ui.extrangseekbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

public class RangSeekBarBase extends View {
    protected final int I;
    protected final int acknowledge;
    protected int mine;

    public RangSeekBarBase(Context var1, AttributeSet var2, int var3) {
        super(var1, var2, var3);
        this.I = 120;
        this.acknowledge = 5;
        this.mine = 5;
        this.mine = 30;
    }

    public RangSeekBarBase(Context var1, AttributeSet var2) {
        this(var1, var2, 0);
    }

    public int mine() {
        return this.mine;
    }

    protected boolean This(float var1, int var2) {
        return Math.abs(var1 - (float) var2) < 50.0F;
    }

    public interface doo {
        boolean This(int var1);

        void This(long var1, long var3, long var5);

        void This(long var1);
    }
}
