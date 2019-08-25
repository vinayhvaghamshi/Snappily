package com.rd.xpk.editor.modal;

import android.renderscript.Matrix4f;

import com.rd.vecore.customFilter.TextureResource;
import com.rd.vecore.customFilter.UniformValue;

public interface iff {
    int getId();

    iff setName(String var1);

    String getName();

    iff setVertexShader(String var1);

    String getVertexShader();

    iff setFragmentShader(String var1);

    String getFragmentShader();

    iff setAttribute(String var1, float[] var2);

    float[] getAttribute(String var1);

    iff setUniform(String var1, Matrix4f var2);

    Matrix4f getMat4Uniform(String var1);

    iff setUniform(String var1, float[] var2);

    float[] getFloatArrayUniform(String var1);

    iff setUniform(String var1, int var2);

    int getIntegerUniform(String var1);

    iff setUniform(String var1, UniformValue[] var2);

    iff setUniform(String var1, UniformValue[] var2, boolean var3);

    UniformValue[] getUniformValues(String var1);

    boolean getUniformValuesRepeat(String var1);

    iff setTextureNames(String[] var1);

    String[] getTextureNames();

    iff setTextureResources(TextureResource[] var1);

    TextureResource[] getTextureResources();
}
