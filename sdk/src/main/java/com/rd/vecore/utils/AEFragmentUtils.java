package com.rd.vecore.utils;

import android.graphics.RectF;
import android.util.Log;
import com.rd.dooo.forr;
import com.rd.dooo.neww;
import com.rd.dooo.forrr.doo;
import com.rd.dooo.forrr.dooo.thisss;
import com.rd.dooo.forrr.forrr.intt;
import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.lib.utils.ThreadPoolUtils.ThreadPoolRunnable;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.models.AECustomTextInfo;
import com.rd.vecore.models.AEFragmentInfo;
import com.rd.vecore.models.AETextFocusTimeLine;
import com.rd.vecore.models.AEFragmentInfo.TimeLine;
import com.rd.vecore.models.dooo.bytee;
import com.rd.vecore.models.dooo.iff;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class AEFragmentUtils {
    public AEFragmentUtils() {
    }

    public static AEFragmentInfo loadSync(String var0) throws InvalidArgumentException {
        return loadSync((String)var0, (List)null);
    }

    public static AEFragmentInfo loadSync(String var0, List<AECustomTextInfo> var1) throws InvalidArgumentException {
        FileInputStream var2 = null;
        AEFragmentInfo var3 = null;

        try {
            var2 = new FileInputStream(var0);
            if (null != var2) {
                var3 = loadSync((InputStream)var2, var1);
            }
        } catch (IOException var12) {
            throw new InvalidArgumentException(var12.getMessage());
        } finally {
            if (null != var2) {
                try {
                    var2.close();
                } catch (IOException var11) {
                    var11.printStackTrace();
                }

                var2 = null;
            }

        }

        return var3;
    }

    public static AEFragmentInfo loadSync(InputStream var0) throws InvalidArgumentException {
        return loadSync((InputStream)var0, (List)null);
    }

    public static AEFragmentInfo loadSync(InputStream var0, List<AECustomTextInfo> var1) throws InvalidArgumentException {
        if (var0 == null) {
            throw new InvalidArgumentException("null stream");
        } else {
            try {
                AEFragmentInfo var2 = thing(var0, var1);
                if (var2 != null) {
                    return var2;
                } else {
                    throw new InvalidArgumentException("Invalid AE fragment.");
                }
            } catch (Exception var3) {
                var3.printStackTrace();
                throw new InvalidArgumentException("Invalid AE fragment.");
            }
        }
    }

    private static AEFragmentInfo thing(InputStream var0, List<AECustomTextInfo> var1) {
        forr var2 = com.rd.dooo.forr.doo.This(var0, true);
        if (var2 == null) {
            return null;
        } else {
            iff var3 = new iff(var2);
            ArrayList var4 = new ArrayList();
            if (var1 != null) {
                List var5 = This(var2);
                float var6 = 0.0F;
                int var7 = var1.size() < var5.size() ? var1.size() : var5.size();

                for(int var8 = 0; var8 < var7; ++var8) {
                    AECustomTextInfo var9 = (AECustomTextInfo)var1.get(var8);
                    AETextFocusTimeLine var10 = (AETextFocusTimeLine)var5.get(var8);
                    float var11 = var2.acknowledge() * var9.getEndTime();
                    float var12 = var11 - var10.getEndFrame() + 1.0F;
                    var6 += var12;
                    float var13 = var10.getStartFrame();
                    Iterator var14 = var2.mine().iterator();

                    while(var14.hasNext()) {
                        intt var15 = (intt)var14.next();
                        This(var15, var13, var12);
                    }

                    var14 = var5.iterator();

                    while(var14.hasNext()) {
                        AETextFocusTimeLine var18 = (AETextFocusTimeLine)var14.next();
                        if (var18.getStartFrame() > var13) {
                            var18.setStartFrame(var18.getStartFrame() + var12);
                        }

                        if (var18.getEndFrame() > var13) {
                            var18.setEndFrame(var18.getEndFrame() + var12);
                        }
                    }
                }

                var2.This(var2.I() + var6);
            }

            Iterator var16 = var2.mine().iterator();

            while(var16.hasNext()) {
                intt var17 = (intt)var16.next();
                This(var2.From(), var4, var17, 0.0F, 0.0F);
            }

            var3.This(var4);
            return var3;
        }
    }

    public static void load(final InputStream var0, final AEFragmentUtils.AEFragmentListener var1) throws InvalidArgumentException {
        if (var0 == null) {
            throw new InvalidArgumentException("null stream");
        } else {
            try {
                ThreadPoolUtils.executeEx(new ThreadPoolRunnable() {
                    AEFragmentInfo This;
                    private int darkness;
                    private String I;

                    public void onBackground() {
                        try {
                            this.This = AEFragmentUtils.thing(var0, (List)null);
                            if (null == this.This) {
                                this.darkness = VirtualVideo.RESULT_EDITOR_NO_MEDIA;
                                this.I = "Invalid AE fragment.";
                            }
                        } catch (Exception var2) {
                            var2.printStackTrace();
                            this.darkness = VirtualVideo.RESULT_EDITOR_NO_MEDIA;
                            this.I = "Invalid AE fragment.";
                        }

                    }

                    public void onEnd() {
                        if (this.This != null) {
                            var1.onLoadComplete(this.This);
                        } else {
                            var1.onLoadFailed(this.darkness, this.I);
                        }

                    }
                });
            } catch (Exception var3) {
                throw new InvalidArgumentException("Invalid AE frament", var3);
            }
        }
    }

    public static void load(String var0, AEFragmentUtils.AEFragmentListener var1) throws InvalidArgumentException {
        FileInputStream var2 = null;
        try {
            var2 = new FileInputStream(var0);
            load((InputStream)var2, var1);
        } catch (IOException var4) {
            if (var1 != null) {
                var1.onLoadFailed(VirtualVideo.RESULT_CORE_ERROR_UNKNOWN, var4.getMessage());
            }
        } catch (Exception ignored) {

        }
    }

    private static void This(Map<String, neww> var0, List<bytee> var1, intt var2, float var3, float var4) {
        float var5 = var2.This().of() / 1000.0F;
        if (var2.V().equals(com.rd.dooo.forrr.forrr.intt.doo.Image)) {
            Iterator var6 = var2.darkness().iterator();

            while(true) {
                com.rd.dooo.tryyy.doo var7;
                do {
                    if (!var6.hasNext()) {
                        return;
                    }

                    var7 = (com.rd.dooo.tryyy.doo)var6.next();
                } while((Float)var7.This == 0.0F);

                float var8 = var7.thing();
                float var9 = var7.of();
                float var10 = var3 + var8;
                float var11 = var3 + var9;
                Iterator var12 = var1.iterator();

                while(var12.hasNext()) {
                    bytee var13 = (bytee)var12.next();
                    if (var13.getRefId().equals(var2.mine())) {
                        Iterator var14 = var13.getTimeLine().iterator();

                        com.rd.vecore.models.dooo.bytee.doo var16;
                        do {
                            if (!var14.hasNext()) {
                                var13.This(new com.rd.vecore.models.dooo.bytee.doo(var10, var11, var5));
                                return;
                            }

                            TimeLine var15 = (TimeLine)var14.next();
                            var16 = (com.rd.vecore.models.dooo.bytee.doo)var15;
                        } while(var16.This() != var10 || var16.thing() != var11);

                        return;
                    }
                }

                String var25 = var2.acknowledge();
                String var26 = var2.mine();
                bytee var27 = new bytee(var25, var26, var5);
                var27.This(new com.rd.vecore.models.dooo.bytee.doo(var10, var11, var5));
                neww var28 = (neww)var0.get(var2.mine());
                if (null != var28) {
                    var27.This(new RectF(0.0F, 0.0F, (float)var28.This(), (float)var28.thing()));
                }

                var1.add(var27);
            }
        } else if (var2.V().equals(com.rd.dooo.forrr.forrr.intt.doo.PreComp)) {
            float var17 = 0.0F;
            float var18 = 0.0F;
            Iterator var19 = var2.darkness().iterator();

            while(var19.hasNext()) {
                com.rd.dooo.tryyy.doo var21 = (com.rd.dooo.tryyy.doo)var19.next();
                if ((Float)var21.This != 0.0F) {
                    var17 = var21.thing();
                    var18 = var21.of();
                }
            }

            List var20 = var2.This().thing(var2.mine());
            if (var20 != null) {
                int var22 = 0;

                for(Iterator var23 = var20.iterator(); var23.hasNext(); ++var22) {
                    intt var24 = (intt)var23.next();
                    This(var0, var1, var24, var17, var18);
                }
            }
        }

    }

    private static List<AETextFocusTimeLine> This(forr var0) {
        ArrayList var1 = new ArrayList();
        ArrayList var2 = new ArrayList();
        Iterator var3 = var0.mine().iterator();

        intt var4;
        while(var3.hasNext()) {
            var4 = (intt)var3.next();
            var2.addAll(This(var4));
        }

        Collections.sort(var2, new Comparator<intt>() {
            @Override
            public int compare(intt obj1, intt obj2) {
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

            public int This(intt var1, intt var2) {
                float var3 = 0.0F;
                float var4 = 0.0F;
                Iterator var5 = var1.darkness().iterator();

                com.rd.dooo.tryyy.doo var6;
                while(var5.hasNext()) {
                    var6 = (com.rd.dooo.tryyy.doo)var5.next();
                    if ((Float)var6.This == 1.0F) {
                        var3 = var6.darkness;
                    }
                }

                var5 = var2.darkness().iterator();

                while(var5.hasNext()) {
                    var6 = (com.rd.dooo.tryyy.doo)var5.next();
                    if ((Float)var6.This == 1.0F) {
                        var4 = var6.darkness;
                    }
                }

                return (int)(var3 - var4);
            }
        });

        for(int var10 = 0; var10 < var2.size(); ++var10) {
            var4 = (intt)var2.get(var10);
            float var5 = thing(var4);
            float var6 = 0.0F;
            Iterator var11;
            com.rd.dooo.tryyy.doo var12;
            if (var10 == var2.size() - 1) {
                var11 = var4.darkness().iterator();

                while(var11.hasNext()) {
                    var12 = (com.rd.dooo.tryyy.doo)var11.next();
                    if ((Float)var12.This == 1.0F) {
                        var6 = var12.I;
                    }
                }
            } else {
                intt var7 = (intt)var2.get(var10 + 1);
                Iterator var8 = var7.darkness().iterator();

                while(var8.hasNext()) {
                    com.rd.dooo.tryyy.doo var9 = (com.rd.dooo.tryyy.doo)var8.next();
                    if ((Float)var9.This == 1.0F) {
                        var6 = var9.darkness;
                    }
                }
            }

            if (var10 == 0) {
                var11 = var4.darkness().iterator();

                while(var11.hasNext()) {
                    var12 = (com.rd.dooo.tryyy.doo)var11.next();
                    if ((Float)var12.This == 1.0F) {
                        var5 = var12.darkness;
                    }
                }
            }

            var1.add(new AETextFocusTimeLine(var5, var6));
        }

        return var1;
    }

    private static List<intt> This(intt var0) {
        ArrayList var1 = new ArrayList();
        if (var0.V().equals(com.rd.dooo.forrr.forrr.intt.doo.Image) && var0.acknowledge().contains("Replaceable")) {
            var1.add(var0);
        }

        if (var0.V().equals(com.rd.dooo.forrr.forrr.intt.doo.PreComp)) {
            List var2 = var0.This().thing(var0.mine());
            if (var2 != null) {
                Iterator var3 = var2.iterator();

                while(var3.hasNext()) {
                    intt var4 = (intt)var3.next();
                    var1.addAll(This(var4));
                }
            }
        }

        return var1;
    }

    private static float thing(intt var0) {
        ArrayList var1 = new ArrayList();
        float var2 = 0.0F;
        Iterator var3 = var0.darkness().iterator();

        com.rd.dooo.tryyy.doo var4;
        while(var3.hasNext()) {
            var4 = (com.rd.dooo.tryyy.doo)var3.next();
            if ((Float)var4.This == 1.0F) {
                var2 = var4.darkness;
            }
        }

        var3 = var0.be().This().thing().iterator();

        while(var3.hasNext()) {
            var4 = (com.rd.dooo.tryyy.doo)var3.next();
            if (var4.I > var2) {
                var1.add(var4.I);
            }
        }

        var3 = var0.be().I().thing().iterator();

        while(var3.hasNext()) {
            var4 = (com.rd.dooo.tryyy.doo)var3.next();
            if (var4.I > var2) {
                var1.add(var4.I);
            }
        }

        var3 = var0.be().of().thing().iterator();

        while(var3.hasNext()) {
            var4 = (com.rd.dooo.tryyy.doo)var3.next();
            if (var4.I > var2) {
                var1.add(var4.I);
            }
        }

        var3 = var0.be().darkness().thing().iterator();

        while(var3.hasNext()) {
            var4 = (com.rd.dooo.tryyy.doo)var3.next();
            if (var4.I > var2) {
                var1.add(var4.I);
            }
        }

        thisss var6 = var0.be().thing();
        if (var6 instanceof com.rd.dooo.forrr.dooo.neww) {
            Iterator var7 = ((com.rd.dooo.forrr.dooo.neww)var6).thing().iterator();

            while(var7.hasNext()) {
                com.rd.dooo.tryyy.doo var5 = (com.rd.dooo.tryyy.doo)var7.next();
                if (var5.I > var2) {
                    var1.add(var5.I);
                }
            }
        }

        return (Float)Collections.min(var1);
    }

    private static void This(intt var0, float var1, float var2) {
        Log.e("AEFragmentUtils", "name:" + var0.acknowledge() + ",type:" + var0.V() + "---------------------------");

        Iterator var3;
        com.rd.dooo.tryyy.doo var4;
        for(var3 = var0.darkness().iterator(); var3.hasNext(); Log.e("AEFragmentUtils", "inout:value:" + var4.This + ",se:" + var4.darkness + "---" + var4.I)) {
            var4 = (com.rd.dooo.tryyy.doo)var3.next();
            if (var4.darkness > var1) {
                var4.darkness += var2;
            }

            if (var4.I > var1) {
                var4.I = var4.I + var2;
            }
        }

        for(var3 = var0.be().This().thing().iterator(); var3.hasNext(); Log.e("AEFragmentUtils", "ap:" + var4.darkness + "---" + var4.I)) {
            var4 = (com.rd.dooo.tryyy.doo)var3.next();
            if (var4.darkness > var1) {
                var4.darkness += var2;
            }

            if (var4.I > var1) {
                var4.I = var4.I + var2;
            }
        }

        for(var3 = var0.be().I().thing().iterator(); var3.hasNext(); Log.e("AEFragmentUtils", "opacity:" + var4.darkness + "---" + var4.I)) {
            var4 = (com.rd.dooo.tryyy.doo)var3.next();
            if (var4.darkness > var1) {
                var4.darkness += var2;
            }

            if (var4.I > var1) {
                var4.I = var4.I + var2;
            }
        }

        var3 = var0.be().of().thing().iterator();

        while(var3.hasNext()) {
            var4 = (com.rd.dooo.tryyy.doo)var3.next();
            if (var4.darkness > var1) {
                var4.darkness += var2;
            }

            if (var4.I > var1) {
                var4.I = var4.I + var2;
            }
        }

        var3 = var0.be().darkness().thing().iterator();

        while(var3.hasNext()) {
            var4 = (com.rd.dooo.tryyy.doo)var3.next();
            if (var4.darkness > var1) {
                var4.darkness += var2;
            }

            if (var4.I > var1) {
                var4.I = var4.I + var2;
            }
        }

        thisss var7 = var0.be().thing();
        if (var7 instanceof com.rd.dooo.forrr.dooo.neww) {
            Iterator var9 = ((com.rd.dooo.forrr.dooo.neww)var7).thing().iterator();

            while(var9.hasNext()) {
                com.rd.dooo.tryyy.doo var5 = (com.rd.dooo.tryyy.doo)var9.next();
                if (var5.darkness > var1) {
                    var5.darkness += var2;
                }

                if (var5.I > var1) {
                    var5.I = var5.I + var2;
                }
            }
        }

        if (var0.V().equals(com.rd.dooo.forrr.forrr.intt.doo.PreComp)) {
            List var10 = var0.This().thing(var0.mine());
            if (var10 != null) {
                Iterator var8 = var10.iterator();

                while(var8.hasNext()) {
                    intt var6 = (intt)var8.next();
                    This(var6, var1, var2);
                }
            }
        }

    }

    public interface AEFragmentListener {
        void onLoadComplete(AEFragmentInfo var1);

        void onLoadFailed(int var1, String var2);
    }
}
