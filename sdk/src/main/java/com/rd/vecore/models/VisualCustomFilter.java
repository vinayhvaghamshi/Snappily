//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.rd.vecore.models;

import android.renderscript.Matrix4f;

import com.rd.vecore.customFilter.TextureResource;
import com.rd.vecore.customFilter.UniformValue;
import com.rd.xpk.editor.EnhanceVideoEditor;
import com.rd.xpk.editor.modal.iff;

public final class VisualCustomFilter {
    private iff This = EnhanceVideoEditor.createCustomFilter();

    public VisualCustomFilter() {
    }

    public int getId() {
        return this.This.getId();
    }

    public VisualCustomFilter setName(String var1) {
        this.This.setName(var1);
        return this;
    }

    public String getName() {
        return this.This.getName();
    }

    public VisualCustomFilter setVertexShader(String var1) {
        this.This.setVertexShader(var1);
        return this;
    }

    public String getVertexShader() {
        return this.This.getVertexShader();
    }

    public VisualCustomFilter setFragmentShader(String var1) {
        this.This.setFragmentShader(var1);
        return this;
    }

    public String getFragmentShader() {
        return this.This.getFragmentShader();
    }

    public VisualCustomFilter setAttribute(String var1, float[] var2) {
        this.This.setAttribute(var1, var2);
        return this;
    }

    public float[] getAttribute(String var1) {
        return this.This.getAttribute(var1);
    }

    public VisualCustomFilter setUniform(String var1, Matrix4f var2) {
        this.This.setUniform(var1, var2);
        return this;
    }

    public Matrix4f getMat4Uniform(String var1) {
        return this.This.getMat4Uniform(var1);
    }

    public VisualCustomFilter setUniform(String var1, float var2) {
        this.setUniform(var1, new float[]{var2});
        return this;
    }

    public VisualCustomFilter setUniform(String var1, float[] var2) {
        this.This.setUniform(var1, var2);
        return this;
    }

    public float[] getFloatArrayUniform(String var1) {
        return this.This.getFloatArrayUniform(var1);
    }

    public VisualCustomFilter setUniform(String var1, int var2) {
        this.This.setUniform(var1, var2);
        return this;
    }

    public int getIntegerUniform(String var1) {
        return this.This.getIntegerUniform(var1);
    }

    public VisualCustomFilter setUniform(String var1, UniformValue[] var2) {
        return this.setUniform(var1, var2, false);
    }

    public VisualCustomFilter setUniform(String var1, UniformValue[] var2, boolean var3) {
        this.This.setUniform(var1, var2, var3);
        return this;
    }

    public UniformValue[] getUniformValues(String var1) {
        return this.This.getUniformValues(var1);
    }

    public VisualCustomFilter setTextureNames(String[] var1) {
        this.This.setTextureNames(var1);
        return this;
    }

    public String[] getTextureNames() {
        return this.This.getTextureNames();
    }

    public VisualCustomFilter setTextureResources(TextureResource[] var1) {
        this.This.setTextureResources(var1);
        return this;
    }

    public TextureResource[] getTextureResources() {
        return this.This.getTextureResources();
    }

    public iff getFilterInternl() {
        return this.This;
    }
}
