package com.rd.veuisdk;

import com.rd.vecore.Music;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.models.caption.CaptionObject;
import com.rd.veuisdk.fragment.AudioInfo;
import com.rd.veuisdk.model.StickerInfo;
import com.rd.veuisdk.model.WordInfo;
import com.rd.veuisdk.newww.doo;
import com.rd.veuisdk.newww.forr;
import com.rd.veuisdk.newww.iff;
import com.rd.veuisdk.utils.switchh;

import java.util.ArrayList;
import java.util.Iterator;

public class elsee {
    private final String thing = "vparams";
    private static elsee of = new elsee();
    private int darkness = 0;
    private int I = 0;
    private int acknowledge = 0;
    public static double This = -1.0D;
    private int mine;
    private ArrayList<WordInfo> From = new ArrayList();
    private ArrayList<StickerInfo> The = new ArrayList();
    private double Tempest = -1.0D;
    private ArrayList<AudioInfo> V = new ArrayList();
    private Music i;

    public elsee() {
    }

    public static elsee This() {
        return of;
    }

    public int thing() {
        return this.acknowledge;
    }

    public void This(int var1) {
        this.acknowledge = var1;
    }

    public int of() {
        return this.darkness;
    }

    public void thing(int var1) {
        int var2 = this.From.size();
        int var3 = var1 - this.darkness;

        int var4;
        for (var4 = 0; var4 < var2; ++var4) {
            WordInfo var5 = (WordInfo) this.From.get(var4);
            var5.of(var3);
        }

        var2 = this.The.size();

        for (var4 = 0; var4 < var2; ++var4) {
            StickerInfo var7 = (StickerInfo) this.The.get(var4);
            var7.of(var3);
        }

        Iterator var6 = this.V.iterator();

        while (var6.hasNext()) {
            AudioInfo var8 = (AudioInfo) var6.next();
            var8.This(switchh.This(var3));
        }

        this.darkness = var1;
    }

    public int darkness() {
        return this.I;
    }

    public void of(int var1) {
        this.I = var1;
    }

    public int I() {
        return this.mine;
    }

    public void darkness(int var1) {
        this.mine = var1;
    }

    public void This(ArrayList<WordInfo> var1) {
        this.From.clear();
        this.From.addAll(var1);
    }

    public void This(double var1) {
        this.Tempest = var1;
    }

    public ArrayList<WordInfo> acknowledge() {
        int var1 = this.I();
        ArrayList var2 = new ArrayList();
        int var3 = this.From.size();

        for (int var4 = 0; var4 < var3; ++var4) {
            WordInfo var5 = (WordInfo) this.From.get(var4);
            if (var5.From() < (long) var1) {
                if (var5.The() > (long) var1) {
                    var5 = new WordInfo(var5);
                    var5.thing((long) var1);
                }

                var2.add(var5);
            }
        }

        return var2;
    }

    public void thing(ArrayList<StickerInfo> var1) {
        this.The.clear();
        this.The.addAll(var1);
    }

    public ArrayList<StickerInfo> mine() {
        int var1 = this.mine;
        ArrayList var2 = new ArrayList();
        int var3 = this.The.size();

        for (int var4 = 0; var4 < var3; ++var4) {
            StickerInfo var5 = (StickerInfo) this.The.get(var4);
            if (var5.From() < (long) var1) {
                if (var5.The() > (long) var1) {
                    var5 = new StickerInfo(var5);
                    var5.thing((long) var1);
                }

                var2.add(var5);
            }
        }

        return var2;
    }

    public ArrayList<StickerInfo> From() {
        int var1 = this.mine;
        ArrayList var2 = new ArrayList();
        if (null != this.The && this.The.size() > 0) {
            Iterator var3 = this.The.iterator();

            while (var3.hasNext()) {
                StickerInfo var4 = (StickerInfo) var3.next();
                if (null != var4 && var4.The() <= (long) var1) {
                    var2.add(var4);
                }
            }
        }

        return var2;
    }

    public ArrayList<StickerInfo> The() {
        return this.The;
    }

    public void Tempest() {
        int var1 = this.From.size();

        int var2;
        for (var2 = 0; var2 < var1; ++var2) {
            ((WordInfo) this.From.get(var2)).By();
        }

        this.From.clear();
        iff.darkness().acknowledge();
        doo.darkness().I();
        forr.This();
        if (null != this.i) {
            this.i = null;
        }

        var1 = this.V.size();

        for (var2 = 0; var2 < var1; ++var2) {
            ((AudioInfo) this.V.get(var2)).mine();
        }

        this.V.clear();
        var1 = this.The.size();

        for (var2 = 0; var2 < var1; ++var2) {
            ((StickerInfo) this.The.get(var2)).What();
        }

        this.The.clear();
        AEActivity.thing = 0;
    }

    public void of(ArrayList<AudioInfo> var1) {
        this.V.clear();
        this.V.addAll(var1);
    }

    public ArrayList<AudioInfo> V() {
        int var1 = this.I();
        ArrayList var2 = new ArrayList();
        int var3 = this.V.size();

        for (int var4 = 0; var4 < var3; ++var4) {
            AudioInfo var5 = (AudioInfo) this.V.get(var4);
            if (var5.thing() < var1) {
                if (var5.of() > var1) {
                    var5 = new AudioInfo(var5);
                    var5.thing(var1);
                }

                var2.add(var5);
            }
        }

        return var2;
    }

    public void I(int var1) {
        int var2;
        for (var2 = 0; var2 < this.V.size(); ++var2) {
            AudioInfo var3 = (AudioInfo) this.V.get(var2);
            if (var3.of() > var1) {
                var3.mine();
                this.V.remove(var2);
                --var2;
            }
        }

        for (var2 = 0; var2 < this.From.size(); ++var2) {
            WordInfo var4 = (WordInfo) this.From.get(var2);
            if (var4.The() > (long) var1) {
                this.From.remove(var2);
            }
        }

        for (var2 = 0; var2 < this.The.size(); ++var2) {
            StickerInfo var5 = (StickerInfo) this.The.get(var2);
            if (var5.The() > (long) var1) {
                this.The.remove(var2);
                --var2;
            }
        }

        if (null != this.i) {
            if (switchh.This(this.i.getTimelineStart()) > var1) {
                this.i = null;
            } else if (switchh.This(this.i.getTimelineEnd()) > var1) {
                this.i.setTimelineRange(this.i.getTimelineEnd(), switchh.This(var1));
            }
        }

    }

    public void This(Music var1) {
        this.i = var1;
    }

    public void i() {
        if (null != this.i) {
            this.i = null;
        }

    }

    public Music Though() {
        if (null != this.i) {
            this.i.setTimelineRange(switchh.This(this.darkness), -switchh.This(this.I));
            this.i.setFadeInOut(1.5F, 1.5F);
            return this.i;
        } else {
            return null;
        }
    }

    public ArrayList<CaptionObject> thisss() {
        ArrayList var1 = new ArrayList();
        if (null != this.From && this.From.size() > 0) {
            Iterator var2 = this.From.iterator();

            while (var2.hasNext()) {
                WordInfo var3 = (WordInfo) var2.next();
                if (var3.The() <= (long) this.mine) {
                    var1.add(var3.there());
                } else if (var3.From() < (long) this.mine && (long) this.mine <= var3.The()) {
                    var3.thing((long) this.mine);

                    try {
                        var3.there().apply(false);
                    } catch (InvalidArgumentException var5) {
                        var5.printStackTrace();
                    }
                }
            }
        }

        return var1;
    }
}
