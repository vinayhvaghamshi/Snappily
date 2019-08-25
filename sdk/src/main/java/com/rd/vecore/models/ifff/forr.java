package com.rd.vecore.models.ifff;

import android.graphics.BitmapFactory;
import android.graphics.BitmapFactory.Options;

import com.rd.xpk.editor.EnhanceVideoEditor;
import com.rd.xpk.editor.modal.BlendVisualM;
import com.rd.xpk.editor.modal.M;
import com.rd.xpk.editor.modal.SEO;
import com.rd.xpk.editor.modal.doo;
import com.rd.xpk.editor.modal.tryy;

import java.io.File;
import java.util.Locale;

class forr {
    private String This;
    private String thing;
    private String of;
    private int darkness;
    private int I;
    private boolean acknowledge;
    private int mine;
    private int From = -1;
    private int The = -1;
    private String Tempest;
    private String V;

    forr() {
    }

    public int This() {
        return "buildin".equalsIgnoreCase(this.V) && "gray".equalsIgnoreCase(this.This) ? 1 : 0;
    }

    public String thing() {
        return this.This;
    }

    public void This(String var1) {
        this.This = var1;
    }

    public void thing(String var1) {
        this.thing = var1;
    }

    public void of(String var1) {
        this.of = var1;
    }

    public void This(int var1) {
        this.darkness = var1;
    }

    public int of() {
        return this.I;
    }

    public void thing(int var1) {
        this.I = var1;
    }

    public void This(boolean var1) {
        this.acknowledge = var1;
    }

    public void of(int var1) {
        this.From = var1;
    }

    public void darkness(int var1) {
        this.The = var1;
    }

    public void I(int var1) {
        this.mine = var1;
    }

    public void darkness(String var1) {
        this.Tempest = var1;
    }

    public String darkness() {
        return this.V;
    }

    public void I(String var1) {
        this.V = var1;
    }

    public String toString() {
        return "ThemeEffectInfo [filter=" + this.This + ", path=" + this.thing + ", begintime=" + this.darkness + ", duration=" + this.I + ", repeat=" + this.acknowledge + ", images=" + this.mine + ", imageName=" + this.Tempest + ", filterType=" + this.V + "]";
    }

    public M This(neww var1) {
        File var2;
        Options var3;
        if (!"png".equalsIgnoreCase(this.thing()) && !"image".equalsIgnoreCase(this.V)) {
            if ("screen".equalsIgnoreCase(this.thing())) {
                BlendVisualM var12;
                if ("video".equalsIgnoreCase(this.V)) {
                    tryy var9 = new tryy();
                    int var11 = EnhanceVideoEditor.getMediaInfo(this.thing, var9, (doo) null);
                    if (var11 > 0) {
                        var12 = new BlendVisualM(this.thing, var11, var9.getVideoWidth(), var9.getVideoHeight());
                        var12.setIntrinsicDuration(Math.max(this.I, var11));
                        var12.setTimelineRange(this.darkness, this.acknowledge ? -var1.i() : this.darkness + this.I);
                        return var12;
                    }
                } else if ("image".equalsIgnoreCase(this.V)) {
                    var2 = new File(this.thing, String.format(Locale.getDefault(), "%s%d.png", this.Tempest, 0));
                    if (var2.exists() && this.mine == 1) {
                        var3 = new Options();
                        var3.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(var2.getAbsolutePath(), var3);
                        if (var3.outWidth > 0 && var3.outHeight > 0) {
                            var12 = new BlendVisualM((new File(this.thing, String.format(Locale.getDefault(), "%s%d.png", this.Tempest, 0))).getAbsolutePath(), Math.max(this.I, 1), var3.outWidth, var3.outHeight);
                            var12.setTimelineRange(this.darkness, this.acknowledge ? -var1.i() : this.darkness + this.I);
                            return var12;
                        }
                    }
                }
            } else if ("acv".equalsIgnoreCase(this.thing()) && this.of() > 0) {
                BlendVisualM var10 = new BlendVisualM(this.thing, this.of(), 0, 0, 65536, (String) null);
                var10.setTimelineRange(this.darkness, this.darkness + this.of());
                return var10;
            }
        } else {
            var2 = new File(this.thing, String.format(Locale.getDefault(), "%s%d.png", this.Tempest, 0));
            if (var2.exists() && this.mine > 0) {
                var3 = new Options();
                var3.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(var2.getAbsolutePath(), var3);
                if (var3.outWidth > 0 && var3.outHeight > 0) {
                    if (this.I == 0) {
                        this.I = this.mine * 100;
                    }

                    long var4 = (long) (this.I / this.mine);
                    SEO var6 = new SEO(var3.outWidth, var3.outHeight);
                    int var7 = Math.max(var1.V(), this.darkness);
                    var6.setTimelineRange(var7, var7 + this.I);

                    for (int var8 = 0; var8 < this.mine; ++var8) {
                        var6.addMediaFilePath(var4 * (long) var8, (new File(this.thing, String.format(Locale.getDefault(), "%s%d.png", this.Tempest, var8))).getAbsolutePath());
                    }

                    var6.setIntrinsicDuration(this.I);
                    if (this.acknowledge) {
                        var6.setTimelineRange(var7, -var1.i());
                        var6.setRepeatStartIndex(0);
                    } else if (this.From >= 0) {
                        var6.setRepeatStartIndex(this.From);
                        var6.setTimelineRange(var7, -var1.i());
                        if (this.The >= 0) {
                            var6.setRepeatEndIndex(this.The);
                        }
                    }

                    return var6;
                }
            }
        }

        return null;
    }

    public M thing(neww var1) {
        File var2;
        Options var3;
        if (!"png".equalsIgnoreCase(this.thing()) && !"image".equalsIgnoreCase(this.V)) {
            tryy var9;
            int var11;
            BlendVisualM var12;
            if ("screen".equalsIgnoreCase(this.thing())) {
                if ("video".equalsIgnoreCase(this.V)) {
                    var9 = new tryy();
                    var11 = EnhanceVideoEditor.getMediaInfo(this.thing, var9, (doo) null);
                    if (var11 > 0) {
                        var12 = new BlendVisualM(this.thing, var11, var9.getVideoWidth(), var9.getVideoHeight());
                        var12.setIntrinsicDuration(Math.max(this.I, var11));
                        var12.setTimelineRange(this.darkness, this.acknowledge ? -var1.i() : this.darkness + this.I);
                        return var12;
                    }
                } else if ("image".equalsIgnoreCase(this.V)) {
                    var2 = new File(this.thing, String.format(Locale.getDefault(), "%s%05d.png", this.Tempest, 0));
                    if (var2.exists() && this.mine == 1) {
                        var3 = new Options();
                        var3.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(var2.getAbsolutePath(), var3);
                        if (var3.outWidth > 0 && var3.outHeight > 0) {
                            var12 = new BlendVisualM((new File(this.thing, String.format(Locale.getDefault(), "%s%5d.png", this.Tempest, 0))).getAbsolutePath(), Math.max(this.I, 1), var3.outWidth, var3.outHeight);
                            var12.setTimelineRange(this.darkness, this.acknowledge ? -var1.i() : this.darkness + this.I);
                            return var12;
                        }
                    }
                }
            } else if ("acv".equalsIgnoreCase(this.thing())) {
                if (this.of() > 0) {
                    BlendVisualM var10 = new BlendVisualM(this.thing, this.of(), 0, 0, 65536, (String) null);
                    var10.setTimelineRange(this.darkness, this.darkness + this.of());
                    return var10;
                }
            } else if ("mask".equalsIgnoreCase(this.thing())) {
                var9 = new tryy();
                var11 = EnhanceVideoEditor.getMediaInfo(this.thing, var9, (doo) null);
                if (var11 > 0) {
                    var12 = new BlendVisualM(this.thing, var11, var9.getVideoWidth(), var9.getVideoHeight(), 4, this.of);
                    var12.setIntrinsicDuration(Math.max(this.I, var11));
                    var12.setTimelineRange(this.darkness, this.acknowledge ? -var1.i() : this.darkness + this.I);
                    return var12;
                }
            }
        } else {
            var2 = new File(this.thing, String.format(Locale.getDefault(), "%s%05d.png", this.Tempest, 0));
            if (var2.exists() && this.mine > 0) {
                var3 = new Options();
                var3.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(var2.getAbsolutePath(), var3);
                if (var3.outWidth > 0 && var3.outHeight > 0) {
                    if (this.I == 0) {
                        this.I = this.mine * 100;
                    }

                    long var4 = (long) (this.I / this.mine);
                    SEO var6 = new SEO(var3.outWidth, var3.outHeight);
                    int var7 = Math.max(var1.V(), this.darkness);
                    var6.setTimelineRange(var7, var7 + this.I);

                    for (int var8 = 0; var8 < this.mine; ++var8) {
                        var6.addMediaFilePath(var4 * (long) var8, (new File(this.thing, String.format(Locale.getDefault(), "%s%05d.png", this.Tempest, var8))).getAbsolutePath());
                    }

                    var6.setIntrinsicDuration(this.I);
                    if (this.acknowledge) {
                        var6.setTimelineRange(var7, -var1.i());
                        var6.setRepeatStartIndex(0);
                    } else if (this.From >= 0) {
                        var6.setRepeatStartIndex(this.From);
                        var6.setTimelineRange(var7, -var1.i());
                        if (this.The >= 0) {
                            var6.setRepeatEndIndex(this.The);
                        }
                    }

                    return var6;
                }
            }
        }

        return null;
    }
}
