package com.rd.xpk.editor.modal;

import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.rd.xpk.editor.EnhanceVideoEditor;
import com.rd.xpk.editor.modal.M.iff;
import com.rd.xpk.editor.modal.VideoObject.ClipPoint;
import com.rd.xpk.editor.modal.VisualM.doo;
import java.util.ArrayList;
import java.util.List;

public class AnimationEffects extends M implements intt {
private  long This;
private  int thing;
private boolean of;
private RectF darkness;
private RectF I;
private RectF acknowledge;
private RectF mine;
private List<ClipPoint> From;
private List<Integer> The;
public static final Creator<AnimationEffects> CREATOR = new Creator<AnimationEffects>() {
public AnimationEffects createFromParcel(Parcel var1) {
        AnimationEffects var2 = new AnimationEffects();
        var2.readFromParcel(var1);
        return var2;
        }

public AnimationEffects[] newArray(int var1) {
        return new AnimationEffects[var1];
        }
        };

public AnimationEffects(iff var1, int var2, int var3) {
        this(0, var1, var2, var3, (RectF)null, (RectF)null);
        }

public AnimationEffects(int var1, iff var2, int var3, int var4) {
        this(var1, var2, var3, var4, (RectF)null, (RectF)null);
        }

public AnimationEffects(int var1, iff var2, int var3, int var4, RectF var5, RectF var6) {
        this();
        this.setIntrinsicDuration(var1);
        this.setAnimationType(var2);
        this.setShowRectangle(var5, var6);
        this.setTimelineRange(var3, var4);
        this.setAppliedByMainVideo(true);
        this.setShowAngle(0, 0);
        }

public AnimationEffects(int var1, int var2, int var3, int var4) {
        this();
        this.setTimelineRange(var3, var4);
        this.setWidth(0);
        this.setHeight(0);
        this.setShowAngle(0, 0);
        this.setFilterType(var1, var2);
        }

public AnimationEffects(int var1, com.rd.xpk.editor.modal.VisualM.doo var2, int var3, int var4) {
        this();
        this.setTimelineRange(var3, var4);
        this.setWidth(0);
        this.setHeight(0);
        this.setShowAngle(0, 0);
        this.setFilterType(var1, var2);
        }

public AnimationEffects(int var1) {
        this(var1, 0, 0);
        }

public AnimationEffects(int var1, int var2, int var3) {
        this(var1, 0, var2, var3);
        }

protected AnimationEffects(AnimationEffects var1) {
        super(var1);
        this.This = 2L;
        this.thing = 1;
        this.From = new ArrayList();
        this.The = new ArrayList();
        }

protected AnimationEffects() {
        this.This = 2L;
        this.thing = 1;
        this.From = new ArrayList();
        this.The = new ArrayList();
        this.setBlendEnabled(false);
        }

protected int getMediaObjectType() {
        this.setId(this.hashCode());
        return 7;
        }

public void setAnimationType(iff var1) {
        this.setAnimationType(var1, com.rd.xpk.editor.modal.M.doo.LINER);
        }

public void setAnimationType(iff var1, com.rd.xpk.editor.modal.M.doo var2) {
        long var3 = (long)var1.ordinal();
        var3 |= (long)(var2.ordinal() << 32) & 281470681743360L;
        this.native_setData(13, var3);
        }

public iff getAnimationType() {
        return iff.valueOf(this.native_getInteger(13) & '\uffff');
        }

public void setAppliedByMainVideo(boolean var1) {
        if (var1) {
        this.appendFlag(2L);
        } else {
        this.removeFlag(2L);
        }

        }

public boolean isAppliedByMainVideo() {
        return this.existsFlag(2L);
        }

public void setBlendEnabled(boolean var1) {
        if (var1) {
        this.appendFlag(512L);
        } else {
        this.removeFlag(512L);
        }

        }

public void setExternalProperty(int var1, long var2) {
        super.setExternalProperty(var1 + 1, var2);
        }

public long getExternalProperty(int var1) {
        return super.getExternalProperty(var1 + 1);
        }

public void setFilterType(int var1, int var2) {
        this.setFilterType(var1, new com.rd.xpk.editor.modal.VisualM.doo((float)var2));
        }

public int getFilterType() {
        long var1 = this.native_getLong(4);
        return (int)(var1 & 4294967295L);
        }

public AnimationEffects setFilterType(int var1) {
        return this.setFilterType(var1, (com.rd.xpk.editor.modal.VisualM.doo)null);
        }

public AnimationEffects setFilterType(int var1, com.rd.xpk.editor.modal.VisualM.doo var2) {
        this.addFilterType(var1, var2, true);
        this.addFilterTypeFinished();
        return this;
        }

private int This(int var1, com.rd.xpk.editor.modal.VisualM.doo var2, boolean var3) {
        com.rd.xpk.dooo.dooo.iff var4 = com.rd.xpk.dooo.dooo.iff.This();

        int var9;
        try {
        if (var3) {
        this.native_setData(201, (byte[])null);
        } else {
        byte[] var5 = this.native_getByteArray(201);
        if (var5 != null && var5.length > 0) {
        var4.This(var5, 0, var5.length);
        }
        }

        var9 = this.This(var1, var2, var4, var3);
        } finally {
        this.native_setData(201, var4.of());
        var4.thing();
        }

        return var9;
        }

private int This(int var1, com.rd.xpk.editor.modal.VisualM.doo var2, com.rd.xpk.dooo.dooo.iff var3, boolean var4) {
        if (!var4) {
        if (var1 < 0) {
        var1 = 0;
        }

        var3.This(var1);
        }

        if (null == var2) {
        var2 = new com.rd.xpk.editor.modal.VisualM.doo();
        }

        var2.writeToParcel(var3);
        return var1;
        }

public AnimationEffects addFilterType(int var1) {
        return this.addFilterType(var1, (com.rd.xpk.editor.modal.VisualM.doo)null, false);
        }

public AnimationEffects addFilterType(int var1, com.rd.xpk.editor.modal.VisualM.doo var2) {
        return this.addFilterType(var1, var2, false);
        }

public AnimationEffects addFilterType(int var1, com.rd.xpk.editor.modal.VisualM.doo var2, boolean var3) {
        var1 = this.This(var1, var2, var3);
        if (var3) {
        this.The.add(0, var1);
        }

        return this;
        }

public AnimationEffects addFilterTypeFinished() {
        if (this.native_getArrayDataSize(5) > 0) {
        boolean var1 = this.native_getByteArray(201) == null;
        if (var1 || this.The.size() > 0 && (Integer)this.The.get(this.The.size() - 1) != 65556) {
        this.addFilterType(65556, (com.rd.xpk.editor.modal.VisualM.doo)null, this.The.size() == 0);
        }
        }

        long var3 = this.native_getLong(4);
        var3 &= -4294967296L;
        var3 |= this.The.size() > 0 ? (long)(Integer)this.The.get(0) : 0L;
        this.native_setData(4, var3);
        return this;
        }

public void setShowRectangle(RectF var1, RectF var2) {
        this.darkness = new RectF(var1);
        this.I = new RectF(var2);
        }

public AnimationEffects setClipRectangle(RectF var1, RectF var2) {
        this.acknowledge = new RectF(var1);
        this.mine = new RectF(var2);
        return this;
        }

public RectF getShowRectangleStart() {
        return this.darkness;
        }

public RectF getShowRectangleEnd() {
        return this.I;
        }

public RectF getClipRectangleStart() {
        return this.acknowledge;
        }

public RectF getClipShowRectangleEnd() {
        return this.mine;
        }

public void setShowAngle(int var1, int var2) {
        this.setShowAngle(var1, var2, new PointF(0.5F, 0.5F));
        }

public void setShowAngle(int var1, int var2, PointF var3) {
        long var4 = 327685000L;
        if (var3.x >= 0.0F && var3.x <= 1.0F && var3.y >= 0.0F && var3.y <= 1.0F) {
        var4 = (long)(var3.x * 10000.0F) << 16 | (long)(var3.y * 10000.0F);
        } else if (var3.x <= 4999.0F && var3.y <= 4999.0F && var3.x >= 0.0F && var3.y >= 0.0F) {
        var4 = (long)var3.x << 16 | (long)var3.y;
        }

        if (var1 < 0) {
        var1 += 65535;
        }

        if (var2 < 0) {
        var2 += 65535;
        }

        long var6 = var4 << 32 | (long)(var1 << 16) | (long)var2;
        this.native_setData(22, var6);
        }

public int getShowAngleStart() {
        long var1 = this.native_getLong(22);
        int var3 = (int)(var1 >> 16 & 65535L);
        if (var3 > 32767) {
        var3 -= 65535;
        }

        return var3;
        }

public int getShowAngleEnd() {
        long var1 = this.native_getLong(22);
        int var3 = (int)(var1 & 65535L);
        if (var3 > 32767) {
        var3 -= 65535;
        }

        return var3;
        }

public int getIntrinsicDuration() {
        int var1 = super.getIntrinsicDuration();
        return 0 == var1 ? this.getTimelineTo() - this.getTimelineFrom() : var1;
        }

public void addClipTime(RectF var1, int var2) {
        this.From.add(new ClipPoint(var1, var2));
        }

public int getClipListSize() {
        return this.From.size();
        }

public ClipPoint getClipTime(int var1) {
        return (ClipPoint)this.From.get(var1);
        }

public void removeAllClipPoints() {
        this.From.clear();
        }

private void This(Rect var1, int var2) {
        this.native_setArrayData(0, -1, this.rectToLong(var1));
        this.native_setArrayData(1, -1, (long)var2);
        }

private boolean This() {
        boolean var1 = this.native_removeArrayData(0) >= 0;
        boolean var2 = this.native_removeArrayData(1) >= 0;
        return var1 && var2;
        }

public void writeToParcel(Parcel var1, int var2) {
        super.writeToParcel(var1, var2);
        var1.writeByte((byte)(this.of ? 1 : 0));
        var1.writeByte((byte)(this.darkness != null ? 1 : 0));
        var1.writeParcelable(this.darkness, var2);
        var1.writeByte((byte)(this.I != null ? 1 : 0));
        var1.writeParcelable(this.I, var2);
        var1.writeByte((byte)(this.acknowledge != null ? 1 : 0));
        var1.writeParcelable(this.acknowledge, var2);
        var1.writeByte((byte)(this.mine != null ? 1 : 0));
        var1.writeParcelable(this.mine, var2);
        ClipPoint[] var3 = new ClipPoint[this.From.size()];
        this.From.toArray(var3);
        var1.writeParcelableArray(var3, var2);
        }

protected void readFromParcel(Parcel var1) {
        super.readFromParcel(var1);
        this.of = var1.readByte() == 1;
        byte var2 = var1.readByte();
        if (var2 == 1) {
        this.darkness = (RectF)var1.readParcelable(this.getClass().getClassLoader());
        }

        var2 = var1.readByte();
        if (var2 == 1) {
        this.I = (RectF)var1.readParcelable(this.getClass().getClassLoader());
        }

        var2 = var1.readByte();
        if (var2 == 1) {
        this.acknowledge = (RectF)var1.readParcelable(this.getClass().getClassLoader());
        }

        var2 = var1.readByte();
        if (var2 == 1) {
        this.mine = (RectF)var1.readParcelable(this.getClass().getClassLoader());
        }

        ClipPoint[] var3 = (ClipPoint[])((ClipPoint[])var1.readParcelableArray(this.getClass().getClassLoader()));
        this.From = new ArrayList();

        for(int var4 = 0; var3 != null && var4 < var3.length; ++var4) {
        this.From.add(var3[var4]);
        }

        }

public synchronized void applyOutputRectangle(int var1, int var2, EnhanceVideoEditor var3) {
synchronized(this) {
        if (var1 != this.getWidth() && this.getWidth() != 0 || var2 != this.getHeight() && this.getHeight() != 0) {
        this.of = false;
        }

        this.setWidth(var1);
        this.setHeight(var2);
        Rect var5;
        if (this.darkness != null) {
        var5 = new Rect(Math.round(this.darkness.left * (float)var1), Math.round(this.darkness.top * (float)var2), Math.round(this.darkness.right * (float)var1), Math.round(this.darkness.bottom * (float)var2));
        if (var5.isEmpty()) {
        var5.set(0, 0, var1, var2);
        }

        this.native_setData(14, var5 != null ? this.rectToLong(var5) : 0L);
        } else {
        this.native_setData(14, 0);
        }

        if (this.I != null) {
        var5 = new Rect(Math.round(this.I.left * (float)var1), Math.round(this.I.top * (float)var2), Math.round(this.I.right * (float)var1), Math.round(this.I.bottom * (float)var2));
        if (var5.isEmpty()) {
        var5.set(0, 0, var1, var2);
        }

        this.native_setData(15, var5 != null ? this.rectToLong(var5) : 0L);
        } else {
        this.native_setData(15, 0);
        }

        if (this.acknowledge != null) {
        var5 = new Rect(Math.round(this.acknowledge.left * (float)var1), Math.round(this.acknowledge.top * (float)var2), Math.round(this.acknowledge.right * (float)var1), Math.round(this.acknowledge.bottom * (float)var2));
        if (var5.isEmpty()) {
        var5.set(0, 0, var1, var2);
        }

        this.native_setData(16, var5 != null ? this.rectToLong(var5) : 0L);
        } else {
        this.native_setData(16, 0);
        }

        if (this.mine != null) {
        var5 = new Rect(Math.round(this.mine.left * (float)var1), Math.round(this.mine.top * (float)var2), Math.round(this.mine.right * (float)var1), Math.round(this.mine.bottom * (float)var2));
        if (var5.isEmpty()) {
        var5.set(0, 0, var1, var2);
        }

        this.native_setData(17, var5 != null ? this.rectToLong(var5) : 0L);
        } else {
        this.native_setData(17, 0);
        }

        this.This();

        for(int var10 = 0; var10 < this.From.size(); ++var10) {
        Rect var6 = new Rect();
        RectF var7 = ((ClipPoint)this.From.get(var10)).rectClip;
        var6.set(Math.round(var7.left * (float)var1), Math.round(var7.top * (float)var2), Math.round(var7.right * (float)var1), Math.round(var7.bottom * (float)var2));
        this.This(var6, ((ClipPoint)this.From.get(var10)).clipTime);
        }

        if (!this.of) {
        this.of = this.onApply(var3);
        }

        }
        }

protected boolean onApply(EnhanceVideoEditor var1) {
        return true;
        }

public M clone() {
        throw new RuntimeException("Not support!");
        }
        }
