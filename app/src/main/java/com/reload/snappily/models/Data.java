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

import java.util.ArrayList;

public class Data {
    public int type;
    public String data;
    public String text;
    public String media_type;
    private ArrayList<PagerData> slider_image_list;

    public Data() {
    }

    public Data(int type, String text, String data) {
        this.type = type;
        this.data = data;
        this.text = text;
    }

    public Data(int type, String text, String data, String media_type, ArrayList<PagerData> slider_image_list) {
        this.type = type;
        this.data = data;
        this.text = text;
        this.media_type = media_type;
        this.slider_image_list = slider_image_list;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public ArrayList<PagerData> getSlider_image_list() {
        return slider_image_list;
    }

    public void setSlider_image_list(ArrayList<PagerData> slider_image_list) {
        this.slider_image_list = slider_image_list;
    }

    public String getMedia_type() {
        return media_type;
    }

    public void setMedia_type(String media_type) {
        this.media_type = media_type;
    }
}