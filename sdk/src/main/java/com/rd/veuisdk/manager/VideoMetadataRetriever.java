package com.rd.veuisdk.manager;

import com.rd.recorder.api.RecorderCore;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.models.VideoConfig;

public class VideoMetadataRetriever {
    public static final int METADATA_KEY_IS_SUPPORT_ANTI_CHANGE = 0;
    public static final int METADATA_KEY_VIDEO_BIT_RATE = 1;
    public static final int METADATA_KEY_VIDEO_WIDHT = 2;
    public static final int METADATA_KEY_VIDEO_HEIGHT = 3;
    public static final int METADATA_KEY_VIDEO_FRAME_RATE = 4;
    public static final int METADATA_KEY_VIDEO_DURATION = 5;
    private String This;
    private VideoConfig thing;
    private float of;

    public VideoMetadataRetriever() {
    }

    public void setDataSource(String var1) throws IllegalArgumentException {
        if (var1 == null) {
            throw new IllegalArgumentException();
        } else {
            this.This = var1;
            this.thing = new VideoConfig();
            this.of = VirtualVideo.getMediaInfo(var1, this.thing, true);
        }
    }

    public String extractMetadata(int var1) {
        String var2 = "";
        if (var1 == 0) {
            int var3 = RecorderCore.apiIsRDEncyptVideo(this.This);
            if (var3 == 1) {
                var2 = "yes";
            } else {
                var2 = "no";
            }
        } else if (var1 == 1) {
            var2 = this.thing.getVideoEncodingBitRate() + "";
        } else if (var1 == 2) {
            var2 = this.thing.getVideoWidth() + "";
        } else if (var1 == 3) {
            var2 = this.thing.getVideoHeight() + "";
        } else if (var1 == 4) {
            var2 = this.thing.getVideoFrameRate() + "";
        } else if (var1 == 5) {
            var2 = this.of + "";
        }

        return var2;
    }
}
