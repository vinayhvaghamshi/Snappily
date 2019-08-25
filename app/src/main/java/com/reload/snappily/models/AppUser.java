package com.reload.snappily.models;

import java.io.Serializable;
import java.util.List;

public class AppUser implements Serializable {
    public int code;
    public String message;
    public boolean state;
    public List<Result> result;

    public AppUser() {
    }

    public AppUser(int code, String message, boolean state, List<Result> result) {
        this.code = code;
        this.message = message;
        this.state = state;
        this.result = result;
    }

    public static class Result implements Serializable {
        public long _id;
        public String display_name;
        public String email_id;
        public String phone_number;
        public String firebase_token_id;
        public String firebase_instance_id;
        public String user_uid;
        public String photo_url;
        public String timestamp;
        public int status;

        public Result() {
        }

        public Result(String display_name, String email_id, String phone_number, String firebase_token_id, String firebase_instance_id, String user_uid, String photo_url, String timestamp, int status) {
            this.display_name = display_name;
            this.email_id = email_id;
            this.phone_number = phone_number;
            this.firebase_token_id = firebase_token_id;
            this.firebase_instance_id = firebase_instance_id;
            this.user_uid = user_uid;
            this.photo_url = photo_url;
            this.timestamp = timestamp;
            this.status = status;
        }
    }
}
