package com.rd.xpk.editor.transition;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import com.rd.xpk.editor.EnhanceVideoEditor;
import com.rd.xpk.editor.modal.T;
import com.rd.xpk.editor.modal.VisualM;
import com.rd.xpk.editor.modal.M.iff;
import java.io.File;
import java.security.InvalidParameterException;

public class TApng extends T {
    private String This;
    public static final Creator<TApng> CREATOR = new Creator<TApng>() {
        public TApng createFromParcel(Parcel var1) {
            TApng var2 = new TApng();
            var2.readFromParcel(var1);
            return var2;
        }

        public TApng[] newArray(int var1) {
            return new TApng[var1];
        }
    };

    public TApng(VisualM var1, VisualM var2, String var3) {
        this(var1, var2, var3, 0);
    }

    public TApng(VisualM var1, VisualM var2, String var3, int var4) {
        super(var1, var2);
        if (!TextUtils.isEmpty(var3) && (new File(var3)).exists()) {
            this.setTransitionTime(var4);
            this.createOverlapObjects(var1, var2);
            this.setTransitionInputObjectsStatus(var1, var2);
            this.This = var3;
        } else {
            throw new InvalidParameterException("Apng file path is null or not exists!");
        }
    }

    private TApng() {
    }

    public void setTransitionTime(int var1) {
        this.m_nTransitionTime = Math.max(var1, 300);
    }

    protected boolean onApply(EnhanceVideoEditor var1) {
        this.getOverlapIn().setAnimationType(iff.MO_ANIMATION_TYPE_STATIC);
        Rect var2 = this.getOverlapIn(true).getShowRectangleEnd();
        if (var2.isEmpty()) {
            var2 = this.getOverlapIn(true).getShowRectangleStart();
        }

        if (var2.isEmpty()) {
            var2.set(0, 0, this.getWidth(), this.getHeight());
        }

        this.getOverlapIn().setFadeInOut(0, 0);
        this.getOverlapIn().setShowRectangle(var2, (Rect)null, this.getWidth(), this.getHeight());
        this.getOverlapOut().setAnimationType(iff.MO_ANIMATION_TYPE_STATIC);
        this.getOverlapOut().setAPNGMediaFilePath(this.This);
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
        return new TApng(var1, var2, this.This, this.m_nTransitionTime);
    }
}
