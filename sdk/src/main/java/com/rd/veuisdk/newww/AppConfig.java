package com.rd.veuisdk.newww;

import android.util.Log;

import com.snappily.configs.ApiConfig;

public class AppConfig {
    public static void setLoadedUrl(String tag, String message) {
        //Log.d(tag, message);
    }

    ///////////////////////////////////////////////////////////////////////////
//    public static final String getMV_Prop_Short_Video_Url = "http://dianbook.17rd.com/api/shortvideo/getmvprop0";
    public static final String getMV_Prop_Short_Video_Url = ApiConfig.api_server_remote_url + "snappily/openapi/video/editor/getmvprop";

    public static void setGetMV_Prop_Short_Video_Url(String tag, String message) {
        //Log.d(tag, message);
    }


    ///////////////////////////////////////////////////////////////////////////
//    public static final String getBgMusic_Music_Url = "http://dianbook.17rd.com/api/shortvideo/getbgmusic0";
    public static final String getBgMusic_Music_Url = ApiConfig.api_server_remote_url + "snappily/openapi/video/editor/getbgmusic1";

    public static void setGetBgMusic_Music_Url(String tag, String message) {
        //Log.d(tag, message);
    }


    ///////////////////////////////////////////////////////////////////////////
//    public static final String getCaption_Sticker_Url = "http://kx.56show.com/kuaixiu/openapi/video/getcaption0";
    public static final String getCaption_Sticker_Url = ApiConfig.api_server_remote_url + "snappily/openapi/video/editor/getcaption3";

    public static void setGetCaption_Sticker_Url(String tag, String message) {
        int maxLogSize = 4000;
        for (int i = 0; i <= message.length() / maxLogSize; i++) {
            int start = i * maxLogSize;
            int end = (i + 1) * maxLogSize;
            end = end > message.length() ? message.length() : end;
//            //Log.d(tag, message.substring(start, end));
        }
    }


    ///////////////////////////////////////////////////////////////////////////
//    public static final String getFont_Font_Url = "http://kx.56show.com/kuaixiu/openapi/video/getfont";
    public static final String getFont_Font_Url = ApiConfig.api_server_remote_url + "snappily/openapi/video/editor/getfont3";

    public static void setGetFont_Font_Url(String tag, String message) {
        //Log.d(tag, message);
    }

    ///////////////////////////////////////////////////////////////////////////
//    public static final String getZimu_SubTitle_Url = "http://kx.56show.com/kuaixiu/openapi/video/getzimu";
    public static final String getZimu_SubTitle_Url = ApiConfig.api_server_remote_url + "snappily/openapi/video/editor/getzimu4";

    public static void setGetZimu_SubTitle_Url(String tag, String message) {
        int maxLogSize = 4000;
        for (int i = 0; i <= message.length() / maxLogSize; i++) {
            int start = i * maxLogSize;
            int end = (i + 1) * maxLogSize;
            end = end > message.length() ? message.length() : end;
//            Log.d(tag, message.substring(start, end));
        }
    }


    ///////////////////////////////////////////////////////////////////////////
    public static final String TANSITION_URL = "";


    ///////////////////////////////////////////////////////////////////////////
//    public static final String getEFFECT_URL = "http://d.56show.com/filemanage2/public/filemanage/file/appData1";
    public static final String getEFFECT_URL = ApiConfig.api_server_remote_url + "snappily/openapi/video/editor/geteffect";

    public static void setEFFECT_URL(String tag, String message) {
        int maxLogSize = 4000;
        for (int i = 0; i <= message.length() / maxLogSize; i++) {
            int start = i * maxLogSize;
            int end = (i + 1) * maxLogSize;
            end = end > message.length() ? message.length() : end;
//            Log.d(tag, message.substring(start, end));
        }
    }

    public static final String CLOUDMUSIC_URL = "";
    //    public static final String CLOUDMUSIC_URL = "http://dianbook.17rd.com/api/shortvideo/getcloudmusic";
    public static final String getCloudMusic_Music_Url = ApiConfig.api_server_remote_url + "snappily/openapi/video/editor/getcloudmusic";
    //    public static final String getCloudMusic_Music_Url = "http://dianbook.17rd.com/api/shortvideo/getcloudmusic";
//    public static final String getCloudMusic_Music_Url = "http://dianbook.17rd.com/api/shortvideo/getcloudmusic0";

    public static void setCloudMusic_Music_Url(String tag, String message) {
        int maxLogSize = 4000;
        for (int i = 0; i <= message.length() / maxLogSize; i++) {
            int start = i * maxLogSize;
            int end = (i + 1) * maxLogSize;
            end = end > message.length() ? message.length() : end;
//            Log.d(tag, message.substring(start, end));
        }
    }

    ///////////////////////////////////////////////////////////////////////////
    public static final String getfaceprop = ApiConfig.api_server_remote_url + "snappily/openapi/video/editor/getfaceprop";
//    public static final String getfaceprop = "http://dianbook.17rd.com/api/shortvideo/getfaceprop";

    public static void setGetfaceprop(String tag, String message) {
        int maxLogSize = 4000;
        for (int i = 0; i <= message.length() / maxLogSize; i++) {
            int start = i * maxLogSize;
            int end = (i + 1) * maxLogSize;
            end = end > message.length() ? message.length() : end;
            Log.d("MiHidden", message.substring(start, end));
        }
    }
}
