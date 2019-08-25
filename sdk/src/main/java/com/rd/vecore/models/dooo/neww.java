package com.rd.vecore.models.dooo;

import android.graphics.RectF;
import com.rd.vecore.models.AspectRatioFitMode;
import com.rd.vecore.models.EffectInfo;
import com.rd.vecore.models.EffectType;
import com.rd.vecore.models.FlipType;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.MediaType;
import com.rd.vecore.models.VisualFilterConfig;
import com.rd.vecore.utils.dooo.constt;
import com.rd.xpk.editor.modal.AnimationEffects;
import com.rd.xpk.editor.modal.ImageObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public final class neww {
private final MediaObject This;
private float thing;
private float of;
private Map<EffectInfo, intt> darkness = new HashMap();
private List<AnimationEffects> I;

public List<AnimationEffects> This() {
        return this.I;
        }

public void This(List<AnimationEffects> var1) {
        this.I = var1;
        }

public neww(MediaObject var1) {
        this.This = var1;
        }

private neww() {
        this.This = null;
        }

public boolean thing() {
        if (this.This.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
        ArrayList var1 = this.This.getEffectInfos();
        if (var1 == null || var1.size() == 0) {
        FlipType var2 = this.This.getFlipType();
        RectF var3 = null;
        if ((var2 == null || var2 == FlipType.FLIP_TYPE_NONE) && ((var3 = this.This.getClipRectF()) == null || var3.isEmpty()) && this.This.getSpeed() == 1.0F && this.This.getDuration() == this.This.getIntrinsicDuration() && this.This.getAngle() == 0 && (this.This.getAspectRatioFitMode() == null || this.This.getAspectRatioFitMode() == AspectRatioFitMode.KEEP_ASPECTRATIO) && (this.This.getAnimGroupList() == null || this.This.getAnimGroupList().size() == 0)) {
        List var4 = this.This.getFilterList();
        if (var4 == null || var4.size() == 0) {
        return true;
        }

        if (var4 != null) {
        if (var4.size() == 1 && !((VisualFilterConfig)var4.get(0)).isValid()) {
        return true;
        }

        if (var4.size() > 1) {
        }
        }
        }
        }
        }

        return false;
        }

public List<intt> of() {
        ArrayList var1 = new ArrayList();
        if (null != this.darkness && this.darkness.size() > 0 && null != this.darkness) {
        Set var2 = this.darkness.entrySet();
        if (null != var2) {
        Iterator var3 = var2.iterator();

        while(var3.hasNext()) {
        Entry var4 = (Entry)var3.next();
        if (null != var4) {
        intt var5 = (intt)var4.getValue();
        if (null != var5) {
        var1.add(var5);
        }
        }
        }
        }
        }

        return var1;
        }

public void This(float var1, float var2) {
        this.thing = var1;
        this.of = var2;
        if (null != this.This) {
        this.darkness();
        }

        }

private void darkness() {
        ArrayList var1 = this.This.getEffectInfos();
        if (null != var1) {
        for(int var2 = 0; var2 < var1.size(); ++var2) {
        EffectInfo var3 = (EffectInfo)var1.get(var2);
        this.darkness.remove(var3);
        EffectType var4 = var3.getEffectType();
        intt var5 = null;
        if (var4.ordinal() >= EffectType.SLOW.ordinal() && var4.ordinal() <= EffectType.REVERSE.ordinal()) {
        var5 = new intt(-1, var4, var3.getStartTime(), var3.getEndTime(), new Object[0]);
        } else {
        var5 = this.This(var3);
        }

        if (null != var5) {
        this.darkness.put(var3, var5);
        } else {
        this.This.getEffectInfos().remove(var3);
        }
        }
        }

        }

private intt This(EffectInfo var1, Object... var2) {
        float var3 = this.thing + var1.getStartTime();
        float var4 = this.thing + var1.getEndTime();
        if (this.of > 0.0F) {
        var4 = Math.min(this.of, var4);
        }

        return var3 < var4 ? new intt(var1.getFilterId(), var1.getEffectType(), var3, var4, var2) : null;
        }

private void I() {
        if (null == this.darkness) {
        this.darkness = new HashMap();
        } else {
        this.darkness.clear();
        }

        }

public void This(ArrayList<EffectInfo> var1, ArrayList<EffectInfo> var2, ImageObject var3) {
        this.I();
        boolean var4 = false;
        int var9;
        if (null != var1 && (var9 = var1.size()) > 0) {
        for(int var5 = 0; var5 < var9; ++var5) {
        EffectInfo var6 = (EffectInfo)var1.get(var5);
        if (var6 != null) {
        if (-1 != var6.getFilterId()) {
        var2.add(var6);
        } else if (var6.getEffectType() != null) {
        EffectType var7 = var6.getEffectType();
        if (var7.ordinal() >= EffectType.SLOW.ordinal() && var7.ordinal() <= EffectType.REVERSE.ordinal()) {
        var2.add(var6);
        this.darkness.put(var6, new intt(-1, var7, var6.getStartTime(), var6.getEndTime(), new Object[0]));
        } else {
        intt var8 = this.This(var6);
        if (null != var8) {
        var2.add(var6);
        this.darkness.put(var6, var8);
        }
        }
        }
        }
        }

        constt.This(var3, this.This, this.This.getOutputAspectRatio());
        } else if (null != var3) {
        var3.setFilterType(0);
        }

        }
        }
