package com.rd.vecore.models;

import com.rd.xpk.editor.modal.doo;
import com.rd.xpk.editor.modal.tryy;

public class VideoConfig {
    private tryy This = new tryy();
    private doo thing;
    private float of = -1.0F;
    private boolean darkness = false;
    private String I;
    private int acknowledge = -16777216;

    public int getBackgroundColor() {
        return this.acknowledge;
    }

    public void setBackgroundColor(int var1) {
        this.acknowledge = var1;
    }

    public VideoConfig() {
        this.setAspectRatio(0.0F);
    }

    public VideoConfig setVideoSize(int var1, int var2) {
        if (var1 > 0 && var2 > 0) {
            var1 = Math.max(176, Math.min(3840, var1));
            var2 = Math.max(176, Math.min(3840, var2));
            this.This.setVideoSize(var1, var2);
            this.of = -1.0F;
        } else {
            this.This.setVideoSize(var1, var2);
        }

        return this;
    }

    public int getVideoWidth() {
        return this.This.getVideoWidth();
    }

    public int getVideoHeight() {
        return this.This.getVideoHeight();
    }

    public VideoConfig setAspectRatio(int var1, float var2) {
        if (var2 >= 0.0F) {
            this.of = var2;
            var1 = Math.max(var1, 176);
            this.setVideoSize(var1, 0);
        }

        return this;
    }

    public VideoConfig setAspectRatio(float var1) {
        return this.setAspectRatio(640, var1);
    }

    public float getAspectRatio() {
        if ((this.This.getVideoWidth() <= 0 || this.This.getVideoHeight() <= 0) && this.of < 0.0F) {
            this.of = 0.0F;
        }

        return this.of >= 0.0F ? this.of : (float) this.This.getVideoWidth() / (float) this.This.getVideoHeight();
    }

    public VideoConfig setVideoFrameRate(int var1) {
        this.This.setVideoFrameRate(var1);
        return this;
    }

    public int getVideoFrameRate() {
        return this.This.getVideoFrameRate();
    }

    public VideoConfig setVideoEncodingBitRate(int var1) {
        this.This.setVideoEncodingBitRate(var1);
        return this;
    }

    public int getVideoEncodingBitRate() {
        return this.This.getVideoEncodingBitRate();
    }

    public VideoConfig setKeyFrameTime(int var1) {
        this.This.setKeyFrameTime(var1);
        return this;
    }

    public int getKeyFrameTime() {
        return this.This.getKeyFrameTime();
    }

    public VideoConfig enableHWDecoder(boolean var1) {
        this.This.enableHWDecoder(var1);
        return this;
    }

    public boolean isEnableHWDecoder() {
        return this.This.HWDecoderEnabled();
    }

    public VideoConfig enableHWEncoder(boolean var1) {
        this.This.enableHWEncoder(var1);
        return this;
    }

    public boolean isEnableHWEncoder() {
        return this.This.HWEncoderEnabled();
    }

    public VideoConfig setOptimizeForNet(boolean var1) {
        this.This.setOptimizeForNet(var1);
        return this;
    }

    public boolean isOptimizeForNet() {
        return this.This.isOptimizeForNet();
    }

    public boolean isCalcSquareSize() {
        return this.darkness;
    }

    /**
     * @deprecated
     */
    @Deprecated
    public VideoConfig setCalcSquareSize(boolean var1) {
        this.darkness = var1;
        return this;
    }

    public VideoConfig setAudioEncodingParameters(int var1, int var2, int var3) {
        if (this.thing == null) {
            this.thing = new doo();
        }

        this.thing.setBitrate(var3);
        this.thing.setNumChannels(var1);
        this.thing.setInSamplerate(var2);
        return this;
    }

    public int getAudioNumChannels() {
        return null != this.thing ? this.thing.getNumChannels() : 0;
    }

    public int getAudioSampleRate() {
        return null != this.thing ? this.thing.getInSamplerate() : 0;
    }

    public int getAudioBitrate() {
        return null != this.thing ? this.thing.getBitrate() : 0;
    }

    public tryy getVideoConfiguration() {
        if (null == this.This) {
            this.This = new tryy();
        }

        return this.This;
    }

    public doo getAudioConfiguration() {
        return this.thing;
    }

    public String toString() {
        return super.toString() + "video:" + this.This + ",audio:" + this.thing;
    }

    public String getVideoDescription() {
        return this.I;
    }

    public void setVideoDescription(String var1) {
        this.I = var1;
    }
}
