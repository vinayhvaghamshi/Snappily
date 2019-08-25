package com.rd.xpk.dooo.dooo;

import android.renderscript.Matrix4f;

import com.rd.vecore.customFilter.TextureResource;
import com.rd.vecore.customFilter.UniformValue;
import com.rd.xpk.editor.modal.iff;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public class doo implements iff {
    private int This = -1;
    private String thing;
    private String of;
    private Map<String, float[]> darkness = new HashMap();
    private Map<String, com.rd.xpk.dooo.dooo.doo.dooo> I = new HashMap();
    private int acknowledge = 0;
    private String mine;
    private TextureResource[] From = new TextureResource[]{new TextureResource("inputImageTexture")};
    private String The;

    public doo() {
    }

    public byte[] This() {
        com.rd.xpk.dooo.dooo.iff var1 = com.rd.xpk.dooo.dooo.iff.This();

        byte[] var2;
        try {
            var1.This(this.This);
            var1.This(this.The);
            var1.This(this.thing);
            var1.This(this.of);
            var1.This(this.darkness);
            this.This(var1);
            this.thing(var1);
            var1.This(this.acknowledge);
            if (this.acknowledge != 0) {
                var1.This(this.mine);
            }

            var2 = var1.of();
        } finally {
            var1.thing();
        }

        return var2;
    }

    private void This(com.rd.xpk.dooo.dooo.iff var1) {
        var1.This(this.I.size());
        Iterator var2 = this.I.entrySet().iterator();

        while (true) {
            while (var2.hasNext()) {
                Entry var3 = (Entry) var2.next();
                var1.This((String) var3.getKey());
                com.rd.xpk.dooo.dooo.doo.dooo var4 = (com.rd.xpk.dooo.dooo.doo.dooo) var3.getValue();
                UniformValue[] var5 = var4.thing;
                var1.This(var4.This);
                if (var5 != null && var5.length > 0) {
                    var1.This(var5.length);
                    UniformValue[] var6 = var5;
                    int var7 = var5.length;

                    for (int var8 = 0; var8 < var7; ++var8) {
                        UniformValue var9 = var6[var8];
                        if (var9 == null) {
                            var9 = new UniformValue(0);
                        }

                        var1.This(var9.getTimelineFrom());
                        var1.This(var9.getTimelineTo());
                        var1.This(var9.getInterpolation().ordinal());
                        var1.This(var9.getValue());
                    }
                } else {
                    var1.This(-1);
                }
            }

            return;
        }
    }

    private void thing(com.rd.xpk.dooo.dooo.iff var1) {
        if (null != this.From && this.From.length > 0) {
            var1.This(this.From.length);
            TextureResource[] var2 = this.From;
            int var3 = var2.length;

            for (int var4 = 0; var4 < var3; ++var4) {
                TextureResource var5 = var2[var4];
                var1.This(var5.getTextureName());
                var1.This(var5.getResourceType());
                var1.This(var5.getResourcePath());
                var1.This(var5.getWarpMode().ordinal());
            }
        } else {
            var1.This(-1);
        }

    }

    public int getId() {
        return this.This;
    }

    public iff setName(String var1) {
        this.The = var1;
        return this;
    }

    public String getName() {
        return this.The;
    }

    public com.rd.xpk.dooo.dooo.doo This(int var1) {
        this.This = var1;
        return this;
    }

    public iff setVertexShader(String var1) {
        this.thing = var1;
        return this;
    }

    public String getVertexShader() {
        return this.thing;
    }

    public iff setFragmentShader(String var1) {
        this.of = var1;
        return this;
    }

    public String getFragmentShader() {
        return this.of;
    }

    public iff setAttribute(String var1, float[] var2) {
        this.darkness.put(var1, var2);
        return this;
    }

    public float[] getAttribute(String var1) {
        return (float[]) this.darkness.get(var1);
    }

    public iff setUniform(String var1, float[] var2) {
        return this.setUniform(var1, new UniformValue[]{new UniformValue(var2)});
    }

    public float[] getFloatArrayUniform(String var1) {
        UniformValue[] var2 = ((com.rd.xpk.dooo.dooo.doo.dooo) this.I.get(var1)).thing;
        return var2 != null && var2.length > 0 ? var2[0].getFloatArrayValue() : null;
    }

    public iff setUniform(String var1, Matrix4f var2) {
        return this.setUniform(var1, new UniformValue[]{new UniformValue(var2.getArray())});
    }

    public Matrix4f getMat4Uniform(String var1) {
        UniformValue[] var2 = this.getUniformValues(var1);
        return var2 != null && var2.length > 0 ? var2[0].getMat4Value() : null;
    }

    public iff setUniform(String var1, int var2) {
        return this.setUniform(var1, new UniformValue[]{new UniformValue(var2)});
    }

    public int getIntegerUniform(String var1) {
        UniformValue[] var2 = this.getUniformValues(var1);
        return var2 != null && var2.length > 0 ? var2[0].getIntegerValue() : 0;
    }

    public iff setUniform(String var1, UniformValue[] var2) {
        return this.setUniform(var1, var2, false);
    }

    public iff setUniform(String var1, UniformValue[] var2, boolean var3) {
        if (var2 != null && var2.length > 0) {
            this.I.put(var1, new com.rd.xpk.dooo.dooo.doo.dooo(var3, var2));
        }

        return this;
    }

    public UniformValue[] getUniformValues(String var1) {
        return this.I.containsKey(var1) ? ((com.rd.xpk.dooo.dooo.doo.dooo) this.I.get(var1)).thing : null;
    }

    public boolean getUniformValuesRepeat(String var1) {
        return ((com.rd.xpk.dooo.dooo.doo.dooo) this.I.get(var1)).This;
    }

    public iff setTextureNames(String[] var1) {
        if (null != var1 && var1.length > 0) {
            this.From = new TextureResource[var1.length];
            int var2 = 0;
            String[] var3 = var1;
            int var4 = var1.length;

            for (int var5 = 0; var5 < var4; ++var5) {
                String var6 = var3[var5];
                this.From[var2++] = new TextureResource(var6);
            }
        } else {
            this.From = null;
        }

        return this;
    }

    public String[] getTextureNames() {
        if (null != this.From && this.From.length > 0) {
            String[] var1 = new String[this.From.length];
            int var2 = 0;
            TextureResource[] var3 = this.From;
            int var4 = var3.length;

            for (int var5 = 0; var5 < var4; ++var5) {
                TextureResource var6 = var3[var5];
                var1[var2++] = var6.getTextureName();
            }

            return var1;
        } else {
            return null;
        }
    }

    public iff setTextureResources(TextureResource[] var1) {
        this.From = var1;
        return this;
    }

    public TextureResource[] getTextureResources() {
        return this.From;
    }

    public void This(int var1, String var2) {
        this.acknowledge = var1;
        this.mine = var2;
    }

    private class dooo {
        public final boolean This;
        public final UniformValue[] thing;

        public dooo(boolean var2, UniformValue[] var3) {
            this.This = var2;
            this.thing = var3;
        }
    }
}
