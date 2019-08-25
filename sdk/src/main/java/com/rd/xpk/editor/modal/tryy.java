package com.rd.xpk.editor.modal;

import com.rd.lib.utils.DeviceSupportUtils;
import com.rd.xpk.editor.utils.EditorUtils;

public class tryy {
public static final int PROFILE_LOW_QUALITY = 0;
public static final int PROFILE_MEDIUM_QUALITY = 1;
public static final int PROFILE_HIGH_QUALITY = 2;
public static final int CODER_TYPE_H264 = 0;
public static final int CODER_TYPE_MPEG4_VISUAL = 1;
public static final int CODER_TYPE_H265 = 2;
private int[] This = new int[20];
private final int thing = 480;
private final int of = 524288;
private final int darkness = 30;

public tryy() {
        this.setDefaultConfiguration();
        }

public void setDefaultConfiguration() {
        this.setVideoEncodingBitRate(1048576);
        this.setVideoFrameRate(15);
        this.setVideoSize(640, 360);
        this.setPreviewVideoSize(640, 360);
        this.setSurefaceSize(640, 360);
        this.setKeyFrameTime(1);
        if (EditorUtils.hasJellyBeanMR2()) {
        this.setVideoFrameRate(30);
        this.enableHWDecoder(true);
        this.enableHWEncoder(true);
        this.setVideoEncodingBitRate(4000000);
        }

        this.setBackgroundColor(-16777216);
        }

public boolean equals(tryy var1) {
        return this.getVideoWidth() == var1.getVideoWidth() && this.getVideoHeight() == var1.getVideoHeight() && this.getVideoFrameRate() == var1.getVideoFrameRate() && this.getVideoRotate() == var1.getVideoRotate();
        }

public String toString() {
        return String.format("vw:%d,vh:%d,bitrate:%d,frame rate:%d", this.getVideoWidth(), this.getVideoHeight(), this.getVideoEncodingBitRate(), this.getVideoFrameRate());
        }

public tryy(int[] var1) {
        System.arraycopy(var1, 0, this.This, 0, var1.length);
        }

public static tryy getProfileConfig(int var0, boolean var1) {
        tryy var2 = new tryy();
        var2.setDefaultConfiguration();
        if (var0 == 0) {
        var2.setVideoEncodingBitRate(524288);
        var2.setVideoFrameRate(24);
        var2.setVideoSize(320, 240);
        var2.setPreviewVideoSize(320, 240);
        var2.setSurefaceSize(320, 240);
        } else if (var0 == 1) {
        var2.setVideoEncodingBitRate(524288);
        var2.setVideoFrameRate(24);
        var2.setVideoSize(480, var1 ? 320 : 360);
        var2.setPreviewVideoSize(480, var1 ? 320 : 360);
        var2.setSurefaceSize(480, var1 ? 320 : 360);
        } else if (var0 == 2) {
        var2.setVideoEncodingBitRate(2097152);
        var2.setVideoFrameRate(30);
        var2.setVideoSize(640, 480);
        var2.setPreviewVideoSize(640, 480);
        var2.setSurefaceSize(640, 480);
        }

        return var2;
        }

public void setVideoEncodingBitRate(int var1) {
        this.This[3] = var1;
        }

public int getVideoEncodingBitRate() {
        return this.This[3];
        }

public void setVideoFrameRate(int var1) {
        this.This[4] = var1;
        }

public int getVideoFrameRate() {
        return this.This[4];
        }

public void setSurefaceSize(int var1, int var2) {
        this.This[1] = var1;
        this.This[2] = var2;
        }

public void setPreviewVideoSize(int var1, int var2) {
        this.This[7] = var1;
        this.This[8] = var2;
        }

public void setVideoSize(int var1, int var2) {
        this.This[5] = var1;
        this.This[6] = var2;
        }

public int getVideoWidth() {
        return this.This[5];
        }

public int getVideoHeight() {
        return this.This[6];
        }

public int getVideoRotate() {
        return this.This[9];
        }

public void setVideoRotate(int var1) {
        this.This[9] = var1;
        }

public void setDuration(int var1) {
        this.This[10] = var1;
        }

public void setHasAudio(boolean var1) {
        this.This[11] = var1 ? 1 : 0;
        }

public boolean hasAudio() {
        return this.This[11] == 1;
        }

public void setVideoMaxInputBufferSize(int var1) {
        this.This[14] = var1;
        }

public void setKeyFrameTime(int var1) {
        if (var1 > 0) {
        this.This[16] = var1;
        } else if (var1 == 0) {
        this.This[16] = DeviceSupportUtils.checkSupportAllKeyFrame() ? var1 : 1;
        }

        }

public int getKeyFrameTime() {
        return this.This[16];
        }

public void calcMaxInputBufferSize(int var1) {
        byte var2 = 2;
        int var3 = this.getVideoWidth() * this.getVideoHeight();
        if (var3 > 0) {
        int var4 = var3 * 3 / (2 * var2);
        this.setVideoMaxInputBufferSize(var4);
        } else {
        this.setVideoMaxInputBufferSize(var1);
        }

        }

public void setGifAutoRepeat(boolean var1) {
        this.This[15] = var1 ? 1 : 0;
        }

public int[] getConfiguration() {
        return this.This;
        }

public float getPreviewAspectRatio() {
        int var1 = this.This[7];
        int var2 = this.This[8];
        return var2 == 0 ? 0.0F : (float)var1 / (float)var2;
        }

public void enableHWEncoder(boolean var1) {
        int var2 = this.getEncoderType();
        this.This[12] = var2 << 1 | (var1 ? 1 : 0);
        }

public boolean HWEncoderEnabled() {
        return (this.This[12] & 1) == 1;
        }

public int getEncoderType() {
        return this.This[12] >> 1;
        }

public boolean setEncoderType(int var1) {
        if (var1 >= 0 && var1 <= 2) {
        this.This[12] = var1 << 1 | (this.HWEncoderEnabled() ? 1 : 0);
        return true;
        } else {
        return false;
        }
        }

public void enableHWDecoder(boolean var1) {
        this.This[13] = var1 ? 1 : 0;
        }

public boolean HWDecoderEnabled() {
        return this.This[13] == 1;
        }

public boolean isOptimizeForNet() {
        return this.This[17] == 1;
        }

public void setOptimizeForNet(boolean var1) {
        this.This[17] = var1 ? 1 : 0;
        }

public int getExportQuality() {
        return this.This[18];
        }

public void setExportQuality(int var1) {
        this.This[18] = Math.max(0, Math.min(100, var1));
        }

public void setBackgroundColor(int var1) {
        this.This[19] = var1;
        }

public int getBackgroundColor() {
        return this.This[19];
        }

public void correctConfiguration() {
        int var1 = this.This[7] > 0 ? this.This[7] : this.This[5];
        int var2 = this.This[8] > 0 ? this.This[8] : this.This[6];
        if (Math.max(var1, var2) > 480) {
        float var3 = (float)var1 / (float)var2;
        if (var1 >= var2) {
        var1 = 480;
        var2 = Math.round((float)var1 / var3);
        if (var2 % 2 > 0) {
        ++var2;
        }
        } else {
        var2 = 480;
        var1 = Math.round((float)var2 * var3);
        if (var1 % 2 > 0) {
        ++var1;
        }
        }

        this.This[5] = this.This[7] = var1;
        this.This[6] = this.This[8] = var2;
        }

        if (this.getVideoEncodingBitRate() > 524288) {
        this.setVideoEncodingBitRate(524288);
        }

        if (this.getVideoFrameRate() > 30) {
        this.setVideoFrameRate(30);
        }

        }
        }
