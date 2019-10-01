package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.DialogInterface.OnCancelListener;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;

import com.bumptech.glide.Glide;
import com.rd.downfile.utils.DownLoadUtils;
import com.rd.downfile.utils.IDownListener;
import com.rd.http.MD5;
import com.rd.lib.ui.ExtButton;
import com.rd.lib.ui.PreviewFrameLayout;
import com.rd.lib.utils.CoreUtils;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.ae.doo;
import com.rd.veuisdk.ae.model.AETemplateInfo;
import com.rd.veuisdk.ui.exoplayer.RdExoPlayerView;
import com.rd.veuisdk.ui.forr;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.voidd;

import org.json.JSONException;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class AEDetailActivity_1 extends BaseActivity {
    private ConstraintLayout of;
    private TextView darkness;
    private TextView I;
    private TextView acknowledge;
    private AETemplateInfo mine;
    private boolean From = false;
    //    private RdExoPlayerView The;
    private forr Tempest;
    private DownLoadUtils V;
    private final int i = 600;
    private final int Though = 601;
    private android.widget.VideoView videoView;
    private RelativeLayout imgPlay;
    private ImageView uImgFullScreenSingleVideoThumbnail;
    private ProgressBar uProgressBarHorizontalFullScreenVideoView;
    boolean isPlaying = true;

    public AEDetailActivity_1() {
    }

    public static void This(Context var0, AETemplateInfo var1, int var2) {
        Intent var3 = new Intent(var0, AEDetailActivity_1.class);
        var3.putExtra("param_ae_info", var1);
        ((Activity) var0).startActivityForResult(var3, var2);
    }

    protected void onCreate(@Nullable Bundle var1) {
        super.onCreate(var1);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);

        this.setContentView(R.layout.activity_aedetail_layout_1);
        this.mine = (AETemplateInfo) this.getIntent().getParcelableExtra("param_ae_info");
        if (null == this.mine) {
            this.finish();
        } else {
            String var2 = This(this.mine);
            if (voidd.isExist(var2)) {
                this.mine = this.thing(var2);
            }

            this.thing();
            this.This();

            videoView = (android.widget.VideoView) findViewById(R.id.video_view);
            imgPlay = (RelativeLayout) findViewById(R.id.img_play);
            uImgFullScreenSingleVideoThumbnail = (ImageView) findViewById(R.id.uImgFullScreenSingleVideoThumbnail);
            videoView.setVideoURI(Uri.parse(this.mine.thing()));
            uProgressBarHorizontalFullScreenVideoView = (ProgressBar) findViewById(R.id.uProgressBarHorizontalFullScreenVideoView);

            Glide.with(this)
                    .load(this.mine.V())
                    .into(uImgFullScreenSingleVideoThumbnail);

            if (videoView != null) {
                videoView.start();

                uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.VISIBLE);

                if (videoView.isPlaying()) {
                    uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.GONE);
                }

                videoView.setOnInfoListener(new MediaPlayer.OnInfoListener() {
                    @Override
                    public boolean onInfo(MediaPlayer mp, int what, int extra) {
                        mp.setLooping(true);
                        uImgFullScreenSingleVideoThumbnail.animate().alpha(0).setDuration(200).start();
                        switch (what) {
                            case MediaPlayer.MEDIA_INFO_VIDEO_RENDERING_START: {
                                uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.GONE);
                                return true;
                            }
                            case MediaPlayer.MEDIA_INFO_BUFFERING_START: {
                                uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.VISIBLE);
                                return true;
                            }
                            case MediaPlayer.MEDIA_INFO_BUFFERING_END: {
                                uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.GONE);
                                return true;
                            }
                            case MediaPlayer.MEDIA_INFO_BAD_INTERLEAVING: {
                                uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.VISIBLE);
                                return true;
                            }
                            case MediaPlayer.MEDIA_INFO_NOT_SEEKABLE: {
                                uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.VISIBLE);
                                return true;
                            }
                            case MediaPlayer.MEDIA_INFO_UNKNOWN: {
                                uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.VISIBLE);
                                return true;
                            }
                        }
                        return false;
                    }
                });

                videoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mp) {
                        uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.GONE);
                    }
                });


                imgPlay.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (videoView != null) {
                            if (videoView.isPlaying()) {
                                imgPlay.animate().alpha(1f).start();
                                videoView.pause();
                                isPlaying = false;
                            } else {
                                imgPlay.animate().alpha(0f).start();
                                videoView.start();
                                isPlaying = true;
                            }
                        }
                    }
                });
            }
        }
    }

    private AETemplateInfo thing(String var1) {
        AETemplateInfo var2 = null;

        try {
            var2 = doo.This(var1);
            var2.acknowledge(this.mine.Tempest());
            var2.mine(this.mine.V());
            var2.This(var1);
            var2.This(this.mine.This());
            var2.This(this.mine.of(), this.mine.darkness(), this.mine.I());
            var2.thing(this.mine.thing());
            var2.I(this.mine.From());
            var2.darkness(this.mine.mine());
            return var2;
        } catch (JSONException var4) {
            var4.printStackTrace();
        } catch (IOException var5) {
            var5.printStackTrace();
        }

        return null;
    }

    private void This() {
        int var1 = 1;
        StringBuffer var2 = new StringBuffer();
        if (this.mine.darkness() > 0) {
            var2.append(var1 + ". " + this.getString(string.ae_media_word, new Object[]{this.mine.darkness()}) + " \n");
            ++var1;
        }

        if (this.mine.of() > 0) {
            var2.append(var1 + ". " + this.getString(string.ae_media_image, new Object[]{this.mine.of()}) + " \n");
            ++var1;
        }

        if (this.mine.I() > 0) {
            var2.append(var1 + ". " + this.getString(string.ae_mode_media, new Object[]{this.mine.I()}) + " \n");
            ++var1;
        }

        this.acknowledge.setText(var2.toString());
    }

    static String This(AETemplateInfo var0) {
        return importt.V() + "/" + MD5.getMD5(var0.From()) + var0.mine() + ".zip";
    }

    private void thing(final AETemplateInfo var1) {
        if (TextUtils.isEmpty(var1.i())) {
            if (CoreUtils.checkNetworkInfo(this) == 0) {
                this.onToast(this.getString(string.please_check_network));
            } else {
                String var2 = This(var1);
                this.getWindow().addFlags(128);
                this.V = new DownLoadUtils(this, (long) var1.From().hashCode(), var1.From(), var2);
                this.Tempest = returnn.This(this, string.dialog_download_ing, false, false, new OnCancelListener() {
                    public void onCancel(DialogInterface var1) {
                        if (null != AEDetailActivity_1.this.V) {
                            AEDetailActivity_1.this.V.setCancel();
                            AEDetailActivity_1.this.V = null;
                        }

                        AEDetailActivity_1.this.Tempest = null;
                    }
                });
                this.Tempest.This(100);
                this.Tempest.thing(1);
                this.V.DownFile(new IDownListener() {
                    public void onFailed(long var1x, int var3) {
                        if (null != AEDetailActivity_1.this.Tempest) {
                            AEDetailActivity_1.this.Tempest.dismiss();
                            AEDetailActivity_1.this.Tempest = null;
                        }

                        AEDetailActivity_1.this.V = null;
                        if (var3 == -1) {
                            AEDetailActivity_1.this.onToast(AEDetailActivity_1.this.getString(string.please_check_network));
                        } else {
                            AEDetailActivity_1.this.onToast(AEDetailActivity_1.this.getString(string.download_failed));
                        }

                    }

                    public void Canceled(long var1x) {
                        if (null != AEDetailActivity_1.this.Tempest) {
                            AEDetailActivity_1.this.Tempest.dismiss();
                            AEDetailActivity_1.this.Tempest = null;
                        }

                        AEDetailActivity_1.this.V = null;
                        if (AEDetailActivity_1.this.isRunning) {
                            AEDetailActivity_1.this.onToast(AEDetailActivity_1.this.getString(string.download_failed));
                        }

                    }

                    public void onProgress(long var1x, int var3) {
                        if (null != AEDetailActivity_1.this.Tempest) {
                            AEDetailActivity_1.this.Tempest.thing(var3);
                        }

                    }

                    public void Finished(long var1x, String var3) {
                        if (null != AEDetailActivity_1.this.Tempest) {
                            AEDetailActivity_1.this.Tempest.thing(100);
                            AEDetailActivity_1.this.Tempest.dismiss();
                            AEDetailActivity_1.this.Tempest = null;
                        }

                        AEDetailActivity_1.this.V = null;
                        File var4 = new File(AEDetailActivity_1.This(var1));
                        if (var4.exists()) {
                            AEDetailActivity_1.this.mine = AEDetailActivity_1.this.thing(var4.getAbsolutePath());
                            if (AEDetailActivity_1.this.isRunning) {
                                AEDetailActivity_1.this.thing(AEDetailActivity_1.this.mine);
                            }
                        }

                    }
                });
            }
        } else if (var1.of() == 0 && var1.I() == 0) {
            AEPreviewActivity.This(this, var1, (ArrayList) null, 600);
        } else {
            SelectMediaActivity.This(this, var1.of(), var1.darkness(), var1.I(), 601);
        }

    }

    @SuppressLint("WrongConstant")
    private void thing() {
        this.I = (TextView) this.findViewById(R.id.aeTvTitle);
        this.I.setText(this.mine.Tempest());
        this.acknowledge = (TextView) this.findViewById(R.id.aeMedia);
        this.of = (ConstraintLayout) this.findViewById(R.id.uConstraintLayoutBackButtonForGalleryWishesFullScreenOnlyVideo);
        this.of.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                AEDetailActivity_1.this.onBackPressed();
            }
        });
        this.findViewById(id.btnPreview).setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                AEDetailActivity_1.this.thing(AEDetailActivity_1.this.mine);
            }
        });
    }

    protected void onActivityResult(int var1, int var2, Intent var3) {
        super.onActivityResult(var1, var2, var3);
        switch (var1) {
            case 600:
                if (var2 == -1) {
                    String var6 = var3.getStringExtra("edit_result");
                    Intent var5 = new Intent();
                    var5.putExtra("edit_result", var6);
                    this.setResult(-1, var5);
                    this.finish();
                }
                break;
            case 601:
                if (var2 == -1) {
                    ArrayList var4 = var3.getParcelableArrayListExtra("extra_media_list");
                    AEPreviewActivity.This(this, this.mine, var4, 600);
                }
        }

    }

    public void setPauseCurrentVideo() {
        if (videoView != null) {
            imgPlay.animate().alpha(1f).start();
            videoView.pause();
            isPlaying = false;
        }
    }

    protected void onResume() {
        super.onResume();
    }

    protected void onPause() {
        super.onPause();
        if (null != this.V) {
            this.V.setCancel();
        }
        setPauseCurrentVideo();
    }

    public void onBackPressed() {
        super.onBackPressed();
    }
}
