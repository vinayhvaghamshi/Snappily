package com.rd.veuisdk.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Bitmap.Config;
import android.graphics.Paint.Style;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;

import com.rd.vecore.VirtualVideo;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.Scene;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.dimen;
import com.rd.veuisdk.model.classs;
import com.rd.veuisdk.model.constt;
import com.rd.veuisdk.model.finall;
import com.rd.veuisdk.model.shortt;
import com.rd.veuisdk.utils.staticc;
import com.rd.veuisdk.utils.switchh;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class VideoThumbNailView extends View {
    private String This;
    private int thing;
    private int of;
    private int darkness;
    private boolean I;
    private int acknowledge;
    private Paint mine;
    private ArrayList<classs> From;
    private ArrayList<constt> The;
    private Paint Tempest;
    private constt V;
    private Rect i;
    private VirtualVideo Though;
    private int thiss;
    private MediaObject be;
    private int madness;
    private int[] yet;
    private int there;
    private int is;
    private Handler method;
    private HashMap<Integer, shortt> in;
    private ExecutorService t;
    private int Hamlet;
    private int II;

    @SuppressLint("HandlerLeak")
    public VideoThumbNailView(Context var1, AttributeSet var2, int var3) {
        super(var1, var2, var3);
        VideoThumbNailView.this.This = "VideoThumbNailView";
        VideoThumbNailView.this.thing = 40;
        VideoThumbNailView.this.of = 10;
        VideoThumbNailView.this.darkness = 2;
        VideoThumbNailView.this.I = false;
        VideoThumbNailView.this.mine = new Paint();
        VideoThumbNailView.this.From = new ArrayList();
        VideoThumbNailView.this.The = new ArrayList();
        VideoThumbNailView.this.Tempest = new Paint();
        VideoThumbNailView.this.i = new Rect();
        VideoThumbNailView.this.madness = -1;
        VideoThumbNailView.this.yet = new int[2];
        VideoThumbNailView.this.there = staticc.This;
        VideoThumbNailView.this.is = staticc.thing;
        VideoThumbNailView.this.method = new Handler() {
            public void handleMessage(Message var1) {
                switch (var1.what) {
                    case 10:
                        if (!VideoThumbNailView.this.I) {
                            VideoThumbNailView.this.invalidate();
                        }
                    default:
                }
            }
        };
        VideoThumbNailView.this.t = null;
        VideoThumbNailView.this.Hamlet = 40;
        VideoThumbNailView.this.II = 0;
        VideoThumbNailView.this.Tempest.setColor(VideoThumbNailView.this.getResources().getColor(color.white));
        VideoThumbNailView.this.Tempest.setStyle(Style.STROKE);
        VideoThumbNailView.this.Tempest.setAntiAlias(true);
        VideoThumbNailView.this.mine.setStyle(Style.FILL);
        VideoThumbNailView.this.mine.setAntiAlias(true);
        VideoThumbNailView.this.mine.setColor(VideoThumbNailView.this.getResources().getColor(color.trim_point_color));
        VideoThumbNailView.this.acknowledge = VideoThumbNailView.this.getResources().getDimensionPixelSize(dimen.point_width);
        VideoThumbNailView.this.This(var1);
    }

    public VideoThumbNailView(Context var1, AttributeSet var2) {
        this(var1, var2, 0);
    }

    public ArrayList<constt> This() {
        return VideoThumbNailView.this.The;
    }

    public void This(constt var1) {
        VideoThumbNailView.this.The.remove(var1);
        int var2 = var1.I().width() + 40;
        int var3 = VideoThumbNailView.this.The.size();

        int var4;
        int var6;
        for (var4 = 0; var4 < var3; ++var4) {
            constt var5 = (constt) VideoThumbNailView.this.The.get(var4);
            if (var5.This() >= var1.darkness()) {
                var5.I().offset(-var2, 0);
                var6 = var5.mine().size();

                for (int var7 = 0; var7 < var6; ++var7) {
                    ((finall) var5.mine().get(var7)).of.offset(-var2, 0);
                }

                var5.of(var5.This() - var1.acknowledge());
                var5.darkness(var5.darkness() - var1.acknowledge());
            }
        }

        var3 = var1.mine().size();

        for (var4 = 0; var4 < var3; ++var4) {
            finall var8 = (finall) var1.mine().get(var4);
            if (null != var8 && !var8.darkness && !var8.I) {
                shortt var11 = (shortt) VideoThumbNailView.this.in.remove(var8);
                if (null != var11) {
                    var11.This();
                }
            }
        }

        VideoThumbNailView.this.thing((constt) null);
        var3 = VideoThumbNailView.this.From.size();

        classs var9;
        int var10;
        for (var10 = 0; var10 < var3; ++var10) {
            var9 = (classs) VideoThumbNailView.this.From.get(var10);
            if (var1.This() <= var9.This() && var9.This() < var1.darkness()) {
                VideoThumbNailView.this.From.remove(var10);
                --var3;
            }
        }

        var10 = VideoThumbNailView.this.From.size();

        for (var6 = 0; var6 < var10; ++var6) {
            var9 = (classs) VideoThumbNailView.this.From.get(var6);
            if (var9.This() >= var1.darkness()) {
                var9.thing().offset(-var2, 0);
                var9.This(var9.This() - var1.acknowledge());
            }
        }

    }

    public void thing(constt var1) {
        VideoThumbNailView.this.V = var1;
        VideoThumbNailView.this.invalidate();
    }

    public constt thing() {
        return VideoThumbNailView.this.V;
    }

    protected void onDraw(Canvas var1) {
        super.onDraw(var1);
        VideoThumbNailView.this.I = true;
        var1.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        boolean var2 = false;
        if (null != VideoThumbNailView.this.The) {
            var2 = VideoThumbNailView.this.The.size() >= 1;
        }

        if (var2) {
            byte var4 = 1;
            Iterator var5 = VideoThumbNailView.this.The.iterator();

            constt var6;
            while (var5.hasNext()) {
                var6 = (constt) var5.next();
                if (VideoThumbNailView.this.V != var6) {
                    Rect var7 = var6.I();
                    Rect var3 = new Rect(var7.left + var4, var7.top + var4, var7.right - var4, var7.bottom - var4);
                    var1.drawRect(var3, VideoThumbNailView.this.Tempest);
                }
            }

            var5 = VideoThumbNailView.this.The.iterator();

            label93:
            while (true) {
                do {
                    if (!var5.hasNext()) {
                        break label93;
                    }

                    var6 = (constt) var5.next();
                } while (VideoThumbNailView.this.V == var6);

                ArrayList var27 = var6.mine();
                int var8 = var27.size();

                for (int var10 = 0; var10 < var8; ++var10) {
                    finall var9 = (finall) var27.get(var10);
                    Bitmap var11 = VideoThumbNailView.this.This((Integer)var9.This);
                    if (null != var11 && !var11.isRecycled()) {
                        int var12 = var9.of.left;
                        int var13 = var9.of.top + 2;
                        int var14 = var9.of.right;
                        int var15 = var9.of.bottom - 2;
                        boolean var16 = true;
                        int var17 = var9.thing.left;
                        int var18 = var9.thing.right;
                        if (var9.darkness) {
                            var16 = false;
                            var12 = var9.of.left + 2;
                            var17 += 2;
                        }

                        if (var9.I) {
                            var16 = false;
                            var14 -= 2;
                            var18 -= 2;
                        }

                        VideoThumbNailView.this.i.set(var12, var13, var14, var15);
                        if (var16) {
                            var1.drawBitmap(var11, (Rect) null, VideoThumbNailView.this.i, (Paint) null);
                        } else {
                            Rect var19 = new Rect(var17, var9.thing.top + 2, var18, var9.thing.bottom - 2);
                            var1.drawBitmap(var11, var19, VideoThumbNailView.this.i, (Paint) null);
                        }
                    }
                }
            }
        } else {
            Iterator var20 = VideoThumbNailView.this.in.entrySet().iterator();

            while (var20.hasNext()) {
                Entry var22 = (Entry) var20.next();
                shortt var24 = (shortt) var22.getValue();
                if (var24 != null && var24.acknowledge != null && !var24.acknowledge.isRecycled()) {
                    var1.drawBitmap(var24.acknowledge, (Rect) null, var24.of, (Paint) null);
                }
            }
        }

        if (null != VideoThumbNailView.this.From) {
            int var21 = VideoThumbNailView.this.From.size();
            VideoThumbNailView.this.mine.setTextSize(40.0F);

            for (int var26 = 0; var26 < var21; ++var26) {
                classs var25 = (classs) VideoThumbNailView.this.From.get(var26);
                Point var23 = ((classs) VideoThumbNailView.this.From.get(var26)).thing();
                if (null == VideoThumbNailView.this.V || VideoThumbNailView.this.V.This() > var25.This() || var25.This() > VideoThumbNailView.this.V.darkness()) {
                    var1.drawCircle((float) var23.x, (float) var23.y, (float) VideoThumbNailView.this.acknowledge, VideoThumbNailView.this.mine);
                }
            }
        }

        VideoThumbNailView.this.I = false;
    }

    public int[] This(VirtualVideo var1, Scene var2) {
        VideoThumbNailView.this.Though = var1;
        int var3 = switchh.This(VideoThumbNailView.this.Though.getDuration());
        if (var3 < 5000) {
            VideoThumbNailView.this.Hamlet = 2;
        } else if (var3 < 10000) {
            VideoThumbNailView.this.Hamlet = 8;
        } else if (var3 < 60000) {
            VideoThumbNailView.this.Hamlet = var3 / 3000;
        } else {
            VideoThumbNailView.this.Hamlet = 25;
        }

        VideoThumbNailView.this.thiss = var3;
        VideoThumbNailView.this.II = VideoThumbNailView.this.thiss / VideoThumbNailView.this.Hamlet;
        VideoThumbNailView.this.be = (MediaObject) var2.getAllMedia().get(0);
        double var4 = (double) VideoThumbNailView.this.be.getWidth() / ((double) VideoThumbNailView.this.be.getHeight() + 0.0D);
        VideoThumbNailView.this.there = (int) ((double) VideoThumbNailView.this.is * var4);
        VideoThumbNailView.this.yet[0] = VideoThumbNailView.this.there * VideoThumbNailView.this.Hamlet;
        if (VideoThumbNailView.this.thiss % VideoThumbNailView.this.II != 0) {
            VideoThumbNailView.this.madness = (int) ((double) VideoThumbNailView.this.II * ((double) VideoThumbNailView.this.Hamlet - 0.1D));
            VideoThumbNailView.this.yet[0] += VideoThumbNailView.this.there / 2;
        }

        VideoThumbNailView.this.yet[1] = VideoThumbNailView.this.is;
        return VideoThumbNailView.this.yet;
    }

    private void This(Context var1) {
        VideoThumbNailView.this.in = new HashMap();
    }

    private ExecutorService From() {
        if (VideoThumbNailView.this.t == null) {
            Class var1 = ExecutorService.class;
            synchronized (ExecutorService.class) {
                if (VideoThumbNailView.this.t == null) {
                    VideoThumbNailView.this.t = Executors.newFixedThreadPool(4);
                }
            }
        }

        return VideoThumbNailView.this.t;
    }

    private void This(Integer var1, Rect var2, Rect var3, boolean var4, boolean var5, Bitmap var6) {
        shortt var7 = new shortt(var1, var2, var3, var4, var5);
        var7.acknowledge = var6;
        VideoThumbNailView.this.in.put(var1, var7);
    }

    public Bitmap This(Integer var1) {
        shortt var2 = (shortt) VideoThumbNailView.this.in.get(var1);
        return null != var2 ? var2.acknowledge : null;
    }

    public void of() {
        Rect var1 = new Rect(0, 0, VideoThumbNailView.this.there, VideoThumbNailView.this.is);
        Rect var2 = new Rect(0, 0, VideoThumbNailView.this.there, VideoThumbNailView.this.is);
        int var3 = VideoThumbNailView.this.II / 2;
        VideoThumbNailView.this.This(var3, var2, new Rect(var1), true, false);

        int var4;
        for (var4 = 1; var4 < VideoThumbNailView.this.Hamlet - 1; ++var4) {
            var1 = new Rect(var1.right, var1.top, var1.right + VideoThumbNailView.this.there, var1.bottom);
            var3 += VideoThumbNailView.this.II;
            VideoThumbNailView.this.This(var3, var2, var1, false, false);
        }

        if (VideoThumbNailView.this.madness > 0) {
            var3 += VideoThumbNailView.this.II;
            var1 = new Rect(var1.right, var1.top, var1.right + VideoThumbNailView.this.there, var1.bottom);
            VideoThumbNailView.this.This(var3, var2, var1, false, false);
            var4 = VideoThumbNailView.this.there / 2;
            var2 = new Rect(0, 0, var4, VideoThumbNailView.this.is);
            var1 = new Rect(VideoThumbNailView.this.yet[0] - var4, var1.top, VideoThumbNailView.this.yet[0], var1.bottom);
            VideoThumbNailView.this.This(VideoThumbNailView.this.madness, var2, var1, false, true);
        } else {
            var1 = new Rect(var1.right, var1.top, var1.right + VideoThumbNailView.this.there, var1.bottom);
            VideoThumbNailView.this.This(VideoThumbNailView.this.thiss - VideoThumbNailView.this.II / 2, var2, var1, false, true);
        }

    }

    private void This(final int var1, final Rect var2, final Rect var3, final boolean var4, final boolean var5) {
        Bitmap var6 = VideoThumbNailView.this.This((Integer)var1);
        if (var6 != null) {
            VideoThumbNailView.this.method.sendEmptyMessage(10);
        } else if (VideoThumbNailView.this.in.get(var1) == null) {
            VideoThumbNailView.this.This(var1, var2, var3, var4, var5, var6);
            VideoThumbNailView.this.From().execute(new Runnable() {
                public void run() {
                    Bitmap var1x = Bitmap.createBitmap(VideoThumbNailView.this.there, VideoThumbNailView.this.is, Config.ARGB_8888);
                    if (null != VideoThumbNailView.this.Though && VideoThumbNailView.this.Though.getSnapshot(VideoThumbNailView.this.getContext(), switchh.This(var1), var1x)) {
                        VideoThumbNailView.this.This(var1, var2, var3, var4, var5, var1x);
                        VideoThumbNailView.this.method.sendEmptyMessage(10);
                    } else {
                        var1x.recycle();
                    }

                }
            });
        }

    }

    public void darkness() {
        if (null != VideoThumbNailView.this.Though) {
            VideoThumbNailView.this.Though.release();
            VideoThumbNailView.this.Though = null;
        }

        VideoThumbNailView.this.The.clear();
        Iterator var1 = VideoThumbNailView.this.in.entrySet().iterator();

        while (var1.hasNext()) {
            Entry var2 = (Entry) var1.next();
            shortt var3 = (shortt) var2.getValue();
            if (null != var3) {
                var3.This();
            }
        }

        VideoThumbNailView.this.in.clear();
        VideoThumbNailView.this.invalidate();
    }

    public Rect I() {
        Rect var1 = new Rect(0, 0, 0, 0);

        for (int var2 = 0; var2 < VideoThumbNailView.this.The.size(); ++var2) {
            Rect var3 = ((constt) VideoThumbNailView.this.The.get(var2)).I();
            var1 = var1.right < var3.right ? var3 : var1;
        }

        return var1;
    }

    public int acknowledge() {
        int var1 = 0;

        for (int var2 = 0; var2 < VideoThumbNailView.this.The.size(); ++var2) {
            constt var3 = (constt) VideoThumbNailView.this.The.get(var2);
            var1 += var3.darkness() - var3.This();
        }

        return var1;
    }

    public int This(int var1, constt var2) {
        return (int) ((double) var2.I().left + ((double) (var1 - var2.This()) + 0.0D) / (double) var2.acknowledge() * (double) var2.I().width());
    }

    public void This(int var1) {
        int var2 = VideoThumbNailView.this.of(var1);
        ArrayList var3 = new ArrayList();
        ArrayList var4 = new ArrayList();
        int var7;
        int var13;
        if (var2 != -1) {
            constt var5 = (constt) VideoThumbNailView.this.The.get(var2);
            ArrayList var6 = var5.mine();
            var7 = VideoThumbNailView.this.This(var1, var5);
            int var8 = var6.size();

            for (int var12 = 0; var12 < var8; ++var12) {
                finall var9 = (finall) var6.get(var12);
                if (var9.of.left <= var7) {
                    if (var7 <= var9.of.right) {
                        Rect var10 = new Rect(var9.thing.left, 0, var9.thing.left + (var7 - var9.of.left), var9.of.bottom);
                        Rect var11 = new Rect(var9.of.left, 0, var7, var9.of.bottom);
                        var3.add(new finall(var9.This, var10, var11, var9.darkness, true));
                        var10 = new Rect(var10.right, 0, var9.thing.right, var9.thing.bottom);
                        var11 = new Rect(var7 + 40, 0, var9.of.right + 40, var9.of.bottom);
                        var4.add(new finall(var9.This, var10, var11, true, var9.I));
                    } else {
                        var3.add(new finall(var9.This, var9.thing, var9.of, var9.darkness, var9.I));
                    }
                } else {
                    var9.of.offset(40, 0);
                    var4.add(new finall(var9.This, var9.thing, var9.of, var9.darkness, var9.I));
                }
            }

            ArrayList<com.rd.veuisdk.model.constt> var27 = new ArrayList();
            var27.addAll(VideoThumbNailView.this.The);
            VideoThumbNailView.this.The.clear();

            for (var13 = 0; var13 < var2; ++var13) {
                VideoThumbNailView.this.The.add(var27.get(var13));
            }

            constt var30 = new constt();
            var30.of(var5.This());
            var30.darkness(var1);
            var30.This(var5.thing());
            var30.thing((int) ((float) var5.thing() + (float) var30.acknowledge() * VideoThumbNailView.this.be.getSpeed()));
            var30.This(var3);
            var30.This(new Rect(var5.I().left, var5.I().top, var7, var5.I().bottom));
            VideoThumbNailView.this.The.add(var30);
            constt var14 = new constt();
            var14.This(var4);
            var14.of(var1);
            var14.darkness(var5.darkness());
            var14.This(var30.of());
            var14.thing(var5.of());
            var14.This(new Rect(var7 + 40, var5.I().top, var5.I().right + 40, var5.I().bottom));
            VideoThumbNailView.this.The.add(var14);
            int var15 = var27.size();

            for (int var16 = var2 + 1; var16 < var15; ++var16) {
                constt var17 = (constt) var27.get(var16);
                if (var17.thing() >= var14.of()) {
                    for (int var18 = 0; var18 < var17.mine().size(); ++var18) {
                        ((finall) var17.mine().get(var18)).of.offset(40, 0);
                    }

                    var17.I().offset(40, 0);
                }

                VideoThumbNailView.this.The.add(var17);
            }

            var27.clear();
            var8 = VideoThumbNailView.this.From.size();

            for (int var33 = 0; var33 < var8; ++var33) {
                classs var32 = (classs) VideoThumbNailView.this.From.get(var33);
                if (var32.This() > var1) {
                    var32.thing().offset(40, 0);
                }
            }
        } else {
            int var19 = (int) ((double) var1 * (((double) VideoThumbNailView.this.getWidth() + 0.0D) / (double) VideoThumbNailView.this.thiss));
            constt var20 = new constt();
            var20.of(0);
            var20.darkness(var1);
            var20.This(switchh.This(VideoThumbNailView.this.be.getTrimStart()));
            var20.thing((int) ((float) var20.thing() + (float) var20.acknowledge() * VideoThumbNailView.this.be.getSpeed()));
            var7 = var19 + 40;
            Iterator var23 = VideoThumbNailView.this.in.entrySet().iterator();

            while (var23.hasNext()) {
                Entry var25 = (Entry) var23.next();
                shortt var28 = (shortt) var25.getValue();
                if (var28.of.left <= var19) {
                    if (var19 <= var28.of.right) {
                        var13 = var19 - var28.of.left;
                        if (var13 > VideoThumbNailView.this.there) {
                            var13 = VideoThumbNailView.this.there;
                        }

                        Rect var21 = new Rect(0, 0, var13, var28.thing.bottom);
                        Rect var22 = new Rect(var28.of.left, 0, var19, var28.of.bottom);
                        var3.add(new finall(var28.This, var21, var22, var28.darkness, true));
                        var21 = new Rect(var13, 0, var28.thing.right, var28.thing.bottom);
                        var22 = new Rect(var19 + 40, 0, var28.of.right + 40, var28.of.bottom);
                        var4.add(new finall(var28.This, var21, var22, true, var28.I));
                        int var31 = var22.right;
                        if (var31 >= var7) {
                            var7 = var31;
                        }
                    } else {
                        var3.add(new finall(var28.This, var28.thing, var28.of, var28.darkness, false));
                    }
                } else {
                    var28.of.offset(40, 0);
                    var4.add(new finall(var28.This, var28.thing, var28.of, false, var28.I));
                    var13 = var28.of.right;
                    if (var13 >= var7) {
                        var7 = var13;
                    }
                }
            }

            var20.This(var3);
            var20.This(new Rect(0, 0, var19, VideoThumbNailView.this.is));
            VideoThumbNailView.this.The.add(var20);
            constt var24 = new constt();
            var24.of(var1);
            var24.darkness(VideoThumbNailView.this.thiss);
            var24.This(var20.of());
            var24.thing((int) (VideoThumbNailView.this.be.getTrimEnd() * 1000.0F));
            var24.This(new Rect(var19 + 40, 0, var7, VideoThumbNailView.this.is));
            var24.This(var4);
            VideoThumbNailView.this.The.add(var24);
            int var26 = VideoThumbNailView.this.From.size();

            for (var13 = 0; var13 < var26; ++var13) {
                classs var29 = (classs) VideoThumbNailView.this.From.get(var13);
                if (var29.This() > var1) {
                    var29.thing().offset(40, 0);
                }
            }
        }

        VideoThumbNailView.this.invalidate();
    }

    public int mine() {
        return 40;
    }

    public constt thing(int var1) {
        int var2 = VideoThumbNailView.this.of(var1);
        return var2 >= 0 && var2 < VideoThumbNailView.this.The.size() ? (constt) VideoThumbNailView.this.The.get(var2) : null;
    }

    public int of(int var1) {
        int var2 = -1;
        int var3 = VideoThumbNailView.this.The.size();

        for (int var4 = 0; var4 < var3; ++var4) {
            constt var5 = (constt) VideoThumbNailView.this.The.get(var4);
            if (var5.This() < var1 && var1 <= var5.darkness()) {
                var2 = var4;
                break;
            }
        }

        return var2;
    }

    public constt darkness(int var1) {
        constt var2 = null;
        int var3 = VideoThumbNailView.this.The.size();

        for (int var5 = 0; var5 < var3; ++var5) {
            constt var4 = (constt) VideoThumbNailView.this.The.get(var5);
            if (var4.I().left <= var1 && var1 <= var4.I().right + 5) {
                var2 = var4;
                break;
            }
        }

        return var2;
    }
}
