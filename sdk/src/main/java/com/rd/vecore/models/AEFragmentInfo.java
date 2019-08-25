package com.rd.vecore.models;

import java.util.List;

public interface AEFragmentInfo {
    String getVersion();

    float getFPS();

    float getDuration();

    int getWidth();

    int getHeight();

    boolean isUseAllScene();

    AEFragmentInfo setUseAllScene(boolean var1);

    List<AEFragmentInfo.LayerInfo> getLayers();

    public interface LayerInfo extends AEFragmentInfo.TimeLine {
        AEFragmentInfo.LayerType getLayerType();

        AEFragmentInfo.LayerInfo setLayerType(AEFragmentInfo.LayerType var1);

        String getName();

        String getRefId();

        String getPath();

        void setPath(String var1);

        void setMediaObject(MediaObject var1);

        MediaObject getMediaObject();

        float getAsp();

        List<AEFragmentInfo.TimeLine> getTimeLine();
    }

    public interface TimeLine {
        float getStartTime();

        float getEndTime();
    }

    public static enum LayerType {
        UNKNOWN,
        NONE_EDIT,
        EDIT;

        private LayerType() {
        }
    }
}
