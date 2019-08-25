//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.rd.xpk.editor.transition;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.rd.xpk.editor.EnhanceVideoEditor;
import com.rd.xpk.editor.modal.T;
import com.rd.xpk.editor.modal.VisualM;
import com.rd.xpk.editor.modal.M.iff;

public class TDown extends T {
    public static final Creator<TDown> CREATOR = new Creator<TDown>() {
        public TDown createFromParcel(Parcel var1) {
            TDown var2 = new TDown();
            var2.readFromParcel(var1);
            return var2;
        }

        public TDown[] newArray(int var1) {
            return new TDown[var1];
        }
    };

    public TDown(VisualM var1, VisualM var2) {
        this(var1, var2, 0);
    }

    public TDown(VisualM var1, VisualM var2, int var3) {
        super(var1, var2);
        this.setTransitionTime(var3);
        this.createOverlapObjects(var1, var2);
        this.setTransitionInputObjectsStatus(var1, var2);
    }

    private TDown() {
    }

    public void setTransitionTime(int var1) {
        this.m_nTransitionTime = Math.max(var1, 300);
    }

    public boolean onApply(EnhanceVideoEditor var1) {
        this.getOverlapIn().setAnimationType(iff.MO_ANIMATION_TYPE_MOVE);
        VisualM var2 = this.getOverlapIn(true);
        Rect var3 = var2.getShowRectangleEnd();
        boolean var5 = false;
        if (var3.isEmpty()) {
            var3 = var2.getShowRectangleStart();
            if (var3.isEmpty()) {
                var3.set(0, 0, this.getWidth(), this.getHeight());
            }
        }

        int var6 = var3.top;
        Rect var4 = new Rect(var3);
        var4.offset(0, this.getHeight() - var6);
        this.getOverlapIn().setShowRectangle(var3, var4, this.getWidth(), this.getHeight());
        this.getOverlapOut().setAnimationType(iff.MO_ANIMATION_TYPE_MOVE);
        var3 = this.getOverlapOut(true).getShowRectangleStart();
        if (var3.isEmpty()) {
            var4 = new Rect(0, 0, this.getWidth(), this.getHeight());
            var3 = new Rect(var4);
        } else {
            var4 = new Rect(var3);
        }

        var3.offset(0, -this.getHeight() + var6);
        this.getOverlapOut().setShowRectangle(var3, var4, this.getWidth(), this.getHeight());
        return true;
    }

    public T clone(VisualM var1, VisualM var2) {
        return new TDown(var1, var2, this.m_nTransitionTime);
    }
}
