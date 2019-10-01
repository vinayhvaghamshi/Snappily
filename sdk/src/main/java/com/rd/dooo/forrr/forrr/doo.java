package com.rd.dooo.forrr.forrr;

import android.annotation.SuppressLint;
import android.graphics.RectF;
import android.util.Log;

import com.rd.dooo.forr;
import com.rd.dooo.dooo.dooo.intt;
import com.rd.dooo.dooo.ifff.breakk;
import com.rd.dooo.dooo.ifff.bytee;
import com.rd.vecore.graphics.Canvas;
import com.rd.vecore.graphics.Matrix;
import com.rd.vecore.graphics.Paint;
import com.rd.vecore.graphics.Path;
import com.rd.vecore.graphics.PorterDuffXfermode;
import com.rd.vecore.graphics.PorterDuff.Mode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public abstract class doo implements intt, com.rd.dooo.dooo.ifff.doo.dooo {
    private static boolean acknowledge = false;
    private final Path mine = new Path();
    private final Matrix From = new Matrix();
    private final Paint The = new Paint(1);
    private final Paint Tempest = new Paint(1);
    private final Paint V = new Paint(1);
    private final Paint i = new Paint(1);
    private final Paint Though = new Paint();
    private final RectF thiss = new RectF();
    private final RectF be = new RectF();
    private final RectF madness = new RectF();
    private final RectF yet = new RectF();
    private String there;
    final Matrix This = new Matrix();
    com.rd.dooo.intt thing;
    com.rd.dooo.forrr.forrr.intt of;
    private bytee is;
    private doo method;
    private doo in;
    private List<doo> t;
    private final List<com.rd.dooo.dooo.ifff.doo<?, ?>> Hamlet = new ArrayList<>();
    breakk darkness;
    private boolean II = true;
    String I = "BaseLayer";


    static doo This(com.rd.dooo.forrr.forrr.intt var0, com.rd.dooo.intt var1, forr var2) {
        /*switch (var0.V().ordinal()) {
            case 1:
                return new tryy(var1, var0);
            case 2:
                return new iff(var1, var0, var2.thing(var0.mine()), var2);
            case 3:
                return new com.rd.dooo.forrr.forrr.bytee(var1, var0);
            case 4:
                return new com.rd.dooo.forrr.forrr.forr(var1, var0);
            case 5:
                return new neww(var1, var0);
            case 6:
            default:
                com.rd.dooo.iff.This("Unknown layer type " + var0.V());
                return null;
        }*/
        if (var0.V() == com.rd.dooo.forrr.forrr.intt.doo.PreComp) {
            return new tryy(var1, var0);
        } else if (var0.V() == com.rd.dooo.forrr.forrr.intt.doo.Solid) {
            return new iff(var1, var0, var2.thing(var0.mine()), var2);
        } else if (var0.V() == com.rd.dooo.forrr.forrr.intt.doo.Image) {
            return new com.rd.dooo.forrr.forrr.bytee(var1, var0);
        } else if (var0.V() == com.rd.dooo.forrr.forrr.intt.doo.Null) {
            return new com.rd.dooo.forrr.forrr.forr(var1, var0);
        } else if (var0.V() == com.rd.dooo.forrr.forrr.intt.doo.Shape) {
            return new neww(var1, var0);
        } else if (var0.V() == com.rd.dooo.forrr.forrr.intt.doo.Text) {
            return null;
        } else {
            com.rd.dooo.iff.This("Unknown layer type " + var0.V());
            return null;
        }
    }

    doo(com.rd.dooo.intt var1, com.rd.dooo.forrr.forrr.intt var2) {
        doo.this.thing = var1;
        doo.this.of = var2;
        doo.this.there = var2.acknowledge() + "#draw";
        doo.this.Though.setXfermode(new PorterDuffXfermode(Mode.CLEAR));
        doo.this.Tempest.setXfermode(new PorterDuffXfermode(Mode.DST_IN));
        doo.this.V.setXfermode(new PorterDuffXfermode(Mode.DST_OUT));
        if (var2.i() == com.rd.dooo.forrr.forrr.intt.iff.Invert) {
            doo.this.i.setXfermode(new PorterDuffXfermode(Mode.DST_OUT));
        } else {
            doo.this.i.setXfermode(new PorterDuffXfermode(Mode.DST_IN));
        }

        doo.this.darkness = var2.be().From();
        doo.this.darkness.This(doo.this);
        if (var2.Tempest() != null && !var2.Tempest().isEmpty()) {
            doo.this.is = new bytee(var2.Tempest());
            Iterator var3 = doo.this.is.thing().iterator();

            com.rd.dooo.dooo.ifff.doo var4;
            while (var3.hasNext()) {
                var4 = (com.rd.dooo.dooo.ifff.doo) var3.next();
                doo.this.This(var4);
                var4.This(doo.this);
            }

            var3 = doo.this.is.of().iterator();

            while (var3.hasNext()) {
                var4 = (com.rd.dooo.dooo.ifff.doo) var3.next();
                doo.this.This(var4);
                var4.This(doo.this);
            }
        }

        doo.this.I();
    }

    public void This() {
    }

    com.rd.dooo.forrr.forrr.intt thing() {
        return doo.this.of;
    }

    void This(doo var1) {
        doo.this.method = var1;
    }

    private boolean of() {
        return doo.this.method != null;
    }

    void thing(doo var1) {
        doo.this.in = var1;
    }

    private void I() {
        if (!doo.this.of.darkness().isEmpty()) {
            final com.rd.dooo.dooo.ifff.forr var1 = new com.rd.dooo.dooo.ifff.forr(doo.this.of.darkness());
            var1.This();
            var1.This(new com.rd.dooo.dooo.ifff.doo.dooo() {
                public void This() {
                    doo.this.This((Float) var1.I() == 1.0F);
                }
            });
            doo.this.This((Float) var1.I() == 1.0F);
            doo.this.This((com.rd.dooo.dooo.ifff.doo) var1);
        } else {
            doo.this.This(true);
        }

    }

    public void This(com.rd.dooo.dooo.ifff.doo<?, ?> var1) {
        doo.this.Hamlet.add(var1);
    }

    public void This(RectF var1, Matrix var2) {
        doo.this.This.set(var2);
        doo.this.This.preConcat(doo.this.darkness.darkness());
    }

    @SuppressLint({"WrongConstant"})
    public void This(Canvas var1, Matrix var2, int var3) {
        com.rd.dooo.iff.thing(doo.this.there);
        if (!doo.this.II) {
            com.rd.dooo.iff.of(doo.this.there);
        } else {
            doo.this.acknowledge();
            com.rd.dooo.iff.thing("Layer#parentMatrix");
            doo.this.From.reset();
            doo.this.From.set(var2);

            int var4;
            for (var4 = doo.this.t.size() - 1; var4 >= 0; --var4) {
                doo.this.From.preConcat(((doo) doo.this.t.get(var4)).darkness.darkness());
            }

            com.rd.dooo.iff.of("Layer#parentMatrix");
//            var4 = (int) ((float) var3 / 255.0F * (float) (Integer) doo.this.darkness.This().I() / 100.0F * 255.0F);
            var4 = (int) ((float) var3 / 255.0F *  (float)1.1 / 100.0F * 255.0F);
            if (!doo.this.of() && !doo.this.darkness()) {
                doo.this.From.preConcat(doo.this.darkness.darkness());
                com.rd.dooo.iff.thing("Layer#drawLayer");
                doo.this.thing(var1, doo.this.From, var4);
                com.rd.dooo.iff.of("Layer#drawLayer");
                doo.this.thing(com.rd.dooo.iff.of(doo.this.there));
            } else {
                com.rd.dooo.iff.thing("Layer#computeBounds");
                doo.this.thiss.set(0.0F, 0.0F, 0.0F, 0.0F);
                doo.this.This(doo.this.thiss, doo.this.From);
                doo.this.of(doo.this.thiss, doo.this.From);
                doo.this.From.preConcat(doo.this.darkness.darkness());
                doo.this.thing(doo.this.thiss, doo.this.From);
                doo.this.thiss.set(0.0F, 0.0F, (float) var1.getWidth(), (float) var1.getHeight());
                com.rd.dooo.iff.of("Layer#computeBounds");
                com.rd.dooo.iff.thing("Layer#saveLayer");
                var1.saveLayer(doo.this.thiss, doo.this.The, 31);
                com.rd.dooo.iff.of("Layer#saveLayer");
                doo.this.This(var1);
                com.rd.dooo.iff.thing("Layer#drawLayer");
                doo.this.thing(var1, doo.this.From, var4);
                com.rd.dooo.iff.of("Layer#drawLayer");
                if (doo.this.darkness()) {
                    doo.this.This(var1, doo.this.From);
                }

                if (doo.this.of()) {
                    com.rd.dooo.iff.thing("Layer#drawMatte");
                    com.rd.dooo.iff.thing("Layer#saveLayer");
                    var1.saveLayer(doo.this.thiss, doo.this.i, 19);
                    com.rd.dooo.iff.of("Layer#saveLayer");
                    doo.this.This(var1);
                    doo.this.method.This(var1, var2, var4);
                    com.rd.dooo.iff.thing("Layer#restoreLayer");
                    var1.restore();
                    com.rd.dooo.iff.of("Layer#restoreLayer");
                    com.rd.dooo.iff.of("Layer#drawMatte");
                }

                com.rd.dooo.iff.thing("Layer#restoreLayer");
                var1.restore();
                com.rd.dooo.iff.of("Layer#restoreLayer");
                doo.this.thing(com.rd.dooo.iff.of(doo.this.there));
            }
        }
    }

    private void thing(float var1) {
        doo.this.thing.acknowledge().This().This(doo.this.of.acknowledge(), var1);
    }

    private void This(Canvas var1) {
        com.rd.dooo.iff.thing("Layer#clearLayer");
        var1.drawRect(doo.this.thiss.left - 1.0F, doo.this.thiss.top - 1.0F, doo.this.thiss.right + 1.0F, doo.this.thiss.bottom + 1.0F, doo.this.Though);
        com.rd.dooo.iff.of("Layer#clearLayer");
    }

    private void thing(RectF var1, Matrix var2) {
        doo.this.be.set(0.0F, 0.0F, 0.0F, 0.0F);
        if (doo.this.darkness()) {
            int var3 = doo.this.is.This().size();

            for (int var4 = 0; var4 < var3; ++var4) {
                com.rd.dooo.forrr.ifff.bytee var5 = (com.rd.dooo.forrr.ifff.bytee) doo.this.is.This().get(var4);
                com.rd.dooo.dooo.ifff.doo var6 = (com.rd.dooo.dooo.ifff.doo) doo.this.is.thing().get(var4);
                Path var7 = (Path) var6.I();
                doo.this.mine.set(var7);
                doo.this.mine.transform(var2);
                switch (var5.This().ordinal()) {
                    case 1:
                        return;
                    case 2:
                        return;
                    case 3:
                }

                doo.this.mine.computeBounds(doo.this.yet, false);
                if (var4 == 0) {
                    doo.this.be.set(doo.this.yet);
                } else {
                    doo.this.be.set(Math.min(doo.this.be.left, doo.this.yet.left), Math.min(doo.this.be.top, doo.this.yet.top), Math.max(doo.this.be.right, doo.this.yet.right), Math.max(doo.this.be.bottom, doo.this.yet.bottom));
                }
            }

            var1.set(Math.max(var1.left, doo.this.be.left), Math.max(var1.top, doo.this.be.top), Math.min(var1.right, doo.this.be.right), Math.min(var1.bottom, doo.this.be.bottom));
        }
    }

    private void of(RectF var1, Matrix var2) {
        if (doo.this.of()) {
            if (doo.this.of.i() != com.rd.dooo.forrr.forrr.intt.iff.Invert) {
                doo.this.method.This(doo.this.madness, var2);
                var1.set(Math.max(var1.left, doo.this.madness.left), Math.max(var1.top, doo.this.madness.top), Math.min(var1.right, doo.this.madness.right), Math.min(var1.bottom, doo.this.madness.bottom));
            }
        }
    }

    abstract void thing(Canvas var1, Matrix var2, int var3);

    private void This(Canvas var1, Matrix var2) {
        doo.this.This(var1, var2, com.rd.dooo.forrr.ifff.bytee.doo.MaskModeAdd);
        doo.this.This(var1, var2, com.rd.dooo.forrr.ifff.bytee.doo.MaskModeIntersect);
        doo.this.This(var1, var2, com.rd.dooo.forrr.ifff.bytee.doo.MaskModeSubtract);
    }

    @SuppressLint({"WrongConstant"})
    private void This(Canvas var1, Matrix var2, com.rd.dooo.forrr.ifff.bytee.doo var3) {
        Paint var4;
        switch (var3.ordinal()) {
            case 1:
                var4 = doo.this.V;
                break;
            case 2:
                if (!acknowledge) {
                    Log.w("LOTTIE", "Animation contains intersect masks. They are not supported but will be treated like add masks.");
                    acknowledge = true;
                }
            case 3:
            default:
                var4 = doo.this.Tempest;
        }

        int var5 = doo.this.is.This().size();
        boolean var6 = false;

        int var7;
        for (var7 = 0; var7 < var5; ++var7) {
            if (((com.rd.dooo.forrr.ifff.bytee) doo.this.is.This().get(var7)).This() == var3) {
                var6 = true;
                break;
            }
        }

        if (var6) {
            com.rd.dooo.iff.thing("Layer#drawMask");
            com.rd.dooo.iff.thing("Layer#saveLayer");
            var1.saveLayer(doo.this.thiss, var4, 19);
            com.rd.dooo.iff.of("Layer#saveLayer");
            doo.this.This(var1);

            for (var7 = 0; var7 < var5; ++var7) {
                com.rd.dooo.forrr.ifff.bytee var8 = (com.rd.dooo.forrr.ifff.bytee) doo.this.is.This().get(var7);
                if (var8.This() == var3) {
                    com.rd.dooo.dooo.ifff.doo var9 = (com.rd.dooo.dooo.ifff.doo) doo.this.is.thing().get(var7);
                    Path var10 = (Path) var9.I();
                    doo.this.mine.set(var10);
                    doo.this.mine.transform(var2);
                    com.rd.dooo.dooo.ifff.doo var11 = (com.rd.dooo.dooo.ifff.doo) doo.this.is.of().get(var7);
                    int var12 = doo.this.The.getAlpha();
                    doo.this.The.setAlpha((int) ((float) (Integer) var11.I() * 2.55F));
                    var1.drawPath(doo.this.mine, doo.this.The);
                    doo.this.The.setAlpha(var12);
                }
            }

            com.rd.dooo.iff.thing("Layer#restoreLayer");
            var1.restore();
            com.rd.dooo.iff.of("Layer#restoreLayer");
            com.rd.dooo.iff.of("Layer#drawMask");
        }
    }

    boolean darkness() {
        return doo.this.is != null && !doo.this.is.thing().isEmpty();
    }

    private void This(boolean var1) {
        if (var1 != doo.this.II) {
            doo.this.II = var1;
        }

    }

    void This(float var1) {
        doo.this.darkness.This(var1);
        if (doo.this.of.thing() != 0.0F) {
            var1 /= doo.this.of.thing();
        }

        if (doo.this.method != null) {
            float var2 = doo.this.method.of.thing();
            doo.this.method.This(var1 * var2);
        }

        int var4 = doo.this.Hamlet.size();

        for (int var3 = 0; var3 < var4; ++var3) {
            ((com.rd.dooo.dooo.ifff.doo) doo.this.Hamlet.get(var3)).This(var1);
        }

    }

    private void acknowledge() {
        if (doo.this.t == null) {
            if (doo.this.in == null) {
                doo.this.t = Collections.emptyList();
            } else {
                doo.this.t = new ArrayList();

                for (doo var1 = doo.this.in; var1 != null; var1 = var1.in) {
                    doo.this.t.add(var1);
                }

            }
        }
    }

    public void This(List<com.rd.dooo.dooo.dooo.iff> var1, List<com.rd.dooo.dooo.dooo.iff> var2) {
    }
}
