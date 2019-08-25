package com.rd.veuisdk.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.graphics.Bitmap.Config;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;

import com.rd.vecore.VirtualVideo;
import com.rd.veuisdk.R.dimen;
import com.rd.veuisdk.model.shortt;
import com.rd.veuisdk.utils.switchh;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class VideoThumbNailAlterView extends View {
    private final String This = "VideoThumbNailAlterView";
    private final int thing = 10;
    private boolean of = false;
    private VirtualVideo darkness;
    private int I;
    private int acknowledge = -1;
    private int mine = 90;
    private int From = 160;
    private int[] The = new int[2];
    private Handler Tempest;
    private HashMap<Integer, shortt> V;
    private ExecutorService i;
    private int Though;
    private int thiss;

    @SuppressLint("HandlerLeak")
    public VideoThumbNailAlterView(Context var1, AttributeSet var2) {
        super(var1, var2);
        VideoThumbNailAlterView.this.Tempest = new Handler() {
            public void handleMessage(Message var1) {
                switch (var1.what) {
                    case 10:
                        if (!VideoThumbNailAlterView.this.of) {
                            VideoThumbNailAlterView.this.invalidate();
                        }
                    default:
                }
            }
        };
        VideoThumbNailAlterView.this.i = null;
        VideoThumbNailAlterView.this.Though = 40;
        VideoThumbNailAlterView.this.thiss = 1;
        VideoThumbNailAlterView.this.This(var1);
    }

    protected void onDraw(Canvas var1) {
        super.onDraw(var1);
        var1.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        Iterator var2 = VideoThumbNailAlterView.this.V.entrySet().iterator();

        while (var2.hasNext()) {
            Entry var3 = (Entry) var2.next();
            shortt var4 = (shortt) var3.getValue();
            if (var4 != null && var4.acknowledge != null && !var4.acknowledge.isRecycled()) {
                var1.drawBitmap(var4.acknowledge, (Rect) null, var4.of, (Paint) null);
            }
        }

    }

    public int[] This(float var1, VirtualVideo var2) {
        var1 = Math.max(0.75F, Math.min(var1, 1.3333334F));
        VideoThumbNailAlterView.this.darkness = var2;
        VideoThumbNailAlterView.this.From = VideoThumbNailAlterView.this.getHeight();
        if (VideoThumbNailAlterView.this.From == 0) {
            VideoThumbNailAlterView.this.From = VideoThumbNailAlterView.this.getResources().getDimensionPixelSize(dimen.preview_rangseekbarplus_height);
        }

        int var3 = switchh.This(VideoThumbNailAlterView.this.darkness.getDuration());
        if (var3 < 5000) {
            VideoThumbNailAlterView.this.Though = 2;
        } else if (var3 < 10000) {
            VideoThumbNailAlterView.this.Though = 8;
        } else if (var3 < 60000) {
            VideoThumbNailAlterView.this.Though = var3 / 2000;
        } else {
            VideoThumbNailAlterView.this.Though = 40;
        }

        VideoThumbNailAlterView.this.I = var3;
        VideoThumbNailAlterView.this.mine = (int) ((float) VideoThumbNailAlterView.this.From * var1);
        VideoThumbNailAlterView.this.Though = VideoThumbNailAlterView.this.getWidth() / VideoThumbNailAlterView.this.mine + 1;
        VideoThumbNailAlterView.this.The[0] = VideoThumbNailAlterView.this.mine * VideoThumbNailAlterView.this.Though;
        VideoThumbNailAlterView.this.thiss = VideoThumbNailAlterView.this.I / VideoThumbNailAlterView.this.Though;
        if (VideoThumbNailAlterView.this.I % VideoThumbNailAlterView.this.thiss != 0) {
            VideoThumbNailAlterView.this.acknowledge = (int) ((double) VideoThumbNailAlterView.this.thiss * ((double) VideoThumbNailAlterView.this.Though - 0.1D));
            VideoThumbNailAlterView.this.The[0] += VideoThumbNailAlterView.this.mine / 2;
        }

        VideoThumbNailAlterView.this.The[1] = VideoThumbNailAlterView.this.From;
        return VideoThumbNailAlterView.this.The;
    }

    private void This(Context var1) {
        VideoThumbNailAlterView.this.V = new HashMap();
    }

    private ExecutorService of() {
        if (VideoThumbNailAlterView.this.i == null) {
            Class var1 = ExecutorService.class;
            synchronized (ExecutorService.class) {
                if (VideoThumbNailAlterView.this.i == null) {
                    VideoThumbNailAlterView.this.i = Executors.newFixedThreadPool(4);
                }
            }
        }

        return VideoThumbNailAlterView.this.i;
    }

    private void This(Integer var1, Rect var2, Rect var3, boolean var4, boolean var5, Bitmap var6) {
        shortt var7 = new shortt(var1, var2, var3, var4, var5);
        var7.acknowledge = var6;
        VideoThumbNailAlterView.this.V.put(var1, var7);
    }

    public Bitmap This(Integer var1) {
        shortt var2 = (shortt) VideoThumbNailAlterView.this.V.get(var1);
        return null != var2 ? var2.acknowledge : null;
    }

    public void This() {
        Rect var1 = new Rect(0, 0, VideoThumbNailAlterView.this.mine, VideoThumbNailAlterView.this.From);
        Rect var2 = new Rect(0, 0, VideoThumbNailAlterView.this.mine, VideoThumbNailAlterView.this.From);
        int var3 = VideoThumbNailAlterView.this.thiss / 2;
        VideoThumbNailAlterView.this.This(var3, var2, new Rect(var1), true, false);

        int var4;
        for (var4 = 1; var4 < VideoThumbNailAlterView.this.Though - 1; ++var4) {
            var1 = new Rect(var1.right, var1.top, var1.right + VideoThumbNailAlterView.this.mine, var1.bottom);
            var3 += VideoThumbNailAlterView.this.thiss;
            VideoThumbNailAlterView.this.This(var3, var2, var1, false, false);
        }

        if (VideoThumbNailAlterView.this.acknowledge > 0) {
            var3 += VideoThumbNailAlterView.this.thiss;
            var1 = new Rect(var1.right, var1.top, var1.right + VideoThumbNailAlterView.this.mine, var1.bottom);
            VideoThumbNailAlterView.this.This(var3, var2, var1, false, false);
            var4 = VideoThumbNailAlterView.this.mine / 2;
            var2 = new Rect(0, 0, var4, VideoThumbNailAlterView.this.From);
            var1 = new Rect(VideoThumbNailAlterView.this.The[0] - var4, var1.top, VideoThumbNailAlterView.this.The[0], var1.bottom);
            VideoThumbNailAlterView.this.This(VideoThumbNailAlterView.this.acknowledge, var2, var1, false, true);
        } else {
            var1 = new Rect(var1.right, var1.top, var1.right + VideoThumbNailAlterView.this.mine, var1.bottom);
            VideoThumbNailAlterView.this.This(VideoThumbNailAlterView.this.I - VideoThumbNailAlterView.this.thiss / 2, var2, var1, false, true);
        }

    }

    private void This(final int var1, final Rect var2, final Rect var3, final boolean var4, final boolean var5) {
        Bitmap var6 = VideoThumbNailAlterView.this.This(var1);
        if (var6 != null) {
            VideoThumbNailAlterView.this.Tempest.sendEmptyMessage(10);
        } else if (VideoThumbNailAlterView.this.V.get(var1) == null) {
            VideoThumbNailAlterView.this.This(var1, var2, var3, var4, var5, var6);
            VideoThumbNailAlterView.this.of().execute(new Runnable() {
                public void run() {
                    Bitmap var1x = Bitmap.createBitmap(VideoThumbNailAlterView.this.mine, VideoThumbNailAlterView.this.From, Config.ARGB_8888);
                    if (null != VideoThumbNailAlterView.this.darkness && VideoThumbNailAlterView.this.darkness.getSnapshot(VideoThumbNailAlterView.this.getContext(), switchh.This(var1), var1x)) {
                        VideoThumbNailAlterView.this.This(var1, var2, var3, var4, var5, var1x);
                        VideoThumbNailAlterView.this.Tempest.sendEmptyMessage(10);
                    } else {
                        var1x.recycle();
                    }

                }
            });
        }

    }

    public void thing() {
        if (null != VideoThumbNailAlterView.this.darkness) {
            VideoThumbNailAlterView.this.darkness.release();
            VideoThumbNailAlterView.this.darkness = null;
        }

        Iterator var1 = VideoThumbNailAlterView.this.V.entrySet().iterator();

        while (var1.hasNext()) {
            Entry var2 = (Entry) var1.next();
            shortt var3 = (shortt) var2.getValue();
            if (null != var3) {
                var3.This();
            }
        }

        VideoThumbNailAlterView.this.V.clear();
        VideoThumbNailAlterView.this.invalidate();
    }
}
