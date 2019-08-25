package com.rd.xpk.editor.transition;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.rd.xpk.dooo.dooo.iff;
import com.rd.xpk.editor.EnhanceVideoEditor;
import com.rd.xpk.editor.modal.MGroup;
import com.rd.xpk.editor.modal.T;
import com.rd.xpk.editor.modal.VisualM;
import com.rd.xpk.editor.modal.VisualM.doo;
import java.util.ArrayList;
import java.util.List;

public class TCustomShader extends T {
    private final long This;
    private List<Integer> thing;
    public static final Creator<TCustomShader> CREATOR = new Creator<TCustomShader>() {
        public TCustomShader createFromParcel(Parcel var1) {
            TCustomShader var2 = new TCustomShader();
            var2.readFromParcel(var1);
            return var2;
        }

        public TCustomShader[] newArray(int var1) {
            return new TCustomShader[var1];
        }
    };

    public TCustomShader(MGroup var1, MGroup var2, int var3) {
        this(var1, var2, var3, (com.rd.xpk.editor.modal.VisualM.doo)null, 0);
    }

    public TCustomShader(MGroup var1, MGroup var2, int var3, int var4) {
        this(var1, var2, var3, (com.rd.xpk.editor.modal.VisualM.doo)null, var4);
    }

    public TCustomShader(MGroup var1, MGroup var2, int var3, com.rd.xpk.editor.modal.VisualM.doo var4, int var5) {
        super(var1, var2);
        this.This = 1L;
        this.thing = new ArrayList();
        this.setTransitionTime(var5);
        this.createOverlapObjects(var1, var2);
        this.setTransitionInputObjectsStatus(var1, var2);
        this.setFilterType(var3, var4);
        this.appendFlag(1L);
        this.setBlendEnabled(true);
    }

    private TCustomShader() {
        this.This = 1L;
        this.thing = new ArrayList();
    }

    public void setTransitionTime(int var1) {
        this.m_nTransitionTime = Math.max(var1, 300);
    }

    public void setBlendEnabled(boolean var1) {
        if (var1) {
            this.appendFlag(512L);
        } else {
            this.removeFlag(512L);
        }

    }

    public int getFilterType() {
        long var1 = this.native_getLong(4);
        return (int)(var1 & 4294967295L);
    }

    public void setFilterType(int var1) {
        this.setFilterType(var1, (com.rd.xpk.editor.modal.VisualM.doo)null);
    }

    public void setFilterType(int var1, com.rd.xpk.editor.modal.VisualM.doo var2) {
        this.thing(var1, var2, true);
        this.This();
    }

    private int This(int var1, com.rd.xpk.editor.modal.VisualM.doo var2, boolean var3) {
        com.rd.xpk.dooo.dooo.iff var4 = com.rd.xpk.dooo.dooo.iff.This();

        int var9;
        try {
            if (var3) {
                this.native_setData(201, (byte[])null);
            } else {
                byte[] var5 = this.native_getByteArray(201);
                if (var5 != null && var5.length > 0) {
                    var4.This(var5, 0, var5.length);
                }
            }

            var9 = this.This(var1, var2, var4, var3);
        } finally {
            this.native_setData(201, var4.of());
            var4.thing();
        }

        return var9;
    }

    private int This(int var1, com.rd.xpk.editor.modal.VisualM.doo var2, com.rd.xpk.dooo.dooo.iff var3, boolean var4) {
        if (!var4) {
            if (var1 < 0) {
                var1 = 0;
            }

            var3.This(var1);
        }

        if (null == var2) {
            var2 = new com.rd.xpk.editor.modal.VisualM.doo();
        }

        var2.writeToParcel(var3);
        return var1;
    }

    public void addFilterType(int var1) {
        this.thing(var1, (com.rd.xpk.editor.modal.VisualM.doo)null, false);
    }

    private void thing(int var1, com.rd.xpk.editor.modal.VisualM.doo var2, boolean var3) {
        var1 = this.This(var1, var2, var3);
        if (var3) {
            this.thing.add(0, var1);
        }

    }

    private void This() {
        long var1 = this.native_getLong(4);
        var1 &= -4294967296L;
        var1 |= this.thing.size() > 0 ? (long)(Integer)this.thing.get(0) : 0L;
        this.native_setData(4, var1);
    }

    protected boolean onApply(EnhanceVideoEditor var1) {
        this.getOverlapIn().setAnimationType(com.rd.xpk.editor.modal.M.iff.MO_ANIMATION_TYPE_MOVE);
        Rect var2 = this.getOverlapIn(true).getShowRectangleEnd();
        if (var2.isEmpty()) {
            var2 = this.getOverlapIn(true).getShowRectangleStart();
        }

        if (var2.isEmpty()) {
            var2.set(0, 0, this.getWidth(), this.getHeight());
        }

        this.getOverlapIn().setFadeInOut(0, 0);
        this.getOverlapIn().setShowRectangle(var2, (Rect)null);
        this.getOverlapOut().setAnimationType(com.rd.xpk.editor.modal.M.iff.MO_ANIMATION_TYPE_MOVE);
        var2 = this.getOverlapOut(true).getShowRectangleStart();
        if (var2.isEmpty()) {
            var2.set(0, 0, this.getWidth(), this.getHeight());
        }

        this.getOverlapOut().setShowRectangle(var2, (Rect)null);
        this.getOverlapOut().setFadeInOut(0, 0);
        this.setIntrinsicDuration(this.getOverlapIn().getDuration());
        this.This();
        return true;
    }

    protected void readFromParcel(Parcel var1) {
        super.readFromParcel(var1);
    }

    public void writeToParcel(Parcel var1, int var2) {
        super.writeToParcel(var1, var2);
    }

    public T clone(VisualM var1, VisualM var2) {
        return new TCustomShader((MGroup)var1, (MGroup)var2, this.m_nTransitionTime);
    }
}
