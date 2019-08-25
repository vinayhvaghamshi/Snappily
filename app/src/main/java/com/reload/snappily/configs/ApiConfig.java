package com.reload.snappily.configs;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

public class ApiConfig {
    public static final String api_server_for_user_create_or_update = "snappily/openapi/user/create/update";

    //    public static final String api_server_remote_url = "http://192.168.1.62:8080/";
    //    public static final String api_server_remote_url = "http://192.168.1.50:8080/";
    //    public static final String api_server_local_url = "http://192.168.1.60:8080/";
//    public static final String api_server_remote_url = "28e51c3cadb146009e232d7d84c750e0";
    public static final String api_server_for_best_wishes_post_sort_url = "snappily/openapi/video/bestwishes/getalltype/{randomId}";
    public static final String api_server_for_best_wishes_post_increase_like_value_url = "snappily/openapi/video/bestwishes/like/increase/{id}";
    public static final String api_server_for_best_wishes_post_increase_share_value_url = "snappily/openapi/video/bestwishes/share/increase/{id}";

    public static final String api_server_for_gallery_wishes_post_sort_url = "snappily/openapi/video/gallerywishes/getalltype/{randomId}";
    public static final String api_server_for_gallery_wishes_post_increase_like_value_url = "snappily/openapi/video/gallerywishes/like/increase/{id}";
    public static final String api_server_for_gallery_wishes_post_increase_download_value_url = "snappily/openapi/video/gallerywishes/download/increase/{id}";
    public static final String api_server_for_gallery_wishes_post_increase_share_value_url = "snappily/openapi/video/gallerywishes/share/increase/{id}";


    public static String parseUrl(String urlStr) {
        try {
            URL url = new URL(urlStr);
            return new URI(url.getProtocol(), url.getUserInfo(), url.getHost(), url.getPort(), url.getPath(), url.getQuery(), url.getRef()).toURL().toString();
//        return new URI(u.getProtocol(), u.getAuthority(), u.getPath(), u.getQuery(), u.getRef()).toString();
        } catch (MalformedURLException e) {
            e.printStackTrace();
        } catch (URISyntaxException e) {
            e.printStackTrace();
        }
        return "";
    }

    public static URI parseUri(String urlStr) throws Exception {
        URL url = new URL(urlStr);
        return new URI(url.getProtocol(), url.getUserInfo(), url.getHost(), url.getPort(), url.getPath(), url.getQuery(), url.getRef());
//        return new URI(u.getProtocol(), u.getAuthority(), u.getPath(), u.getQuery(), u.getRef()).toString();
    }
}
