package com.rd.xpk.editor.modal;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.rd.xpk.editor.EnhanceVideoEditor;
import com.rd.xpk.editor.modal.M.iff;

public class ImageObject extends VisualM {
    public static final int FLIP_TYPE_NONE = 0;
    public static final int FLIP_TYPE_HORIZONTAL = 1;
    public static final int FLIP_TYPE_VERTICAL = 2;
    public static final int DEFAULT_IMAGE_DURATION = 4000;
    private Rect This;
    public static final Creator<ImageObject> CREATOR = new Creator<ImageObject>() {
        public ImageObject createFromParcel(Parcel var1) {
            ImageObject var2 = new ImageObject();
            var2.readFromParcel(var1);
            return var2;
        }

        public ImageObject[] newArray(int var1) {
            return new ImageObject[var1];
        }
    };

    public ImageObject(String var1, int var2, int var3, int var4) {
        this();
        if (var2 <= 0) {
            var2 = 4000;
        }

        this.setWidth(var3);
        this.setHeight(var4);
        this.setIntrinsicDuration(var2);
        this.setMediaFilePath(var1);
        this.setDefaultZoomAnimation(true);
    }

    public ImageObject(ImageObject var1) {
        super(var1);
        this.This = new Rect();
    }

    protected ImageObject() {
        this.This = new Rect();
    }

    protected int getMediaObjectType() {
        this.setId(this.hashCode());
        return 2;
    }

    public void setIntrinsicDuration(int var1) {
        super.setIntrinsicDuration(var1);
    }

    public void setFlipType(int var1) {
        this.native_setData(21, var1);
    }

    public int getFlipType() {
        return this.native_getInteger(21);
    }

    public void applyOutputRectangle(int var1, int var2, EnhanceVideoEditor var3) {
        this.This.set(0, 0, var1, var2);
        boolean var4 = true;
        float var5 = this.getClipAspectRatio();
        int var6 = this.getLayoutMode();
        if (var6 == 0) {
            var4 = false;
        } else if (floor1(var5) != floor1((float)var1 / (float)var2)) {
            switch(var6) {
                case 2:
                    getClipDstRect(var5, var1, var2, this.This);
                    break;
                default:
                    int var7 = Math.round((float)var2 * var5);
                    if (var1 >= var7) {
                        this.This.left = (var1 - var7) / 2;
                        this.This.right = this.This.left + var7;
                        this.This.top = 0;
                        this.This.bottom = var2;
                    } else {
                        int var8 = (int)((float)var1 / var5);
                        this.This.left = 0;
                        this.This.right = var1;
                        this.This.top = (var2 - var8) / 2;
                        this.This.bottom = this.This.top + var8;
                    }
            }
        }

        if (var4) {
            this.setShowRectangle(this.This, (Rect)null);
        }

        RectF var9;
        RectF var10;
        if (this.getAnimationType() == iff.MO_ANIMATION_TYPE_ZOOM_OUT) {
            var9 = new RectF(this.This);
            var10 = new RectF();
            matrix.reset();
            matrix.setScale(1.05F, 1.05F, (float)var1 / 2.0F, (float)var2 / 2.0F);
            matrix.mapRect(var10, var9);
            this.setShowRectangle(var9, var10, var1, var2);
        } else if (this.getAnimationType() == iff.MO_ANIMATION_TYPE_ZOOM_IN) {
            var9 = new RectF(this.This);
            var10 = new RectF();
            matrix.reset();
            matrix.setScale(1.05F, 1.05F, (float)var1 / 2.0F, (float)var2 / 2.0F);
            matrix.mapRect(var10, var9);
            this.setShowRectangle(var10, var9, var1, var2);
        }

        super.applyOutputRectangle(var1, var2, var3);
    }

    public void setMediaSourceBytes(byte[] var1, int var2, int var3) {
        if (var1 != null && var1.length > 0) {
            this.setMediaFilePath((String)null);
            this.setWidth(var2);
            this.setHeight(var3);
            this.native_setData(0, var1);
        }

    }

    public void setDefaultZoomAnimation(boolean var1) {
        if (var1) {
            this.setAnimationType(iff.MO_ANIMATION_TYPE_ZOOM_OUT);
        } else {
            this.setAnimationType(iff.MO_ANIMATION_TYPE_ZOOM_IN);
        }

    }

    protected void readFromParcel(Parcel var1) {
        super.readFromParcel(var1);
        byte[] var2 = var1.createByteArray();
        this.native_setData(0, var2);
    }

    public void writeToParcel(Parcel var1, int var2) {
        super.writeToParcel(var1, var2);
        byte[] var3 = this.native_getByteArray(0);
        var1.writeByteArray(var3);
    }

    public M clone() {
        return new ImageObject(this);
    }
}
