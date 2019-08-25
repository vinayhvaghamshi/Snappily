package com.rd.vecore.models.ifff;

import android.util.Log;

import com.rd.xpk.editor.modal.M;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class neww {
    private long This;
    private String thing;
    private String of;
    private String darkness;
    private String I;
    private ArrayList<intt> acknowledge;
    private ArrayList<bytee> mine;
    private ArrayList<forr> From;
    private ArrayList<iff> The;
    private ArrayList<tryy> Tempest;
    private ArrayList<String> V;
    private int i;
    private int Though;

    public neww() {
    }

    public ArrayList<String> This() {
        return this.V;
    }

    public void This(ArrayList<String> var1) {
        this.V = var1;
    }

    public void This(long var1) {
        this.This = var1;
    }

    public String thing() {
        return this.thing;
    }

    public void This(String var1) {
        this.thing = var1;
    }

    public String of() {
        return this.of;
    }

    public void thing(String var1) {
        this.of = var1;
        this.darkness = null;
    }

    public void of(String var1) {
        this.I = var1;
    }

    public String darkness() {
        return this.I;
    }

    public String I() {
        if (this.darkness == null) {
            this.darkness = (new File(this.of(), "icon.png")).getAbsolutePath();
        }

        return this.darkness;
    }

    public ArrayList<M> This(boolean var1, boolean var2) {
        ArrayList var3 = new ArrayList();
        int var4;
        Iterator var5;
        M var7;
        if (this.acknowledge != null) {
            var4 = 0;
            var5 = this.acknowledge.iterator();

            intt var6;
            while (var5.hasNext()) {
                var6 = (intt) var5.next();
                if (var6.This()) {
                    ++var4;
                }
            }

            var5 = this.acknowledge.iterator();

            while (var5.hasNext()) {
                var6 = (intt) var5.next();
                var7 = var6.darkness();
                if (var7 != null) {
                    if (var6.This()) {
                        var7.setSortWeight(-(var4--));
                    }

                    if (!var6.of()) {
                        var3.add(var7);
                    }
                } else {
                    Log.e("ThemeInfo", "Theme image video:" + var6.toString() + ",toMediaObjects failed");
                }
            }
        }

        if (this.mine != null) {
            var4 = 0;
            var5 = this.mine.iterator();

            bytee var10;
            while (var5.hasNext()) {
                var10 = (bytee) var5.next();
                if (var10.This() == 0) {
                    ++var4;
                }
            }

            var5 = this.mine.iterator();

            while (var5.hasNext()) {
                var10 = (bytee) var5.next();
                var7 = var10.of();
                if (var7 != null) {
                    if (var10.This() == 0) {
                        var7.setSortWeight(-(var4--));
                    }

                    var3.add(var7);
                } else {
                    Log.e("ThemeInfo", "Theme title:" + var10.toString() + ",toMediaObjects failed");
                }
            }
        }

        Iterator var8;
        if (this.The != null && this.The.size() > 0) {
            var8 = this.The.iterator();

            while (var8.hasNext()) {
                iff var9 = (iff) var8.next();
                List var13 = var9.This(this);
                if (var13 != null) {
                    var3.addAll(var13);
                }
            }
        }

        M var14;
        if (this.From != null) {
            var8 = this.From.iterator();

            while (var8.hasNext()) {
                forr var11 = (forr) var8.next();
                if (!"buildin".equalsIgnoreCase(var11.darkness())) {
                    if (var1) {
                        var14 = var11.thing(this);
                    } else {
                        var14 = var11.This(this);
                    }

                    if (var14 != null) {
                        var3.add(var14);
                    } else {
                        Log.e("ThemeInfo", "Theme effect:" + var11.toString() + ",toMediaObjects failed");
                    }
                }
            }
        }

        if (!var2 && this.Tempest != null && this.Tempest.size() > 0) {
            var8 = this.Tempest.iterator();

            while (var8.hasNext()) {
                tryy var12 = (tryy) var8.next();
                var14 = var12.This(this);
                if (var14 != null) {
                    var3.add(var14);
                }
            }
        }

        return var3;
    }

    public ArrayList<intt> acknowledge() {
        if (null == this.acknowledge) {
            this.acknowledge = new ArrayList();
        }

        return this.acknowledge;
    }

    public List<forr> mine() {
        if (null == this.From) {
            this.From = new ArrayList();
        }

        return this.From;
    }

    public List<iff> From() {
        if (null == this.The) {
            this.The = new ArrayList();
        }

        return this.The;
    }

    public List<bytee> The() {
        if (null == this.mine) {
            this.mine = new ArrayList();
        }

        return this.mine;
    }

    public List<tryy> Tempest() {
        if (null == this.Tempest) {
            this.Tempest = new ArrayList();
        }

        return this.Tempest;
    }

    public int V() {
        return this.i;
    }

    public void This(int var1) {
        this.i = var1;
    }

    public int i() {
        return this.Though;
    }

    public void thing(int var1) {
        this.Though = var1;
    }

    public List<M> Though() {
        if (this.Tempest != null && this.Tempest.size() > 0) {
            ArrayList var1 = new ArrayList();
            Iterator var2 = this.Tempest.iterator();

            while (var2.hasNext()) {
                tryy var3 = (tryy) var2.next();
                M var4 = var3.This(this);
                if (var4 != null) {
                    var1.add(var4);
                }
            }

            return var1;
        } else {
            return null;
        }
    }
}
