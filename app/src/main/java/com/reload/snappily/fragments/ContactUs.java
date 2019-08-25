package com.reload.snappily.fragments;

/*
 * Created by Administer on 14 January 2019.
 *
 * Copyright (C) 2019 Reload Inc.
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

class ContactUs {
    private String mUserEmailID;
    private String mUserFirebaseTokan;
    private String mUserUid;
    private String mContactedName;
    private String mContactedEmailID;
    private String mContactedMessage;
    private String mContactedAttachment;
    private String mContactedTimestamp;

    public ContactUs() {
    }

    public ContactUs(String mUserEmailID, String mUserFirebaseTokan, String mUserUid, String mContactedName, String mContactedEmailID, String mContactedMessage, String mContactedAttachment, String mContactedTimestamp) {
        this.mUserEmailID = mUserEmailID;
        this.mUserFirebaseTokan = mUserFirebaseTokan;
        this.mUserUid = mUserUid;
        this.mContactedName = mContactedName;
        this.mContactedEmailID = mContactedEmailID;
        this.mContactedMessage = mContactedMessage;
        this.mContactedAttachment = mContactedAttachment;
        this.mContactedTimestamp = mContactedTimestamp;
    }

    public String getmUserEmailID() {
        return mUserEmailID;
    }

    public void setmUserEmailID(String mUserEmailID) {
        this.mUserEmailID = mUserEmailID;
    }

    public String getmUserFirebaseTokan() {
        return mUserFirebaseTokan;
    }

    public void setmUserFirebaseTokan(String mUserFirebaseTokan) {
        this.mUserFirebaseTokan = mUserFirebaseTokan;
    }

    public String getmUserUid() {
        return mUserUid;
    }

    public void setmUserUid(String mUserUid) {
        this.mUserUid = mUserUid;
    }

    public String getmContactedName() {
        return mContactedName;
    }

    public void setmContactedName(String mContactedName) {
        this.mContactedName = mContactedName;
    }

    public String getmContactedEmailID() {
        return mContactedEmailID;
    }

    public void setmContactedEmailID(String mContactedEmailID) {
        this.mContactedEmailID = mContactedEmailID;
    }

    public String getmContactedMessage() {
        return mContactedMessage;
    }

    public void setmContactedMessage(String mContactedMessage) {
        this.mContactedMessage = mContactedMessage;
    }

    public String getmContactedAttachment() {
        return mContactedAttachment;
    }

    public void setmContactedAttachment(String mContactedAttachment) {
        this.mContactedAttachment = mContactedAttachment;
    }

    public String getmContactedTimestamp() {
        return mContactedTimestamp;
    }

    public void setmContactedTimestamp(String mContactedTimestamp) {
        this.mContactedTimestamp = mContactedTimestamp;
    }
}
