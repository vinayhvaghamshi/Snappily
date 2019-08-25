package com.rd.xpk.editor.transition;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.rd.xpk.editor.EnhanceVideoEditor;
import com.rd.xpk.editor.modal.T;
import com.rd.xpk.editor.modal.VisualM;
import com.rd.xpk.editor.modal.M.iff;

public class TLeft extends T {
    public static final Creator<TLeft> CREATOR = new Creator<TLeft>() {
        public TLeft createFromParcel(Parcel var1) {
            TLeft var2 = new TLeft();
            var2.readFromParcel(var1);
            return var2;
        }

        public TLeft[] newArray(int var1) {
            return new TLeft[var1];
        }
    };

    public TLeft(VisualM var1, VisualM var2) {
        this(var1, var2, 0);
    }

    public TLeft(VisualM var1, VisualM var2, int var3) {
        super(var1, var2);
        this.setTransitionTime(var3);
        this.createOverlapObjects(var1, var2);
        this.setTransitionInputObjectsStatus(var1, var2);
    }

    private TLeft() {
    }

    public void setTransitionTime(int var1) {
        this.m_nTransitionTime = Math.max(var1, 300);
    }

    protected boolean onApply(EnhanceVideoEditor var1) {
        VisualM var2 = this.getOverlapIn(true);
        Rect var3 = var2.getShowRectangleEnd();
        int var5 = 0;
        if (var3.isEmpty()) {
            var3 = var2.getShowRectangleStart();
        }

        if (var2.getLayoutMode() == 2 && var2.getClipRectangleStart().isEmpty() && var3.contains(new Rect(0, 0, this.getWidth(), this.getHeight()))) {
            getClipSrcRect(var2.getWidth(), var2.getHeight(), this.getWidth(), this.getHeight(), var3);
            this.getOverlapIn().setClipRectangle(var3, var3);
            this.getOverlapIn().applyOutputRectangle(this.getWidth(), this.getHeight(), var1);
            var3 = this.getOverlapIn().getShowRectangleEnd();
            var5 = Math.abs(var3.left);
        }

        if (var3.isEmpty()) {
            var3.set(0, 0, this.getWidth(), this.getHeight());
        }

        Rect var4 = new Rect(var3);
        var4.offset(-this.getWidth(), 0);
        var4.offset(-var5, 0);
        this.getOverlapIn().setShowRectangle(var3, var4, this.getWidth(), this.getHeight());
        this.getOverlapIn().setAnimationType(iff.MO_ANIMATION_TYPE_MOVE);
        VisualM var6 = this.getOverlapOut(true);
        var3 = var6.getShowRectangleStart();
        if (var6.getLayoutMode() == 2 && var6.getClipRectangleStart().isEmpty() && var3.contains(new Rect(0, 0, this.getWidth(), this.getHeight()))) {
            getClipSrcRect(var6.getWidth(), var6.getHeight(), this.getWidth(), this.getHeight(), var3);
            this.getOverlapOut().setClipRectangle(var3, var3);
            var3.setEmpty();
        }

        if (var3.isEmpty()) {
            var3.set(var5, 0, var5 + this.getWidth(), this.getHeight());
            var4 = new Rect(0, 0, this.getWidth(), this.getHeight());
        } else {
            var3.offset(var5, 0);
            var4 = new Rect(var3);
        }

        var3.offset(this.getWidth(), 0);
        this.getOverlapOut().setShowRectangle(var3, var4, this.getWidth(), this.getHeight());
        this.getOverlapOut().setAnimationType(iff.MO_ANIMATION_TYPE_MOVE);
        return true;
    }

    public T clone(VisualM var1, VisualM var2) {
        return new TLeft(var1, var2, this.m_nTransitionTime);
    }
}
