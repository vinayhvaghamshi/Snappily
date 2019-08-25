package com.reload.snappily.layouts;

/*
 * Created by Administer on 16 January 2019.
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

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.bumptech.glide.Glide;
import com.reload.snappily.MainActivity;
import com.reload.snappily.R;
import com.reload.snappily.configs.AppConfig;

import java.util.ArrayList;

class MultiplePictureLiveChatMessageAdapter extends PagerAdapter {

    private final ArrayList<MultiplePictureMessage> multiplePictureMessages;
    private final MainActivity ourContext;

    public MultiplePictureLiveChatMessageAdapter(ArrayList<MultiplePictureMessage> multiplePictureMessages, MainActivity ourContext) {
        this.multiplePictureMessages = multiplePictureMessages;
        this.ourContext = ourContext;
    }

    @NonNull
    @Override
    public Object instantiateItem(@NonNull ViewGroup container, int position) {
        LayoutInflater layoutInflater = (LayoutInflater) MainActivity.ourContext.getSystemService(Context.LAYOUT_INFLATER_SERVICE);

        final MultiplePictureMessage object = multiplePictureMessages.get(position);

        if (object != null) {
            switch (object.type) {
                case AppConfig.message_for_multiple_picture:
                    assert layoutInflater != null;
                    View itemView = layoutInflater.inflate(R.layout.layout_live_chat_message_multiple_picture_item, container, false);

                    ImageView uImgChatMultiplePicture = (ImageView) itemView.findViewById(R.id.uImgChatMultiplePicture);

                    Glide.with(MainActivity.ourContext)
                            .load(object.mediaLink)
                            .into(uImgChatMultiplePicture);

                    container.addView(itemView);
                    return itemView;

                default:
                    return super.instantiateItem(container, position);
            }
        }
        return null;
    }

    @Override
    public int getCount() {
        return multiplePictureMessages.size();
    }

    @Override
    public boolean isViewFromObject(@NonNull View view, @NonNull Object object) {
        return view == object;
    }

    @Override
    public void destroyItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
        View view = (View) object;
        container.removeView(view);
    }
}
