package com.rd.vecore.utils.dooo;

import com.rd.vecore.models.EffectResourceStore;
import com.rd.vecore.utils.dooo.casee.doo;
import com.rd.xpk.editor.modal.AnimationEffects;

import java.util.ArrayList;
import java.util.List;

class bytee implements doo {
    private int thing = 0;
    String This = "FilterEffectGenerator";

    public bytee(int var1) {
        this.thing = var1;
    }

    public List<AnimationEffects> This(float var1, float var2, EffectResourceStore var3) {
        ArrayList var4 = new ArrayList();
        var4.add(new AnimationEffects(this.thing, (int) (var1 * 1000.0F), (int) (var2 * 1000.0F)));
        return var4;
    }
}
