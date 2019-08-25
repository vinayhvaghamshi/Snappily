package com.snappily.core_of_snappily;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.os.AsyncTask;
import android.os.Environment;
import android.view.View;

import com.rd.lib.utils.CoreUtils;
import com.rd.vecore.models.Watermark;
import com.rd.veuisdk.R;
import com.rd.veuisdk.SdkEntry;
import com.rd.veuisdk.SdkService;
import com.rd.veuisdk.manager.CameraConfiguration;
import com.rd.veuisdk.manager.ExportConfiguration;
import com.rd.veuisdk.manager.UIConfiguration;
import com.rd.veuisdk.manager.VEOSDBuilder;
import com.snappily.configs.ApiConfig;
import com.rd.veuisdk.newww.AppConfig;

import java.io.File;

import static com.rd.veuisdk.SdkEntry.getSdkService;
import static com.rd.veuisdk.manager.CameraConfiguration.SQUARE_SCREEN_CAN_CHANGE;

public class StartVideoEditor {

    private String mStrCustomPath;
    private ConfigData configData;
    private static final int REQUEST_CODE_WRITE_EXTERNAL_STORAGE_PERMISSIONS = 1;
    private String EDIT_WATERMARK_PATH = Environment.getExternalStorageDirectory() + "/watermark.png";

    public final int EDIT_REQUEST_CODE = 102;
    private final int ALBUM_REQUEST_EXPORT_CODE = 114;

    @SuppressLint("NewApi")
    public void startSelectMediaAndEdit1(View v, Activity activity) {
        mStrCustomPath = getExternalFilesDirEx(activity, "rdve").getAbsolutePath();

        restoreConfigInstanceState(activity);

        boolean hasM = CoreUtils.hasM();
        if (hasM && !SdkEntry.isInitialized()) {
            int re = activity.checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE);
            if (re != PackageManager.PERMISSION_GRANTED) {
                activity.requestPermissions(new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, REQUEST_CODE_WRITE_EXTERNAL_STORAGE_PERMISSIONS);
            }
        } else {
            exportDemoResource(activity);
        }

        initEditorUIAndExportConfig(activity);

        initCameraConfig(activity,SQUARE_SCREEN_CAN_CHANGE);
        SdkEntry.selectMedia1(activity, v, EDIT_REQUEST_CODE);
//        SdkEntry.selectMedia(activity, EDIT_REQUEST_CODE);
    }



    @SuppressLint("NewApi")
    public void startSelectMediaAndEdit(View v,Activity activity) {
        mStrCustomPath = getExternalFilesDirEx(activity, "rdve").getAbsolutePath();

        restoreConfigInstanceState(activity);

        boolean hasM = CoreUtils.hasM();
        if (hasM && !SdkEntry.isInitialized()) {
            int re =activity.checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE);
            if (re != PackageManager.PERMISSION_GRANTED) {
                activity.requestPermissions(new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, REQUEST_CODE_WRITE_EXTERNAL_STORAGE_PERMISSIONS);
            }
        } else {
            exportDemoResource(activity);
        }

        initEditorUIAndExportConfig(activity);

        initCameraConfig(activity,SQUARE_SCREEN_CAN_CHANGE);
        SdkEntry.selectMedia1(activity, v, EDIT_REQUEST_CODE);
//        SdkEntry.selectMedia(MainActivity.ourContext, EDIT_REQUEST_CODE);
    }

    private void initCameraConfig(Activity activity, int UIType) {
        getSdkService().initConfiguration(
                new CameraConfiguration.Builder()
                        // 可设置最小录制时长,0代表不限制
                        .setVideoMinTime(configData.cameraMinTime)
                        // 可设置最大录制时长,0代表不限制
                        .setVideoMaxTime(configData.cameraMaxTime)
                        // 为true代表多次拍摄，拍摄完成一段之后，将保存至相册并开始下一段拍摄，默认为false单次拍摄，拍摄完成后返回资源地址
                        .useMultiShoot(configData.useMultiShoot)
                        /**
                         * 设置录制时默认界面:<br>
                         * 默认16：9录制:<br>
                         * CameraConfiguration. WIDE_SCREEN_CAN_CHANGE<br>
                         * 默认1：1:<br>
                         * CameraConfiguration. SQUARE_SCREEN_CAN_CHANGE<br>
                         * 仅16：9录制:<br>
                         * CameraConfiguration.ONLY_SCREEN_SCREEN 仅1：1录制:<br>
                         * CameraConfiguration.ONLY_SQUARE_SCREEN
                         */
                        .setCameraUIType(UIType)
                        // 设置拍摄完成后，是否保存至相册（仅单次拍摄方式有效），同时通过onActivityResult及SIMPLE_CAMERA_REQUEST_CODE返回
                        .setSingleCameraSaveToAlbum(configData.isSaveToAlbum)
                        // 设置录制时是否静音，true代表录制后无声音
                        .setAudioMute(false)
                        // 设置是否启用人脸贴纸功能
                        .enableFaceu(configData.isDefaultFace)
                        // 设置人脸贴纸鉴权证书
                        .setPack(authpack.A())
                        // 设置是否默认为后置摄像头
                        .setDefaultRearCamera(configData.isDefaultRearCamera)
                        // 是否显示相册按钮
                        .enableAlbum(configData.enableAlbum)
                        // 是否使用自定义相册
                        .useCustomAlbum(configData.useCustomAlbum)
                        // 设置隐藏拍摄功能（全部隐藏将强制开启视频拍摄）
                        .hideMV(configData.hideMV)
                        .hidePhoto(configData.hidePhoto)
                        .hideRec(configData.hideRec)
                        // 设置mv最小时长
                        .setCameraMVMinTime(configData.cameraMVMinTime)
                        // 设置mv最大时长
                        .setCameraMVMaxTime(configData.cameraMVMaxTime)
                        // 开启相机水印时需注册水印
                        // SdkEntry.registerOSDBuilder(CameraWatermarkBuilder.class);
                        // 相机录制水印
                        .enableWatermark(configData.enableCameraWatermark)
                        // 相机水印片头
                        .setCameraTrailerTime(VEOSDBuilder.OSDState.header, 2f)
                        // 相机录制结束时片尾水印时长(0-1.0 单位：秒)
                        .setCameraTrailerTime(VEOSDBuilder.OSDState.end,
                                configData.cameraWatermarkEnd)
                        // 是否启用防篡改录制
                        .enableAntiChange(configData.enableAntiChange)
                        // 启用前置输出时镜像
                        .enableFrontMirror(configData.enableFrontMirror)
                        // 固定录制界面的方向
                        .setOrientation(configData.mRecordOrientation)
                        // 是否支持录制时播放音乐
                        .enablePlayMusic(configData.enablePlayMusic)
                        // 是否美颜
                        .enableBeauty(configData.enableBeauty)
                        //录制的云音乐
//                        .setCloudMusicUrl(configData.enableNewApi ? configData.customApi : "")
                        .setCloudMusicUrl(configData.enableNewApi ? configData.customApi : "", "Vinay", "abx.com", "https://abx11.com", activity.getResources().getString(R.string.yunmusic_sign), "http://abx.abx11.com/accredit/accredit.jpg")
                        //滤镜(lookup)
                        .setFilterUrl(configData.enableNewApi ? configData.customApi : "")
                        .get());
    }

    private void initEditorUIAndExportConfig(Activity activity) {

        initAndGetConfigData();
        // 视频编辑UI配置

        UIConfiguration.Builder builder = new UIConfiguration.Builder()
                //是否启用音效
                .enableSoundEffect(configData.enableSoundEffect)
                //是否启用草稿箱
                .enableDraft(configData.enableDraft)
                // 设置是否使用自定义相册
                .useCustomAlbum(configData.useCustomAlbum)
                // 设置向导化
                .enableWizard(configData.enableWizard)
                // 设置自动播放
                .enableAutoRepeat(configData.enableAutoRepeat)
                // 配音模式
                .setVoiceLayoutType(configData.voiceLayoutType)
                // 设置秀拍客相册支持格式
                .setAlbumSupportFormat(configData.albumSupportFormatType)
                // 设置默认进入界面画面比例
                .setVideoProportion(configData.videoProportionType)
                // 设置滤镜界面风格
                .setFilterType(UIConfiguration.FILTER_LAYOUT_3)
                // 设置相册媒体选择数量上限(目前只对相册接口生效)
                .setMediaCountLimit(configData.albumMediaCountLimit)
                // 设置相册是否显示跳转拍摄按钮(目前只对相册接口生效)
                .enableAlbumCamera(configData.enableAlbumCamera)
                // 编辑与导出模块显示与隐藏（默认不设置为显示）
                .setEditAndExportModuleVisibility(
                        UIConfiguration.EditAndExportModules.SOUNDTRACK,
                        configData.enableSoundTrack)

                .setEditAndExportModuleVisibility(UIConfiguration.EditAndExportModules.DUBBING,
                        configData.enableDubbing)
                .setEditAndExportModuleVisibility(UIConfiguration.EditAndExportModules.FILTER,
                        configData.enableFilter)
                .setEditAndExportModuleVisibility(UIConfiguration.EditAndExportModules.TITLING,
                        configData.enableTitling)
                //是否启用特效
                .setEditAndExportModuleVisibility(
                        UIConfiguration.EditAndExportModules.SPECIAL_EFFECTS,
                        configData.enableSpecialEffects)
                //特效URL
                .setEffectUrl(AppConfig.getEFFECT_URL)

                .setEditAndExportModuleVisibility(
                        UIConfiguration.EditAndExportModules.EFFECTS,
                        configData.enableEffects)
                .setEditAndExportModuleVisibility(
                        UIConfiguration.EditAndExportModules.CLIP_EDITING,
                        configData.enableClipEditing)
                // 片段编辑模块显示与隐藏（默认不设置为显示）
                .setClipEditingModuleVisibility(
                        UIConfiguration.ClipEditingModules.IMAGE_DURATION_CONTROL,
                        configData.enableImageDuration)
                .setClipEditingModuleVisibility(UIConfiguration.ClipEditingModules.EDIT,
                        configData.enableEdit)
                .setClipEditingModuleVisibility(UIConfiguration.ClipEditingModules.TRIM,
                        configData.enableTrim)
                .setClipEditingModuleVisibility(
                        UIConfiguration.ClipEditingModules.VIDEO_SPEED_CONTROL,
                        configData.enableVideoSpeed)
                .setClipEditingModuleVisibility(UIConfiguration.ClipEditingModules.SPLIT,
                        configData.enableSplit)
                .setClipEditingModuleVisibility(UIConfiguration.ClipEditingModules.COPY,
                        configData.enableCopy)
                .setClipEditingModuleVisibility(UIConfiguration.ClipEditingModules.PROPORTION,
                        configData.enableProportion)
                .setClipEditingModuleVisibility(UIConfiguration.ClipEditingModules.SORT,
                        configData.enableSort)
                .setClipEditingModuleVisibility(UIConfiguration.ClipEditingModules.TEXT,
                        configData.enableText)
                .setClipEditingModuleVisibility(UIConfiguration.ClipEditingModules.REVERSE,
                        configData.enableReverse)
                .setClipEditingModuleVisibility(UIConfiguration.ClipEditingModules.TRANSITION, true);

        if (configData.enableNewApi) {
            initThridServer(activity,builder, configData);
        } else {
            // 设置MV和mv网络地址
            builder.enableMV(configData.enableMV, AppConfig.getMV_Prop_Short_Video_Url)
                    // 设置自定义的网络音乐
                    .setMusicUrl(AppConfig.getBgMusic_Music_Url)
                    //云音乐
                    .setCloudMusicUrl(AppConfig.getCloudMusic_Music_Url);
        }
        UIConfiguration uiConfig = builder
                //是否显示本地音乐
                .enableLocalMusic(configData.enableLocalMusic)
                // 字幕、贴纸在mv的上面
                .enableTitlingAndSpecialEffectOuter(configData.enableTitlingAndSpecialEffectOuter)
                .get();

        // 导出视频参数配置
        ExportConfiguration exportConfig = new ExportConfiguration.Builder()
                // 设置保存路径，传null或不设置
                // 将保存至默认路径(即调用SdkEntry.initialize初始时自定义路径）
                .setSavePath(null)
                //设置导出时最大边,不设置时，默认为640
                .setVideoMaxWH(640)
                //设置视频导出码率，Mbps为单位,不设置时，默认为4
                .setVideoBitRate(4)
                //设置视频导出帧率，,不设置时，默认为30
                .setVideoFrameRate(30)
                // 设置片尾图片路径，传null或者不设置 将没有片尾
                .setTrailerPath(configData.videoTrailerPath)
                // 设置片尾时长 单位s 默认2s
                .setTrailerDuration(2)
                // 设置导出视频时长 单位s 传0或者不设置 将导出完整视频
                .setVideoDuration(configData.exportVideoDuration)
                // 设置添加媒体时长限制 单位s 传0或者不设置 将没有限制
                .setImportVideoDuration(0)
                // 设置图片水印路径
                .setWatermarkPath(configData.enableWatermark ? EDIT_WATERMARK_PATH : null)
                // 设置水印显示模式
                .setWatermarkShowMode(Watermark.MODE_DEFAULT)
                // 设置是否使用文字水印（使用文字水印，将不再显示图片水印）
                .enableTextWatermark(configData.enableTextWatermark)
                // 设置文字水印内容（开启文字水印才生效）
                .setTextWatermarkContent("watarmark")
                // 设置文字水印大小（开启文字水印才生效）
                .setTextWatermarkSize(10)
                // 设置文字水印颜色（开启文字水印才生效）
                .setTextWatermarkColor(Color.WHITE)
                // 设置文字水印阴影颜色（开启文字水印才生效）
                .setTextWatermarkShadowColor(Color.BLACK)
                // 设置水印位置 (文字或图片水印开启才生效)
                .setWatermarkPosition(configData.watermarkShowRectF).get();

        // 获取秀拍客配置服务器
        SdkService sdkService = getSdkService();
        if (null != sdkService) {
            // 初始化所有配置
            sdkService.initConfiguration(exportConfig, uiConfig);
        }
    }

    private void initThridServer(Activity activity, UIConfiguration.Builder builder, ConfigData configData) {
        String url = configData.customApi;
        // 设置MV和mv网络地址
        builder.enableNewMV(configData.enableMV, url)
                //设置字幕URL
                .setTitlingUrl(url)
                //设置字体URL
                .setFontUrl(url)
                //贴纸URL
                .setSpecialEffectsUrl(url)
                //滤镜URL(必须是lookup滤镜)
                .setFilterUrl(url)
                //转场URL
                .setTransitionUrl(url)
                // 设置自定义的网络音乐
                .setNewMusicUrl(url)
                //云音乐
//                .setNewCloudMusicUrl(url);
                .setNewCloudMusicUrl(url, "Jason Shaw", "audionautix.com", "https://audionautix.com", activity.getResources().getString(R.string.yunmusic_sign), "http://d.56show.com/accredit/accredit.jpg");
    }

    @SuppressLint("StaticFieldLeak")
    private void exportDemoResource(final Activity activity) {
        if (!SDKUtils.isValidFile(EDIT_WATERMARK_PATH)) {
            new AsyncTask<Integer, Integer, Integer>() {
                private ProgressDialog m_dlgProgress;


                @Override
                protected void onPreExecute() {
                    m_dlgProgress = ProgressDialog.show(activity, null, activity.getResources().getString(R.string.export_asset));
                }

                @Override
                protected Integer doInBackground(Integer... params) {
                    SDKUtils.assetRes2File(activity.getAssets(), "watermark.png", EDIT_WATERMARK_PATH);
                    return null;
                }

                @Override
                protected void onPostExecute(Integer result) {
                    m_dlgProgress.dismiss();
                    m_dlgProgress = null;
                }
            }.execute();
        }
    }

    private void restoreConfigInstanceState(Activity activity) {
        SharedPreferences sharedPreferences = activity.getSharedPreferences("demo", Context.MODE_PRIVATE);
        configData = SdkService.restoreObject(sharedPreferences, "CONFIG_DATA", initAndGetConfigData());
    }

    private ConfigData initAndGetConfigData() {
        if (configData == null) {
            configData = new ConfigData();
        }
        return configData;
    }

    private File getExternalFilesDirEx(Context context, String type) {
        if (Environment.MEDIA_MOUNTED.equals(Environment.getExternalStorageState())) {
            File ef = context.getExternalFilesDir(type);
            if (ef != null && ef.isDirectory()) {
                return ef;
            }
        }
        return new File(Environment.getExternalStorageDirectory(), type);
    }
}
