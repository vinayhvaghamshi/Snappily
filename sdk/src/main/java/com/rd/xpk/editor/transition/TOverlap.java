package com.rd.xpk.editor.transition;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.rd.xpk.editor.EnhanceVideoEditor;
import com.rd.xpk.editor.modal.T;
import com.rd.xpk.editor.modal.VisualM;
import com.rd.xpk.editor.modal.M.iff;

public class TOverlap extends T {
    public static final Creator<TOverlap> CREATOR = new Creator<TOverlap>() {
        public TOverlap createFromParcel(Parcel var1) {
            TOverlap var2 = new TOverlap();
            var2.readFromParcel(var1);
            return var2;
        }

        public TOverlap[] newArray(int var1) {
            return new TOverlap[var1];
        }
    };

    public TOverlap(VisualM var1, VisualM var2) {
        this(var1, var2, 0);
    }

    public TOverlap(VisualM var1, VisualM var2, int var3) {
        super(var1, var2);
        this.setTransitionTime(var3);
        this.createOverlapObjects(var1, var2);
        this.setTransitionInputObjectsStatus(var1, var2);
    }

    private TOverlap() {
    }

    public void setTransitionTime(int var1) {
        this.m_nTransitionTime = Math.max(var1, 300);
    }

    protected boolean onApply(EnhanceVideoEditor var1) {
        this.getOverlapIn().setAnimationType(iff.MO_ANIMATION_TYPE_MOVE);
        Rect var2 = this.getOverlapIn(true).getShowRectangleEnd();
        if (var2.isEmpty()) {
            var2 = this.getOverlapIn(true).getShowRectangleStart();
        }

        if (var2.isEmpty()) {
            var2.set(0, 0, this.getWidth(), this.getHeight());
        }

        this.getOverlapIn().setFadeInOut(0, this.getOverlapIn().getDuration());
        this.getOverlapIn().setShowRectangle(var2, (Rect)null, this.getWidth(), this.getHeight());
        this.getOverlapOut().setAnimationType(iff.MO_ANIMATION_TYPE_MOVE);
        var2 = this.getOverlapOut(true).getShowRectangleStart();
        if (var2.isEmpty()) {
            var2.set(0, 0, this.getWidth(), this.getHeight());
        }

        this.getOverlapOut().setShowRectangle(var2, (Rect)null, this.getWidth(), this.getHeight());
        this.getOverlapOut().setFadeInOut(this.getOverlapOut().getDuration(), 0);
        return true;
    }

    public T clone(VisualM var1, VisualM var2) {
        return new TOverlap(var1, var2, this.m_nTransitionTime);
    }
}
