package com.rd.veuisdk.forrr;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;

import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.models.VisualFilterConfig;
import com.rd.vecore.models.caption.CaptionLiteObject;
import com.rd.veuisdk.elsee;
import com.rd.veuisdk.model.StickerInfo;
import com.rd.veuisdk.model.floatt;
import com.rd.veuisdk.model.intt;
import com.rd.veuisdk.model.superr;
import com.rd.veuisdk.ui.charr;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.switchh;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public class iff {
    private Context This;
    private final int thing;
    private final int of;
    private HashMap<Integer, Boolean> darkness = new HashMap();
    private static int I = 0;
    private static int acknowledge = 0;
    private ArrayList<StickerInfo> mine = new ArrayList();
    private String From = iff.class.getName();

    public iff(Context var1, ArrayList<StickerInfo> var2, int var3, int var4) {
        this.This = var1;
        this.mine = var2;
        this.thing = var3;
        this.of = var4;
    }

    private StickerInfo This(int var1) {
        StickerInfo var3 = null;
        int var4 = this.mine.size();

        for (int var5 = 0; var5 < var4; ++var5) {
            StickerInfo var2 = (StickerInfo) this.mine.get(var5);
            if (var2.V() == var1) {
                var3 = var2;
                break;
            }
        }

        return var3;
    }

    public void This(com.rd.veuisdk.forrr.doo var1) {
        ArrayList var2 = elsee.This().mine();
        int var3 = var2.size();
        if (var3 == 0) {
            var1.This();
        } else {
            boolean var6 = false;
            boolean var7 = I == this.thing && acknowledge == this.of;
            I = this.thing;
            acknowledge = this.of;

            for (int var8 = 0; var8 < var3; ++var8) {
                this.darkness.put(var8, false);
                StickerInfo var4 = (StickerInfo) var2.get(var8);
                StickerInfo var5 = this.This(var4.V());
                if (var7 && var4.equals(var5) && !var5.madness()) {
                    this.darkness.put(var8, true);
                    var6 = false;
                } else {
                    var6 = true;
                    var4.What();
                    ThreadPoolUtils.executeEx(new iff.doo(var8, var4, this.thing, this.of, var1));
                }
            }

            this.This(var1, var6);
        }

    }

    private charr This(StickerInfo var1, floatt var2, intt var3, int var4, int var5, RectF var6, Rect var7) {
        charr var8 = new charr(this.This, var1.t(), TextUtils.isEmpty(var1.method()) ? var2.acknowledge() : var1.method(), var1.thisss() == -1 ? var2.mine() : var1.thisss(), var1.Hamlet(), var1.II(), new Point(this.thing, this.of), new Point(var4, var5), var1.in(), var1.is(), var2, var3.stickerPicture);
        float var9 = (float) var8.getLeft();
        float var10 = (float) var8.getTop();
        float var11 = (float) var8.getRight();
        float var12 = (float) var8.getBottom();
        var7.set((int) (var11 - var9), (int) (var12 - var10), 0, 0);
        var6.set(var9 / (float) this.thing, var10 / (float) this.of, var11 / (float) this.thing, var12 / (float) this.of);
        return var8;
    }

    private charr This(StickerInfo var1, floatt var2, int var3, int var4, RectF var5, Rect var6, String var7, boolean var8) {
        charr var9 = new charr(this.This, var1.t(), TextUtils.isEmpty(var1.method()) ? var2.acknowledge() : var1.method(), var1.thisss() == -1 ? var2.mine() : var1.thisss(), var1.Hamlet(), var1.II(), new Point(this.thing, this.of), new Point(var3, var4), var1.in(), var1.is(), var2, var7, var8);
        float var10 = (float) var9.getLeft();
        float var11 = (float) var9.getTop();
        float var12 = (float) var9.getRight();
        float var13 = (float) var9.getBottom();
        var6.set((int) (var12 - var10), (int) (var13 - var11), 0, 0);
        var5.set(var10 / (float) this.thing, var11 / (float) this.of, var12 / (float) this.thing, var13 / (float) this.of);
        return var9;
    }

    private void This(com.rd.veuisdk.forrr.doo var1, boolean var2) {
        boolean var3 = true;
        Iterator var4 = this.darkness.entrySet().iterator();

        while (var4.hasNext()) {
            Entry var5 = (Entry) var4.next();
            if (!(Boolean) var5.getValue()) {
                var3 = false;
                break;
            }
        }

        if (var3) {
            if (var2) {
                elsee.This().thing(this.mine);
            }

            var1.This();
        }

    }

    private class doo implements Runnable {
        private StickerInfo thing;
        private int of;
        private int darkness;
        private charr I;
        private int acknowledge;
        private com.rd.veuisdk.forrr.doo mine;

        public doo(int var2, StickerInfo var3, int var4, int var5, com.rd.veuisdk.forrr.doo var6) {
            this.acknowledge = var2;
            this.thing = var3;
            this.of = var4;
            this.darkness = var5;
            this.mine = var6;
        }

        public void run() {
            int var1 = (int) (this.thing.mine()[0] * (float) iff.this.thing);
            int var2 = (int) (this.thing.mine()[1] * (float) iff.this.of);
            if (this.thing.madness()) {
                this.thing.This((int) (this.thing.I() * (double) this.of));
                this.thing.thing((int) (this.thing.acknowledge() * (double) this.darkness));
            } else {
                if (this.thing.of() == 100) {
                    this.thing.This((int) (this.thing.I() * (double) this.of));
                }

                if (this.thing.darkness() == 100) {
                    this.thing.thing((int) (this.thing.acknowledge() * (double) this.darkness));
                }
            }

            this.thing.be();
            floatt var3 = com.rd.veuisdk.newww.doo.darkness().This(this.thing.Tempest());
            int var4 = (int) ((float) iff.this.thing * this.thing.mine()[0]);
            int var5 = (int) ((float) iff.this.of * this.thing.mine()[1]);
            float var6 = (float) var4 - (float) this.thing.of() / 2.0F;
            float var7 = (float) var5 - (float) this.thing.darkness() / 2.0F;
            float var8 = var6 + (float) this.thing.of();
            float var9 = var7 + (float) this.thing.darkness();
            RectF var10 = new RectF(var6 / (float) iff.this.thing, var7 / (float) iff.this.of, var8 / (float) iff.this.thing, var9 / (float) iff.this.of);
            Rect var11 = new Rect();
            intt var12 = null;
            int var13 = var3.darkness();
            int var14 = (int) (this.thing.The() - this.thing.From());
            int var15 = var3.we.size();
            CaptionLiteObject var16 = null;
            int var18;
            int var19;
            String var20;
            int var21;
            int var22;
            int var23;
            if (var15 != 2 && var15 != 3) {
                if (var3.which.size() == 1) {
                    VisualFilterConfig var35 = null;
                    if (!TextUtils.isEmpty(var3.any) && (var3.any.equals("pixelate") || var3.any.equals("blur"))) {
                        if (var3.any.equals("pixelate")) {
                            var35 = new VisualFilterConfig(65554);
                        } else if (var3.any.equals("blur")) {
                            var35 = new VisualFilterConfig(65548);
                        }

                        this.I = iff.this.This(this.thing, var3, var1, var2, var10, var11, var3.other, true);
                    } else {
                        this.I = iff.this.This(this.thing, var3, var12, var1, var2, var10, var11);
                    }

                    String var36 = importt.This("word_" + this.acknowledge + "j_" + 0, "png");
                    this.I.This(var36);
                    this.I.i();
                    if ((new File(var36)).exists()) {
                        var16 = new CaptionLiteObject(var36, var11.left, var11.top);
                        var16.setTimelineRange(switchh.This(this.thing.From()), switchh.This(this.thing.The()));
                        var16.setShowRectangle(var10);
                        if (null != var35) {
                            try {
                                var16.changeFilter(var35);
                                var16.setAppliedByMask(true);
                            } catch (InvalidArgumentException var34) {
                            }
                        }

                        this.thing.This(var16);
                    }
                } else {
                    int var37 = (int) Math.ceil(((double) var14 + 0.0D) / (double) var3.Hamlet);
                    var18 = var3.which.size();

                    for (var19 = 0; var19 < var18; ++var19) {
                        var12 = (intt) var3.which.valueAt(var19);
                        if (null != var12) {
                            if (TextUtils.isEmpty(var3.any) || !var3.any.equals("pixelate") && !var3.any.equals("blur")) {
                                this.I = iff.this.This(this.thing, var3, var12, var1, var2, var10, var11);
                            } else {
                                this.I = iff.this.This(this.thing, var3, var1, var2, var10, var11, var3.other, true);
                            }

                            var20 = importt.This("word_" + this.acknowledge + "j_" + var19, "png");
                            this.I.This(var20);
                            this.I.i();
                            if ((new File(var20)).exists()) {
                                for (var21 = 0; var21 < var37; ++var21) {
                                    var16 = new CaptionLiteObject(var20, var11.left, var11.top);
                                    var22 = (int) this.thing.From() + var19 * var13 + var21 * var3.Hamlet;
                                    if ((long) var22 < this.thing.The()) {
                                        var23 = var22 + var13;
                                        var16.setTimelineRange(switchh.This(var22), switchh.This(var23));
                                        var16.setShowRectangle(var10);
                                        this.thing.This(var16);
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                superr var17 = (superr) var3.we.get(0);
                var18 = var17.of() / var13;

                for (var19 = 0; var19 < var18; ++var19) {
                    var12 = (intt) var3.which.valueAt(var19);
                    if (null != var12) {
                        this.I = iff.this.This(this.thing, var3, var12, var1, var2, var10, var11);
                        var20 = importt.This("word_" + this.acknowledge + "j_" + var19 + "_" + var17.This(), "png");
                        this.I.This(var20);
                        this.I.i();
                        if ((new File(var20)).exists()) {
                            var16 = new CaptionLiteObject(var20, var11.left, var11.top);
                            var21 = (int) this.thing.From() + var19 * var13;
                            if ((long) var21 < this.thing.The()) {
                                var22 = var21 + var13;
                                var16.setTimelineRange(switchh.This(var21), switchh.This(var22));
                                var16.setShowRectangle(var10);
                                this.thing.This(var16);
                            }
                        }
                    }
                }

                var19 = (int) (this.thing.From() + (long) var17.of());
                if ((long) var19 < this.thing.The()) {
                    int var24;
                    String var25;
                    int var26;
                    int var27;
                    int var28;
                    if (var15 == 2) {
                        var14 = (int) (this.thing.The() - (long) var19);
                        var17 = (superr) var3.we.get(1);
                        var18 = var17.This() / var13;
                        int var38 = var17.of();
                        var21 = (int) Math.ceil(((double) var14 + 0.0D) / (double) var38);
                        var22 = var38 / var13;
                        var23 = var22 + var18;

                        for (var24 = var18; var24 < var23 && var24 < var3.which.size(); ++var24) {
                            var12 = (intt) var3.which.valueAt(var24);
                            if (null != var12) {
                                this.I = iff.this.This(this.thing, var3, var12, var1, var2, var10, var11);
                                var25 = importt.This("word_" + this.acknowledge + "j_" + var24 + "begin_" + var17.This(), "png");
                                this.I.This(var25);
                                this.I.i();
                                if ((new File(var25)).exists()) {
                                    for (var26 = 0; var26 < var21; ++var26) {
                                        var16 = new CaptionLiteObject(var25, var11.left, var11.top);
                                        var27 = var19 + (var24 - var18) * var13 + var38 * var26;
                                        if ((long) var27 < this.thing.The()) {
                                            var28 = var27 + var13;
                                            var16.setTimelineRange(switchh.This(var27), switchh.This(var28));
                                            var16.setShowRectangle(var10);
                                            this.thing.This(var16);
                                        }
                                    }
                                }
                            }
                        }
                    } else if (var15 == 3) {
                        superr var39 = (superr) var3.we.get(2);
                        int var40;
                        if ((long) var39.of() < this.thing.The() - this.thing.From() - (long) ((superr) var3.we.get(0)).of()) {
                            var21 = var39.This() / var13;
                            var22 = var39.thing() / var13;
                            var23 = (int) (this.thing.The() - (long) var39.of());

                            for (var24 = var21; var24 < var22; ++var24) {
                                var12 = (intt) var3.which.valueAt(var24);
                                if (null != var12) {
                                    this.I = iff.this.This(this.thing, var3, var12, var1, var2, var10, var11);
                                    var25 = importt.This("word_" + this.acknowledge + "j_" + var24 + "begin_" + var39.This(), "png");
                                    this.I.This(var25);
                                    this.I.i();
                                    if ((new File(var25)).exists()) {
                                        var16 = new CaptionLiteObject(var25, var11.left, var11.top);
                                        var26 = var23 + var13 * (var24 - var21);
                                        if ((long) var26 < this.thing.The()) {
                                            var27 = var26 + var13;
                                            var16.setTimelineRange(switchh.This(var26), switchh.This(var27));
                                            var16.setShowRectangle(var10);
                                            this.thing.This(var16);
                                        }
                                    }
                                }
                            }

                            var24 = (int) (this.thing.The() - (long) var39.of());
                            var14 = var24 - var19;
                            var17 = (superr) var3.we.get(1);
                            var40 = var17.of();
                            var18 = var17.This() / var13;
                            var26 = (int) Math.ceil(((double) var14 + 0.0D) / (double) var40);
                            var27 = var40 / var13;
                            var28 = var27 + var18;

                            for (int var29 = var18; var29 < var28; ++var29) {
                                var12 = (intt) var3.which.valueAt(var29);
                                if (null != var12) {
                                    this.I = iff.this.This(this.thing, var3, var12, var1, var2, var10, var11);
                                    String var30 = importt.
                                            This("word_" + this.acknowledge + "j_" + var29 + "begin_" + var17.This(), "png");
                                    this.I.This(var30);
                                    this.I.i();
                                    if ((new File(var30)).exists()) {
                                        for (int var31 = 0; var31 < var26; ++var31) {
                                            var16 = new CaptionLiteObject(var30, var11.left, var11.top);
                                            int var32 = var19 + (var29 - var18) * var13 + var40 * var31;
                                            if (var32 < var24) {
                                                int var33 = var32 + var13;
                                                var16.setTimelineRange(switchh.This(var32), switchh.This(var33));
                                                var16.setShowRectangle(var10);
                                                this.thing.This(var16);
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            var21 = (int) (this.thing.From() + (long) var17.of());
                            var22 = var39.This() / var13;
                            var23 = (int) ((this.thing.The() - (long) var21) / (long) var13);
                            var24 = var3.which.size();

                            for (var40 = var22; var40 < var23; ++var40) {
                                if (var40 < var24) {
                                    var12 = (intt) var3.which.valueAt(var40);
                                    if (null != var12) {
                                        this.I = iff.this.This(this.thing, var3, var12, var1, var2, var10, var11);
                                        String var41 = importt.This("word_" + this.acknowledge + "j_" + var40 + "begin_" + var17.This(), "png");
                                        this.I.This(var41);
                                        this.I.i();
                                        if ((new File(var41)).exists()) {
                                            var16 = new CaptionLiteObject(var41, var11.left, var11.top);
                                            var27 = var21 + var13 * (var40 - var22);
                                            if ((long) var27 < this.thing.The()) {
                                                var28 = var27 + var13;
                                                var16.setTimelineRange(switchh.This(var27), switchh.This(var28));
                                                var16.setShowRectangle(var10);
                                                this.thing.This(var16);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            iff.this.mine.set(this.acknowledge, this.thing);
            iff.this.darkness.put(this.acknowledge, true);
            iff.this.This(this.mine, true);
        }
    }
}
