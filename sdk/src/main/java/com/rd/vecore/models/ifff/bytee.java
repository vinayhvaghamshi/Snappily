package com.rd.vecore.models.ifff;

import android.graphics.Rect;
import com.rd.xpk.editor.modal.M;
import com.rd.xpk.editor.modal.MGroup;
import com.rd.xpk.editor.modal.SEO;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

class bytee {
private int This;
private int thing;
private int of = 1;
private ArrayList<bytee.forr> darkness;

        bytee() {
        }

public int This() {
        return this.of;
        }

public void This(int var1) {
        this.of = var1;
        }

public int thing() {
        return this.thing;
        }

public void thing(int var1) {
        this.thing = var1;
        }

public void This(bytee.forr var1) {
        this.This = Math.min(this.This, var1.This);
        this.darkness().add(var1);
        }

private List<bytee.forr> darkness() {
        if (this.darkness == null) {
        this.darkness = new ArrayList();
        }

        return this.darkness;
        }

public String toString() {
        return "ThemeTitlesInfo [begintime=" + this.This + ", duration=" + this.thing + "]";
        }

public M of() {
        ArrayList var1 = new ArrayList();
        Iterator var2 = this.darkness.iterator();

        while(var2.hasNext()) {
        bytee.forr var3 = (bytee.forr)var2.next();
        SEO var4 = new SEO(var3.thing(), var3.acknowledge(), var3.mine());
        var4.setIntrinsicDuration(var3.thing);
        var4.setBlendOneMode(true);
        if (var3.From() != null) {
        if (var3.The()) {
        var4.setFadeInOut(((bytee.doo)var3.From().get(0)).thing(), ((bytee.doo)var3.From().get(2)).thing());
        var4.setShowRectangle(((bytee.doo)var3.From().get(0)).of().This(true), ((bytee.doo)var3.From().get(0)).darkness().This(true), var3.acknowledge(), var3.mine());
        var4.setClipRectangle(new Rect(0, 0, var3.acknowledge(), var3.mine()), (Rect)null);
        } else if (var3.Tempest()) {
        var4.setAnimationType(com.rd.xpk.editor.modal.M.iff.MO_ANIMATION_TYPE_MOVE);
        var4.setShowRectangle(((bytee.doo)var3.From().get(0)).of().This(true), ((bytee.doo)var3.From().get(0)).darkness().This(true), var3.acknowledge(), var3.mine());
        var4.setClipRectangle(new Rect(0, 0, var3.acknowledge(), var3.mine()), (Rect)null);
        }
        }

        var4.setTimelineRange(var3.This, var3.This + var3.thing);
        var1.add(var4);
        }

        return new MGroup(var1);
        }

public static class iff {
public int This;
public int thing;
public int of;
public int darkness;
public int I;
public int acknowledge;
public int mine;
public int From;
private Rect The = new Rect();

public iff() {
        }

public boolean This(bytee.iff var1) {
        return this.This == var1.This && this.thing == var1.thing && this.of == var1.of && this.darkness == var1.darkness;
        }

public Rect This(boolean var1) {
        this.This(var1, this.The);
        return this.The;
        }

public void This(boolean var1, Rect var2) {
        if (var1) {
        var2.left = this.This - this.of / 2;
        var2.top = this.thing - this.darkness / 2;
        int var3 = this.This - this.I / 2;
        int var4 = this.thing - this.acknowledge / 2;
        if (var4 >= com.rd.vecore.models.ifff.doo.thing) {
        var2.top = var4;
        }

        if (var3 >= com.rd.vecore.models.ifff.doo.This) {
        var2.left = var3;
        }

        var2.right = var2.left + this.of;
        var2.bottom = var2.top + this.darkness;
        } else {
        var2.set(this.This, this.thing, this.This + this.of, this.thing + this.darkness);
        }

        }

public String toString() {
        return String.format("AnimationParam [%d,%d,%d,%d],[a:%d,s:%d]", this.This, this.thing, this.of, this.darkness, this.mine, this.From);
        }
        }

public static class doo {
public int This;
public int thing;
private bytee.iff of;
private bytee.iff darkness;

public doo() {
        }

public String toString() {
        return String.format("AnimationsInfo [b:%d,d:%d],start:%s,end:%s", this.This, this.thing, this.of, this.darkness);
        }

public boolean This() {
        return this.of.This(this.darkness);
        }

public void This(int var1) {
        this.This = var1;
        }

public int thing() {
        return this.thing;
        }

public void thing(int var1) {
        this.thing = var1;
        }

public bytee.iff of() {
        return this.of;
        }

public void This(bytee.iff var1) {
        this.of = var1;
        }

public bytee.iff darkness() {
        return this.darkness;
        }

public void thing(bytee.iff var1) {
        this.darkness = var1;
        }

public void This(int var1, int var2) {
        if (this.of() != null) {
        this.of().of = var1;
        this.of().darkness = var2;
        }

        if (this.darkness() != null) {
        this.darkness().of = var1;
        this.darkness().darkness = var2;
        }

        }
        }

public static class forr {
private int This;
private int thing;
private String of;
private String darkness;
private String I;
private int acknowledge;
private int mine;
private int From;
private int The;
private int Tempest;
private List<bytee.doo> V;

public forr() {
        }

public void This(int var1) {
        this.This = var1;
        }

public void thing(int var1) {
        this.thing = var1;
        }

public String This() {
        return this.of;
        }

public void This(String var1) {
        this.of = var1;
        }

public String thing() {
        return this.I;
        }

public void thing(String var1) {
        this.I = var1;
        }

public int of() {
        return this.acknowledge;
        }

public void This(String var1, int var2) {
        this.darkness = var1;
        this.acknowledge = var2;
        }

public void This(int var1, int var2, int var3, int var4, boolean var5) {
        this.mine = var1;
        this.From = var2;
        this.The = var3;
        this.Tempest = var4;
        if (var5) {
        this.mine -= this.The / 2;
        this.From -= this.Tempest / 2;
        }

        }

public int darkness() {
        return this.mine;
        }

public int I() {
        return this.From;
        }

public int acknowledge() {
        return this.The;
        }

public int mine() {
        return this.Tempest;
        }

public List<bytee.doo> From() {
        return this.V;
        }

public void This(List<bytee.doo> var1) {
        this.V = var1;
        }

public boolean The() {
        if (this.From() != null && this.From().size() >= 3) {
        boolean var1 = this.From().size() == 3;
        if (var1) {
        boolean var2 = ((bytee.doo)this.From().get(0)).This() && ((bytee.doo)this.From().get(1)).This() && ((bytee.doo)this.From().get(2)).This();
        var2 = var2 && ((bytee.doo)this.From().get(0)).of().This(((bytee.doo)this.From().get(1)).of()) && ((bytee.doo)this.From().get(0)).of().This(((bytee.doo)this.From().get(2)).of());
        var1 = var1 && var2 && ((bytee.doo)this.From().get(0)).of().mine == 0 && ((bytee.doo)this.From().get(0)).darkness().mine == 1 && ((bytee.doo)this.From().get(2)).of().mine == 1 && ((bytee.doo)this.From().get(2)).darkness().mine == 0;
        }

        return var1;
        } else {
        return false;
        }
        }

public boolean Tempest() {
        if (this.From() != null && this.From().size() >= 1) {
        return !((bytee.doo)this.From().get(0)).This();
        } else {
        return false;
        }
        }

public String toString() {
        return String.format("TitleInfo title:\"%s\"(%s,%d),[%d,%d,%d,%d],anim%s", this.of, this.darkness, this.acknowledge, this.mine, this.From, this.The, this.Tempest, this.From());
        }
        }
        }
