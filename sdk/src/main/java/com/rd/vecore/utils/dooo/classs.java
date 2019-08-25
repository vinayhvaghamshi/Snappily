package com.rd.vecore.utils.dooo;

import android.graphics.RectF;

import com.rd.vecore.models.EffectResourceStore;
import com.rd.vecore.utils.dooo.casee.doo;
import com.rd.xpk.editor.modal.AnimationEffects;
import com.rd.xpk.editor.modal.M.iff;

import java.util.ArrayList;
import java.util.List;

class classs implements doo {
    private int This = 500;

    public classs() {
    }

    public List<AnimationEffects> This(float var1, float var2, EffectResourceStore var3) {
        ArrayList var4 = new ArrayList();
        int var5 = (int) (var1 * 1000.0F);
        int var6 = (int) (var2 * 1000.0F);

        for (int var7 = var5; var7 < var6; var7 += this.This) {
            AnimationEffects var8 = new AnimationEffects(65551, var7, Math.min(var6, var7 + this.This / 2));
            var8.setFadeInOut(this.This / 2, 0);
            var4.add(var8);
            var8 = new AnimationEffects(this.This / 2, iff.MO_ANIMATION_TYPE_MOVE, var7, Math.min(var6, var7 + this.This / 2));
            var8.setAnimationType(iff.MO_ANIMATION_TYPE_MOVE, com.rd.xpk.editor.modal.M.doo.DECELERATE);
            RectF var9 = new RectF(0.0F, 0.0F, 1.0F, 1.0F);
            RectF var10 = new RectF(var9);
            casee.This.reset();
            casee.This.setScale(0.666F, 0.666F, 0.5F, 0.5F);
            casee.This.mapRect(var10, var9);
            var8.setClipRectangle(var9, var10);
            var4.add(var8);
        }

        return var4;
    }
}

