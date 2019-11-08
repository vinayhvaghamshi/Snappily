package com.reload.snappily.models;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class BestWishesPost {
    public int code;
    public String message;
    public boolean state;
    public List<BestWishesPost.Result> result;

    public BestWishesPost() {
    }

    public BestWishesPost(int code, String message, boolean state, List<BestWishesPost.Result> result) {
        this.code = code;
        this.message = message;
        this.state = state;
        this.result = result;
    }

    public static class Result {
        public long _id;
        public String reference_key;
        public String table_key;
        public String publisher_name;
        public String publisher_for_what;
        public String data;
        public String message;
        public String music_album_name;
        public String media_url;
        public String media_thumbnail_url;
        public String media_base_url;
        public String media_thumbnail_base_url;
        public String media_short_url;
        public String media_thumbnail_short_url;
        public String media_mime_type;
        public int media_mime_type_int;
        public long media_file_size;
        public ArrayList<BestWishesPost.Result.OtherMediaUrl> other_media_url;
        public ArrayList<NewOnTimePost> new_on_time_post;
        public BestWishesPost.Result.AppPostLikes likes;
        public ArrayList<Stories> stories;
        public long time_stamp;
        public Date date;
        public int width;
        public int count_downloads;
        public int count_likes;
        public int count_shares;
        public int count_comments;
        public int count_copies;
        public int height;
        public int status;
        public int type;
        public long order_by;

        // Extra for handler
        public int to_scroll = 0;
        public boolean is_liked = false;
        public boolean is_like_updated = false;
        public boolean is_download_updated = false;
        public boolean is_comment_updated = false;
        public boolean is_share_updated = false;

        public Result() {
        }

        public Result(long _id, String reference_key, String table_key, String publisher_name, String publisher_for_what, String data, String message, String music_album_name, String media_url, String media_thumbnail_url, String media_base_url, String media_thumbnail_base_url, String media_short_url, String media_thumbnail_short_url, String media_mime_type, int media_mime_type_int, long media_file_size, ArrayList<OtherMediaUrl> other_media_url, AppPostLikes likes, ArrayList<Stories> stories, long time_stamp, Date date, int width, int count_downloads, int count_likes, int count_shares, int count_comments, int count_copies, int height, int status, int type, long order_by, int to_scroll, boolean is_liked, boolean is_like_updated, boolean is_download_updated, boolean is_comment_updated, boolean is_share_updated) {
            this._id = _id;
            this.reference_key = reference_key;
            this.table_key = table_key;
            this.publisher_name = publisher_name;
            this.publisher_for_what = publisher_for_what;
            this.data = data;
            this.message = message;
            this.music_album_name = music_album_name;
            this.media_url = media_url;
            this.media_thumbnail_url = media_thumbnail_url;
            this.media_base_url = media_base_url;
            this.media_thumbnail_base_url = media_thumbnail_base_url;
            this.media_short_url = media_short_url;
            this.media_thumbnail_short_url = media_thumbnail_short_url;
            this.media_mime_type = media_mime_type;
            this.media_mime_type_int = media_mime_type_int;
            this.media_file_size = media_file_size;
            this.other_media_url = other_media_url;
            this.likes = likes;
            this.stories = stories;
            this.time_stamp = time_stamp;
            this.date = date;
            this.width = width;
            this.count_downloads = count_downloads;
            this.count_likes = count_likes;
            this.count_shares = count_shares;
            this.count_comments = count_comments;
            this.count_copies = count_copies;
            this.height = height;
            this.status = status;
            this.type = type;
            this.order_by = order_by;
            this.to_scroll = to_scroll;
            this.is_liked = is_liked;
            this.is_like_updated = is_like_updated;
            this.is_download_updated = is_download_updated;
            this.is_comment_updated = is_comment_updated;
            this.is_share_updated = is_share_updated;
        }

        public static class OtherMediaUrl {
            public String media_url;
            public String media_base_url;
            public String media_sort_url;
            public String media_mime_type;
            public String media_thumbnail_url;
            public int media_mime_type_int;
            public int size;
            public int count_downloads;
            public int count_likes;
            public int count_shares;
            public int count_comments;
            public int count_copies;
            public int type;

            public OtherMediaUrl() {
            }

            public OtherMediaUrl(String media_url, String media_base_url, String media_sort_url, String media_mime_type, String media_thumbnail_url, int media_mime_type_int, int size, int count_downloads, int count_likes, int count_shares, int count_comments, int count_copies, int type) {
                this.media_url = media_url;
                this.media_base_url = media_base_url;
                this.media_sort_url = media_sort_url;
                this.media_mime_type = media_mime_type;
                this.media_thumbnail_url = media_thumbnail_url;
                this.media_mime_type_int = media_mime_type_int;
                this.size = size;
                this.count_downloads = count_downloads;
                this.count_likes = count_likes;
                this.count_shares = count_shares;
                this.count_comments = count_comments;
                this.count_copies = count_copies;
                this.type = type;
            }
        }

        public static class AppPostLikes {
            public int _id;
            public int position;
            public String name;
            public String reference_key;
            public int type;
            public int status;

            public AppPostLikes() {
            }

            public AppPostLikes(int _id, int position, String name, String reference_key, int type, int status) {
                this._id = _id;
                this.position = position;
                this.name = name;
                this.reference_key = reference_key;
                this.type = type;
                this.status = status;
            }
        }
    }
}