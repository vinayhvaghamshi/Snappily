package com.reload.snappily.fragments;

/*
 * Created by Administer on 12 January 2019.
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

import org.jetbrains.annotations.NotNull;

public class AppNavigation {
    public String titleName;
    public String imageUrl;
    public String mimeType;
    public int status;
    public int type;
    public int forUpdateType;

    public AppNavigation(@NotNull String titleName, @NotNull String imageUrl, @NotNull String mimeType, int status, int type) {
        this.titleName = titleName;
        this.imageUrl = imageUrl;
        this.mimeType = mimeType;
        this.status = status;
        this.type = type;
    }

    public AppNavigation(@NotNull String titleName, @NotNull String imageUrl, int status, int type, int forUpdateType) {
        this.titleName = titleName;
        this.imageUrl = imageUrl;
        this.status = status;
        this.type = type;
        this.forUpdateType = forUpdateType;
    }
}
