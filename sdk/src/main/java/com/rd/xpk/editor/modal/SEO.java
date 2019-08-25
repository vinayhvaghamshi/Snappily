package com.rd.xpk.editor.modal;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.rd.xpk.editor.modal.M.iff;

public class SEO extends ImageObject {
    public static final Creator<SEO> CREATOR = new Creator<SEO>() {
        public SEO createFromParcel(Parcel var1) {
            SEO var2 = new SEO();
            var2.readFromParcel(var1);
            return var2;
        }

        public SEO[] newArray(int var1) {
            return new SEO[var1];
        }
    };

    public SEO(String var1, int var2, int var3) {
        this(var2, var3);
        this.setMediaFilePath(var1);
    }

    public SEO(int var1, int var2) {
        this.setWidth(var1);
        this.setHeight(var2);
        this.setLayoutMode(0);
        this.setRepeatStartIndex(-1);
        this.setRepeatEndIndex(-1);
    }

    public SEO(SEO var1) {
        super(var1);
    }

    protected SEO() {
    }

    protected int getMediaObjectType() {
        this.setId(this.hashCode());
        return 5;
    }

    public boolean addMediaFilePath(long var1, String var3) {
        return this.setMediaSourcePath(-1, var1, var3);
    }

    public boolean setTimelineRange(int var1, int var2) {
        return super.setTimelineRange(var1, var2);
    }

    public void setRepeatStartIndex(int var1) {
        this.setExternalProperty(6, (long)var1);
    }

    public void setRepeatEndIndex(int var1) {
        this.setExternalProperty(7, (long)var1);
    }

    public void setClipRectangle(Rect var1, Rect var2) {
        this.native_setData(16, var1 != null ? this.rectToLong(var1) : 0L);
        if (this.getAnimationType().ordinal() > iff.MO_ANIMATION_TYPE_STATIC.ordinal() && var1 != null && !var1.isEmpty() && (var2 == null || var2.isEmpty())) {
            var2 = new Rect(var1);
        }

        this.native_setData(17, var2 != null ? this.rectToLong(var2) : 0L);
    }

    protected void readFromParcel(Parcel var1) {
        super.readFromParcel(var1);
    }

    public void writeToParcel(Parcel var1, int var2) {
        super.writeToParcel(var1, var2);
    }
}
