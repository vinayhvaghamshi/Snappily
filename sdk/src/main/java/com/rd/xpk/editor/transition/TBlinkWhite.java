package com.rd.xpk.editor.transition;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.rd.xpk.editor.EnhanceVideoEditor;
import com.rd.xpk.editor.modal.ImageObject;
import com.rd.xpk.editor.modal.T;
import com.rd.xpk.editor.modal.VisualM;
import com.rd.xpk.editor.modal.M.iff;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class TBlinkWhite extends T {
    public static final Creator<TBlinkWhite> CREATOR = new Creator<TBlinkWhite>() {
        public TBlinkWhite createFromParcel(Parcel var1) {
            TBlinkWhite var2 = new TBlinkWhite();
            var2.readFromParcel(var1);
            return var2;
        }

        public TBlinkWhite[] newArray(int var1) {
            return new TBlinkWhite[var1];
        }
    };

    public TBlinkWhite(VisualM var1, VisualM var2) {
        this(var1, var2, 0);
    }

    public TBlinkWhite(VisualM var1, VisualM var2, int var3) {
        this(var1, var2, var3, -1);
    }

    protected TBlinkWhite(VisualM var1, VisualM var2, int var3, int var4) {
        super(var1, var2);
        this.createOverlapObjects(var1, var2, true);
        this.setTransitionTime(var3);
        ByteBuffer var5 = ByteBuffer.allocate(4);
        var5.order(ByteOrder.LITTLE_ENDIAN);
        var5.rewind();
        var5.putInt(var4);
        byte[] var6 = var5.array();
        ImageObject var7;
        if (this.getOverlapIn() instanceof ImageObject) {
            var7 = (ImageObject)this.getOverlapIn();
            var7.setMediaSourceBytes(var6, 1, 1);
        }

        if (this.getOverlapOut() instanceof ImageObject) {
            var7 = (ImageObject)this.getOverlapOut();
            var7.setMediaSourceBytes(var6, 1, 1);
        }

        this.setOverlapObjectsSameId();
        this.setTransitionInputObjectsStatus(var1, var2);
    }

    protected TBlinkWhite() {
    }

    public void setTransitionTime(int var1) {
        this.m_nTransitionTime = Math.max(var1, 300);
        ImageObject var2;
        if (this.getOverlapIn() instanceof ImageObject) {
            var2 = (ImageObject)this.getOverlapIn();
            var2.setIntrinsicDuration(var1 / 2);
        }

        if (this.getOverlapOut() instanceof ImageObject) {
            var2 = (ImageObject)this.getOverlapOut();
            var2.setIntrinsicDuration(var1 / 2);
        }

    }

    public boolean onApply(EnhanceVideoEditor var1) {
        Rect var2 = new Rect(0, 0, this.getWidth(), this.getHeight());
        this.getOverlapIn().setAnimationType(iff.MO_ANIMATION_TYPE_STATIC);
        this.getOverlapIn().setFadeInOut(this.getOverlapIn().getDuration(), 0);
        this.getOverlapIn().setShowRectangle(var2, (Rect)null);
        this.getOverlapIn().setClipRectangle((Rect)null, (Rect)null);
        this.getOverlapIn().setAngle(0);
        this.getOverlapOut().setAnimationType(iff.MO_ANIMATION_TYPE_STATIC);
        this.getOverlapOut().setShowRectangle(var2, (Rect)null);
        this.getOverlapOut().setFadeInOut(0, this.getOverlapOut().getDuration());
        this.getOverlapOut().setAngle(0);
        this.getOverlapOut().setClipRectangle((Rect)null, (Rect)null);
        return true;
    }

    public T clone(VisualM var1, VisualM var2) {
        return new TBlinkWhite(var1, var2, this.m_nTransitionTime);
    }
}
