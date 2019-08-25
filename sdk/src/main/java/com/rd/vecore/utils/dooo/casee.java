package com.rd.vecore.utils.dooo;

import android.graphics.Matrix;
import android.util.SparseArray;

import com.rd.vecore.models.EffectResourceStore;
import com.rd.vecore.models.EffectType;
import com.rd.vecore.models.dooo.intt;
import com.rd.xpk.editor.modal.AnimationEffects;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

public class casee {
    static Matrix This = new Matrix();
    private static Map<EffectType, casee.doo> thing = new HashMap();

    private static void This(EffectType var0, casee.doo var1) {
        thing.put(var0, var1);
    }

    public static List<AnimationEffects> This(intt var0) {
        if (var0.of() != null && var0.This() == -1) {
            casee.doo var2 = (casee.doo) thing.get(var0.of());
            return var0.darkness() < var0.I() && var2 != null ? var2.This(var0.darkness(), var0.I(), var0) : null;
        } else if (var0.This() != -1) {
            bytee var1 = new bytee(var0.This());
            return var0.darkness() < var0.I() && var1 != null ? var1.This(var0.darkness(), var0.I(), var0) : null;
        } else {
            return null;
        }
    }

    public static boolean This(List<intt> var0, List<intt> var1) {
        if (var1.size() <= 1) {
            return false;
        } else {
            int var2 = var1.size();
            SparseArray var3 = new SparseArray();
            intt var4 = null;
            int var5 = 0;

            int var14;
            do {
                var4 = (intt) var1.get(var5);
                boolean var7 = false;
                List var6;
                if (null != var4.of() && var4.This() == -1) {
                    var14 = var4.of().ordinal();
                    var6 = (List) var3.get(var14);
                } else {
                    var14 = var4.This();
                    var6 = (List) var3.get(var14);
                }

                if (null == var6) {
                    ArrayList var13 = new ArrayList();
                    var3.append(var14, var13);
                    var13.add(var4);

                    label100:
                    for (int var8 = var5 + 1; var8 < var1.size(); ++var8) {
                        intt var9 = (intt) var1.get(var8);
                        EffectType var10 = var9.of();
                        ListIterator var11;
                        if (var10 == var4.of() && var9.This() == var4.This()) {
                            if (!var9.This(var13)) {
                                var13.add(new intt(var9));
                            } else {
                                var9 = new intt(var9);
                                var9.thing(var13);
                                var11 = var13.listIterator();

                                while (var11.hasNext()) {
                                    if (var9.This((intt) var11.next())) {
                                        var11.remove();
                                    }
                                }

                                var13.add(var9);
                            }
                        } else {
                            var11 = var13.listIterator();

                            while (true) {
                                while (true) {
                                    if (!var11.hasNext()) {
                                        continue label100;
                                    }

                                    intt var12 = (intt) var11.next();
                                    if (var9.This(var12)) {
                                        var11.remove();
                                    } else if (var12.This(var9)) {
                                        var11.remove();
                                        if (var12.darkness() < var9.darkness()) {
                                            var11.add(new intt(var12.This(), var12.of(), var12.darkness(), var9.darkness(), new Object[]{var12.acknowledge()}));
                                        }

                                        if (var9.I() < var12.I()) {
                                            var11.add(new intt(var12.This(), var12.of(), var9.I(), var12.I(), new Object[]{var12.acknowledge()}));
                                        }
                                    } else if (var9.thing(var12)) {
                                        if (var12.I() > var9.darkness() && var12.darkness() < var9.darkness()) {
                                            var12.thing(var9.darkness());
                                        } else if (var12.darkness() < var9.I() && var12.darkness() > var9.darkness()) {
                                            var12.This(var9.I());
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                ++var5;
            } while (var5 < var2);

            int var15 = var3.size();

            for (var14 = 0; var14 < var15; ++var14) {
                List var16 = (List) var3.valueAt(var14);
                var0.addAll(var16);
            }

            return true;
        }
    }

    static {
        This((EffectType) EffectType.AWAKENE, (casee.doo) (new forr()));
        This((EffectType) EffectType.HEARTBEAT, (casee.doo) (new charr()));
        This((EffectType) EffectType.TREMBLE, (casee.doo) (new classs()));
        This((EffectType) EffectType.SPOTLIGHT, (casee.doo) (new voidd()));
    }

    public interface doo {
        List<AnimationEffects> This(float var1, float var2, EffectResourceStore var3);
    }
}
