package com.rd.vecore.models;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.rd.lib.utils.FileUtils;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.models.caption.CaptionAnimation;
import com.rd.vecore.models.caption.CaptionLiteObject;
import java.io.File;

/** @deprecated */
@Deprecated
public class SubtitleObject extends CaptionLiteObject {
    public static final Creator<SubtitleObject> CREATOR = new Creator<SubtitleObject>() {
        public SubtitleObject createFromParcel(Parcel var1) {
            return new SubtitleObject(var1);
        }

        public SubtitleObject[] newArray(int var1) {
            return new SubtitleObject[var1];
        }
    };

    public SubtitleObject(String var1, int var2, int var3) {
        super(var1, var2, var3);
    }

    public SubtitleObject(String var1, int var2, int var3, boolean var4, int var5) throws InvalidArgumentException {
        super(var1, var2, var3, var4, var5);
    }

    /** @deprecated */
    @Deprecated
    public SubtitleObject(String var1, int var2, int var3, int var4, int var5) {
        this(var1, var2, var3);
    }

    public SubtitleObject(Context var1, String var2) {
        super(var1, var2);
    }

    public SubtitleObject(SubtitleObject var1) {
        super(var1);
    }

    public int describeContents() {
        return 0;
    }

    public SubtitleObject setTimelineRange(float var1, float var2) {
        super.setTimelineRange(var1, var2);
        return this;
    }

    public SubtitleObject setShowRectangle(RectF var1) {
        super.setShowRectangle(var1);
        return this;
    }

    public SubtitleObject setShowPointFs(PointF var1, PointF var2, PointF var3, PointF var4) {
        super.setShowPointFs(var1, var2, var3, var4);
        return this;
    }

    public SubtitleObject setFadeInOut(float var1, float var2) {
        super.setFadeInOut(var1, var2);
        return this;
    }

    public SubtitleObject setCaptionAnimation(CaptionAnimation var1) {
        super.setCaptionAnimation(var1);
        return this;
    }

    public SubtitleObject setAppliedByMask(boolean var1) {
        super.setAppliedByMask(var1);
        return this;
    }

    public void writeToParcel(Parcel var1, int var2) {
        super.writeToParcel(var1, var2);
    }

    protected SubtitleObject(Parcel var1) {
        super(var1);
    }

    public SubtitleObject moveToDraft(String var1) {
        if (FileUtils.isExist(var1)) {
            if (!this.getPath().contains(var1)) {
                File var5 = new File(this.getPath());
                File var3 = new File(var1, var5.getName());
                var5.renameTo(var3);
                SubtitleObject var4 = new SubtitleObject(this);
                var4.This = var3.getAbsolutePath();
                return var4;
            } else {
                SubtitleObject var2 = new SubtitleObject(this);
                return var2;
            }
        } else {
            return null;
        }
    }
}
