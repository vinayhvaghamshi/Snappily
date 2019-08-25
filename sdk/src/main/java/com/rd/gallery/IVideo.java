package com.rd.gallery;

public interface IVideo extends IImage {
    long getDuration();

    String getAuthor();

    String getLocation();

    boolean isRdVideo();

    String getResolution();

    long getFileSize();
}
