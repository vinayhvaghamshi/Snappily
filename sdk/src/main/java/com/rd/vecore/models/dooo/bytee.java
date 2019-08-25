package com.rd.vecore.models.dooo;

import android.graphics.RectF;

import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.AEFragmentInfo.LayerInfo;
import com.rd.vecore.models.AEFragmentInfo.LayerType;
import com.rd.vecore.models.AEFragmentInfo.TimeLine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class bytee implements LayerInfo, Comparable<bytee> {
    private String This;
    private String thing;
    private float of;
    private List<TimeLine> darkness;
    private String I;
    private LayerType acknowledge;
    private String mine;
    private MediaObject From;
    private float The;
    private Comparator<TimeLine> Tempest;

    public bytee(String var1, String var2, float var3) {
        this.acknowledge = LayerType.UNKNOWN;
        this.mine = "LayerInfoImp";
        this.The = 1.0F;
        this.Tempest = new Comparator<TimeLine>() {
            @Override
            public int compare(TimeLine obj1, TimeLine obj2) {
                if (obj1 == obj2) {
                    return 0;
                }
                if (obj1 == null) {
                    return -1;
                }
                if (obj2 == null) {
                    return 1;
                }
                return 0;
            }

            public int This(TimeLine var1, TimeLine var2) {
                return Float.compare(var1.getStartTime(), var2.getStartTime());
            }
        };
        this.This = var1;
        this.thing = var2;
        this.of = var3;
        this.darkness = new ArrayList();
    }

    public int This(bytee var1) {
        TimeLine var2 = this.I();
        TimeLine var3 = var1.I();
        if (null != var2 && null != var3) {
            if (var2.getStartTime() < var3.getStartTime()) {
                return -1;
            } else {
                return var2.getStartTime() == var3.getStartTime() ? -1 : 1;
            }
        } else {
            return 0;
        }
    }

    public LayerType getLayerType() {
        return this.acknowledge;
    }

    public LayerInfo setLayerType(LayerType var1) {
        this.acknowledge = var1;
        return this;
    }

    public String getName() {
        return this.This;
    }

    public String getRefId() {
        return this.thing;
    }

    public void setMediaObject(MediaObject var1) {
        this.From = var1;
    }

    public MediaObject getMediaObject() {
        return this.From;
    }

    public float This() {
        float var1 = 1.0F;

        bytee.doo var4;
        for (Iterator var2 = this.getTimeLine().iterator(); var2.hasNext(); var1 = var4.This() < var1 ? var4.This() : var1) {
            TimeLine var3 = (TimeLine) var2.next();
            var4 = (bytee.doo) var3;
        }

        return var1;
    }

    public String getPath() {
        return this.I;
    }

    public void This(RectF var1) {
        if (null != var1) {
            this.The = var1.width() / var1.height();
        } else {
            this.The = 1.0F;
        }

    }

    public void setPath(String var1) {
        this.I = var1;
    }

    public float getAsp() {
        return this.The;
    }

    public float thing() {
        float var1 = 0.0F;

        bytee.doo var4;
        for (Iterator var2 = this.getTimeLine().iterator(); var2.hasNext(); var1 = var4.thing() > var1 ? var4.thing() : var1) {
            TimeLine var3 = (TimeLine) var2.next();
            var4 = (bytee.doo) var3;
        }

        return var1;
    }

    public float getEndTime() {
        return this.thing() * this.of;
    }

    public float getStartTime() {
        return this.This() * this.of;
    }

    public List<TimeLine> getTimeLine() {
        return this.darkness;
    }

    public boolean of() {
        boolean var1 = false;
        Iterator var2 = this.darkness.iterator();

        while (var2.hasNext()) {
            TimeLine var3 = (TimeLine) var2.next();
            Iterator var4 = this.darkness.iterator();

            while (var4.hasNext()) {
                TimeLine var5 = (TimeLine) var4.next();
                if (!var5.equals(var3) && var3.getStartTime() <= var5.getEndTime() && var3.getEndTime() >= var5.getStartTime()) {
                    var1 = true;
                    break;
                }
            }

            if (var1) {
                break;
            }
        }

        return var1;
    }

    public List<TimeLine> darkness() {
        ArrayList var1 = new ArrayList(this.darkness);
        Collections.sort(var1, this.Tempest);
        return var1;
    }

    public TimeLine I() {
        TimeLine var1 = null;
        if (null != this.darkness && this.darkness.size() > 0) {
            var1 = (TimeLine) this.darkness.get(0);
            int var2 = this.darkness.size();

            for (int var3 = 1; var3 < var2; ++var3) {
                TimeLine var4 = (TimeLine) this.darkness.get(var3);
                if (var4.getStartTime() < var1.getStartTime() || var4.getStartTime() == var1.getStartTime() && var4.getEndTime() < var1.getEndTime()) {
                    var1 = var4;
                }
            }
        }

        return var1;
    }

    public void This(TimeLine var1) {
        this.darkness.add(var1);
    }

    public String toString() {
        return "LayerInfoImpl{name='" + this.This + '\'' + ", refId='" + this.thing + '\'' + ", mDuration=" + this.of + ", mListTimeLine=" + this.darkness + ", path='" + this.I + '\'' + ", mLayerType=" + this.acknowledge + ", mMediaObject=" + this.From + ", asp=" + this.The + '}';
    }

    @Override
    public int compareTo(bytee o) {
        return 0;
    }

    public static class doo implements TimeLine {
        private float This;
        private float thing;
        private float of;

        public doo(float var1, float var2, float var3) {
            this.This = Math.min(1.0F, Math.max(0.0F, var1));
            this.thing = Math.min(1.0F, Math.max(0.0F, var2));
            this.of = var3;
        }

        public float This() {
            return this.This;
        }

        public float thing() {
            return this.thing;
        }

        public String toString() {
            return "Timeline{start:" + this.This + "end:" + this.thing + '}';
        }

        public float getStartTime() {
            return this.This * this.of;
        }

        public float getEndTime() {
            return this.thing * this.of;
        }
    }
}
