package com.rd.xpk.editor.modal;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.util.SparseArray;
import com.rd.xpk.editor.EnhanceVideoEditor;
import com.rd.xpk.editor.EnhanceVideoEditor.bytee;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

public class MGroup extends VisualM {
    private ArrayList<VisualM> This;
    private SparseArray<VisualM> thing;
    private float of;
    public static final Creator<MGroup> CREATOR = new Creator<MGroup>() {
        public MGroup createFromParcel(Parcel var1) {
            return new MGroup(var1);
        }

        public MGroup[] newArray(int var1) {
            return new MGroup[var1];
        }
    };

    public MGroup(VisualM... var1) {
        this.This = new ArrayList();
        this.thing = new SparseArray();
        this.of = 0.0F;
        ArrayList var2 = new ArrayList(var1.length);
        Collections.addAll(var2, var1);
        this.This(var2);
        this.setLayoutMode(0);
    }

    public MGroup(List<VisualM> var1) {
        this.This = new ArrayList();
        this.thing = new SparseArray();
        this.of = 0.0F;
        this.This(var1);
    }

    private void This(List<VisualM> var1) {
        if (var1 != null) {
            for(int var2 = 0; var2 < var1.size(); ++var2) {
                this.addChild((VisualM)var1.get(var2), var2 == var1.size() - 1);
            }
        }

        this.enableRepeat(true);
    }

    public MGroup(MGroup var1) {
        super(var1);
        this.This = new ArrayList();
        this.thing = new SparseArray();
        this.of = 0.0F;

        for(int var2 = 0; var2 < var1.This.size(); ++var2) {
            this.addChild((VisualM)((VisualM)var1.This.get(var2)).clone(), false);
        }

        this.of();
    }

    private MGroup(Parcel var1) {
        this.This = new ArrayList();
        this.thing = new SparseArray();
        this.of = 0.0F;
        this.readFromParcel(var1);
    }

    public void recycle() {
        this.clear();
        super.recycle();
    }

    protected int getMediaObjectType() {
        this.setId(this.hashCode());
        return 4;
    }

    public boolean setTimelineRange(int var1, int var2) {
        return super.setTimelineRange(var1, var2);
    }

    public boolean addChild(VisualM var1) {
        return this.addChild(var1, true);
    }

    public boolean addChild(VisualM var1, boolean var2) {
        if (var1 != null && this.thing.get(var1.getId()) == null && var1.getParentGroup() == null) {
            this.This.add(var1);
            this.thing.put(var1.getId(), var1);
            var1.setParentGroup(this);
            if (var2) {
                this.of();
            }

            return true;
        } else {
            return false;
        }
    }

    public boolean removeChild(VisualM var1) {
        VisualM var2 = (VisualM)this.thing.get(var1.getId());
        if (var2 != null) {
            this.thing.remove(var1.getId());
            this.This.remove(var2);
            var2.setParentGroup((MGroup)null);
            this.of();
            return true;
        } else {
            return false;
        }
    }

    private void of() {
        int var1 = 0;
        this.native_removeArrayData(7);

        M var3;
        for(Iterator var2 = this.This.iterator(); var2.hasNext(); this.native_setArrayData(7, -1, var3.m_lNativeHandle)) {
            var3 = (M)var2.next();
            if (var3.getTimelineFrom() <= 0 && var3.getTimelineTo() <= 0) {
                var3.setTimelineRange(var1, var1 + var3.getDuration());
                var1 += var3.getDuration();
            } else {
                var1 = Math.max(var1, var3.getTimelineTo());
            }
        }

        this.setIntrinsicDuration(var1);
    }

    public void clear() {
        Iterator var1 = this.This.iterator();

        while(var1.hasNext()) {
            VisualM var2 = (VisualM)var1.next();
            var2.setParentGroup((MGroup)null);
        }

        this.This.clear();

        for(int var3 = 0; var3 < this.thing.size(); ++var3) {
            ((VisualM)this.thing.valueAt(var3)).setParentGroup((MGroup)null);
        }

        this.thing.clear();
        this.setIntrinsicDuration(0);
        this.native_removeArrayData(7);
    }

    public String toString() {
        return String.format(Locale.getDefault(), "%s,gray apng path:%s,childCount(%d)", super.toString(), this.getGrayOrAPNGMediaFilePath(), this.getChildCount());
    }

    public M getChildAt(int var1) {
        if (var1 >= 0 && var1 < this.getChildCount()) {
            return (M)this.This.get(var1);
        } else {
            throw new IndexOutOfBoundsException("Invalid index " + var1 + ", size is " + this.getChildCount());
        }
    }

    public int getChildCount() {
        return this.This.size();
    }

    public void applyOutputRectangle(int var1, int var2, EnhanceVideoEditor var3) {
        Iterator var4 = this.This.iterator();

        while(var4.hasNext()) {
            VisualM var5 = (VisualM)var4.next();
            var5.applyOutputRectangle(var1, var2, var3);
        }

        if (this.getIntrinsicWidth() == 0 || this.getIntrinsicHeight() == 0) {
            this.setWidth(var1);
            this.setHeight(var2);
        }

        super.applyOutputRectangle(var1, var2, var3);
    }

    public void setFilterType(int var1) {
        if (this.getParentGroup() == null) {
            Iterator var2 = this.This.iterator();

            while(var2.hasNext()) {
                VisualM var3 = (VisualM)var2.next();
                var3.setFilterType(var1);
            }
        }

    }

    public void setShowRectangle(Rect var1, Rect var2) {
        super.setShowRectangle(var1, var2);
    }

    public void setClipRectangle(Rect var1, Rect var2) {
        super.setClipRectangle(var1, var2);
    }

    public void setDisAspectRatio(float var1) {
        this.of = var1;
    }

    public float getDisAspectRatio(float var1) {
        float var2 = super.getDisAspectRatio(var1);
        if (var2 != 0.0F && 0 != Float.compare(var2, 0.0F / 0.0F)) {
            return var2;
        } else if (this.This.size() == 1) {
            return ((VisualM)this.This.get(0)).getDisAspectRatio(var1);
        } else {
            return this.of > 0.0F ? this.of : EnhanceVideoEditor.getMediaObjectOutSize(new ArrayList(this.This), (bytee)null, var1, 640, false, false);
        }
    }

    public MGroup enableRepeat(boolean var1) {
        if (var1) {
            this.appendFlag(8L);
        } else {
            this.removeFlag(8L);
        }

        return this;
    }

    public boolean repeatEnabled() {
        return this.existsFlag(8L);
    }

    public void enableMergeMediaLoad(boolean var1) {
        if (var1) {
            this.appendFlag(1024L);
        } else {
            this.removeFlag(1024L);
        }

    }

    public boolean mergeMediaLoadEnabled() {
        return this.existsFlag(1024L);
    }

    protected void readFromParcel(Parcel var1) {
        super.readFromParcel(var1);
        Bundle var2 = new Bundle(this.getClass().getClassLoader());
        var2.readFromParcel(var1);
        ArrayList var3 = var2.getParcelableArrayList("child");
        this.clear();
        if (var3 != null) {
            for(int var4 = 0; var4 < var3.size(); ++var4) {
                this.addChild((VisualM)var3.get(var4), var4 == var3.size() - 1);
            }
        }

        var2.clear();
        this.of = var1.readFloat();
    }

    public void writeToParcel(Parcel var1, int var2) {
        super.writeToParcel(var1, var2);
        Bundle var3 = new Bundle();
        var3.putParcelableArrayList("child", this.This);
        var3.writeToParcel(var1, var2);
        var3.clear();
        var1.writeFloat(this.of);
    }

    public M clone() {
        return new MGroup(this);
    }
}
