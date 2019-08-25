package com.reload.snappily.models;

/*
 * Created by Administer on 24 December 2018.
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

import java.util.ArrayList;

public class AppMessages {
    public int _id;
    public String key_remote_jid;
    public int key_from_me;
    public String key_id;
    public int status;
    public int needs_push;

    public String data;
    public String message;
    public String speak;

    public String other_media_url_for_message;
    public ArrayList<OtherMediaUrlForMessage> otherMediaUrlForMessage;

    public String media_url;
    public String media_base_url;
    public String media_sort_url;
    public String media_thumbnail_url;
    public String media_mime_type;
    public int media_mime_type_int;
    public int size;

    public String timestamp;
    public String place_id;
    public double latitude;
    public double longitude;
    public int type;


    public static class OtherMediaUrlForMessage {
        public String media_url;
        public String media_base_url;
        public String media_sort_url;
        public String media_mime_type;
        public String media_thumbnail_url;
        public int media_mime_type_int;
        public int size;
        public int type;
    }
}
