package com.reload.snappily.libs;

/*
 * Created by Administer on 30 August 2018.
 *
 * Copyright (C) 2018 reload.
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

import android.os.SystemClock;
import android.view.View;

public abstract class OnTapListener implements View.OnClickListener {

    private static final long MIN_CLICK_INTERVAL = 1000;

    private long mLastClickTime;

    private long lastClickTime = 0;

    public abstract void onTapClick(View v);

    @Override
    public void onClick(final View v) {
        long currentClickTime = SystemClock.uptimeMillis();
        long elapsedTime = currentClickTime - mLastClickTime;
        mLastClickTime = currentClickTime;

        if (elapsedTime <= MIN_CLICK_INTERVAL)
            return;

        onTapClick(v);


        /*v.setEnabled(false);
        new Handler().postDelayed(new Runnable() {

            @Override
            public void run() {
                v.setEnabled(true);
            }
        }, MIN_CLICK_INTERVAL);
        onTapClick(v);*/

        /*v.postDelayed(new Runnable() {
            @Override
            public void run() {
                v.setEnabled(true);
            }
        }, MIN_CLICK_INTERVAL);
        onTapClick(v);*/

        /*//to prevent double click
        v.setOnClickListener(null);*/

        /*if (SystemClock.elapsedRealtime() - lastClickTime < MIN_CLICK_INTERVAL){
            return;
        }
        lastClickTime = SystemClock.elapsedRealtime();
        onTapClick(v);*/
    }
}
