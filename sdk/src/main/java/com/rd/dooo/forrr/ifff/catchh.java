package com.rd.dooo.forrr.ifff;

import com.rd.dooo.dooo.dooo.classs;
import com.rd.dooo.forrr.dooo.intt;
import com.rd.vecore.graphics.Paint.Cap;
import com.rd.vecore.graphics.Paint.Join;

import java.util.List;

public class catchh implements com.rd.dooo.forrr.ifff.iff {
    private final String This;
    private final com.rd.dooo.forrr.dooo.iff thing;
    private final List<com.rd.dooo.forrr.dooo.iff> of;
    private final com.rd.dooo.forrr.dooo.doo darkness;
    private final intt I;
    private final com.rd.dooo.forrr.dooo.iff acknowledge;
    private final catchh.doo mine;
    private final catchh.iff From;

    public catchh(String var1, com.rd.dooo.forrr.dooo.iff var2, List<com.rd.dooo.forrr.dooo.iff> var3, com.rd.dooo.forrr.dooo.doo var4, intt var5, com.rd.dooo.forrr.dooo.iff var6, catchh.doo var7, catchh.iff var8) {
        this.This = var1;
        this.thing = var2;
        this.of = var3;
        this.darkness = var4;
        this.I = var5;
        this.acknowledge = var6;
        this.mine = var7;
        this.From = var8;
    }

    public com.rd.dooo.dooo.dooo.iff This(com.rd.dooo.intt var1, com.rd.dooo.forrr.forrr.doo var2) {
        return new classs(var1, var2, this);
    }

    public String This() {
        return this.This;
    }

    public com.rd.dooo.forrr.dooo.doo thing() {
        return this.darkness;
    }

    public intt of() {
        return this.I;
    }

    public com.rd.dooo.forrr.dooo.iff darkness() {
        return this.acknowledge;
    }

    public List<com.rd.dooo.forrr.dooo.iff> I() {
        return this.of;
    }

    public com.rd.dooo.forrr.dooo.iff acknowledge() {
        return this.thing;
    }

    public catchh.doo mine() {
        return this.mine;
    }

    public catchh.iff From() {
        return this.From;
    }

    public static enum iff {
        Miter,
        Round,
        Bevel;

        private iff() {
        }

        public Join toPaintJoin() {
            switch (this.ordinal()) {
                case 1:
                    return Join.BEVEL;
                case 2:
                    return Join.MITER;
                case 3:
                    return Join.ROUND;
                default:
                    return null;
            }
        }
    }

    public static enum doo {
        Butt,
        Round,
        Unknown;

        private doo() {
        }

        public Cap toPaintCap() {
            switch (this.ordinal()) {
                case 1:
                    return Cap.BUTT;
                case 2:
                    return Cap.ROUND;
                case 3:
                default:
                    return Cap.SQUARE;
            }
        }
    }
}
