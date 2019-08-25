package com.rd.dooo.forrr.forrr;

import com.rd.dooo.forr;
import com.rd.dooo.forrr.dooo.elsee;
import com.rd.dooo.forrr.dooo.gotoo;
import com.rd.dooo.forrr.dooo.longg;
import com.rd.dooo.forrr.ifff.bytee;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;

public class intt {
    private List<com.rd.dooo.forrr.ifff.iff> This;
    private forr thing;
    private String of;
    private long darkness;
    private intt.doo I;
    private long acknowledge;
    private String mine;
    private List<bytee> From;
    private longg The;
    private int Tempest;
    private int V;
    private int i;
    private float Though;
    private float thiss;
    private int be;
    private int madness;
    private elsee yet;
    private gotoo there;
    private com.rd.dooo.forrr.dooo.iff is;
    private List<com.rd.dooo.tryyy.doo<Float>> method;
    private intt.iff in;

    public intt(List<com.rd.dooo.forrr.ifff.iff> var1, forr var2, String var3, long var4, intt.doo var6, long var7, String var9, List<bytee> var10, longg var11, int var12, int var13, int var14, float var15, float var16, int var17, int var18, elsee var19, gotoo var20, List<com.rd.dooo.tryyy.doo<Float>> var21, intt.iff var22, com.rd.dooo.forrr.dooo.iff var23) {
        intt.this.This = var1;
        intt.this.thing = var2;
        intt.this.of = var3;
        intt.this.darkness = var4;
        intt.this.I = var6;
        intt.this.acknowledge = var7;
        intt.this.mine = var9;
        intt.this.From = var10;
        intt.this.The = var11;
        intt.this.Tempest = var12;
        intt.this.V = var13;
        intt.this.i = var14;
        intt.this.Though = var15;
        intt.this.thiss = var16;
        intt.this.be = var17;
        intt.this.madness = var18;
        intt.this.yet = var19;
        intt.this.there = var20;
        intt.this.method = var21;
        intt.this.in = var22;
        intt.this.is = var23;
    }

    public forr This() {
        return intt.this.thing;
    }

    float thing() {
        return intt.this.Though;
    }

    float of() {
        return intt.this.thiss / intt.this.thing.The();
    }

    public List<com.rd.dooo.tryyy.doo<Float>> darkness() {
        return intt.this.method;
    }

    public long I() {
        return intt.this.darkness;
    }

    public String acknowledge() {
        return intt.this.of;
    }

    public String mine() {
        return intt.this.mine;
    }

    int From() {
        return intt.this.be;
    }

    int The() {
        return intt.this.madness;
    }

    List<bytee> Tempest() {
        return intt.this.From;
    }

    public intt.doo V() {
        return intt.this.I;
    }

    intt.iff i() {
        return intt.this.in;
    }

    long Though() {
        return intt.this.acknowledge;
    }

    List<com.rd.dooo.forrr.ifff.iff> thisss() {
        return intt.this.This;
    }

    public longg be() {
        return intt.this.The;
    }

    int madness() {
        return intt.this.i;
    }

    int yet() {
        return intt.this.V;
    }

    int there() {
        return intt.this.Tempest;
    }

    com.rd.dooo.forrr.dooo.iff is() {
        return intt.this.is;
    }

    public String toString() {
        return intt.this.This("");
    }

    public String This(String var1) {
        StringBuilder var2 = new StringBuilder();
        var2.append(var1).append(intt.this.acknowledge()).append("\n");
        intt var3 = intt.this.thing.This(intt.this.Though());
        if (var3 != null) {
            var2.append("\t\tParents: ").append(var3.acknowledge());

            for (var3 = intt.this.thing.This(var3.Though()); var3 != null; var3 = intt.this.thing.This(var3.Though())) {
                var2.append("->").append(var3.acknowledge());
            }

            var2.append(var1).append("\n");
        }

        if (!intt.this.Tempest().isEmpty()) {
            var2.append(var1).append("\tMasks: ").append(intt.this.Tempest().size()).append("\n");
        }

        if (intt.this.there() != 0 && intt.this.yet() != 0) {
            var2.append(var1).append("\tBackground: ").append(String.format(Locale.US, "%dx%d %X\n", intt.this.there(), intt.this.yet(), intt.this.madness()));
        }

        if (!intt.this.This.isEmpty()) {
            var2.append(var1).append("\tShapes:\n");
            Iterator var4 = intt.this.This.iterator();

            while (var4.hasNext()) {
                Object var5 = var4.next();
                var2.append(var1).append("\t\t").append(var5).append("\n");
            }
        }

        return var2.toString();
    }

    public static enum iff {
        None,
        Add,
        Invert,
        Unknown;

        private iff() {
        }
    }

    public static enum doo {
        PreComp,
        Solid,
        Image,
        Null,
        Shape,
        Text,
        Unknown;

        private doo() {
        }
    }
}
