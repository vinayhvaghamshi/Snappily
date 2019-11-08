package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.RectF;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
//import android.util.////LogUtiltil

import androidx.core.app.ActivityOptionsCompat;

import com.facebook.cache.disk.DiskCacheConfig;
import com.facebook.common.internal.Supplier;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.cache.MemoryCacheParams;
import com.facebook.imagepipeline.core.ImagePipelineConfig;
import com.rd.auth.RdAuth;
import com.rd.lib.utils.CoreUtils;
import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.net.RdHttpClient;
import com.rd.recorder.api.RecorderCore;
import com.rd.vecore.RdVECore;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.listener.ExportListener;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.MediaType;
import com.rd.vecore.models.Scene;
import com.rd.vecore.models.Trailer;
import com.rd.vecore.models.VideoConfig;
import com.rd.vecore.models.Watermark;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.callback.ICompressVideoCallback;
import com.rd.veuisdk.callback.IExportCallBack;
import com.rd.veuisdk.callback.ISdkCallBack;
import com.rd.veuisdk.ifff.casee;
import com.rd.veuisdk.ifff.charr;
import com.rd.veuisdk.ifff.gotoo;
import com.rd.veuisdk.ifff.iff;
import com.rd.veuisdk.ifff.thisss;
import com.rd.veuisdk.manager.CameraConfiguration;
import com.rd.veuisdk.manager.EditObject;
import com.rd.veuisdk.manager.VEOSDBuilder;
import com.rd.veuisdk.manager.CameraConfiguration.Builder;
import com.rd.veuisdk.model.ShortVideoInfoImp;
import com.rd.veuisdk.utils.elsee;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.intt;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.superr;
import com.rd.veuisdk.utils.switchh;
import com.rd.veuisdk.utils.whilee;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import okhttp3.OkHttpClient;

public final class SdkEntry {
    public static final String INTENT_KEY_VIDEO_PATH = "intent_key_video_path";
    public static final String INTENT_KEY_FACEU = "intent_key_faceu";
    public static final String INTENT_KEY_PICTURE_PATH = "intent_key_picture_path";
    public static final String INTENT_KEY_USE_MV_EDIT = "intent_key_use_mv_edit";
    public static final int CAMERA_EXPORT = 1;
    public static final int CAMERA_EDIT_EXPORT = 2;
    public static final int EDIT_EXPORT = 3;
    public static final int TRIMVIDEO_EXPORT = 4;
    public static final int TRIMVIDEO_DURATION_EXPORT = 5;
    public static final int RESULT_CAMERA_TO_ALBUM = 10;
    public static final int RESULT_ALBUM_TO_CAMERA = 11;
    public static final String ALBUM_RESULT = "album_result";
    public static final String EDIT_RESULT = "edit_result";
    public static final String TRIM_MEDIA_PATH = "trim_media_path";
    public static final String TRIM_START_TIME = "trim_start_time";
    public static final String TRIM_END_TIME = "trim_end_time";
    public static final String TRIM_CROP_RECT = "trim_crop_rect";
    private static boolean This;
    private static boolean thing = false;
    private static boolean of = false;
    private static SdkService darkness;
    private static double I = -1.0D;
    private static Class<?> acknowledge;
    private static int mine = 31457280;
    public static final int MAX_DISK_CACHE_SIZE = 314572800;
    private static VirtualVideo From;

    public SdkEntry() {
    }

    public static void enableDebugLog(boolean var0) {
        thing = var0;
    }

    public static String getVersion() {
        return RdVECore.getVersion();
    }

    public static boolean initialize(Context context, String mStrCustomPath, String APP_KEY, ISdkCallBack iSdkCallBack) {
        return initialize(context, mStrCustomPath, APP_KEY, (String) null, iSdkCallBack, (IExportCallBack) null);
    }

    private static boolean initialize(Context context, String mStrCustomPath, String APP_KEY, String var4, ISdkCallBack iSdkCallBack, IExportCallBack iExportCallBack) {
        if (isInitialized()) {
            SdkEntryHandler.This().This(iSdkCallBack);
            Log.d("AppEntry", "AppEntry is initialized");
            return true;
        } else {
            try {
                RdVECore.initialize(context, mStrCustomPath, var4, thing, false);
                switchh.This(context, mStrCustomPath);
                intt.This(context);
                SdkEntryHandler.This().This(iSdkCallBack);
                SdkEntryHandler.This().This(iExportCallBack);
                Fresco.initialize(context, thing(context));
                superr.This(APP_KEY);
                This = true;
                of = of(context);
                elsee.This().This(context);
                return true;
            } catch (IllegalAccessError var8) {
                var8.printStackTrace();
                Log.d("AppEntry", var8.getMessage() + " and " + var8.toString());
                return false;
            } catch (Exception var9) {
                var9.printStackTrace();
                Log.d("AppEntry", var9.getMessage() + " and " + var9.toString());
                return false;
            }
        }
    }

    public static boolean initialize(Context var0, String var1, String var2, String var3, ISdkCallBack var4) {
        return initialize(var0, var1, var2, var3, (String) null, (ISdkCallBack) var4, (IExportCallBack) null);
    }

    public static boolean initialize(Context context, String mStrCustomPath, String APP_KEY, String APP_SECRET, String var4, ISdkCallBack var5, IExportCallBack var6) {
        if (isInitialized()) {
            SdkEntryHandler.This().This(var5);
            //Log.w("SdkEntry", "rdveuisdk is initialized");
            return true;
        } else {
            try {
                RdVECore.initialize(context, mStrCustomPath, APP_KEY, APP_SECRET, var4, thing);
                switchh.This(context, mStrCustomPath);
                intt.This(context);
                SdkEntryHandler.This().This(var5);
                SdkEntryHandler.This().This(var6);
                Fresco.initialize(context, thing(context));
                superr.This(APP_KEY);
                This = true;
                of = of(context);
                elsee.This().This(context);
                return true;
            } catch (IllegalAccessError var8) {
                var8.printStackTrace();
                if (!TextUtils.isEmpty(var8.getMessage())) {
                    //Log.e("SdkEntry", var8.getMessage());
                }

                return false;
            } catch (Exception var9) {
                var9.printStackTrace();
                if (!TextUtils.isEmpty(var9.getMessage())) {
                    //Log.e("SdkEntry", var9.getMessage());
                }

                return false;
            }
        }
    }

    public static boolean isInitialized() {
        return This;
    }

    public static boolean isSupportCPUArch() {
        return RdVECore.isSupportCPUArch();
    }

    public static SdkService getSdkService() {
        if (darkness == null) {
            darkness = new SdkService();
        }

        return darkness;
    }

    public static void record(Context var0, boolean var1, int var2) {
        if (This(var0)) {
            if (CoreUtils.hasJELLY_BEAN_MR2()) {
                Intent var3 = new Intent(var0, RecorderActivity.class);
                var3.putExtra("action_to_edit", var1);
                if (var0 instanceof Activity && var2 > 0) {
                    ((Activity) var0).startActivityForResult(var3, var2);
                } else {
                    var0.startActivity(var3);
                }
            } else {
                //Log.e("SdkEntry", "Low API level, need 18+.");
            }

        }
    }

    public static void record(Context var0, int var1) {
        if (This(var0)) {
            if (CoreUtils.hasJELLY_BEAN_MR2()) {
                Intent var2 = new Intent(var0, RecorderActivity.class);
                if (var0 instanceof Activity && var1 > 0) {
                    ((Activity) var0).startActivityForResult(var2, var1);
                } else {
                    var0.startActivity(var2);
                }
            } else {
                //Log.e("SdkEntry", "Low API level, need 18+.");
            }

        }
    }

    public static void record1(Context var0, View v, int var1) {
        if (This(var0)) {
            if (CoreUtils.hasJELLY_BEAN_MR2()) {
                if (Build.VERSION.SDK_INT < 21) {
                    Intent var2 = new Intent(var0, RecorderActivity_1.class);
                    ((Activity) var0).startActivityForResult(var2, var1);
                } else {
                    Intent intent = new Intent(var0, RecorderActivity_1.class);
                    ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(((Activity) var0), v, var0.getString(R.string.transition_test));
                    ((Activity) var0).startActivityForResult(intent, var1, options.toBundle());
                }
            } else {
                //Log.e("SdkEntry", "Low API level, need 18+.");
            }

        }
    }

    public static void selectMedia(Context var0, int var1) {
        if (This(var0)) {
            if (CoreUtils.hasJellyBean()) {
                Intent var2 = new Intent(var0, SelectMediaActivity.class);
                if (getSdkService().of().openEditbyPicture) {
                    var2.putExtra("edit.addmenu.addimage", true);
                }

                var2.putExtra("edit_tow_way", true);
                ((Activity) var0).startActivityForResult(var2, var1);
            } else {
                //Log.e("SdkEntry", "Low API level, need 16+.");
            }

        }
    }

    public static void selectMedia1(Context var0, View v, int var1) {
//        if (getCPUArchitecture(var0)) {
        if (This(var0)) {
            if (CoreUtils.hasJellyBean()) {
                if (Build.VERSION.SDK_INT < 21) {
                    Intent intent = new Intent(var0, SelectMediaActivity.class);
                    if (getSdkService().of().openEditbyPicture) {
                        intent.putExtra("edit.addmenu.addimage", true);
                    }

                    intent.putExtra("edit_tow_way", true);

                    ((Activity) var0).startActivityForResult(intent, var1);
                    ((Activity) var0).overridePendingTransition(R.anim.activity_slide_from_bottom, R.anim.activity_stay);
                } else {
                    Intent intent = new Intent(var0, SelectMediaActivity.class);
                    if (getSdkService().of().openEditbyPicture) {
                        intent.putExtra("edit.addmenu.addimage", true);
                    }

                    intent.putExtra("edit_tow_way", true);

                    ((Activity) var0).startActivityForResult(intent, var1);
                    ((Activity) var0).overridePendingTransition(R.anim.activity_slide_from_bottom, R.anim.activity_stay);
//                    ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(((Activity) var0), v, var0.getString(R.string.transition_test));
//                    ((Activity) var0).startActivityForResult(intent, var1, options.toBundle());
                }
            } else {
                //Log.e("SdkEntry", "Low API level, need 16+.");
            }

        }
    }

    public static void selectMedia(Context var0) {
        selectMedia(var0, -1);
    }

    public static boolean editMedia(Context var0, ArrayList<String> var1, int var2) throws InvalidArgumentException {
       /* if (!This(var0)) {
            return false;
        } else */
        if (null != var1 && 0 != var1.size()) {
            if (CoreUtils.hasJellyBean()) {
                ArrayList var3 = new ArrayList();
                Iterator var4 = var1.iterator();

                while (var4.hasNext()) {
                    String var5 = (String) var4.next();
                    if (null != var5) {
                        Scene var6 = VirtualVideo.createScene();
                        MediaObject var7 = null;
                        var7 = new MediaObject(var5);
                        if (var7 != null) {
                            var7.setTimeRange(0.0F, var7.getDuration());
                            var6.addMedia(var7);
                            var3.add(var6);
                        }
                    }
                }

                if (var3.size() == 0) {
                    //Log.e("SdkEntry", var0.getString(string.select_medias));
                    return false;
                } else {
                    Intent var8;
                    if (getSdkService().of().isEnableWizard()) {
                        var8 = new Intent(var0, EditPreviewActivity.class);
                    } else {
                        var8 = new Intent(var0, VideoEditActivity.class);
                    }

                    var8.putParcelableArrayListExtra("intent_extra_scene", var3);
                    ((Activity) var0).startActivityForResult(var8, var2);
                    return true;
                }
            } else {
                //Log.e("SdkEntry", "Low API level, need 16+.");
                return false;
            }
        } else {
            //Log.e("SdkEntry", var0.getString(string.select_medias));
            return false;
        }
    }

    public static void onAnimation(Context var0, ArrayList<String> var1, boolean var2, int var3) {
        if (This(var0)) {
            if (CoreUtils.hasJELLY_BEAN_MR2()) {
                Intent var4 = new Intent(var0, TestAnimation.class);
                var4.putExtra("videopath", var1);
                var4.putExtra("enableAnim", var2);
                if (var0 instanceof Activity && var3 > 0) {
                    ((Activity) var0).startActivityForResult(var4, var3);
                } else {
                    var0.startActivity(var4);
                }
            } else {
                //Log.e("SdkEntry", "Low API level, need 18+.");
            }

        }
    }

    public static boolean quik(Context var0, ArrayList<String> var1, int var2) throws InvalidArgumentException {
        if (null != var1 && var1.size() != 0) {
            if (CoreUtils.hasJellyBean()) {
                if (!isLite(var0)) {
                    ArrayList var3 = new ArrayList();
                    Iterator var4 = var1.iterator();

                    while (var4.hasNext()) {
                        String var5 = (String) var4.next();
                        if (null != var5) {
                            Scene var6 = VirtualVideo.createScene();
                            MediaObject var7 = null;
                            var7 = new MediaObject(var5);
                            if (var7 != null) {
                                var7.setTimeRange(0.0F, var7.getDuration());
                                var6.addMedia(var7);
                                var3.add(var6);
                            }
                        }
                    }

                    if (var3.size() == 0) {
                        //Log.e("SdkEntry", var0.getString(string.select_medias));
                        return false;
                    }

                    Intent var8 = new Intent(var0, QuikActivity.class);
                    var8.putParcelableArrayListExtra("intent_extra_scene", var3);
                    ((Activity) var0).startActivityForResult(var8, var2);
                    return true;
                }

                //Log.e("SdkEntry", "quik: " + var0.getString(string.version_lite));
            } else {
                //Log.e("SdkEntry", "Low API level, need 18+.");
            }

            return false;
        } else {
            //Log.e("SdkEntry", var0.getString(string.select_medias));
            return false;
        }
    }

    public static void musicFilter(Context var0, ArrayList<String> var1, int var2) throws InvalidArgumentException {
        if (null != var1 && 0 != var1.size()) {
            if (CoreUtils.hasJellyBean()) {
                ArrayList var3 = new ArrayList();
                Iterator var4 = var1.iterator();

                while (var4.hasNext()) {
                    String var5 = (String) var4.next();
                    if (null != var5) {
                        MediaObject var6 = null;
                        var6 = new MediaObject(var5);
                        var6.setTimeRange(0.0F, var6.getDuration());
                        var3.add(var6);
                    }
                }

                if (var3.size() == 0) {
                    //Log.e("SdkEntry", var0.getString(string.select_medias));
                    return;
                }

                Intent var7 = new Intent(var0, MusicFilterActivity.class);
                var7.putExtra("extra_media_list", var3);
                ((Activity) var0).startActivityForResult(var7, var2);
            }

        } else {
            //Log.e("SdkEntry", var0.getString(string.select_medias));
        }
    }

    public static void alien(Context var0, ArrayList<String> var1, int var2) throws InvalidArgumentException {
        if (null != var1 && 0 != var1.size()) {
            if (CoreUtils.hasJellyBean()) {
                ArrayList var3 = new ArrayList();
                Iterator var4 = var1.iterator();

                while (var4.hasNext()) {
                    String var5 = (String) var4.next();
                    if (null != var5) {
                        MediaObject var6 = null;
                        var6 = new MediaObject(var5);
                        var6.setTimeRange(0.0F, var6.getDuration());
                        var3.add(var6);
                    }
                }

                if (var3.size() == 0) {
                    //Log.e("SdkEntry", var0.getString(string.select_medias));
                    return;
                }

                Intent var7 = new Intent(var0, AlienActivity.class);
                var7.putExtra("extra_media_list", var3);
                ((Activity) var0).startActivityForResult(var7, var2);
            }

        } else {
            //Log.e("SdkEntry", var0.getString(string.select_medias));
        }
    }

    public static void silhouette(Context var0, String var1, int var2) throws InvalidArgumentException {
        if (null != var1 && !var1.isEmpty() && !var1.equals("")) {
            if (CoreUtils.hasJellyBean()) {
                if (!isLite(var0)) {
                    ArrayList var3 = new ArrayList();
                    MediaObject var4 = null;
                    var4 = new MediaObject(var1);
                    var4.setTimeRange(0.0F, var4.getDuration());
                    var3.add(var4);
                    if (var3.size() == 0) {
                        //Log.e("SdkEntry", var0.getString(string.select_medias));
                        return;
                    }

                    Intent var5 = new Intent(var0, SilhouetteActivity.class);
                    var5.putExtra("extra_media_list", var3);
                    ((Activity) var0).startActivityForResult(var5, var2);
                } else {
                    //Log.e("SdkEntry", "silhouette: " + var0.getString(string.version_lite));
                }
            }

        } else {
            //Log.e("SdkEntry", var0.getString(string.select_medias));
        }
    }

    public static void AEAnimation(Context var0, ArrayList<String> var1, int var2, boolean var3) throws InvalidArgumentException {
        if (null != var1 && var1.size() != 0) {
            if (CoreUtils.hasJellyBean()) {
                ArrayList var4 = new ArrayList();
                Iterator var5 = var1.iterator();

                while (var5.hasNext()) {
                    String var6 = (String) var5.next();
                    if (null != var6) {
                        Scene var7 = VirtualVideo.createScene();
                        MediaObject var8 = null;
                        var8 = new MediaObject(var6);
                        if (var8 != null) {
                            var8.setTimeRange(0.0F, var8.getDuration());
                            var7.addMedia(var8);
                            var4.add(var7);
                        }
                    }
                }

                if (var4.size() == 0) {
                    //Log.e("SdkEntry", var0.getString(string.select_medias));
                    return;
                }

                Intent var9 = new Intent(var0, AEActivity.class);
                var9.putParcelableArrayListExtra("intent_extra_scene", var4);
                var9.putExtra("intent_ae_support_video", !var3);
                ((Activity) var0).startActivityForResult(var9, var2);
            }

        } else {
            //Log.e("SdkEntry", var0.getString(string.select_medias));
        }
    }

    public static void AEList(Context var0, int var1) {
        if (CoreUtils.hasJellyBean()) {
            Intent var2 = new Intent(var0, AEListActivity.class);
            ((Activity) var0).startActivityForResult(var2, var1);
        }

    }

    public static boolean editMedia(Context var0, EditObject var1, int var2) throws InvalidArgumentException {
        if (!This(var0)) {
            return false;
        } else if (var1 != null && null != var1.getObjectPath()) {
            if (CoreUtils.hasJellyBean()) {
                ArrayList var3 = new ArrayList();
                Scene var4 = VirtualVideo.createScene();
                MediaObject var5 = new MediaObject(var1.getObjectPath());
                if (var5 != null) {
                    var5.setClipRectF(var1.getCropRect());
                    var5.setShowRectF((RectF) null);
                    var5.setTimeRange(var1.getStartTime(), var1.getEndTime());
                    var4.addMedia(var5);
                    var3.add(var4);
                }

                if (var3.size() == 0) {
                    //Log.e("SdkEntry", var0.getString(string.select_medias));
                    return false;
                } else {
                    Intent var6;
                    if (getSdkService().of().isEnableWizard()) {
                        var6 = new Intent(var0, EditPreviewActivity.class);
                    } else {
                        var6 = new Intent(var0, VideoEditActivity.class);
                    }

                    var6.putParcelableArrayListExtra("intent_extra_scene", var3);
                    ((Activity) var0).startActivityForResult(var6, var2);
                    return true;
                }
            } else {
                //Log.e("SdkEntry", "Low API level, need 16+.");
                return false;
            }
        } else {
            //Log.e("SdkEntry", var0.getString(string.select_medias));
            return false;
        }
    }

    public static boolean editMedia(Context var0, ArrayList<String> var1) throws InvalidArgumentException {
        return editMedia(var0, (ArrayList) var1, -1);
    }

    public static void trimVideo(Context var0, String var1, int var2) throws InvalidArgumentException {
        if (This(var0)) {
            if (CoreUtils.hasJellyBean()) {
                Scene var3 = null;
                if (var1 != null) {
                    var3 = VirtualVideo.createScene();
                    MediaObject var4 = var3.addMedia(var1);
                    if (var4.getMediaType() != MediaType.MEDIA_VIDEO_TYPE) {
                        returnn.This(var0, (String) null, var0.getResources().getString(string.trim_support_video_only), 0);
                        return;
                    }
                }

                Intent var5 = new Intent(var0, TrimMediaActivity.class);
                var5.putExtra("intent_extra_scene", var3);
                ((Activity) var0).startActivityForResult(var5, var2);
            } else {
                //Log.e("SdkEntry", "Low API level, need 16+.");
            }

        }
    }

    public static void openAlbum(Context var0, int var1, int var2) {
        if (This(var0)) {
            This(var1);
            Intent var3 = new Intent(var0, SelectMediaActivity.class);
            var1 = Math.max(0, Math.min(var1, 2));
            var3.putExtra("album_format_type", var1);
            var3.putExtra("album_only", true);
            ((Activity) var0).startActivityForResult(var3, var2);
        }
    }

    public static boolean openImageTrans(Context var0) {
        if (!This(var0)) {
            return false;
        } else if (!isLite(var0)) {
            Intent var1 = new Intent(var0, ImageTransActivity.class);
            ((Activity) var0).startActivity(var1);
            return true;
        } else {
            return false;
        }
    }

    private static void This(int var0) {
        boolean var1 = false;
        boolean var2 = false;
        boolean var3 = false;
        if (var0 == 2) {
            var1 = true;
            var2 = true;
        } else if (var0 == 1) {
            var3 = true;
        }

        CameraConfiguration var4 = getSdkService().This();
        getSdkService().initConfiguration((new Builder()).hidePhoto(var3).hideMV(var1).hideRec(var2).enableAlbum(var4.enableAlbum).enableAntiChange(var4.enableAntiChange).setAudioMute(var4.audioMute).setCameraMVMaxTime(var4.cameraMVMaxTime).setCameraMVMinTime(var4.cameraMVMinTime).setCameraUIType(var4.cameraUIType).setDefaultRearCamera(var4.dafaultRearCamera).enableFaceu(var4.enableFaceU).setPack(var4.pack).setSingleCameraSaveToAlbum(var4.isSaveToAlbum).setVideoMaxTime(var4.videoMaxTime).setVideoMinTime(var4.videoMinTime).get());
    }

    public static void This(Context var0, ArrayList<MediaObject> var1, Intent var2) {
        if (CoreUtils.hasJellyBean()) {
            Intent var3 = new Intent(var0, EditPreviewActivity.class);
            var3.putExtra("extra_media_list", var1);
            var3.putExtra("来自录像界面->editpriview->videoedit", true);
            var3.putExtra("temp_file", ((MediaObject) var1.get(0)).getMediaPath());
            if (var2.getExtras() != null && var2.getExtras().size() > 0) {
                var3.putExtras(var2.getExtras());
            }

            var0.startActivity(var3);
        } else {
            //Log.e("SdkEntry", "Low API level, need 16+.");
        }
    }

    /**
     * @deprecated
     */
    @Deprecated
    public static void setVideoEncodingBitRate(double var0) {
        I = Math.max(var0, 1.0D);
    }

    @SuppressLint("WrongConstant")
    public static void playVideo(Context var0, String var1) {
        if (This(var0)) {
            if (CoreUtils.hasJellyBean()) {
                Intent var2 = new Intent(var0, VideoPreviewActivity.class);
                var2.putExtra("action_path", var1);
                var2.addFlags(268435456);
                var0.startActivity(var2);
            } else {
                //Log.e("SdkEntry", "Low API level, need 16+.");
            }

        }
    }

    public static void videoTrim(Context var0, int var1) {
        if (This(var0)) {
            Intent var2 = new Intent("trim_return");
            var2.putExtra("trim_return_type", var1);
            var0.sendBroadcast(var2);
        }
    }

    public static void zishuo(Context var0, int var1) {
        if (CoreUtils.hasJellyBean()) {
            if (!isLite(var0)) {
                Intent var2 = new Intent(var0, ZishuoActivity.class);
                ((Activity) var0).startActivityForResult(var2, var1);
            } else {
                //Log.e("SdkEntry", "zishuo: " + var0.getString(string.version_lite));
            }
        } else {
            //Log.e("SdkEntry", "Low API level, need 18+.");
        }

    }

    public static void videoExport(Context var0, boolean var1) {
        if (This(var0)) {
            Intent var2 = new Intent("msg_export");
            var2.putExtra("export_with_watermark", var1);
            var0.sendBroadcast(var2);
        }
    }

    public static void onCustomizeAlbum(Context var0, ArrayList<String> var1) {
        if (null != var1 && 0 != var1.size()) {
            if (This(var0)) {
                Intent var2 = new Intent("album_customize");
                var2.putStringArrayListExtra("media_path_list", var1);
                var0.sendBroadcast(var2);
            }
        } else {
            //Log.e("SdkEntry", var0.getString(string.select_medias));
        }
    }

    public static void onCompressVideo(Context var0, String var1, ICompressVideoCallback var2) {
        if (This(var0)) {
            if (CoreUtils.hasJellyBean()) {
                com.rd.veuisdk.intt.This(var0, var1, var2);
            } else {
                //Log.e("SdkEntry", "Low API level, need 16+.");
            }

        }
    }

    public static void cancelCompressVideo() {
        com.rd.veuisdk.intt.This();
    }

    public static void registerOSDBuilder(Class<?> var0) {
        acknowledge = var0;
    }

    public static VEOSDBuilder This(Context var0, boolean var1) {
        if (acknowledge != null) {
            try {
                Constructor var2 = acknowledge.getConstructor(Context.class, Boolean.class);
                return (VEOSDBuilder) var2.newInstance(var0, var1);
            } catch (Exception var3) {
                var3.printStackTrace();
            }
        } else {
            //Log.e("createOSDBuilder", "m_clsOSDBuilder is null");
        }

        return null;
    }

    public static void onExitApp(Context var0) {
        gotoo.This().of();
        com.rd.veuisdk.ifff.elsee.This().of();
        charr.This().thing();
        casee.This().darkness();
        thisss.This().of();
        iff.This().of();
        RecorderCore.onDestory();
        RdVECore.recycle();
        com.rd.veuisdk.model.casee.This(var0).This();
        SdkService var1 = getSdkService();
        RdHttpClient.ShutDown();
        if (null != var1) {
            var1.mine();
        }

        darkness = null;
        ThreadPoolUtils.executeEx(new Runnable() {
            public void run() {
                importt.madness();
            }
        });
    }

    private static boolean getCPUArchitecture(Context var0) {
        if (!RdVECore.isSupportCPUArch()) {
            Log.e("SdkEntry", "Not supported CPU architecture!");
            switchh.thing(var0, var0.getString(R.string.not_support_cup_arch));
            return false;
        } else if (!This) {
            Log.e("SdkEntry", "RdVEUISdk not initialized!");
            return false;
        } else {
            int var1 = RdAuth.enableEditorBase();
            if (var1 == 0) {
                return true;
            } else if (var1 == 1) {
                Log.e("SdkEntry", "This feature has expired, please contact us!");
                return false;
            } else if (var1 == -1) {
                Log.e("SdkEntry", "This feature is not yet available!");
                return false;
            } else {
                return true;
            }
        }
    }

    private static boolean This(Context var0) {
        return true;
    }

    private static boolean This1(Context var0) {
        if (!RdVECore.isSupportCPUArch()) {
            //Log.e("SdkEntry", "Not supported CPU architecture!");
            switchh.thing(var0, var0.getString(string.not_support_cup_arch));
            return false;
        } else if (!This) {
            //Log.e("SdkEntry", "RdVEUISdk not initialized!");
            return false;
        } else {
            int var1 = RdAuth.enableEditorBase();
            if (var1 == 0) {
                return true;
            } else if (var1 == 1) {
                //Log.e("SdkEntry", "This feature1 has expired, please contact us!");
                return false;
            } else if (var1 == -1) {
                //Log.e("SdkEntry", "This feature12 is not yet available!");
                return false;
            } else {
                return true;
            }
        }
    }

    private static ImagePipelineConfig thing(Context var0) {
        final MemoryCacheParams var1 = new MemoryCacheParams(mine, 2147483647, mine, 2147483647, 2147483647);
        Supplier var2 = new Supplier<MemoryCacheParams>() {
            public MemoryCacheParams get() {
                return var1;
            }
        };
        OkHttpClient var3 = whilee.This();
        com.facebook.imagepipeline.core.ImagePipelineConfig.Builder var4 = null;
        if (null != var3) {
            var4 = whilee.This(var0, var3);
        } else {
            var4 = ImagePipelineConfig.newBuilder(var0);
        }

        var4.setBitmapMemoryCacheParamsSupplier(var2);
        File var5 = getExternalCacheDir(var0);
        var4.setMainDiskCacheConfig(DiskCacheConfig.newBuilder(var0).setBaseDirectoryPath(var5).setBaseDirectoryName("fresco").setMaxCacheSize(314572800L).build());
        var4.setDownsampleEnabled(true);
        return var4.build();
    }

    public static File getExternalCacheDir(Context var0) {
        return var0.getExternalCacheDir();
    }

    public static void exportVideo(Context var0, VideoConfig var1, ArrayList<String> var2, String var3, Watermark var4, Trailer var5, final ExportListener var6) throws InvalidArgumentException {
        if (null != var0 && !TextUtils.isEmpty(var3) && null != var2 && var2.size() > 0) {
            Scene var7 = VirtualVideo.createScene();
            int var8 = var2.size();

            for (int var9 = 0; var9 < var8; ++var9) {
                var7.addMedia((String) var2.get(var9));
            }

            From = new VirtualVideo();
            From.addScene(var7);
            if (var4 != null) {
                From.setWatermark(var4);
            }

            if (null != var5) {
                From.setTrailer(var5);
            }

            VideoConfig var10;
            if (null != var1) {
                var10 = var1;
            } else {
                var10 = new VideoConfig();
            }

            From.export(var0, var3, var10, new ExportListener() {
                public void onExportStart() {
                    if (null != var6) {
                        var6.onExportStart();
                    }

                }

                public boolean onExporting(int var1, int var2) {
                    if (null != var6) {
                        var6.onExporting(var1, var2);
                    }

                    return true;
                }

                public void onExportEnd(int var1) {
                    if (null != SdkEntry.From) {
                        SdkEntry.From.release();
                        SdkEntry.From = null;
                    }

                    if (null != var6) {
                        var6.onExportEnd(var1);
                    }

                }
            });
        } else {
//            Log.e("SdkEntry", "onExportVideo:  videoPath  or  outPath  is null");
        }

    }

    public static List<IShortVideoInfo> getDraftList(Context var0) {
        if (!This(var0)) {
            return null;
        } else {
            iff.This().This(var0);
            return iff.This().thing();
        }
    }

    public static boolean deleteDraft(Context var0, final IShortVideoInfo var1) {
        if (This(var0) && null != var1) {
            iff.This().This(var0);
            boolean var2 = iff.This().thing(var1.getId()) == 1;
            if (var1 instanceof ShortVideoInfoImp) {
                ThreadPoolUtils.executeEx(new Runnable() {
                    public void run() {
                        ((ShortVideoInfoImp) var1).What();
                    }
                });
            }

            return var2;
        } else {
            return false;
        }
    }

    public static boolean onEditDraft(Context var0, IShortVideoInfo var1, int var2) throws InvalidArgumentException {
        if (This(var0) && null != var1) {
            ShortVideoInfoImp var3 = (ShortVideoInfoImp) var1;
            if (!var3.s()) {
                throw new InvalidArgumentException("MediaObject is deleted...");
            } else {
                getSdkService().initConfiguration(var3.be(), var3.thisss());
                Intent var4;
                if (getSdkService().of().isEnableWizard()) {
                    var4 = new Intent(var0, EditPreviewActivity.class);
                } else {
                    var4 = new Intent(var0, VideoEditActivity.class);
                }

                var4.putExtra("intent_extra_short_id", var1.getId());
                ((Activity) var0).startActivityForResult(var4, var2);
                return true;
            }
        } else {
            return false;
        }
    }

    public static String onExportDraft(Context var0, IShortVideoInfo var1, ExportListener var2) throws InvalidArgumentException {
        return onExportDraft(var0, var1, var2, true);
    }

    public static String onExportDraft(Context var0, IShortVideoInfo var1, ExportListener var2, boolean var3) throws InvalidArgumentException {
        if (This(var0) && null != var1 && null != var2) {
            From = new VirtualVideo();
            return (new com.rd.veuisdk.utils.gotoo(var0)).This(From, var1, var2, var3);
        } else {
            return null;
        }
    }

    public static void cancelExport() {
        if (null != From) {
            From.cancelExport();
        }

    }

    public static boolean isLite(Context var0) {
        return This ? of : true;
    }

    private static boolean of(Context var0) {
        String[] var1 = new String[]{"jyMV", "music", "quik", "tantan", "tantan9-16", "tantan16-9"};

        try {
            String[] var2 = var0.getAssets().list("");
            if (null != var2) {
                int var3 = var1.length;
                boolean var4 = false;

                for (int var5 = 0; var5 < var3 && This(var1[var5], var2); ++var5) {
                    var4 = true;
                }

                if (var4) {
                    return false;
                }
            }
        } catch (IOException var6) {
            var6.printStackTrace();
        }

        return true;
    }

    private static boolean This(String var0, String[] var1) {
        int var2 = var1.length;

        for (int var3 = 0; var3 < var2; ++var3) {
            if (!TextUtils.isEmpty(var0) && var1[var3].equals(var0)) {
                return true;
            }
        }

        return false;
    }
}
