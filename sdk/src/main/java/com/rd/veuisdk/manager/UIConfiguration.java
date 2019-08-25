package com.rd.veuisdk.manager;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
//import android.util.//LogUtil

import com.rd.veuisdk.model.CloudAuthorizationInfo;

public class UIConfiguration implements Parcelable {
    private String This;
    private boolean thing;
    private boolean of;
    private boolean darkness;
    private boolean I;
    private boolean acknowledge;
    private boolean mine;
    private boolean From;
    private boolean The;
    private boolean Tempest;
    private boolean V;
    private boolean i;
    private boolean Though;
    private boolean thiss;
    private boolean be;
    private boolean madness;
    private boolean yet;
    private boolean there;
    private boolean is;
    private boolean method;
    private boolean in;
    private boolean t;
    public static final int ALBUM_SUPPORT_DEFAULT = 0;
    public static final int ALBUM_SUPPORT_VIDEO_ONLY = 1;
    public static final int ALBUM_SUPPORT_IMAGE_ONLY = 2;
    public static final int FILTER_LAYOUT_1 = 1;
    public static final int FILTER_LAYOUT_2 = 2;
    public static final int FILTER_LAYOUT_3 = 3;
    public static final int VOICE_LAYOUT_1 = 1;
    public static final int VOICE_LAYOUT_2 = 2;
    public static final int PROPORTION_AUTO = 0;
    public static final int PROPORTION_SQUARE = 1;
    public static final int PROPORTION_LANDSCAPE = 2;
    public int videoProportion;
    public int mediaCountLimit;
    public int albumSupportFormatType;
    public int voiceLayoutTpye;
    public int filterLayoutTpye;
    public boolean enableAlbumCamera;
    public boolean hideMusic;
    public boolean useCustomAlbum;
    public boolean openEditbyPicture;
    public boolean enableMV;
    public boolean enableLottie;
    public String lottieUrl;
    public boolean enableAutoRepeat;
    public String mvUrl;
    public String newMvUrl;
    public boolean enableTitlingAndSpecialEffectOuter;
    public String musicUrl;
    public String newMusicUrl;
    public String subUrl;
    public String spUrl;
    public String fontUrl;
    public String filterUrl;
    public String transitionUrl;
    private String Hamlet;
    public String cloudMusicUrl;
    public String newCloudMusicUrl;
    public CloudAuthorizationInfo mCloudAuthorizationInfo;
    public boolean enableLocalMusic;
    public static Creator<UIConfiguration> CREATOR = new Creator<UIConfiguration>() {
        public UIConfiguration createFromParcel(Parcel var1) {
            return new UIConfiguration(var1);
        }

        public UIConfiguration[] newArray(int var1) {
            return new UIConfiguration[var1];
        }
    };

    public boolean isHideText() {
        return UIConfiguration.this.Tempest;
    }

    public boolean isHideFilter() {
        return UIConfiguration.this.is;
    }

    public boolean isHideMix() {
        return true;
    }

    public boolean isHideMusicEffect() {
        return UIConfiguration.this.method;
    }

    public boolean isHideTitling() {
        return UIConfiguration.this.there;
    }

    public boolean isHideSpecialEffects() {
        return UIConfiguration.this.madness;
    }

    public boolean isHideEffects() {
        return UIConfiguration.this.yet || TextUtils.isEmpty(UIConfiguration.this.getEffectUrl());
    }

    public boolean isHideSoundTrack() {
        return UIConfiguration.this.be;
    }

    public boolean isHideDubbing() {
        return UIConfiguration.this.thiss;
    }

    public boolean isHideSort() {
        return UIConfiguration.this.thing;
    }

    public boolean isHideProportion() {
        return UIConfiguration.this.of;
    }

    public boolean isHidePartEdit() {
        return UIConfiguration.this.Though;
    }

    public boolean isHideTrim() {
        return UIConfiguration.this.darkness;
    }

    public boolean isHideSplit() {
        return UIConfiguration.this.I;
    }

    public boolean isHideSpeed() {
        return UIConfiguration.this.acknowledge;
    }

    public boolean isHideDuration() {
        return UIConfiguration.this.mine;
    }

    public boolean isHideEdit() {
        return UIConfiguration.this.From;
    }

    public boolean isHideCopy() {
        return UIConfiguration.this.The;
    }

    public boolean isHideReverse() {
        return UIConfiguration.this.V;
    }

    public boolean isHideTransition() {
        return UIConfiguration.this.i;
    }

    public boolean isEnableWizard() {
        return UIConfiguration.this.t;
    }

    public boolean isEnableDraft() {
        return UIConfiguration.this.in;
    }

    public String getEffectUrl() {
        return UIConfiguration.this.Hamlet;
    }

    private UIConfiguration(UIConfiguration.Builder var1) {
        UIConfiguration.this.This = "UIConfiguration";
        UIConfiguration.this.thing = false;
        UIConfiguration.this.of = false;
        UIConfiguration.this.darkness = false;
        UIConfiguration.this.I = false;
        UIConfiguration.this.acknowledge = false;
        UIConfiguration.this.mine = false;
        UIConfiguration.this.From = false;
        UIConfiguration.this.The = false;
        UIConfiguration.this.Tempest = false;
        UIConfiguration.this.V = false;
        UIConfiguration.this.i = false;
        UIConfiguration.this.Though = false;
        UIConfiguration.this.thiss = false;
        UIConfiguration.this.be = false;
        UIConfiguration.this.madness = false;
        UIConfiguration.this.yet = false;
        UIConfiguration.this.there = false;
        UIConfiguration.this.is = false;
        UIConfiguration.this.method = false;
        UIConfiguration.this.in = true;
        UIConfiguration.this.t = false;
        UIConfiguration.this.in = var1.would;
        UIConfiguration.this.useCustomAlbum = var1.of;
        UIConfiguration.this.albumSupportFormatType = var1.acknowledge;
        UIConfiguration.this.openEditbyPicture = var1.mine;
        UIConfiguration.this.mediaCountLimit = var1.thing;
        UIConfiguration.this.enableMV = var1.From;
        UIConfiguration.this.enableLottie = var1.The;
        UIConfiguration.this.mvUrl = var1.be;
        UIConfiguration.this.lottieUrl = var1.madness;
        UIConfiguration.this.enableAutoRepeat = var1.Tempest;
        UIConfiguration.this.hideMusic = var1.Though;
        UIConfiguration.this.filterLayoutTpye = var1.V;
        UIConfiguration.this.enableAlbumCamera = var1.i;
        if (UIConfiguration.this.enableMV) {
            UIConfiguration.this.videoProportion = 1;
            UIConfiguration.this.of = true;
        } else {
            UIConfiguration.this.videoProportion = var1.This;
        }

        if (UIConfiguration.this.hideMusic) {
            UIConfiguration.this.voiceLayoutTpye = 1;
        } else {
            UIConfiguration.this.voiceLayoutTpye = var1.darkness;
        }

        UIConfiguration.this.musicUrl = var1.there;
        UIConfiguration.this.cloudMusicUrl = var1.is;
        UIConfiguration.this.enableTitlingAndSpecialEffectOuter = var1.thiss;
        UIConfiguration.this.enableLocalMusic = var1.What;
        UIConfiguration.this.thing = var1.a;
        UIConfiguration.this.of = var1.name;
        UIConfiguration.this.darkness = var1.That;
        UIConfiguration.this.I = var1.which;
        UIConfiguration.this.acknowledge = var1.we;
        UIConfiguration.this.mine = var1.call;
        UIConfiguration.this.From = var1.rose;
        UIConfiguration.this.The = var1.By;
        UIConfiguration.this.Tempest = var1.any;
        UIConfiguration.this.V = var1.other;
        UIConfiguration.this.i = var1.word;
        UIConfiguration.this.Though = var1.smell;
        UIConfiguration.this.thiss = var1.as;
        UIConfiguration.this.be = var1.sweet;
        UIConfiguration.this.madness = var1.Romeo;
        UIConfiguration.this.yet = var1.and;
        UIConfiguration.this.there = var1.Juliet;
        UIConfiguration.this.is = var1.b;
        UIConfiguration.this.t = var1.I;
        UIConfiguration.this.subUrl = var1.yet;
        UIConfiguration.this.newMusicUrl = var1.t;
        UIConfiguration.this.newMvUrl = var1.Hamlet;
        UIConfiguration.this.spUrl = var1.II;
        UIConfiguration.this.fontUrl = var1.ii;
        UIConfiguration.this.filterUrl = var1.filterUrl;
        UIConfiguration.this.transitionUrl = var1.transitionUrl;
        UIConfiguration.this.newCloudMusicUrl = var1.method;
        UIConfiguration.this.mCloudAuthorizationInfo = var1.in;
        UIConfiguration.this.method = var1.s;
        UIConfiguration.this.Hamlet = var1.effectUrl;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeString("181127uiconfig");
        var1.writeInt(5);
        var1.writeString(UIConfiguration.this.Hamlet);
        var1.writeByte((byte) (UIConfiguration.this.method ? 1 : 0));
        var1.writeByte((byte) (UIConfiguration.this.in ? 1 : 0));
        var1.writeByte((byte) (UIConfiguration.this.yet ? 0 : 1));
        var1.writeParcelable(UIConfiguration.this.mCloudAuthorizationInfo, var2);
        var1.writeInt(UIConfiguration.this.videoProportion);
        var1.writeInt(UIConfiguration.this.mediaCountLimit);
        var1.writeInt(UIConfiguration.this.albumSupportFormatType);
        var1.writeInt(UIConfiguration.this.voiceLayoutTpye);
        var1.writeInt(UIConfiguration.this.filterLayoutTpye);
        var1.writeByte((byte) (UIConfiguration.this.enableAlbumCamera ? 1 : 0));
        var1.writeByte((byte) (UIConfiguration.this.hideMusic ? 1 : 0));
        var1.writeByte((byte) (UIConfiguration.this.useCustomAlbum ? 1 : 0));
        var1.writeByte((byte) (UIConfiguration.this.openEditbyPicture ? 1 : 0));
        var1.writeByte((byte) (UIConfiguration.this.enableMV ? 1 : 0));
        var1.writeByte((byte) (UIConfiguration.this.enableAutoRepeat ? 1 : 0));
        var1.writeString(UIConfiguration.this.mvUrl);
        var1.writeByte((byte) (UIConfiguration.this.enableTitlingAndSpecialEffectOuter ? 1 : 0));
        var1.writeString(UIConfiguration.this.musicUrl);
        var1.writeString(UIConfiguration.this.cloudMusicUrl);
        var1.writeByte((byte) (UIConfiguration.this.enableLocalMusic ? 1 : 0));
        var1.writeByte((byte) (UIConfiguration.this.thing ? 0 : 1));
        var1.writeByte((byte) (UIConfiguration.this.of ? 0 : 1));
        var1.writeByte((byte) (UIConfiguration.this.darkness ? 0 : 1));
        var1.writeByte((byte) (UIConfiguration.this.I ? 0 : 1));
        var1.writeByte((byte) (UIConfiguration.this.acknowledge ? 0 : 1));
        var1.writeByte((byte) (UIConfiguration.this.mine ? 0 : 1));
        var1.writeByte((byte) (UIConfiguration.this.From ? 0 : 1));
        var1.writeByte((byte) (UIConfiguration.this.The ? 0 : 1));
        var1.writeByte((byte) (UIConfiguration.this.Tempest ? 0 : 1));
        var1.writeByte((byte) (UIConfiguration.this.V ? 0 : 1));
        var1.writeByte((byte) (UIConfiguration.this.i ? 0 : 1));
        var1.writeByte((byte) (UIConfiguration.this.Though ? 0 : 1));
        var1.writeByte((byte) (UIConfiguration.this.thiss ? 0 : 1));
        var1.writeByte((byte) (UIConfiguration.this.be ? 0 : 1));
        var1.writeByte((byte) (UIConfiguration.this.madness ? 0 : 1));
        var1.writeByte((byte) (UIConfiguration.this.there ? 0 : 1));
        var1.writeByte((byte) (UIConfiguration.this.is ? 0 : 1));
        var1.writeByte((byte) (UIConfiguration.this.t ? 1 : 0));
        var1.writeString(UIConfiguration.this.subUrl);
        var1.writeString(UIConfiguration.this.newMusicUrl);
        var1.writeString(UIConfiguration.this.newMvUrl);
        var1.writeString(UIConfiguration.this.spUrl);
        var1.writeString(UIConfiguration.this.fontUrl);
        var1.writeString(UIConfiguration.this.filterUrl);
        var1.writeString(UIConfiguration.this.transitionUrl);
        var1.writeByte((byte) (UIConfiguration.this.enableLottie ? 1 : 0));
        var1.writeString(UIConfiguration.this.lottieUrl);
        var1.writeString(UIConfiguration.this.newCloudMusicUrl);
    }

    protected UIConfiguration(Parcel var1) {
        UIConfiguration.this.This = "UIConfiguration";
        UIConfiguration.this.thing = false;
        UIConfiguration.this.of = false;
        UIConfiguration.this.darkness = false;
        UIConfiguration.this.I = false;
        UIConfiguration.this.acknowledge = false;
        UIConfiguration.this.mine = false;
        UIConfiguration.this.From = false;
        UIConfiguration.this.The = false;
        UIConfiguration.this.Tempest = false;
        UIConfiguration.this.V = false;
        UIConfiguration.this.i = false;
        UIConfiguration.this.Though = false;
        UIConfiguration.this.thiss = false;
        UIConfiguration.this.be = false;
        UIConfiguration.this.madness = false;
        UIConfiguration.this.yet = false;
        UIConfiguration.this.there = false;
        UIConfiguration.this.is = false;
        UIConfiguration.this.method = false;
        UIConfiguration.this.in = true;
        UIConfiguration.this.t = false;
        int var2 = var1.dataPosition();
        String var3 = var1.readString();
        if ("181127uiconfig".equals(var3)) {
            int var4 = var1.readInt();
            if (var4 >= 5) {
                UIConfiguration.this.Hamlet = var1.readString();
            }

            if (var4 >= 4) {
                UIConfiguration.this.method = var1.readByte() == 1;
            }

            if (var4 >= 2) {
                UIConfiguration.this.in = var1.readByte() == 1;
            }

            if (var4 >= 3) {
                UIConfiguration.this.yet = var1.readByte() == 0;
            }

            UIConfiguration.this.mCloudAuthorizationInfo = (CloudAuthorizationInfo) var1.readParcelable(CloudAuthorizationInfo.class.getClassLoader());
        } else {
            UIConfiguration.this.mCloudAuthorizationInfo = null;
            var1.setDataPosition(var2);
        }

        UIConfiguration.this.videoProportion = var1.readInt();
        UIConfiguration.this.mediaCountLimit = var1.readInt();
        UIConfiguration.this.albumSupportFormatType = var1.readInt();
        UIConfiguration.this.voiceLayoutTpye = var1.readInt();
        UIConfiguration.this.filterLayoutTpye = var1.readInt();
        UIConfiguration.this.enableAlbumCamera = var1.readByte() != 0;
        UIConfiguration.this.hideMusic = var1.readByte() != 0;
        UIConfiguration.this.useCustomAlbum = var1.readByte() != 0;
        UIConfiguration.this.openEditbyPicture = var1.readByte() != 0;
        UIConfiguration.this.enableMV = var1.readByte() != 0;
        UIConfiguration.this.enableAutoRepeat = var1.readByte() != 0;
        UIConfiguration.this.mvUrl = var1.readString();
        UIConfiguration.this.enableTitlingAndSpecialEffectOuter = var1.readByte() != 0;
        UIConfiguration.this.musicUrl = var1.readString();
        UIConfiguration.this.cloudMusicUrl = var1.readString();
        UIConfiguration.this.enableLocalMusic = var1.readByte() != 0;
        UIConfiguration.this.thing = var1.readByte() == 0;
        UIConfiguration.this.of = var1.readByte() == 0;
        UIConfiguration.this.darkness = var1.readByte() == 0;
        UIConfiguration.this.I = var1.readByte() == 0;
        UIConfiguration.this.acknowledge = var1.readByte() == 0;
        UIConfiguration.this.mine = var1.readByte() == 0;
        UIConfiguration.this.From = var1.readByte() == 0;
        UIConfiguration.this.The = var1.readByte() == 0;
        UIConfiguration.this.Tempest = var1.readByte() == 0;
        UIConfiguration.this.V = var1.readByte() == 0;
        UIConfiguration.this.i = var1.readByte() == 0;
        UIConfiguration.this.Though = var1.readByte() == 0;
        UIConfiguration.this.thiss = var1.readByte() == 0;
        UIConfiguration.this.be = var1.readByte() == 0;
        UIConfiguration.this.madness = var1.readByte() == 0;
        UIConfiguration.this.there = var1.readByte() == 0;
        UIConfiguration.this.is = var1.readByte() == 0;
        UIConfiguration.this.t = var1.readByte() != 0;
        UIConfiguration.this.subUrl = var1.readString();
        UIConfiguration.this.newMusicUrl = var1.readString();
        UIConfiguration.this.newMvUrl = var1.readString();
        UIConfiguration.this.spUrl = var1.readString();
        UIConfiguration.this.fontUrl = var1.readString();
        UIConfiguration.this.filterUrl = var1.readString();
        UIConfiguration.this.transitionUrl = var1.readString();
        UIConfiguration.this.enableLottie = var1.readByte() != 0;
        UIConfiguration.this.lottieUrl = var1.readString();
        UIConfiguration.this.newCloudMusicUrl = var1.readString();
    }

    public static class Builder {
        int This = 0;
        int thing = 0;
        boolean of = false;
        int darkness = 1;
        boolean I = false;
        int acknowledge = 0;
        boolean mine = false;
        boolean From = false;
        boolean The = false;
        boolean Tempest = false;
        int V = 1;
        boolean i = true;
        boolean Though = false;
        private String be = "";
        private String madness = "";
        boolean thiss=true;
        private String yet = "";
        private String there = "";
        private String is = "";
        private String method = "";
        private CloudAuthorizationInfo in;
        private String t = "";
        private String Hamlet = "";
        private String II;
        private String ii;
        public String filterUrl;
        public String transitionUrl;
        public String effectUrl;
        private boolean What = true;
        private boolean s = false;
        private boolean a = false;
        private boolean name = false;
        private boolean That = false;
        private boolean which = false;
        private boolean we = false;
        private boolean call = false;
        private boolean rose = false;
        private boolean By = false;
        private boolean any = false;
        private boolean other = false;
        private boolean word = false;
        private boolean would = true;
        private boolean smell = false;
        private boolean as = false;
        private boolean sweet = false;
        private boolean Romeo = false;
        private boolean and = false;
        private boolean Juliet = false;
        private boolean b = false;
        private boolean c = false;

        public Builder() {
        }

        public UIConfiguration.Builder enableLocalMusic(boolean var1) {
            Builder.this.What = var1;
            return Builder.this;
        }

        public UIConfiguration.Builder enableSoundEffect(boolean var1) {
            Builder.this.s = !var1;
            return Builder.this;
        }

        /**
         * @deprecated
         */
        @Deprecated
        public UIConfiguration.Builder setMusicUrl(String var1) {
            Builder.this.there = var1;
            return Builder.this;
        }

        public UIConfiguration.Builder setNewMusicUrl(String var1) {
            Builder.this.t = var1;
            return Builder.this;
        }

        public UIConfiguration.Builder setFilterUrl(String var1) {
            Builder.this.filterUrl = var1;
            return Builder.this;
        }

        public UIConfiguration.Builder setTransitionUrl(String var1) {
            Builder.this.transitionUrl = var1;
            return Builder.this;
        }

        public UIConfiguration.Builder setEffectUrl(String var1) {
            Builder.this.effectUrl = var1;
            return Builder.this;
        }

        /**
         * @deprecated
         */
        @Deprecated
        public UIConfiguration.Builder setCloudMusicUrl(String var1) {
            Builder.this.is = var1;
            return Builder.this;
        }

        public UIConfiguration.Builder setNewCloudMusicUrl(String var1) {
            Builder.this.method = var1;
            return Builder.this;
        }

        public UIConfiguration.Builder setNewCloudMusicUrl(String var1, String var2, String var3, String var4, String var5, String var6) {
            Builder.this.setNewCloudMusicUrl(var1);
            Builder.this.in = new CloudAuthorizationInfo(var2, var3, var4, var5, var6);
            return Builder.this;
        }

        public UIConfiguration.Builder enableTitlingAndSpecialEffectOuter(boolean var1) {
            Builder.this.thiss = var1;
            return Builder.this;
        }

        public UIConfiguration.Builder enableAlbumCamera(boolean var1) {
            Builder.this.i = var1;
            return Builder.this;
        }

        public UIConfiguration.Builder enableAutoRepeat(boolean var1) {
            Builder.this.Tempest = var1;
            return Builder.this;
        }

        public UIConfiguration.Builder setVoiceLayoutType(int var1) {
            Builder.this.darkness = Math.max(1, Math.min(var1, 2));
            return Builder.this;
        }

        public UIConfiguration.Builder setVideoProportion(int var1) {
            Builder.this.This = Math.max(0, Math.min(var1, 2));
            return Builder.this;
        }

        public UIConfiguration.Builder setAlbumSupportFormat(int var1) {
            Builder.this.acknowledge = Math.max(0, Math.min(var1, 2));
            return Builder.this;
        }

        public UIConfiguration.Builder useCustomAlbum(boolean var1) {
            Builder.this.of = var1;
            return Builder.this;
        }

        public UIConfiguration.Builder enableWizard(boolean var1) {
            if (Builder.this.c && !var1) {
                //LogUtile(Builder.this.toString(), "只显示某一功能模块将强制向导化");
                return Builder.this;
            } else {
                Builder.this.I = var1;
                return Builder.this;
            }
        }

        public UIConfiguration.Builder enableNewMV(boolean var1, String var2) {
            Builder.this.From = var1;
            Builder.this.Hamlet = var2;
            return Builder.this;
        }

        public UIConfiguration.Builder enableLottie(boolean var1, String var2) {
            Builder.this.The = var1;
            Builder.this.madness = var2;
            return Builder.this;
        }

        /**
         * @deprecated
         */
        @Deprecated
        public UIConfiguration.Builder enableMV(boolean var1, String var2) {
            Builder.this.From = var1;
            Builder.this.be = var2;
            return Builder.this;
        }

        public UIConfiguration.Builder setTitlingUrl(String var1) {
            Builder.this.yet = var1;
            return Builder.this;
        }

        public UIConfiguration.Builder setSpecialEffectsUrl(String var1) {
            Builder.this.II = var1;
            return Builder.this;
        }

        public UIConfiguration.Builder setFontUrl(String var1) {
            Builder.this.ii = var1;
            return Builder.this;
        }

        public UIConfiguration.Builder openEditbyPicture(boolean var1) {
            Builder.this.mine = var1;
            return Builder.this;
        }

        public UIConfiguration.Builder setFilterType(int var1) {
            Builder.this.V = Math.min(3, Math.max(1, var1));
            return Builder.this;
        }

        public UIConfiguration.Builder enableDraft(boolean var1) {
            Builder.this.would = var1;
            return Builder.this;
        }

        public UIConfiguration.Builder setMediaCountLimit(int var1) {
            if (var1 < 0) {
                var1 = 0;
            }

            Builder.this.thing = var1;
            return Builder.this;
        }

        public UIConfiguration.Builder setClipEditingModuleVisibility(UIConfiguration.ClipEditingModules var1, boolean var2) {
            var2 = !var2;
            if (var1.equals(UIConfiguration.ClipEditingModules.ALL)) {
                Builder.this.smell = var2;
            } else if (var1.equals(UIConfiguration.ClipEditingModules.COPY)) {
                Builder.this.By = var2;
            } else if (var1.equals(UIConfiguration.ClipEditingModules.EDIT)) {
                Builder.this.rose = var2;
            } else if (var1.equals(UIConfiguration.ClipEditingModules.IMAGE_DURATION_CONTROL)) {
                Builder.this.call = var2;
            } else if (var1.equals(UIConfiguration.ClipEditingModules.VIDEO_SPEED_CONTROL)) {
                Builder.this.we = var2;
            } else if (var1.equals(UIConfiguration.ClipEditingModules.PROPORTION)) {
                Builder.this.name = var2;
            } else if (var1.equals(UIConfiguration.ClipEditingModules.SORT)) {
                Builder.this.a = var2;
            } else if (var1.equals(UIConfiguration.ClipEditingModules.TRIM)) {
                Builder.this.That = var2;
            } else if (var1.equals(UIConfiguration.ClipEditingModules.SPLIT)) {
                Builder.this.which = var2;
            } else if (var1.equals(UIConfiguration.ClipEditingModules.TEXT)) {
                Builder.this.any = var2;
            } else if (var1.equals(UIConfiguration.ClipEditingModules.REVERSE)) {
                Builder.this.other = var2;
            } else if (var1.equals(UIConfiguration.ClipEditingModules.TRANSITION)) {
                Builder.this.word = var2;
            }

            return Builder.this;
        }

        public UIConfiguration.Builder setEditAndExportModuleVisibility(UIConfiguration.EditAndExportModules var1, boolean var2) {
            var2 = !var2;
            if (var1.equals(UIConfiguration.EditAndExportModules.DUBBING)) {
                Builder.this.as = var2;
            } else if (var1.equals(UIConfiguration.EditAndExportModules.SOUNDTRACK)) {
                Builder.this.sweet = var2;
            } else if (var1.equals(UIConfiguration.EditAndExportModules.FILTER)) {
                Builder.this.b = var2;
            } else if (var1.equals(UIConfiguration.EditAndExportModules.SPECIAL_EFFECTS)) {
                Builder.this.Romeo = var2;
            } else if (var1.equals(UIConfiguration.EditAndExportModules.TITLING)) {
                Builder.this.Juliet = var2;
            } else if (var1.equals(UIConfiguration.EditAndExportModules.CLIP_EDITING)) {
                Builder.this.smell = var2;
            } else if (var1.equals(UIConfiguration.EditAndExportModules.EFFECTS)) {
                Builder.this.and = var2;
            }

            return Builder.this;
        }

        public UIConfiguration get() {
            return new UIConfiguration(Builder.this);
        }
    }

    public static enum EditAndExportModules {
        SOUNDTRACK,
        DUBBING,
        FILTER,
        TITLING,
        SPECIAL_EFFECTS,
        EFFECTS,
        CLIP_EDITING;

        private EditAndExportModules() {
        }
    }

    public static enum ClipEditingModules {
        ALL,
        VIDEO_SPEED_CONTROL,
        IMAGE_DURATION_CONTROL,
        COPY,
        EDIT,
        PROPORTION,
        SORT,
        TRIM,
        SPLIT,
        TEXT,
        REVERSE,
        TRANSITION;

        private ClipEditingModules() {
        }
    }
}
