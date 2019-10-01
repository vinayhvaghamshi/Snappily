package com.rd.vecore.utils.dooo;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.BitmapFactory.Options;
import android.text.TextUtils;

import com.rd.lib.utils.FileUtils;
//import com.rd.lib.utils.//LogUtil;
import com.rd.vecore.RdVECore;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.models.AEFragmentInfo;
import com.rd.vecore.models.FlipType;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.MediaType;
import com.rd.vecore.models.Scene;
import com.rd.vecore.models.AEFragmentInfo.TimeLine;
import com.rd.vecore.models.dooo.bytee;
import com.rd.vecore.models.dooo.iff;
import com.rd.vecore.models.dooo.tryy;
import com.rd.vecore.models.ifff.neww;
import com.rd.vecore.utils.AEFragmentUtils;
import com.rd.vecore.utils.MiscUtils;
import com.rd.vecore.utils.AEFragmentUtils.AEFragmentListener;
import com.rd.xpk.editor.EnhanceVideoEditor;
import com.rd.xpk.editor.modal.AudioObject;
import com.rd.xpk.editor.modal.M;
import com.rd.xpk.editor.modal.MGroup;
import com.rd.xpk.editor.modal.VideoObject;
import com.rd.xpk.editor.modal.VisualM;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class doo {
    private String This = "ApplyLottieHandler";
    private boolean thing = false;
    private neww of;
    private List<Scene> darkness;
    private boolean I = false;
    private List<MediaObject> acknowledge;
    private List<String> mine = new ArrayList<>();

    public doo() {
    }

    public void This(boolean var1) {
        this.thing = var1;
    }

    public void thing(boolean var1) {
        this.I = var1;
    }

    public boolean This(Context var1, int var2, List<Scene> var3, final com.rd.vecore.utils.dooo.doo.dooo var4) {
        String var5 = null;
        this.of = RdVECore.getCurrentMV(var2);
        this.darkness = var3;
        if (this.of != null) {
            var5 = this.of.darkness();
        }

        if (!TextUtils.isEmpty(var5) && var4 != null && FileUtils.isExist(var5)) {
            try {
                AEFragmentUtils.load(var5, new AEFragmentListener() {
                    public void onLoadComplete(AEFragmentInfo var1) {
                        var4.This((iff) var1);
                    }

                    public void onLoadFailed(int var1, String var2) {
                        var4.This((iff) null);
                    }
                });
                return false;
            } catch (InvalidArgumentException var7) {
                var7.printStackTrace();
                return true;
            }
        } else {
            return true;
        }
    }

    public void This(Context var1, List<com.rd.vecore.models.dooo.doo> var2) {
        Iterator var3 = var2.iterator();

        while (var3.hasNext()) {
            com.rd.vecore.models.dooo.doo var4 = (com.rd.vecore.models.dooo.doo) var3.next();
            this.This(var1, var4);
        }

    }

    private void This(com.rd.vecore.models.dooo.doo var1, bytee var2, MediaObject var3) {
        MGroup var4 = new MGroup(new VisualM[0]);
        List var5 = var2.darkness();
        float var6 = var2.getStartTime();
        var4.setTag(var2.getRefId());
        var4.enableMergeMediaLoad(true);
        if (this.I) {
            var4.setTimelineRange(finall.This(0.0F), finall.This(var3.getTrimEnd()));
        } else {
            var4.setTimelineRange(finall.This(var6), finall.This(var2.getEndTime()));
        }

        VideoObject var9;
        for (Iterator var7 = var5.iterator(); var7.hasNext(); var4.addChild(var9)) {
            TimeLine var8 = (TimeLine) var7.next();
            var9 = new VideoObject(var3.getMediaPath(), finall.This(var3.getIntrinsicDuration()), var3.getWidthInternal(), var3.getHeightInternal(), false);
            if (var3.getTrimStart() < var3.getTrimEnd()) {
                var9.setTimeRange(finall.This(var3.getTrimStart()), finall.This(var3.getTrimEnd()));
            }

            var9.setLayoutMode(0);
            Rect var10;
            if (null != var3.getClipRectF() && !var3.getClipRectF().isEmpty()) {
                var10 = new Rect((int) var3.getClipRectF().left, (int) var3.getClipRectF().top, (int) var3.getClipRectF().right, (int) var3.getClipRectF().bottom);
                var9.setClipRectangle(var10, var10);
            } else {
                var10 = new Rect();
                MiscUtils.fixClipRect(var2.getAsp(), var3.getWidth(), var3.getHeight(), var10);
                var9.setClipRectangle(var10, var10);
            }

            var9.setTimelineRange(finall.This(var8.getStartTime() - var6), finall.This(var8.getEndTime() - var6));
            var9.enableRepeat(true);
            var9.setAudioMute(true);
            if (!var1.I() && !var3.isAudioMute()) {
                M var13 = EnhanceVideoEditor.createMediaObject((Context) null, var9.getMediaFilePath(), true);
                if (var13 != null && var13 instanceof AudioObject) {
                    AudioObject var11 = (AudioObject) var13;
                    int var12 = finall.This(var3.getTrimStart()) + var9.getTimelineFrom();
                    var11.setTimeRange(var12, var9.getTimeEnd());
                    var11.setTimelineRange(finall.This(var8.getStartTime()), finall.This(var8.getEndTime()));
                    var11.setAudioType(0);
                    var1.This(var11);
                }
            }
        }

        var1.This(var4);
    }

    public void This(Context var1, com.rd.vecore.models.dooo.doo var2) {
        float var5 = 0.0F;
        var2.This(var1);
        List var3;
        List var4;
        if (var2.thing) {
            tryy var6 = new tryy(var2.This.I());
            var3 = var6.This();
            var4 = var6.thing();
        } else {
            var2.This.of();
            var3 = var2.This.This();
            var4 = var2.This.thing();
        }

        this.acknowledge = new ArrayList<>();
        int var7;
        int var9;
        int var14;
        if (null != this.darkness) {
            var14 = this.darkness.size();

            for (var7 = 0; var7 < var14; ++var7) {
                Scene var8 = (Scene) this.darkness.get(var7);
                if (null != var8 && var8.getAllMedia() != null) {
                    var9 = var8.getAllMedia().size();

                    for (int var10 = 0; var10 < var9; ++var10) {
                        this.acknowledge.add(var8.getAllMedia().get(var10));
                    }
                }
            }
        }

        this.mine.clear();

        bytee var16;
        for (var14 = 0; var14 < var3.size(); ++var14) {
            var16 = (bytee) var3.get(var14);
            if (null != var16) {
                String var17 = var16.getRefId();
                if (!TextUtils.isEmpty(var17) && !this.mine.contains(var17)) {
                    this.mine.add(var17);
                }
            }
        }

        var2.darkness();
        MediaObject var22;
        MediaObject var23;
        if (!var2.This.isUseAllScene()) {
            Iterator var15 = var3.iterator();

            MediaObject var18;
            while (var15.hasNext()) {
                var16 = (bytee) var15.next();
                var18 = var16.getMediaObject();
                boolean var19 = false;
                if (null != var18 && var18.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                    var19 = true;
                } else if (!TextUtils.isEmpty(var16.getPath())) {
                    try {
                        var22 = new MediaObject(var16.getPath());
                        if (var22.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                            var19 = true;
                        }
                    } catch (InvalidArgumentException var13) {
                    }
                }

                if (var19 && var16.of()) {
                    var2.This(true);
                    break;
                }
            }

            var15 = var3.iterator();

            label138:
            while (true) {
                while (true) {
                    do {
                        if (!var15.hasNext()) {
                            break label138;
                        }

                        var16 = (bytee) var15.next();
                    } while (null == var16);

                    var18 = var16.getMediaObject();
                    if (null != var18 && var18.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                        this.This(var2, var16, var18);
                    } else if (!TextUtils.isEmpty(var16.getPath())) {
                        try {
                            var23 = new MediaObject(var16.getPath());
                            if (var23.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                                this.This(var2, var16, var23);
                            }
                        } catch (InvalidArgumentException var12) {
                        }
                    } else {
                        //LogUtil.i(this.This, "prepareAEFragTimeLineInfo:  use all sceno:" + var2.This.isUseAllScene() + " , no data , refId:" + var16.getRefId());
                    }
                }
            }
        } else {
            var14 = this.acknowledge.size();
            if (this.thing) {
                for (var7 = 0; var7 < ((Scene) this.darkness.get(0)).getAllMedia().size(); ++var7) {
                    bytee var20 = (bytee) var3.get(var7);
                    var23 = (MediaObject) ((Scene) this.darkness.get(0)).getAllMedia().get(var7);
                    var23.setTimelineRange(var20.getStartTime(), var20.getEndTime());
                }
            }

            if (var14 < var3.size()) {
                var5 = ((bytee) var3.get(var14)).This();
            } else {
                var5 = 1.0F;
            }

            if (var5 <= 0.0F || var5 >= 1.0F || this.thing || !var2.thing) {
                var5 = 1.0F;
            }

            var7 = this.acknowledge.size();
            int var21 = Math.min(var7, var3.size());

            bytee var11;
            for (var9 = 0; var9 < var21; ++var9) {
                var22 = (MediaObject) this.acknowledge.get(var9);
                if (var22.getMediaType().equals(MediaType.MEDIA_VIDEO_TYPE)) {
                    var11 = (bytee) var3.get(var9);
                    if (var11.of()) {
                        var2.This(true);
                        break;
                    }
                }
            }

            for (var9 = 0; var9 < var21; ++var9) {
                var22 = (MediaObject) this.acknowledge.get(var9);
                if (var22.getMediaType().equals(MediaType.MEDIA_VIDEO_TYPE)) {
                    var11 = (bytee) var3.get(var9);
                    this.This(var2, var11, var22);
                }
            }

            var2.This(var5);
        }

        this.This(var2);
        this.This(var2, var4, var3);
    }

    private void This(com.rd.vecore.models.dooo.doo var1, List<bytee> var2, List<bytee> var3) {
        float var4 = var1.This.getDuration();
        int var5 = var3.size();

        int var6;
        bytee var7;
        for (var6 = 0; var6 < var5; ++var6) {
            var7 = (bytee) var3.get(var6);
            float var8 = var7.getStartTime();
            float var9 = var7.getEndTime();
            if (null != var7.getMediaObject()) {
                var1.acknowledge().add(new elsee(var8, var9, var7.getRefId(), var7.getMediaObject()));
            } else if (!TextUtils.isEmpty(var7.getPath())) {
                var1.acknowledge().add(new elsee(var8, var9, var7.getRefId(), var7.getPath()));
            } else {
                MediaObject var10 = this.This(var7.getRefId(), var3);
                var1.acknowledge().add(new elsee(var8, var9, var7.getRefId(), var10));
            }
        }

        Collections.sort(var1.acknowledge(), new Comparator<elsee>() {
            @Override
            public int compare(elsee obj1, elsee obj2) {
                if (obj1 == obj2) {
                    return 0;
                }
                if (obj1 == null) {
                    return -1;
                }
                if (obj2 == null) {
                    return 1;
                }
                return 0;
            }

            public int This(elsee var1, elsee var2) {
                return Float.compare(var1.This(), var2.This());
            }
        });

        if (var2 != null && var2.size() > 0) {
            for (var6 = 0; var6 < var2.size(); ++var6) {
                var7 = (bytee) var2.get(var6);
                if (null != var7.getMediaObject()) {
                    var1.mine().add(new elsee(0.0F, var4, var7.getRefId(), var7.getMediaObject()));
                } else if (!TextUtils.isEmpty(var7.getPath())) {
                    var1.acknowledge().add(new elsee(0.0F, var4, var7.getRefId(), var7.getPath()));
                } else {
                    String var11 = this.thing(var7.getRefId(), var2);
                    if (!TextUtils.isEmpty(var11)) {
                        var1.mine().add(new elsee(0.0F, var4, var7.getRefId(), var11));
                    }
                }
            }
        }

        var1.i();
    }

    private void This(final com.rd.vecore.models.dooo.doo var1) {
        var1.V().This(new com.rd.dooo.doo() {
            private String This(List<elsee> var1x, String var2) {
                int var3 = var1x.size();
                String var4 = null;

                for (int var5 = 0; var5 < var3; ++var5) {
                    elsee var6 = (elsee) var1x.get(var5);
                    if (var6.of().equals(var2)) {
                        var4 = var6.darkness();
                        break;
                    }
                }

                return var4;
            }

            private MediaObject thing(List<elsee> var1x, String var2) {
                int var3 = var1x.size();
                MediaObject var4 = null;

                for (int var5 = 0; var5 < var3; ++var5) {
                    elsee var6 = (elsee) var1x.get(var5);
                    if (var6.of().equals(var2)) {
                        var4 = var6.I();
                        break;
                    }
                }

                return var4;
            }

            public com.rd.dooo.doo.dooo This(com.rd.dooo.neww var1x) {
                if (doo.this.thing) {
                    return null;
                } else {
                    MediaObject var2 = this.thing(var1.acknowledge(), var1x.of());
                    if (null != var2) {
                        Iterator var7 = var1.thing().iterator();

                        MGroup var8;
                        Object var9;
                        do {
                            if (!var7.hasNext()) {
                                return new com.rd.dooo.ifff.doo.dooo(doo.this.This(var2, var1x));
                            }

                            var8 = (MGroup) var7.next();
                            var9 = var8.getTag();
                        } while (null == var9 || !var9.equals(var1x.of()));

                        return new com.rd.dooo.ifff.doo.iff(var8);
                    } else {
                        String var3 = this.This(var1.acknowledge(), var1x.of());
                        if (!TextUtils.isEmpty(var3)) {
                            Iterator var4 = var1.thing().iterator();

                            MGroup var5;
                            Object var6;
                            do {
                                if (!var4.hasNext()) {
                                    return new com.rd.dooo.ifff.doo.dooo(doo.this.This(var3, var1x));
                                }

                                var5 = (MGroup) var4.next();
                                var6 = var5.getTag();
                            } while (null == var6 || !var6.equals(var1x.of()));

                            return new com.rd.dooo.ifff.doo.iff(var5);
                        } else {
                            return null;
                        }
                    }
                }
            }

            public com.rd.dooo.doo.dooo thing(com.rd.dooo.neww var1x) {
                String var2 = this.This(var1.mine(), var1x.of());
                return !TextUtils.isEmpty(var2) ? new com.rd.dooo.ifff.doo.dooo(BitmapFactory.decodeFile(var2)) : null;
            }
        });
    }

    private Bitmap This(String var1, com.rd.dooo.neww var2) {
        int var3 = var2.This();
        int var4 = var2.thing();
        Options var5 = new Options();
        var5.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(var1, var5);
        int var6 = var5.outHeight;
        int var7 = var5.outWidth;
        int var8 = 1;
        if (var6 > var4 || var7 > var3) {
            int var9 = var6 / 2;

            for (int var10 = var7 / 2; var9 / var8 > var4 && var10 / var8 > var3; var8 *= 2) {
            }
        }

        var5.inSampleSize = var8;
        var5.inJustDecodeBounds = false;
        Bitmap var11 = BitmapFactory.decodeFile(var1, var5);
        return var11 == null ? null : this.This(var11, var3, var4);
    }

    private Bitmap This(MediaObject var1, com.rd.dooo.neww var2) {
        int var3 = var2.This();
        int var4 = var2.thing();
        int var5 = var1.getHeightInternal();
        int var6 = var1.getWidthInternal();
        int var7 = 1;

        if (var5 > var4 || var6 > var3) {
            while (var5 / var7 > var4 && var6 / var7 > var3) {
                var7 *= 2;
            }
        }

        Rect var8 = null;
        RectF var9 = var1.getClipRectF();
        if (var7 > 1) {
            var8 = this.This(var9, 1.0F / (float) var7);
        }

        Options var10 = new Options();
        var10.inSampleSize = var7;
        var10.inJustDecodeBounds = false;
        Bitmap var11 = BitmapFactory.decodeFile(var1.getMediaPath(), var10);
        if (null == var11) {
            return null;
        } else {
            Bitmap var12 = this.This(var2, var11, var1.getAngleInternal(), var8, var1.getFlipType());
            if (var12 != var11 && !var11.isRecycled()) {
                var11.recycle();
            }

            return var12 == null ? null : this.This(var12, var3, var4);
        }
    }

    private Bitmap This(com.rd.dooo.neww var1, Bitmap var2, int var3, Rect var4, FlipType var5) {
        try {
            Bitmap var6 = null;
            if (var3 != 0) {
                Matrix var7 = new Matrix();
                var7.postRotate((float) var3);
                if (var5 == FlipType.FLIP_TYPE_VERTICAL) {
                    var7.postScale(1.0F, -1.0F);
                } else if (var5 == FlipType.FLIP_TYPE_HORIZONTAL) {
                    var7.postScale(-1.0F, 1.0F);
                }

                Bitmap var8 = Bitmap.createBitmap(var2, 0, 0, var2.getWidth(), var2.getHeight(), var7, true);
                if (var8 != var2 && !var2.isRecycled()) {
                    var2.recycle();
                }

                var6 = var8;
            } else {
                var6 = var2;
            }

            if (null != var4 && !var4.isEmpty()) {
                Bitmap var14 = Bitmap.createBitmap(var6, Math.max(0, var4.left), Math.max(0, var4.top), Math.min(var6.getWidth(), var4.width()), Math.min(var4.height(), var6.getHeight()));
                if (var14 != var6) {
                    var6.recycle();
                }

                return var14;
            } else {
                int var13 = var6.getWidth();
                int var15 = var6.getHeight();
                float var9 = 1.0F;
                if (null != var1 && (var9 = (float) var1.This() / ((float) var1.thing() + 0.0F)) == ((float) var13 + 0.0F) / (float) var15) {
                    return var6;
                } else {
                    Rect var10 = new Rect();
                    MiscUtils.fixClipRect(var9, var13, var15, var10);
                    Bitmap var11 = Bitmap.createBitmap(var6, Math.max(0, var10.left), Math.max(0, var10.top), Math.min(var13, var10.width()), Math.min(var10.height(), var15));
                    if (var11 != var6) {
                        var6.recycle();
                    }

                    return var11;
                }
            }
        } catch (OutOfMemoryError var12) {
            return var2;
        }
    }

    private Bitmap This(Bitmap var1, int var2, int var3) {
        int var4 = var1.getWidth();
        int var5 = var1.getHeight();
        double var6 = ((double) var2 + 0.0D) / (double) var4;
        double var8 = ((double) var3 + 0.0D) / (double) var5;
        float var10 = (float) (1.0D * var6);
        float var11 = (float) (1.0D * var8);
        float var12 = var10 > var11 ? var10 : var11;
        Matrix var13 = new Matrix();
        var13.postScale(var12, var12);
        Bitmap var14 = Bitmap.createBitmap(var1, 0, 0, var4, var5, var13, true);
        if (var14 != var1) {
            var1.recycle();
        }

        return var14;
    }

    private MediaObject This(String var1, List<bytee> var2) {
        int var3 = -1;
        int var4 = this.acknowledge.size();
        if (var2.size() < var4) {
            var2.size();
        }

        int var6 = this.mine.size();
        int var5 = var6 < var4 ? var6 : var4;

        for (int var7 = 0; var7 < var5; ++var7) {
            String var8 = (String) this.mine.get(var7);
            if (var1.equals(var8)) {
                var3 = var7;
                break;
            }
        }

        return var3 != -1 && this.acknowledge.size() > var3 ? (MediaObject) this.acknowledge.get(var3) : null;
    }

    private String thing(String var1, List<bytee> var2) {
        Iterator var3 = var2.iterator();

        while (true) {
            bytee var4;
            do {
                do {
                    do {
                        if (!var3.hasNext()) {
                            return null;
                        }
                        var4 = (bytee) var3.next();
                    } while (!var4.getRefId().equals(var1));
                } while (this.of == null);
            } while (null == this.of.This());

            Iterator var5 = this.of.This().iterator();

            while (var5.hasNext()) {
                String var6 = (String) var5.next();
                if (var6.contains(var4.getName().substring(0, var4.getName().indexOf(".")))) {
                    return var6;
                }
            }
        }
    }

    public void This(List<com.rd.vecore.models.dooo.doo> var1) {
        Iterator var2 = var1.iterator();

        while (var2.hasNext()) {
            com.rd.vecore.models.dooo.doo var3 = (com.rd.vecore.models.dooo.doo) var2.next();
            if (var3 != null) {
                var3.Though();
            }
        }

    }

    public void thing(List<com.rd.vecore.models.dooo.doo> var1) {
        Iterator var2 = var1.iterator();

        while (var2.hasNext()) {
            com.rd.vecore.models.dooo.doo var3 = (com.rd.vecore.models.dooo.doo) var2.next();
            var3.Tempest();
        }

        this.thing = false;
    }

    private Rect This(RectF var1, float var2) {
        if (var2 >= 0.0F) {
            Matrix var3 = new Matrix();
            var3.postScale(var2, var2, 0.0F, 0.0F);
            RectF var4 = new RectF();
            var3.mapRect(var4, var1);
            var3 = null;
            return new Rect((int) var4.left, (int) var4.top, (int) var4.right, (int) var4.bottom);
        } else {
            return new Rect((int) var1.left, (int) var1.top, (int) var1.right, (int) var1.bottom);
        }
    }

    public interface dooo {
        void This(iff var1);
    }
}
