package com.rd.veuisdk;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.TextView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.ui.casee;

public class MusicSignActivity extends BaseActivity {
    public MusicSignActivity() {
    }

    static void This(Context var0, String var1) {
        Intent var2 = new Intent(var0, MusicSignActivity.class);
        var2.putExtra("url", var1);
        var0.startActivity(var2);
    }

    protected void onCreate(@Nullable Bundle var1) {
        super.onCreate(var1);
        this.setContentView(layout.activity_music_sign_layout);
        this.findViewById(id.btnLeft).setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                MusicSignActivity.this.onBackPressed();
            }
        });
        TextView var2 = (TextView)this.findViewById(id.tvTitle);
        var2.setText(string.yunmusic_sign);
        String var3 = this.getIntent().getStringExtra("url");
        if (TextUtils.isEmpty(var3)) {
            this.finish();
        } else {
            SimpleDraweeView var4 = (SimpleDraweeView)this.findViewById(id.simpleDraweeView);
            casee.This(var4, var3, false, 1242, 2063);
        }
    }
}
