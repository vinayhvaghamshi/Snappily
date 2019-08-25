package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;

import com.rd.lib.ui.ExtButton;
import com.rd.lib.ui.PreviewFrameLayout;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.VirtualVideoView;
import com.rd.vecore.VirtualVideoView.VideoViewListener;
import com.rd.vecore.exception.InvalidStateException;
import com.rd.vecore.models.EffectInfo;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.Scene;
//import com.rd.vecore.utils.Log;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.model.VideoOb;
import com.rd.veuisdk.ui.DragItemScrollView;
import com.rd.veuisdk.ui.DragItemScrollView.doo;
import com.rd.veuisdk.utils.charr;
import com.rd.veuisdk.utils.elsee;
import com.rd.veuisdk.utils.intt;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.switchh;
import com.rd.veuisdk.utils.throwss;
import java.util.ArrayList;
import java.util.Iterator;

public class ImageDurationActivity extends BaseActivity {
    private Scene This;
    private int thing = 0;
    private int of;
    private ExtButton darkness;
    private TextView I;
    private VirtualVideoView acknowledge;
    private ImageView mine;
    private SeekBar From;
    private TextView The;
    private DragItemScrollView Tempest;
    private ArrayList<EffectInfo> V;
    private int[] i = new int[]{3, 4, 5, 6, 7};
    private doo Though = new doo() {
        public void This(boolean var1, int var2) {
            if (var1) {
                ImageDurationActivity.this.of = ImageDurationActivity.this.i[var2];
                ImageDurationActivity.this.of(ImageDurationActivity.this.of);
            }

        }
    };

    public ImageDurationActivity() {
    }

    protected void onCreate(Bundle var1) {
        super.onCreate(var1);
        this.TAG = "ImageDurationActivity";
        this.setContentView(layout.activity_image_duration);
        this.This = (Scene)this.getIntent().getParcelableExtra("intent_extra_scene");
        if (null == this.This) {
            this.finish();
        } else {
            MediaObject var2 = (MediaObject)this.This.getAllMedia().get(0);
            this.V = new ArrayList();
            if (null != var2.getEffectInfos()) {
                this.V.addAll(var2.getEffectInfos());
            }

            var2.setEffectInfos((ArrayList)null);
            this.of();
            this.darkness();
            this.thing = this.This((int)this.This.getDuration());
            this.of = this.i[this.thing];
            this.of(this.i[this.thing]);
            this.Tempest.This(this.Though);
            this.Tempest.post(new Runnable() {
                public void run() {
                    ImageDurationActivity.this.Tempest.This(ImageDurationActivity.this.thing);
                }
            });
        }
    }

    private int This(int var1) {
        int var2 = 0;

        for(int var3 = 0; var3 < this.i.length; ++var3) {
            if ((double)this.i[var3] + 0.2D >= (double)var1 && (double)var1 >= (double)this.i[var3] - 0.2D) {
                var2 = var3;
                break;
            }
        }

        return var2;
    }

    protected void onPause() {
        this.This();
        super.onPause();
    }

    @SuppressLint("WrongConstant")
    private void This() {
        if (this.acknowledge.isPlaying()) {
            this.acknowledge.pause();
        }

        this.setImageViewSrc(id.ivPlayerState, drawable.btn_play);
        this.mine.setVisibility(0);
    }

    private void thing() {
        this.acknowledge.start();
        this.setImageViewSrc(id.ivPlayerState, drawable.btn_pause);
        throwss.This(this, this.mine);
    }

    protected void onDestroy() {
        if (this.acknowledge != null) {
            this.acknowledge.stop();
            this.acknowledge.reset();
            this.acknowledge = null;
        }

        super.onDestroy();
    }

    public void onBackPressed() {
        this.acknowledge.stop();
        (new Handler()).postDelayed(new Runnable() {
            public void run() {
                ImageDurationActivity.this.finish();
                ImageDurationActivity.this.overridePendingTransition(0, 0);
            }
        }, 300L);
    }

    @SuppressLint("WrongConstant")
    private void of() {
        this.darkness = (ExtButton)this.findViewById(id.btnLeft);
        this.I = (TextView)this.findViewById(id.tvTitle);
        this.acknowledge = (VirtualVideoView)this.findViewById(id.vvMediaPlayer);
        this.mine = (ImageView)this.findViewById(id.ivPlayerState);
        this.From = (SeekBar)this.findViewById(id.sbEditor);
        this.The = (TextView)this.findViewById(id.tvEditorDuration);
        this.Tempest = (DragItemScrollView)this.findViewById(id.drag_image_duration);
        PreviewFrameLayout var1 = (PreviewFrameLayout)this.findViewById(id.rlImageLayout);
        var1.setAspectRatio((double)intt.This);
        this.darkness.setVisibility(4);
        this.I.setText(string.photo_duration);
        this.mine.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                if (ImageDurationActivity.this.acknowledge.isPlaying()) {
                    ImageDurationActivity.this.This();
                } else {
                    ImageDurationActivity.this.thing();
                }

            }
        });
        this.From.setMax(switchh.This(this.This.getDuration()));
    }

    private String thing(int var1) {
        return charr.This((long)var1, true, true);
    }

    private void of(int var1) {
        this.acknowledge.stop();
        this.acknowledge.reset();
        Iterator var2 = this.This.getAllMedia().iterator();

        while(var2.hasNext()) {
            MediaObject var3 = (MediaObject)var2.next();
            var3.setIntrinsicDuration((float)var1);
            var3.setTimeRange(0.0F, (float)var1);
        }

        VirtualVideo var5 = new VirtualVideo();
        var5.addScene(this.This);

        try {
            var5.build(this.acknowledge);
        } catch (InvalidStateException var4) {
            var4.printStackTrace();
        }

        this.thing();
    }

    public void clickView(View var1) {
        int var2 = var1.getId();
        if (var2 == id.public_menu_cancel) {
            this.setResult(0);
            this.onBackPressed();
        } else if (var2 == id.public_menu_sure) {
            Intent var3 = new Intent();
            MediaObject var4 = (MediaObject)this.This.getAllMedia().get(0);
            VideoOb var5 = (VideoOb)var4.getTag();
            var5.This = var4.getTrimStart();
            var5.thing = var4.getIntrinsicDuration();
            var5.of = var5.This;
            var5.darkness = var5.thing;
            var5.I = var5.This;
            var5.acknowledge = var5.thing;
            elsee.This(var4, this.V);
            var3.putExtra("intent_extra_scene", this.This);
            this.setResult(-1, var3);
            this.onBackPressed();
        } else if (var2 == id.durationApplyToAll) {
            this.onCreateDialog(1).show();
        }

    }

    private void darkness() {
        this.acknowledge.setOnPlaybackListener(new VideoViewListener() {
            public void onPlayerPrepared() {
                int var1 = switchh.This(ImageDurationActivity.this.acknowledge.getDuration());
                ImageDurationActivity.this.From.setMax(var1);
                ImageDurationActivity.this.The.setText(ImageDurationActivity.this.thing(var1));
                ImageDurationActivity.this.This(ImageDurationActivity.this.acknowledge.getVideoWidth(), ImageDurationActivity.this.acknowledge.getVideoHeight());
            }

            public boolean onPlayerError(int var1, int var2) {
//                Log.e("onPlayerError", "what.." + var1 + ".....extra" + var2);
                returnn.This(ImageDurationActivity.this, 0, string.preview_error, 0);
                return false;
            }

            public void onPlayerCompletion() {
                ImageDurationActivity.this.setImageViewSrc(id.ivPlayerState, drawable.btn_play);
                ImageDurationActivity.this.setViewVisibility(id.ivPlayerState, true);
            }

            public void onGetCurrentPosition(float var1) {
                ImageDurationActivity.this.From.setProgress(switchh.This(var1));
            }
        });
        this.acknowledge.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                if (ImageDurationActivity.this.acknowledge.isPlaying()) {
                    ImageDurationActivity.this.This();
                } else {
                    ImageDurationActivity.this.thing();
                }

            }
        });
        this.of((int)this.This.getDuration());
    }

    protected void This(int var1, int var2) {
        PreviewFrameLayout var3 = (PreviewFrameLayout)this.findViewById(id.rlVideoCropFramePreview);
        var3.setAspectRatio((double)var1 / (double)var2);
    }

    protected Dialog onCreateDialog(int var1) {
        Dialog var2 = null;
        String var3 = null;
        if (var1 == 1) {
            var3 = this.getString(string.image_duration_apply_to_all);
            var2 = returnn.This(this, "", var3, this.getString(string.no), new android.content.DialogInterface.OnClickListener() {
                public void onClick(DialogInterface var1, int var2) {
                }
            }, this.getString(string.yes), new android.content.DialogInterface.OnClickListener() {
                public void onClick(DialogInterface var1, int var2) {
                    Intent var3 = new Intent();
                    var3.putExtra("extra_media_objects_ext_applytoall", ImageDurationActivity.this.of);
                    ImageDurationActivity.this.setResult(-1, var3);
                    ImageDurationActivity.this.onBackPressed();
                }
            });
        }

        return var2;
    }
}
