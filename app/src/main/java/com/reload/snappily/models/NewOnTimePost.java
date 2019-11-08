package com.reload.snappily.models;

/*
 * Created by Administer on 30 December 2018.
 *
 * Copyright (C) 2018 Reload Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

import com.reload.snappily.fragments.OtherMediaUrl;

import java.util.ArrayList;
import java.util.Date;

public class NewOnTimePost {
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
    public BestWishesPost.Result.AppPostLikes likes;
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
}
