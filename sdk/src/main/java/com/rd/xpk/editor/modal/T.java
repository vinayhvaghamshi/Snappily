package com.rd.xpk.editor.modal;

import android.os.Parcel;
import com.rd.xpk.editor.EnhanceVideoEditor;
import com.rd.xpk.editor.modal.M.iff;

public abstract class T extends M implements intt {
private VisualM This;
private VisualM thing;
private boolean of;
private VisualM darkness;
private VisualM I;
protected int m_nTransitionTime = 0;

protected T(VisualM var1, VisualM var2) {
        this.darkness = var1;
        this.I = var2;
        }

protected T(T var1) {
        super(var1);
        }

protected T() {
        }

protected void setTransitionInputObjectsStatus(VisualM var1, VisualM var2) {
        var1.thing(this);
        var2.This(this);
        }

protected VisualM getOverlapIn() {
        return this.getOverlapIn(false);
        }

protected VisualM getOverlapIn(boolean var1) {
        return this.This(var1, (EnhanceVideoEditor)null);
        }

private VisualM This(boolean var1, EnhanceVideoEditor var2) {
        if (var1) {
        if (this.darkness != null) {
        return this.darkness;
        }

        if (this.This != null && var2 != null) {
        VisualM var3 = (VisualM)var2.getMediaObjectById(this.This.getId());
        if (null != var3) {
        return var3;
        }
        }
        }

        return this.This;
        }

protected VisualM getOverlapOut() {
        return this.getOverlapOut(false);
        }

protected VisualM getOverlapOut(boolean var1) {
        return this.thing(var1, (EnhanceVideoEditor)null);
        }

private VisualM thing(boolean var1, EnhanceVideoEditor var2) {
        if (var1) {
        if (this.I != null) {
        return this.I;
        }

        if (this.thing != null && var2 != null) {
        VisualM var3 = (VisualM)var2.getMediaObjectById(this.thing.getId());
        if (null != var3) {
        return var3;
        }
        }
        }

        return this.thing;
        }

public abstract void setTransitionTime(int var1);

public int getIntrinsicDuration() {
        return this.This != null && this.of ? this.This.getDuration() : this.m_nTransitionTime;
        }

public int getDuration() {
        return this.This != null && this.of ? this.This.getDuration() : this.m_nTransitionTime;
        }

protected void setOverlapObjects(VisualM var1, VisualM var2) {
        this.This = var1;
        this.thing = var2;
        }

protected void createOverlapObjects(VisualM var1, VisualM var2) {
        this.createOverlapObjects(var1, var2, false);
        }

protected void createOverlapObjects(VisualM var1, VisualM var2, boolean var3) {
        if (var3) {
        this.This = new ImageObject();
        } else if (var1 instanceof VideoObject) {
        this.This = new VideoObject((VideoObject)var1);
        } else {
        this.This = (VisualM)var1.clone();
        }

        this.This.setId(var1.getId());
        if (var3) {
        this.thing = new ImageObject();
        } else if (var2 instanceof VideoObject) {
        this.thing = new VideoObject((VideoObject)var2);
        } else {
        this.thing = (VisualM)var2.clone();
        }

        this.thing.setId(var2.getId());
        if (!var3) {
        this.This.setAnimationType(iff.MO_ANIMATION_TYPE_MOVE);
        this.thing.setAnimationType(iff.MO_ANIMATION_TYPE_MOVE);
        }

        }

protected void setOverlapObjectsSameId() {
        if (this.This != null) {
        this.This.setId(this.This.hashCode());
        }

        if (this.thing != null) {
        this.thing.setId(this.This.hashCode());
        }

        }

protected boolean isOverlapObjectsSameId() {
        return this.This != null && this.thing != null && this.This.getId() == this.thing.getId();
        }

protected void applyOverlapObjectsTime(EnhanceVideoEditor var1) {
        int var2;
        int var3;
        VisualM var5;
        T var6;
        int var7;
        int var8;
        if (this.This != null) {
        var5 = this.This(true, var1);
        var6 = (T)var1.getMediaObjectById(var5.This());
        var7 = 0;
        if (var6 != null) {
        var7 = var6.getDuration();
        }

        var3 = this.This.getTimeEnd();
        var8 = Math.min(var5.getDuration(true) - 300 - var7, this.m_nTransitionTime);
        var2 = var3 - Math.max(300, var8);
        this.This.setTimeRange(var2, var3);
        }

        if (this.thing != null) {
        var5 = this.thing(true, var1);
        var6 = (T)var1.getMediaObjectById(var5.thing());
        var7 = 0;
        if (var6 != null) {
        var7 = var6.getDuration();
        if (var7 + this.m_nTransitionTime + 300 > var5.getDuration()) {
        var7 = var5.getDuration(true) / 2;
        }
        }

        var2 = this.thing.getTimeStart();
        var8 = Math.max(300, var5.getDuration(true) - 300 - var7);
        var3 = var2 + Math.min(var8, this.m_nTransitionTime);
        this.thing.setTimeRange(var2, var3);
        }

        if (this.This != null && this.thing != null && this.This.getDuration() != this.thing.getDuration()) {
        int var9 = Math.min(this.This.getDuration(), this.thing.getDuration());
        if (this.This.getDuration() != var9) {
        var3 = this.This.getTimeEnd();
        if (this.This instanceof VideoObject) {
        var2 = var3 - (int)((float)var9 * ((VideoObject)this.This).getSpeed());
        } else {
        var2 = var3 - var9;
        }

        this.This.setTimeRange(var2, var3);
        }

        if (this.thing.getDuration() != var9) {
        var2 = this.thing.getTimeStart();
        if (this.thing instanceof VideoObject) {
        int var10 = (int)((float)var9 * ((VideoObject)this.thing).getSpeed());
        var3 = var2 + var10;
        } else {
        var3 = var2 + var9;
        }

        this.thing.setTimeRange(var2, var3);
        }
        }

        }

private boolean This(EnhanceVideoEditor var1) {
        this.applyOverlapObjectsTime(var1);
        return this.onApply(var1);
        }

protected int getMediaObjectType() {
        this.setId(this.hashCode());
        return 0;
        }

public void writeToParcel(Parcel var1, int var2) {
        super.writeToParcel(var1, var2);
        var1.writeByte((byte)(this.of ? 1 : 0));
        var1.writeInt(this.m_nTransitionTime);
        if (this.This != null) {
        var1.writeByte((byte)1);
        var1.writeParcelable(this.This, var2);
        } else {
        var1.writeByte((byte)0);
        }

        if (this.thing != null) {
        var1.writeByte((byte)1);
        var1.writeParcelable(this.thing, var2);
        } else {
        var1.writeByte((byte)0);
        }

        }

protected void readFromParcel(Parcel var1) {
        super.readFromParcel(var1);
        this.of = var1.readByte() == 1;
        this.m_nTransitionTime = var1.readInt();
        if (var1.readByte() == 1) {
        this.This = (VisualM)var1.readParcelable(ImageObject.class.getClassLoader());
        }

        if (var1.readByte() == 1) {
        this.thing = (VisualM)var1.readParcelable(ImageObject.class.getClassLoader());
        }

        }

public void recycle() {
        super.recycle();
        if (null != this.This) {
        this.This.recycle();
        this.This = null;
        }

        if (null != this.thing) {
        this.thing.recycle();
        this.thing = null;
        }

        }

protected void finalize() throws Throwable {
        super.finalize();
        if (null != this.This) {
        this.This.finalize();
        this.This = null;
        }

        if (null != this.thing) {
        this.thing.finalize();
        this.thing = null;
        }

        }

public synchronized void applyOutputRectangle(int var1, int var2, EnhanceVideoEditor var3) {
synchronized(this) {
        if (var1 != this.getWidth() && this.getWidth() != 0 || var2 != this.getHeight() && this.getHeight() != 0) {
        this.of = false;
        }

        this.setWidth(var1);
        this.setHeight(var2);
        if (!this.of) {
        this.of = this.This(var3);
        }

        this.native_setArrayData(2, 0, this.This == null ? 0L : this.This.m_lNativeHandle);
        this.native_setArrayData(2, 1, this.thing == null ? 0L : this.thing.m_lNativeHandle);
        }
        }

protected abstract boolean onApply(EnhanceVideoEditor var1);

public M clone() {
        throw new RuntimeException("Not support!");
        }

public abstract T clone(VisualM var1, VisualM var2);
        }
