package com.rd.veuisdk.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.annotation.Nullable;
import android.util.AttributeSet;
import android.view.View;
import com.rd.veuisdk.R.color;
import java.util.ArrayList;

public class ExtProgressBar extends IProgressBar {
    private String I = "ExtProgressBar";
    private int acknowledge = -16711936;
    private int mine = -1;
    private Paint From = new Paint();
    private Paint The;
    private int Tempest = 6;
    private Rect V = new Rect();
    private ArrayList<ExtProgressBar.doo> i = new ArrayList();
    private int[] Though = null;

    public ExtProgressBar(Context var1, @Nullable AttributeSet var2) {
        super(var1, var2);
        this.From.setColor(this.mine);
        this.From.setAntiAlias(true);
        this.The = new Paint();
        this.acknowledge = this.getResources().getColor(color.main_orange);
        this.The.setColor(this.acknowledge);
        this.The.setAntiAlias(true);
    }

    protected void onDraw(Canvas var1) {
        super.onDraw(var1);
        this.V.set(this.getLeft(), this.getTop(), this.This(this.of), this.getBottom());
        var1.drawRect(this.V, this.The);
        this.V.set(this.V.right, this.getTop(), this.V.right + 5, this.getBottom());
        var1.drawRect(this.V, this.From);

        for(int var2 = 0; var2 < this.i.size(); ++var2) {
            var1.drawRect(((ExtProgressBar.doo)this.i.get(var2)).thing, this.From);
        }

    }

    protected void onVisibilityChanged(View var1, int var2) {
        super.onVisibilityChanged(var1, var2);
    }

    private class doo {
        private int This;
        private Rect thing;

        public String toString() {
            return "ItemInfo{progress=" + this.This + ", rect=" + this.thing.toShortString() + '}';
        }
    }
}
