package com.rd.cache;

import android.content.Context;
import android.graphics.Bitmap;
import com.rd.gallery.IImage;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class GalleryImageFetcher extends ImageResizer {
    public GalleryImageFetcher(Context var1, int var2, int var3) {
        super(var1, var2, var3);
    }

    public GalleryImageFetcher(Context var1, int var2) {
        super(var1, var2);
    }

    protected Bitmap processBitmap(Object var1) {
        if (null == var1) {
            return null;
        } else if (var1 instanceof Integer) {
            return super.processBitmap(var1);
        } else {
            Bitmap var2 = null;
            Bitmap var3 = null;

            try {
                if (var1 instanceof IImage) {
                    var3 = ((IImage)var1).miniThumbBitmap();
                    if (var3 != null) {
                        Bitmap var24 = extractSampledBitmapFromBitmap(var3, this.mImageWidth, this.mImageHeight, this.getImageCache());
                        return var24;
                    }
                }

                FileInputStream var4 = null;
                FileDescriptor var5 = null;

                try {
                    var4 = new FileInputStream(var1.toString());
                    var5 = var4.getFD();
                    if (var5 != null) {
                        var2 = decodeSampledBitmapFromDescriptor(var5, this.mImageWidth, this.mImageHeight, this.getImageCache());
                    }
                } catch (FileNotFoundException var19) {
                    var19.printStackTrace();
                } catch (IOException var20) {
                    var20.printStackTrace();
                } finally {
                    if (var4 != null) {
                        var4.close();
                    }

                }
            } catch (Exception var22) {
                var22.printStackTrace();
            } finally {
                if (null != var3) {
                    var3.recycle();
                }

            }

            return var2;
        }
    }
}
