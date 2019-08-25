package com.rd.recorder.api;

import com.rd.lib.utils.CoreUtils;
import com.rd.recorder.dooo.doo;
import com.rd.recorder.dooo.iff;
import java.io.Serializable;

public class RecorderConfig implements Serializable {
    private boolean This;
    private boolean thing;
    private boolean of;
    private boolean darkness;
    private boolean I;
    private doo acknowledge;
    private iff mine;
    private String From;
    private boolean The;
    private int Tempest;
    private boolean V;
    private int i;
    private boolean Though;
    private boolean thiss;
    private boolean be;
    private boolean madness;
    private int yet;
    private boolean there;

    public RecorderConfig() {
        this(false);
    }

    public RecorderConfig(boolean var1) {
        RecorderConfig.this.This = true;
        RecorderConfig.this.thing = false;
        RecorderConfig.this.of = false;
        RecorderConfig.this.darkness = false;
        RecorderConfig.this.I = false;
        RecorderConfig.this.The = true;
        RecorderConfig.this.Tempest = 3000;
        RecorderConfig.this.V = true;
        RecorderConfig.this.i = 3;
        RecorderConfig.this.Though = false;
        RecorderConfig.this.thiss = false;
        RecorderConfig.this.be = true;
        RecorderConfig.this.madness = true;
        RecorderConfig.this.yet = 0;
        RecorderConfig.this.setDefault(var1);
    }

    public int getExposureCompensation() {
        return RecorderConfig.this.yet;
    }

    public RecorderConfig setExposureCompensation(int var1) {
        RecorderConfig.this.yet = var1;
        return RecorderConfig.this;
    }

    public boolean isToggleVideoStabilization() {
        return RecorderConfig.this.there;
    }

    public RecorderConfig setToggleVideoStabilization(boolean var1) {
        RecorderConfig.this.there = var1;
        return RecorderConfig.this;
    }

    public RecorderConfig setAudioEncodingParameters(int var1, int var2, int var3) {
        if (null != RecorderConfig.this.acknowledge) {
            RecorderConfig.this.acknowledge.darkness(var1);
            RecorderConfig.this.acknowledge.This(var2);
            RecorderConfig.this.acknowledge.thing(var3);
        }

        return RecorderConfig.this;
    }

    public boolean getZOrderOnTop() {
        return RecorderConfig.this.be;
    }

    public RecorderConfig setZOrderOnTop(boolean var1) {
        RecorderConfig.this.be = var1;
        return RecorderConfig.this;
    }

    public boolean getZOrderMediaOverlay() {
        return RecorderConfig.this.madness;
    }

    public RecorderConfig setZOrderMediaOverlay(boolean var1) {
        RecorderConfig.this.madness = var1;
        return RecorderConfig.this;
    }

    public RecorderConfig setEnableAutoFocus(boolean var1) {
        RecorderConfig.this.Though = var1;
        return RecorderConfig.this;
    }

    public RecorderConfig setEnableAutoFocusRecording(boolean var1) {
        RecorderConfig.this.thiss = var1;
        return RecorderConfig.this;
    }

    public boolean isEnableAutoFocus() {
        return RecorderConfig.this.Though;
    }

    public boolean isEnableAutoFocusRecording() {
        return RecorderConfig.this.thiss;
    }

    public RecorderConfig setVideoSize(int var1, int var2) {
        RecorderConfig.this.mine.of(var1, var2);
        return RecorderConfig.this;
    }

    public RecorderConfig setVideoFrameRate(int var1) {
        RecorderConfig.this.mine.thing(var1);
        return RecorderConfig.this;
    }

    public RecorderConfig setVideoBitrate(int var1) {
        RecorderConfig.this.mine.This(var1);
        return RecorderConfig.this;
    }

    public int getBeautifyLevel() {
        return RecorderConfig.this.i;
    }

    public RecorderConfig setBeauitifyLevel(int var1) {
        RecorderConfig.this.i = var1;
        return RecorderConfig.this;
    }

    public boolean isEnableRecordingHint() {
        return RecorderConfig.this.darkness;
    }

    public RecorderConfig setEnableRecordingHint(boolean var1) {
        RecorderConfig.this.darkness = var1;
        return RecorderConfig.this;
    }

    public boolean isEnableLowPreview() {
        return RecorderConfig.this.of;
    }

    public RecorderConfig setEnableLowPreview(boolean var1) {
        RecorderConfig.this.of = var1;
        return RecorderConfig.this;
    }

    public boolean isEnableFront() {
        return RecorderConfig.this.V;
    }

    public RecorderConfig setEnableFront(boolean var1) {
        RecorderConfig.this.V = var1;
        return RecorderConfig.this;
    }

    public boolean isEnableLowBeautify() {
        return RecorderConfig.this.thing;
    }

    public RecorderConfig setEnableLowBeautify(boolean var1) {
        RecorderConfig.this.thing = var1;
        return RecorderConfig.this;
    }

    public boolean isEnableFrontMirror() {
        return RecorderConfig.this.I;
    }

    public RecorderConfig setEnableFrontMirror(boolean var1) {
        RecorderConfig.this.I = var1;
        return RecorderConfig.this;
    }

    public RecorderConfig setDefault(boolean var1) {
        RecorderConfig.this.acknowledge = new doo();
        RecorderConfig.this.acknowledge.This();
        RecorderConfig.this.acknowledge.This(44100);
        RecorderConfig.this.acknowledge.acknowledge(16);
        RecorderConfig.this.acknowledge.thing(65536);
        RecorderConfig.this.acknowledge.darkness(1);
        RecorderConfig.this.Tempest = 3000;
        RecorderConfig.this.V = true;
        RecorderConfig.this.i = 3;
        RecorderConfig.this.mine = new iff();
        RecorderConfig.this.mine.This(var1);
        RecorderConfig.this.The = CoreUtils.hasJELLY_BEAN_MR2();
        RecorderConfig.this.This = true;
        RecorderConfig.this.thing = false;
        RecorderConfig.this.V = true;
        RecorderConfig.this.of = false;
        RecorderConfig.this.darkness = false;
        RecorderConfig.this.Though = false;
        RecorderConfig.this.thiss = false;
        RecorderConfig.this.be = true;
        RecorderConfig.this.madness = true;
        RecorderConfig.this.there = true;
        return RecorderConfig.this;
    }

    protected doo This() {
        return RecorderConfig.this.acknowledge;
    }

    protected iff thing() {
        return RecorderConfig.this.mine;
    }

    protected RecorderConfig This(iff var1) {
        RecorderConfig.this.mine = var1;
        return RecorderConfig.this;
    }

    public boolean isEnableHW() {
        return RecorderConfig.this.The;
    }

    public RecorderConfig setEnableHW(boolean var1) {
        RecorderConfig.this.The = var1;
        return RecorderConfig.this;
    }

    public int getBufferTime() {
        return RecorderConfig.this.Tempest;
    }

    public void setBufferTime(int var1) {
        if (var1 > 0) {
            RecorderConfig.this.Tempest = var1;
        }

    }

    public String getSourceRTSPUrl() {
        return RecorderConfig.this.From == null ? "" : RecorderConfig.this.From;
    }

    public boolean isEnableBeautify() {
        return RecorderConfig.this.This;
    }

    public RecorderConfig setEnableBeautify(boolean var1) {
        RecorderConfig.this.This = var1;
        return RecorderConfig.this;
    }

    public int getKeyFrameTime() {
        return RecorderConfig.this.mine.of();
    }

    public RecorderConfig setKeyFrameTime(int var1) {
        RecorderConfig.this.mine.of(var1);
        return RecorderConfig.this;
    }

    protected void This(RecorderConfig var1) {
        if (var1.acknowledge != null && !var1.acknowledge.This(RecorderConfig.this.acknowledge)) {
            RecorderConfig.this.acknowledge = new doo(var1.acknowledge.thing());
        }

        if (var1.mine != null && !var1.mine.This(RecorderConfig.this.mine)) {
            RecorderConfig.this.mine = new iff(var1.mine.mine());
        }

        RecorderConfig.this.The = var1.isEnableHW();
        RecorderConfig.this.setBufferTime(var1.Tempest);
        RecorderConfig.this.setEnableBeautify(var1.isEnableBeautify());
        RecorderConfig.this.setEnableLowBeautify(var1.isEnableLowBeautify());
        RecorderConfig.this.setEnableFront(var1.isEnableFront());
        RecorderConfig.this.setEnableFrontMirror(var1.I);
        RecorderConfig.this.setEnableLowPreview(var1.of);
        RecorderConfig.this.setEnableLowBeautify(var1.thing);
        RecorderConfig.this.setEnableRecordingHint(var1.darkness);
        RecorderConfig.this.setEnableAutoFocus(var1.Though);
        RecorderConfig.this.setEnableAutoFocusRecording(var1.thiss);
        RecorderConfig.this.setZOrderOnTop(var1.be);
        RecorderConfig.this.setZOrderMediaOverlay(var1.madness);
        RecorderConfig.this.setToggleVideoStabilization(var1.there);
        RecorderConfig.this.setExposureCompensation(var1.yet);
    }
}
