package com.rd.vecore.utils.dooo;

        import android.graphics.RectF;
        import com.rd.vecore.models.EffectResourceStore;
        import com.rd.vecore.utils.dooo.casee.doo;
        import com.rd.xpk.editor.modal.AnimationEffects;
        import com.rd.xpk.editor.modal.M.iff;
        import java.util.ArrayList;
        import java.util.List;

class charr implements doo {
private int This = 500;

public charr() {
        }

public List<AnimationEffects> This(float var1, float var2, EffectResourceStore var3) {
        ArrayList var4 = new ArrayList();
        AnimationEffects var5 = new AnimationEffects(this.This, iff.MO_ANIMATION_TYPE_MOVE, (int)(var1 * 1000.0F), (int)(var2 * 1000.0F));
        RectF var6 = new RectF(0.0F, 0.0F, 1.0F, 1.0F);
        RectF var7 = new RectF(var6);
        casee.This.reset();
        casee.This.setScale(0.7F, 0.7F, 0.5F, 0.5F);
        casee.This.mapRect(var7, var6);
        var5.addClipTime(var6, 0);
        var5.addClipTime(var7, 100);
        var5.addClipTime(var6, 100);
        var5.addClipTime(var7, 200);
        var5.addClipTime(var6, 200);
        var5.addClipTime(var6, 500);
        var4.add(var5);
        return var4;
        }
        }
