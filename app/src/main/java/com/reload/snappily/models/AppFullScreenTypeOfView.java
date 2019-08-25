package com.reload.snappily.models;

import org.jetbrains.annotations.NotNull;

public class AppFullScreenTypeOfView {
    public int _id;
    public String media_name;
    public String media_url;
    public String media_mime_type;
    public String media_creation_date;
    public int type;

    /*private static AppFullScreenTypeOfView instance;
    private ArrayList<AppFullScreenTypeOfView> list;

    public ArrayList<AppFullScreenTypeOfView> getAppFullScreenTypeOfView() {
        return list;
    }

    public void setAppFullScreenTypeOfView(ArrayList<AppFullScreenTypeOfView> list) {
        this.list = list;
    }

    private AppFullScreenTypeOfView(){}

    public static AppFullScreenTypeOfView getInstance(){
        if(instance == null){
            instance = new AppFullScreenTypeOfView();
        }
        return instance;
    }*/

    public AppFullScreenTypeOfView(int _id, int type) {
        this._id = _id;
        this.type = type;
    }

    public AppFullScreenTypeOfView(@NotNull String media_name, @NotNull String media_url, @NotNull String media_mime_type, @NotNull String media_creation_date, int type) {
        this.media_name = media_name;
        this.media_url = media_url;
        this.media_mime_type = media_mime_type;
        this.media_creation_date = media_creation_date;
        this.type = type;
    }

    public AppFullScreenTypeOfView(@NotNull int _id, @NotNull String media_name, @NotNull String media_url, @NotNull String media_mime_type, @NotNull String media_creation_date, int type) {
        this._id = _id;
        this.media_name = media_name;
        this.media_url = media_url;
        this.media_mime_type = media_mime_type;
        this.media_creation_date = media_creation_date;
        this.type = type;
    }
}
