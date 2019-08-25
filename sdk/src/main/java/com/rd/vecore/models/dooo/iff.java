package com.rd.vecore.models.dooo;

import com.rd.dooo.forr;
import com.rd.vecore.models.AEFragmentInfo;
import com.rd.vecore.models.AEFragmentInfo.LayerInfo;
import com.rd.vecore.models.AEFragmentInfo.LayerType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class iff implements AEFragmentInfo {
private forr This;
private List<LayerInfo> thing = new ArrayList();
private int of;
private int darkness;
private List<bytee> I = new ArrayList();
private List<bytee> acknowledge = new ArrayList();
private boolean mine;
private String From = "AEFragmentInfoImpl";

public String toString() {
        return "AEFragmentInfoImpl{mLottieComposition=" + this.This + ", mListLayerinfo=" + this.thing + ", width=" + this.of + ", height=" + this.darkness + ", editableLayers=" + this.I + ", noneEditLayers=" + this.acknowledge + ", mUseAllScene=" + this.mine + '}';
        }

public List<bytee> This() {
        ArrayList var1 = new ArrayList();
        var1.addAll(this.I);
        return var1;
        }

public List<bytee> thing() {
        ArrayList var1 = new ArrayList();
        var1.addAll(this.acknowledge);
        return var1;
        }

public void This(List<bytee> var1) {
        this.thing.clear();
        if (null != var1 && var1.size() > 0) {
        Iterator var2 = var1.iterator();

        while(true) {
        while(true) {
        LayerInfo var3;
        do {
        if (!var2.hasNext()) {
        Collections.sort(var1);
        this.thing.addAll(var1);
        return;
        }

        var3 = (LayerInfo)var2.next();
        } while(var3.getLayerType() != LayerType.UNKNOWN);

        if (!var3.getName().contains("background") && !var3.getName().contains("背景")) {
        var3.setLayerType(LayerType.EDIT);
        } else {
        var3.setLayerType(LayerType.NONE_EDIT);
        }
        }
        }
        }
        }

public void of() {
        this.I.clear();
        this.acknowledge.clear();
        Iterator var1 = this.thing.iterator();

        while(var1.hasNext()) {
        LayerInfo var2 = (LayerInfo)var1.next();
        if (var2.getLayerType() == LayerType.NONE_EDIT) {
        this.acknowledge.add((bytee)var2);
        } else if (var2.getLayerType() == LayerType.EDIT) {
        this.I.add((bytee)var2);
        }
        }

        }

public String getVersion() {
        return "";
        }

public float getFPS() {
        return this.This.acknowledge();
        }

public float getDuration() {
        return this.This.of() / 1000.0F;
        }

public int getWidth() {
        return this.of;
        }

public int getHeight() {
        return this.darkness;
        }

public boolean isUseAllScene() {
        return this.mine;
        }

public AEFragmentInfo setUseAllScene(boolean var1) {
        this.mine = var1;
        return this;
        }

public List<LayerInfo> getLayers() {
        ArrayList var1 = new ArrayList();
        var1.addAll(this.thing);
        return var1;
        }

public iff(forr var1) {
        this.This = var1;
        this.of = var1.thing().width();
        this.darkness = var1.thing().height();
        }

public float darkness() {
        return (float)this.of / (float)this.darkness;
        }

public forr I() {
        return this.This;
        }
        }
