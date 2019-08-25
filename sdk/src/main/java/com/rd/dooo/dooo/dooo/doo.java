package com.rd.dooo.dooo.dooo;

import android.graphics.RectF;

import com.rd.dooo.forrr.dooo.iff;
import com.rd.dooo.newww.neww;
import com.rd.dooo.newww.tryy;
import com.rd.vecore.graphics.Canvas;
import com.rd.vecore.graphics.ColorFilter;
import com.rd.vecore.graphics.DashPathEffect;
import com.rd.vecore.graphics.Matrix;
import com.rd.vecore.graphics.Paint;
import com.rd.vecore.graphics.Path;
import com.rd.vecore.graphics.PathMeasure;
import com.rd.vecore.graphics.Paint.Cap;
import com.rd.vecore.graphics.Paint.Join;
import com.rd.vecore.graphics.Paint.Style;

import java.util.ArrayList;
import java.util.List;

public abstract class doo implements elsee, intt, com.rd.dooo.dooo.ifff.doo.dooo {
    private PathMeasure thing = new PathMeasure();
    private Path of = new Path();
    private Path darkness = new Path();
    private RectF I = new RectF();
    private com.rd.dooo.intt acknowledge;
    private com.rd.dooo.forrr.forrr.doo mine;
    private List<com.rd.dooo.dooo.dooo.doo.dooo> From = new ArrayList();
    private float[] The;
    Paint This = new Paint(1);
    private com.rd.dooo.dooo.ifff.doo<?, Float> Tempest;
    private com.rd.dooo.dooo.ifff.doo<?, Integer> V;
    private List<com.rd.dooo.dooo.ifff.doo<?, Float>> i;
    private com.rd.dooo.dooo.ifff.doo<?, Float> Though;
    private com.rd.dooo.dooo.ifff.doo<ColorFilter, ColorFilter> thiss;

    doo(com.rd.dooo.intt var1, com.rd.dooo.forrr.forrr.doo var2, Cap var3, Join var4, com.rd.dooo.forrr.dooo.intt var5, iff var6, List<iff> var7, iff var8) {
        doo.this.acknowledge = var1;
        doo.this.mine = var2;
        doo.this.This.setStyle(Style.STROKE);
        doo.this.This.setStrokeCap(var3);
        doo.this.This.setStrokeJoin(var4);
        doo.this.V = var5.This();
        doo.this.Tempest = var6.This();
        if (var8 == null) {
            doo.this.Though = null;
        } else {
            doo.this.Though = var8.This();
        }

        doo.this.i = new ArrayList(var7.size());
        doo.this.The = new float[var7.size()];

        int var9;
        for (var9 = 0; var9 < var7.size(); ++var9) {
            doo.this.i.add(((iff) var7.get(var9)).This());
        }

        var2.This(doo.this.V);
        var2.This(doo.this.Tempest);

        for (var9 = 0; var9 < doo.this.i.size(); ++var9) {
            var2.This((com.rd.dooo.dooo.ifff.doo) doo.this.i.get(var9));
        }

        if (doo.this.Though != null) {
            var2.This(doo.this.Though);
        }

        doo.this.V.This(doo.this);
        doo.this.Tempest.This(doo.this);

        for (var9 = 0; var9 < var7.size(); ++var9) {
            ((com.rd.dooo.dooo.ifff.doo) doo.this.i.get(var9)).This(doo.this);
        }

        if (doo.this.Though != null) {
            doo.this.Though.This(doo.this);
        }

    }

    public void This() {
    }

    public void This(List<com.rd.dooo.dooo.dooo.iff> var1, List<com.rd.dooo.dooo.dooo.iff> var2) {
        constt var3 = null;

        for (int var4 = var1.size() - 1; var4 >= 0; --var4) {
            com.rd.dooo.dooo.dooo.iff var5 = (com.rd.dooo.dooo.dooo.iff) var1.get(var4);
            if (var5 instanceof constt && ((constt) var5).thing() == com.rd.dooo.forrr.ifff.classs.doo.Individually) {
                var3 = (constt) var5;
            }
        }

        if (var3 != null) {
            var3.This(doo.this);
        }

        com.rd.dooo.dooo.dooo.doo.dooo var7 = null;

        for (int var8 = var2.size() - 1; var8 >= 0; --var8) {
            com.rd.dooo.dooo.dooo.iff var6 = (com.rd.dooo.dooo.dooo.iff) var2.get(var8);
            if (var6 instanceof constt && ((constt) var6).thing() == com.rd.dooo.forrr.ifff.classs.doo.Individually) {
                if (var7 != null) {
                    doo.this.From.add(var7);
                }

                var7 = new com.rd.dooo.dooo.dooo.doo.dooo((constt) var6);
                ((constt) var6).This(doo.this);
            } else if (var6 instanceof longg) {
                if (var7 == null) {
                    var7 = new com.rd.dooo.dooo.dooo.doo.dooo(var3);
                }

                var7.This.add((longg) var6);
            }
        }

        if (var7 != null) {
            doo.this.From.add(var7);
        }

    }

    public void This(Canvas var1, Matrix var2, int var3) {
        com.rd.dooo.iff.thing("StrokeContent#draw");
        int var4 = (int) ((float) var3 / 255.0F * (float) (Integer) doo.this.V.I() / 100.0F * 255.0F);
        doo.this.This.setAlpha(neww.This(var4, 0, 255));
        doo.this.This.setStrokeWidth((Float) doo.this.Tempest.I() * tryy.This(var2));
        if (doo.this.This.getStrokeWidth() <= 0.0F) {
            com.rd.dooo.iff.of("StrokeContent#draw");
        } else {
            doo.this.This(var2);
            if (doo.this.thiss != null) {
                doo.this.This.setColorFilter((ColorFilter) doo.this.thiss.I());
            }

            for (int var5 = 0; var5 < doo.this.From.size(); ++var5) {
                com.rd.dooo.dooo.dooo.doo.dooo var6 = (com.rd.dooo.dooo.dooo.doo.dooo) doo.this.From.get(var5);
                if (var6.thing != null) {
                    doo.this.This(var1, var6, var2);
                } else {
                    com.rd.dooo.iff.thing("StrokeContent#buildPath");
                    doo.this.of.reset();

                    for (int var7 = var6.This.size() - 1; var7 >= 0; --var7) {
                        doo.this.of.addPath(((longg) var6.This.get(var7)).darkness(), var2);
                    }

                    com.rd.dooo.iff.of("StrokeContent#buildPath");
                    com.rd.dooo.iff.thing("StrokeContent#drawPath");
                    var1.drawPath(doo.this.of, doo.this.This);
                    com.rd.dooo.iff.of("StrokeContent#drawPath");
                }
            }

            com.rd.dooo.iff.of("StrokeContent#draw");
        }
    }

    private void This(Canvas var1, com.rd.dooo.dooo.dooo.doo.dooo var2, Matrix var3) {
        com.rd.dooo.iff.thing("StrokeContent#applyTrimPath");
        if (var2.thing == null) {
            com.rd.dooo.iff.of("StrokeContent#applyTrimPath");
        } else {
            doo.this.of.reset();

            for (int var4 = var2.This.size() - 1; var4 >= 0; --var4) {
                doo.this.of.addPath(((longg) var2.This.get(var4)).darkness(), var3);
            }

            doo.this.thing.setPath(doo.this.of, false);

            float var13;
            for (var13 = doo.this.thing.getLength(); doo.this.thing.nextContour(); var13 += doo.this.thing.getLength()) {
            }

            float var5 = var13 * (Float) var2.thing.I().I() / 360.0F;
            float var6 = var13 * (Float) var2.thing.of().I() / 100.0F + var5;
            float var7 = var13 * (Float) var2.thing.darkness().I() / 100.0F + var5;
            float var8 = 0.0F;

            for (int var9 = var2.This.size() - 1; var9 >= 0; --var9) {
                doo.this.darkness.set(((longg) var2.This.get(var9)).darkness());
                doo.this.darkness.transform(var3);
                doo.this.thing.setPath(doo.this.darkness, false);
                float var10 = doo.this.thing.getLength();
                float var11;
                float var12;
                if (var7 > var13 && var7 - var13 < var8 + var10 && var8 < var7 - var13) {
                    if (var6 > var13) {
                        var11 = (var6 - var13) / var10;
                    } else {
                        var11 = 0.0F;
                    }

                    var12 = Math.min((var7 - var13) / var10, 1.0F);
                    tryy.This(doo.this.darkness, var11, var12, 0.0F);
                    var1.drawPath(doo.this.darkness, doo.this.This);
                } else if (var8 + var10 >= var6 && var8 <= var7) {
                    if (var8 + var10 <= var7 && var6 < var8) {
                        var1.drawPath(doo.this.darkness, doo.this.This);
                    } else {
                        if (var6 < var8) {
                            var11 = 0.0F;
                        } else {
                            var11 = (var6 - var8) / var10;
                        }

                        if (var7 > var8 + var10) {
                            var12 = 1.0F;
                        } else {
                            var12 = (var7 - var8) / var10;
                        }

                        tryy.This(doo.this.darkness, var11, var12, 0.0F);
                        var1.drawPath(doo.this.darkness, doo.this.This);
                    }
                }

                var8 += var10;
            }

            com.rd.dooo.iff.of("StrokeContent#applyTrimPath");
        }
    }

    public void This(RectF var1, Matrix var2) {
        com.rd.dooo.iff.thing("StrokeContent#getBounds");
        doo.this.of.reset();

        for (int var3 = 0; var3 < doo.this.From.size(); ++var3) {
            com.rd.dooo.dooo.dooo.doo.dooo var4 = (com.rd.dooo.dooo.dooo.doo.dooo) doo.this.From.get(var3);

            for (int var5 = 0; var5 < var4.This.size(); ++var5) {
                doo.this.of.addPath(((longg) var4.This.get(var5)).darkness(), var2);
            }
        }

        doo.this.of.computeBounds(doo.this.I, false);
        float var6 = (Float) doo.this.Tempest.I();
        doo.this.I.set(doo.this.I.left - var6 / 2.0F, doo.this.I.top - var6 / 2.0F, doo.this.I.right + var6 / 2.0F, doo.this.I.bottom + var6 / 2.0F);
        var1.set(doo.this.I);
        var1.set(var1.left - 1.0F, var1.top - 1.0F, var1.right + 1.0F, var1.bottom + 1.0F);
        com.rd.dooo.iff.of("StrokeContent#getBounds");
    }

    private void This(Matrix var1) {
        com.rd.dooo.iff.thing("StrokeContent#applyDashPattern");
        if (doo.this.i.isEmpty()) {
            com.rd.dooo.iff.of("StrokeContent#applyDashPattern");
        } else {
            float var2 = tryy.This(var1);

            for (int var3 = 0; var3 < doo.this.i.size(); ++var3) {
                doo.this.The[var3] = (Float) ((com.rd.dooo.dooo.ifff.doo) doo.this.i.get(var3)).I();
                if (var3 % 2 == 0) {
                    if (doo.this.The[var3] < 1.0F) {
                        doo.this.The[var3] = 1.0F;
                    }
                } else if (doo.this.The[var3] < 0.1F) {
                    doo.this.The[var3] = 0.1F;
                }

                float[] var10000 = doo.this.The;
                var10000[var3] *= var2;
            }

            float var4 = doo.this.Though == null ? 0.0F : (Float) doo.this.Though.I();
            doo.this.This.setPathEffect(new DashPathEffect(doo.this.The, var4));
            com.rd.dooo.iff.of("StrokeContent#applyDashPattern");
        }
    }

    private static final class dooo {
        private final List<longg> This;
        private final constt thing;

        private dooo(constt var1) {
            this.This = new ArrayList();
            this.thing = var1;
        }
    }
}
