package com.rd.xpk.editor.transition;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import com.rd.xpk.editor.EnhanceVideoEditor;
import com.rd.xpk.editor.modal.T;
import com.rd.xpk.editor.modal.VisualM;
import com.rd.xpk.editor.modal.M.iff;
import java.security.InvalidParameterException;

public class TGray extends T {
    private String This;
    public static final Creator<TGray> CREATOR = new Creator<TGray>() {
        public TGray createFromParcel(Parcel var1) {
            TGray var2 = new TGray();
            var2.readFromParcel(var1);
            return var2;
        }

        public TGray[] newArray(int var1) {
            return new TGray[var1];
        }
    };

    public TGray(VisualM var1, VisualM var2, String var3) {
        this(var1, var2, var3, 0);
    }

    public TGray(VisualM var1, VisualM var2, String var3, int var4) {
        super(var1, var2);
        if (TextUtils.isEmpty(var3)) {
            throw new InvalidParameterException("gray file path is null");
        } else {
            this.setTransitionTime(var4);
            this.createOverlapObjects(var1, var2);
            this.setTransitionInputObjectsStatus(var1, var2);
            this.This = var3;
        }
    }

    private TGray() {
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

        this.getOverlapIn().setFadeInOut(0, 0);
        this.getOverlapIn().setShowRectangle(var2, (Rect)null, this.getWidth(), this.getHeight());
        this.getOverlapOut().setAnimationType(iff.MO_ANIMATION_TYPE_MOVE);
        this.getOverlapOut().setGrayMediaFilePath(this.This, 0, 0, (Rect)null);
        var2 = this.getOverlapOut(true).getShowRectangleStart();
        if (var2.isEmpty()) {
            var2.set(0, 0, this.getWidth(), this.getHeight());
        }

        this.getOverlapOut().setShowRectangle(var2, (Rect)null, this.getWidth(), this.getHeight());
        this.getOverlapOut().setFadeInOut(0, 0);
        return true;
    }

    protected void readFromParcel(Parcel var1) {
        super.readFromParcel(var1);
        this.This = var1.readString();
    }

    public void writeToParcel(Parcel var1, int var2) {
        super.writeToParcel(var1, var2);
        var1.writeString(this.This);
    }

    public T clone(VisualM var1, VisualM var2) {
        return new TGray(var1, var2, this.This, this.m_nTransitionTime);
    }
}
