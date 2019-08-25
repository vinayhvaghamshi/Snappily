package com.rd.veuisdk.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Bitmap.Config;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.models.EffectType;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.dimen;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.model.forr;
import com.rd.veuisdk.model.shortt;
import com.rd.veuisdk.model.throww;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class VideoThumbNailView2 extends View {
    private  String This;
    private forr thing;
    private ArrayList<forr> of;
    private throww darkness;
    private Paint I;
    private Paint acknowledge;
    private Paint mine;
    private Rect From;
    private Rect The;
    private Rect Tempest;
    private Rect V;
    private int i;
    private boolean Though;
    private VideoThumbNailView2.doo thiss;
    private Drawable be;
    private Drawable madness;
    private Drawable yet;
    private Drawable there;
    private int is;
    private int method;
    private int in;
    private int t;
    private int Hamlet;
    private int II;
    private int ii;
    private PorterDuffXfermode What;
    private Resources s;
    private VirtualVideo a;
    private float name;
    private float That;
    private int which;
    private int[] we;
    private int call;
    private int rose;
    private  int By;
    private  Handler any;
    private HashMap<Integer, shortt> other;
    private ExecutorService word;
    private int would;
    private float smell;
    private Rect as;
    private boolean sweet;
    private  int Romeo;
    private  int and;
    private boolean Juliet;
    private int b;
    private float c;
    private float d;
    private Bitmap e;

    public VideoThumbNailView2(Context var1, AttributeSet var2) {
        this(var1, var2, 0);
    }

    @SuppressLint("HandlerLeak")
    public VideoThumbNailView2(Context var1, AttributeSet var2, int var3) {
        super(var1, var2, var3);
        VideoThumbNailView2.this.This = "VideoThumbNailView2";
        VideoThumbNailView2.this.of = new ArrayList();
        VideoThumbNailView2.this.From = new Rect();
        VideoThumbNailView2.this.The = new Rect();
        VideoThumbNailView2.this.Tempest = new Rect();
        VideoThumbNailView2.this.V = new Rect();
        VideoThumbNailView2.this.Though = false;
        VideoThumbNailView2.this.we = new int[2];
        VideoThumbNailView2.this.call = 90;
        VideoThumbNailView2.this.rose = 160;
        VideoThumbNailView2.this.By = 10;
        VideoThumbNailView2.this.any = new Handler() {
            public void handleMessage(Message var1) {
                switch(var1.what) {
                    case 10:
                        VideoThumbNailView2.this.invalidate();
                    default:
                }
            }
        };
        VideoThumbNailView2.this.word = null;
        VideoThumbNailView2.this.would = 40;
        VideoThumbNailView2.this.smell = 0.0F;
        VideoThumbNailView2.this.as = new Rect();
        VideoThumbNailView2.this.sweet = false;
        VideoThumbNailView2.this.Romeo = 1;
        VideoThumbNailView2.this.and = 2;
        VideoThumbNailView2.this.Juliet = false;
        VideoThumbNailView2.this.b = 0;
        VideoThumbNailView2.this.I = new Paint(1);
        VideoThumbNailView2.this.acknowledge = new Paint(1);
        VideoThumbNailView2.this.s = VideoThumbNailView2.this.getResources();
        VideoThumbNailView2.this.I.setColor(var1.getResources().getColor(color.color_thumbnail_position_rect));
        VideoThumbNailView2.this.be = VideoThumbNailView2.this.s.getDrawable(drawable.effect_time_handle);
        VideoThumbNailView2.this.madness = VideoThumbNailView2.this.s.getDrawable(drawable.thumb_seekbar_handle_n);
        VideoThumbNailView2.this.yet = VideoThumbNailView2.this.s.getDrawable(drawable.btn_reverse_left_n);
        VideoThumbNailView2.this.there = VideoThumbNailView2.this.s.getDrawable(drawable.btn_reverse_right_n);
        VideoThumbNailView2.this.is = VideoThumbNailView2.this.be.getIntrinsicWidth();
        VideoThumbNailView2.this.method = VideoThumbNailView2.this.be.getIntrinsicHeight();
        VideoThumbNailView2.this.Hamlet = VideoThumbNailView2.this.madness.getIntrinsicWidth();
        VideoThumbNailView2.this.II = VideoThumbNailView2.this.madness.getIntrinsicHeight();
        VideoThumbNailView2.this.in = VideoThumbNailView2.this.yet.getIntrinsicWidth();
        VideoThumbNailView2.this.t = VideoThumbNailView2.this.yet.getIntrinsicHeight();
        VideoThumbNailView2.this.What = new PorterDuffXfermode(Mode.SRC);
        VideoThumbNailView2.this.mine = new Paint();
        VideoThumbNailView2.this.mine.setAntiAlias(true);
        VideoThumbNailView2.this.mine.setColor(0);
        VideoThumbNailView2.this.mine.setXfermode(new PorterDuffXfermode(Mode.SRC_OUT));
        VideoThumbNailView2.this.setWillNotDraw(false);
        VideoThumbNailView2.this.This(var1);
    }

    public int[] This(VirtualVideo var1, int var2, int var3, float var4) {
        VideoThumbNailView2.this.a = var1;
        VideoThumbNailView2.this.call = VideoThumbNailView2.this.getResources().getDimensionPixelSize(dimen.thumbnail_width);
        VideoThumbNailView2.this.rose = VideoThumbNailView2.this.getResources().getDimensionPixelSize(dimen.thumbnail_height);
        VideoThumbNailView2.this.which = var3;
        var2 -= var3 * 2;
        VideoThumbNailView2.this.name = var4;
        VideoThumbNailView2.this.would = var2 / VideoThumbNailView2.this.call + 1;
        VideoThumbNailView2.this.we[0] = VideoThumbNailView2.this.call * VideoThumbNailView2.this.would;
        VideoThumbNailView2.this.smell = VideoThumbNailView2.this.name / (float)VideoThumbNailView2.this.would;
        if (VideoThumbNailView2.this.we[0] > var2) {
            VideoThumbNailView2.this.we[0] = var2;
        }

        VideoThumbNailView2.this.i = VideoThumbNailView2.this.we[0] - VideoThumbNailView2.this.Hamlet;
        VideoThumbNailView2.this.we[1] = VideoThumbNailView2.this.rose;
        if (VideoThumbNailView2.this.II > VideoThumbNailView2.this.we[1]) {
            VideoThumbNailView2.this.ii = (VideoThumbNailView2.this.II - VideoThumbNailView2.this.we[1]) / 2;
        }

        return VideoThumbNailView2.this.we;
    }

    private void This(Context var1) {
        VideoThumbNailView2.this.other = new HashMap();
    }

    private ExecutorService darkness() {
        if (VideoThumbNailView2.this.word == null) {
            Class var1 = ExecutorService.class;
            synchronized(ExecutorService.class) {
                if (VideoThumbNailView2.this.word == null) {
                    VideoThumbNailView2.this.word = Executors.newSingleThreadExecutor();
                }
            }
        }

        return VideoThumbNailView2.this.word;
    }

    private void This(Integer var1, Rect var2, Rect var3, boolean var4, boolean var5, Bitmap var6) {
        shortt var7 = new shortt(var1, var2, var3, var4, var5);
        var7.acknowledge = var6;
        VideoThumbNailView2.this.other.put(var1, var7);
    }

    public Bitmap This(Integer var1) {
        shortt var2 = (shortt)VideoThumbNailView2.this.other.get(var1);
        return null != var2 ? var2.acknowledge : null;
    }

    public void This() {
        Rect var1 = new Rect(0, 0, VideoThumbNailView2.this.call, VideoThumbNailView2.this.rose);
        Rect var2 = new Rect(0, 0, VideoThumbNailView2.this.call, VideoThumbNailView2.this.rose);
        int var3 = (int)(VideoThumbNailView2.this.smell * 1000.0F / 2.0F);
        VideoThumbNailView2.this.This(var3, var2, new Rect(var1), true, false);

        for(int var4 = 1; var4 < VideoThumbNailView2.this.would; ++var4) {
            var1 = new Rect(var1.right, var1.top, var1.right + VideoThumbNailView2.this.call, var1.bottom);
            var3 = (int)((float)var3 + VideoThumbNailView2.this.smell * 1000.0F);
            VideoThumbNailView2.this.This(var3, var2, var1, false, false);
        }

    }

    private void This(final int var1, final Rect var2, final Rect var3, final boolean var4, final boolean var5) {
        Bitmap var6 = VideoThumbNailView2.this.This((Integer) var1);
        if (var6 != null) {
            VideoThumbNailView2.this.any.sendEmptyMessage(10);
        } else if (VideoThumbNailView2.this.other.get(var1) == null) {
            VideoThumbNailView2.this.This(var1, var2, var3, var4, var5, var6);
            VideoThumbNailView2.this.darkness().execute(new Runnable() {
                public void run() {
                    Bitmap var1x = Bitmap.createBitmap(VideoThumbNailView2.this.call, VideoThumbNailView2.this.rose, Config.ARGB_8888);
                    if (null != VideoThumbNailView2.this.a && VideoThumbNailView2.this.a.getSnapshot(VideoThumbNailView2.this.getContext(), (float)var1 / 1000.0F, var1x)) {
                        VideoThumbNailView2.this.This(var1, var2, var3, var4, var5, var1x);
                        VideoThumbNailView2.this.any.sendEmptyMessage(10);
                    } else {
                        var1x.recycle();
                    }

                }
            });
        }

    }

    public void This(float var1) {
        VideoThumbNailView2.this.That = var1;
        int var2 = (int)((float)VideoThumbNailView2.this.i * (VideoThumbNailView2.this.That / VideoThumbNailView2.this.name));
        int var3 = (int)((float)VideoThumbNailView2.this.we[0] * (VideoThumbNailView2.this.That / VideoThumbNailView2.this.name));
        VideoThumbNailView2.this.From.set(var2, 0 - VideoThumbNailView2.this.ii, var2 + VideoThumbNailView2.this.Hamlet, VideoThumbNailView2.this.rose + VideoThumbNailView2.this.ii);
        if (VideoThumbNailView2.this.thing != null) {
            Rect var4 = VideoThumbNailView2.this.thing.darkness();
            var4.right = var3;
        }

        if (VideoThumbNailView2.this.sweet) {
            VideoThumbNailView2.this.as.right = var2;
        }

        VideoThumbNailView2.this.invalidate();
    }

    public void thing(float var1) {
        int var2 = (int)((float)VideoThumbNailView2.this.i * (var1 / VideoThumbNailView2.this.name));
        VideoThumbNailView2.this.as.set(var2, 0 - VideoThumbNailView2.this.ii, var2 + VideoThumbNailView2.this.Hamlet, VideoThumbNailView2.this.rose + VideoThumbNailView2.this.ii);
        VideoThumbNailView2.this.sweet = true;
    }

    public void of(float var1) {
        VideoThumbNailView2.this.sweet = false;
        VideoThumbNailView2.this.as.right = (int)((float)VideoThumbNailView2.this.i * (var1 / VideoThumbNailView2.this.name));
        VideoThumbNailView2.this.invalidate();
    }

    public float This(int var1) {
        byte var2 = 0;
        int var3 = VideoThumbNailView2.this.getWidth() - VideoThumbNailView2.this.Hamlet;
        if (var1 < var2) {
            var1 = var2;
        }

        if (var1 > var3) {
            var1 = var3;
        }

        return (float)(((double)var1 + 0.0D) / ((double)VideoThumbNailView2.this.i + 0.0D) * (double)VideoThumbNailView2.this.name);
    }

    public float thing() {
        return VideoThumbNailView2.this.That;
    }

    public void This(forr var1) {
        int var2 = (int)((double)VideoThumbNailView2.this.we[0] * ((0.0D + (double)var1.I()) / (0.0D + (double)VideoThumbNailView2.this.name)));
        int var3 = (int)((double)VideoThumbNailView2.this.we[0] * ((0.0D + (double)var1.acknowledge()) / (0.0D + (double)VideoThumbNailView2.this.name)));
        var1.This(var2, 0, var3, VideoThumbNailView2.this.we[1]);
    }

    public void This(float var1, forr var2) {
        int var3 = (int)((double)VideoThumbNailView2.this.we[0] * ((0.0D + (double)var1) / (0.0D + (double)VideoThumbNailView2.this.name)));
        VideoThumbNailView2.this.thing = var2;
        VideoThumbNailView2.this.thing.This(var1);
        VideoThumbNailView2.this.thing.This(var3, VideoThumbNailView2.this.getTop(), var3, VideoThumbNailView2.this.getBottom());
    }

    public float darkness(float var1) {
        int var2 = (int)((double)VideoThumbNailView2.this.we[0] * ((0.0D + (double)var1) / (0.0D + (double)VideoThumbNailView2.this.name)));
        float var3 = 0.0F;
        if (VideoThumbNailView2.this.thing != null) {
            VideoThumbNailView2.this.thing.thing(var1);
            Rect var4 = VideoThumbNailView2.this.thing.darkness();
            var4.right = var2;
            var3 = VideoThumbNailView2.this.thing.I();
            VideoThumbNailView2.this.thing = null;
        }

        VideoThumbNailView2.this.invalidate();
        return var3;
    }

    public void This(float var1, float var2) {
        int var3 = (int)((double)VideoThumbNailView2.this.we[0] * ((0.0D + (double)var1) / (0.0D + (double)VideoThumbNailView2.this.name)));
        int var4 = (int)((double)VideoThumbNailView2.this.we[0] * ((0.0D + (double)var2) / (0.0D + (double)VideoThumbNailView2.this.name)));
        int var5 = var4 - var3;
        if (VideoThumbNailView2.this.darkness.This() == EffectType.REVERSE) {
            VideoThumbNailView2.this.Tempest.left = var3;
            VideoThumbNailView2.this.Tempest.top = VideoThumbNailView2.this.we[1] / 2 - VideoThumbNailView2.this.t / 2;
            VideoThumbNailView2.this.Tempest.right = var3 + VideoThumbNailView2.this.in;
            VideoThumbNailView2.this.Tempest.bottom = VideoThumbNailView2.this.we[1] / 2 + VideoThumbNailView2.this.t / 2;
            VideoThumbNailView2.this.V.left = var4 - VideoThumbNailView2.this.in;
            VideoThumbNailView2.this.V.top = VideoThumbNailView2.this.Tempest.top;
            VideoThumbNailView2.this.V.right = var4;
            VideoThumbNailView2.this.V.bottom = VideoThumbNailView2.this.Tempest.bottom;
        } else {
            VideoThumbNailView2.this.The.left = var3 + var5 / 2 - VideoThumbNailView2.this.is / 2;
            VideoThumbNailView2.this.The.top = VideoThumbNailView2.this.we[1] / 2 - VideoThumbNailView2.this.method / 2;
            VideoThumbNailView2.this.The.right = var3 + var5 / 2 + VideoThumbNailView2.this.is / 2;
            VideoThumbNailView2.this.The.bottom = VideoThumbNailView2.this.we[1] / 2 + VideoThumbNailView2.this.method / 2;
        }

        VideoThumbNailView2.this.darkness.This(var1);
        VideoThumbNailView2.this.darkness.thing(var2);
        VideoThumbNailView2.this.darkness.This(var3, 0, var4, VideoThumbNailView2.this.we[1]);
        VideoThumbNailView2.this.invalidate();
    }

    public void I(float var1) {
        if (VideoThumbNailView2.this.darkness != null) {
            if (VideoThumbNailView2.this.darkness.This() == EffectType.NONE) {
                VideoThumbNailView2.this.darkness.This(0, 0, 0, 0);
                VideoThumbNailView2.this.The.set(0, 0, 0, 0);
                VideoThumbNailView2.this.Tempest.set(0, 0, 0, 0);
                VideoThumbNailView2.this.V.set(0, 0, 0, 0);
                VideoThumbNailView2.this.invalidate();
            } else {
                int var2 = VideoThumbNailView2.this.we[0] / 5;
                int var3 = (int)((double)VideoThumbNailView2.this.i * ((0.0D + (double)var1) / (0.0D + (double)VideoThumbNailView2.this.name)) - (double)(var2 / 2));
                int var4 = var3 + var2;
                if (var3 < 0) {
                    var3 = 0;
                    var4 = var3 + var2;
                }

                if (var4 > VideoThumbNailView2.this.we[0]) {
                    var4 = VideoThumbNailView2.this.we[0];
                    var3 = var4 - var2;
                }

                VideoThumbNailView2.this.The.left = var3 + var2 / 2 - VideoThumbNailView2.this.is / 2;
                VideoThumbNailView2.this.The.top = VideoThumbNailView2.this.we[1] / 2 - VideoThumbNailView2.this.method / 2;
                VideoThumbNailView2.this.The.right = var3 + var2 / 2 + VideoThumbNailView2.this.is / 2;
                VideoThumbNailView2.this.The.bottom = VideoThumbNailView2.this.we[1] / 2 + VideoThumbNailView2.this.method / 2;
                VideoThumbNailView2.this.darkness.This(var3, 0, var4, VideoThumbNailView2.this.we[1]);
                float var5 = VideoThumbNailView2.this.This(var3);
                float var6 = VideoThumbNailView2.this.This(var4);
                VideoThumbNailView2.this.darkness.This(var5);
                VideoThumbNailView2.this.darkness.thing(var6);
                VideoThumbNailView2.this.invalidate();
            }
        }
    }

    private void acknowledge(float var1) {
        int var2 = VideoThumbNailView2.this.darkness.of().left;
        int var3 = VideoThumbNailView2.this.darkness.of().right;
        if (VideoThumbNailView2.this.b == 1) {
            var2 = (int)((double)VideoThumbNailView2.this.we[0] * ((0.0D + (double)var1) / (0.0D + (double)VideoThumbNailView2.this.name)));
            if (var2 < 0) {
                var2 = 0;
            }

            if (var2 > VideoThumbNailView2.this.V.left - VideoThumbNailView2.this.in) {
                var2 = VideoThumbNailView2.this.V.left - VideoThumbNailView2.this.in;
            }

            VideoThumbNailView2.this.Tempest.left = var2;
            VideoThumbNailView2.this.Tempest.right = var2 + VideoThumbNailView2.this.in;
        } else {
            var3 = (int)((double)VideoThumbNailView2.this.we[0] * ((0.0D + (double)var1) / (0.0D + (double)VideoThumbNailView2.this.name)));
            if (var3 > VideoThumbNailView2.this.we[0]) {
                var3 = VideoThumbNailView2.this.we[0];
            }

            if (var3 < VideoThumbNailView2.this.Tempest.right + VideoThumbNailView2.this.in) {
                var3 = VideoThumbNailView2.this.Tempest.right + VideoThumbNailView2.this.in;
            }

            VideoThumbNailView2.this.V.left = var3 - VideoThumbNailView2.this.in;
            VideoThumbNailView2.this.V.right = var3;
        }

        VideoThumbNailView2.this.darkness.This(var2, 0, var3, VideoThumbNailView2.this.we[1]);
        VideoThumbNailView2.this.darkness.This(VideoThumbNailView2.this.This(var2));
        VideoThumbNailView2.this.darkness.thing(VideoThumbNailView2.this.This(var3));
        VideoThumbNailView2.this.invalidate();
    }

    public boolean onTouchEvent(MotionEvent var1) {
        int var2 = var1.getAction();
        float var3 = var1.getX();
        float var4 = var1.getY();
        float var5 = VideoThumbNailView2.this.This((int)var3);
        if (var2 == 0) {
            VideoThumbNailView2.this.c = var3;
            VideoThumbNailView2.this.d = var4;
            if (VideoThumbNailView2.this.darkness.This() == EffectType.REVERSE) {
                VideoThumbNailView2.this.b = VideoThumbNailView2.this.thing((int)var3, (int)var4);
                if (VideoThumbNailView2.this.b != 0) {
                    return true;
                }
            } else if (VideoThumbNailView2.this.This((int)var3, (int)var4)) {
                VideoThumbNailView2.this.Juliet = true;
                return true;
            }

            VideoThumbNailView2.this.thiss.This(var5);
            VideoThumbNailView2.this.This(var5);
            return true;
        } else {
            if (var2 == 2) {
                if (VideoThumbNailView2.this.b != 0) {
                    VideoThumbNailView2.this.acknowledge(var5);
                    return true;
                }

                if (VideoThumbNailView2.this.Juliet) {
                    VideoThumbNailView2.this.I(var5);
                    return true;
                }

                VideoThumbNailView2.this.thiss.This(var5);
                VideoThumbNailView2.this.This(var5);
            } else if (var2 == 1) {
                if (VideoThumbNailView2.this.Juliet || VideoThumbNailView2.this.b != 0) {
                    VideoThumbNailView2.this.thiss.This();
                }

                VideoThumbNailView2.this.I();
                VideoThumbNailView2.this.Juliet = false;
            }

            return super.onTouchEvent(var1);
        }
    }

    public void This(ArrayList<forr> var1) {
        VideoThumbNailView2.this.of = var1;
    }

    public void thing(ArrayList<forr> var1) {
        VideoThumbNailView2.this.This(var1);
        VideoThumbNailView2.this.invalidate();
    }

    public void This(throww var1) {
        VideoThumbNailView2.this.darkness = var1;
    }

    public boolean This(int var1, int var2) {
        return var1 >= VideoThumbNailView2.this.The.left && var1 <= VideoThumbNailView2.this.The.right;
    }

    private int thing(int var1, int var2) {
        if (var1 >= VideoThumbNailView2.this.Tempest.left && var1 <= VideoThumbNailView2.this.Tempest.right) {
            VideoThumbNailView2.this.yet = VideoThumbNailView2.this.s.getDrawable(drawable.btn_reverse_left_p);
            return 1;
        } else if (var1 >= VideoThumbNailView2.this.V.left && var1 <= VideoThumbNailView2.this.V.right) {
            VideoThumbNailView2.this.there = VideoThumbNailView2.this.s.getDrawable(drawable.btn_reverse_right_p);
            return 2;
        } else {
            return 0;
        }
    }

    private void I() {
        VideoThumbNailView2.this.yet = VideoThumbNailView2.this.s.getDrawable(drawable.btn_reverse_left_n);
        VideoThumbNailView2.this.there = VideoThumbNailView2.this.s.getDrawable(drawable.btn_reverse_right_n);
        VideoThumbNailView2.this.b = 0;
        VideoThumbNailView2.this.invalidate();
    }

    protected void onDraw(Canvas var1) {
        var1.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        Iterator var2 = VideoThumbNailView2.this.other.entrySet().iterator();

        while(true) {
            while(var2.hasNext()) {
                Entry var3 = (Entry)var2.next();
                shortt var4 = (shortt)var3.getValue();
                if (var4 != null && var4.acknowledge != null && !var4.acknowledge.isRecycled()) {
                    var1.drawBitmap(var4.acknowledge, (Rect)null, var4.of, (Paint)null);
                    if (VideoThumbNailView2.this.e == null) {
                        VideoThumbNailView2.this.e = var4.acknowledge;
                    }
                } else if (VideoThumbNailView2.this.e != null && !VideoThumbNailView2.this.e.isRecycled()) {
                    var1.drawBitmap(VideoThumbNailView2.this.e, (Rect)null, var4.of, (Paint)null);
                }
            }

            @SuppressLint("WrongConstant") int var5 = var1.saveLayer(0.0F, (float)VideoThumbNailView2.this.getTop(), (float)VideoThumbNailView2.this.we[0], (float)VideoThumbNailView2.this.getBottom(), (Paint)null, 31);
            var1.drawColor(0);
            if (VideoThumbNailView2.this.Though) {
                VideoThumbNailView2.this.acknowledge.setColor(VideoThumbNailView2.this.darkness.thing());
                var1.drawRect(VideoThumbNailView2.this.darkness.of(), VideoThumbNailView2.this.acknowledge);
                if (VideoThumbNailView2.this.darkness.This() == EffectType.REVERSE) {
                    VideoThumbNailView2.this.yet.setBounds(VideoThumbNailView2.this.Tempest);
                    VideoThumbNailView2.this.yet.draw(var1);
                    VideoThumbNailView2.this.there.setBounds(VideoThumbNailView2.this.V);
                    VideoThumbNailView2.this.there.draw(var1);
                } else if (VideoThumbNailView2.this.darkness.This() != EffectType.NONE) {
                    VideoThumbNailView2.this.be.setBounds(VideoThumbNailView2.this.The);
                    VideoThumbNailView2.this.be.draw(var1);
                }
            } else {
                Iterator var6 = VideoThumbNailView2.this.of.iterator();

                while(var6.hasNext()) {
                    forr var7 = (forr)var6.next();
                    VideoThumbNailView2.this.acknowledge.setColor(var7.thing());
                    VideoThumbNailView2.this.acknowledge.setXfermode(VideoThumbNailView2.this.What);
                    var1.drawRect(var7.darkness(), VideoThumbNailView2.this.acknowledge);
                }
            }

            if (VideoThumbNailView2.this.sweet) {
                var1.drawRect(VideoThumbNailView2.this.as, VideoThumbNailView2.this.mine);
            }

            var1.restoreToCount(var5);
            VideoThumbNailView2.this.madness.setBounds(VideoThumbNailView2.this.From);
            VideoThumbNailView2.this.madness.draw(var1);
            super.onDraw(var1);
            return;
        }
    }

    public void This(boolean var1) {
        VideoThumbNailView2.this.Though = var1;
        VideoThumbNailView2.this.invalidate();
    }

    public void This(VideoThumbNailView2.doo var1) {
        VideoThumbNailView2.this.thiss = var1;
    }

    public void of() {
        if (null != VideoThumbNailView2.this.a) {
            VideoThumbNailView2.this.a.release();
            VideoThumbNailView2.this.a = null;
        }

        Iterator var1 = VideoThumbNailView2.this.other.entrySet().iterator();

        while(var1.hasNext()) {
            Entry var2 = (Entry)var1.next();
            shortt var3 = (shortt)var2.getValue();
            if (null != var3) {
                var3.This();
            }
        }

        if (VideoThumbNailView2.this.e != null) {
            VideoThumbNailView2.this.e.recycle();
            VideoThumbNailView2.this.e = null;
        }

        VideoThumbNailView2.this.other.clear();
        VideoThumbNailView2.this.invalidate();
    }

    public interface doo {
        void This(float var1);

        void This();
    }
}
