package com.rd.vecore.customFilter;

public final class TextureResource {
    public static final int TEXTURE_RES_TYPE_INTERNAL = 1;
    public static final int TEXTURE_RES_TYPE_PATH = 2;
    private int This;
    private String thing;
    private String of;
    private TextureResource.TextureWarpMode darkness;

    public TextureResource(String var1) {
        this.This = 1;
        this.darkness = TextureResource.TextureWarpMode.ClampToEdge;
        this.thing = var1;
    }

    public TextureResource(String var1, String var2) {
        this(var1, 2, var2, TextureResource.TextureWarpMode.ClampToEdge);
    }

    public TextureResource(String var1, int var2, String var3, TextureResource.TextureWarpMode var4) {
        this.This = 1;
        this.darkness = TextureResource.TextureWarpMode.ClampToEdge;
        this.thing = var1;
        this.This = var2;
        this.of = var3;
        this.darkness = var4;
    }

    public int getResourceType() {
        return this.This;
    }

    public String getTextureName() {
        return this.thing;
    }

    public String getResourcePath() {
        return this.of;
    }

    public TextureResource.TextureWarpMode getWarpMode() {
        return null == this.darkness ? TextureResource.TextureWarpMode.ClampToEdge : this.darkness;
    }

    public static enum TextureWarpMode {
        ClampToEdge,
        Repeat,
        MirroredRepeat;

        private TextureWarpMode() {
        }
    }
}
