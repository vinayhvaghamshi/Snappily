package com.rd.vecore;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Bitmap.Config;
import android.os.Looper;
import android.text.TextUtils;

import com.rd.auth.RdAuth;
import com.rd.lib.utils.BitmapUtils;
import com.rd.lib.utils.FileUtils;
//import com.rd.lib.utils.//LogUtil;
import com.rd.lib.utils.FileUtils.IExport2;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.exception.InvalidStateException;
import com.rd.vecore.exception.SnapshotOnMainThreadException;
import com.rd.vecore.graphics.Canvas;
import com.rd.vecore.listener.ExportListener;
import com.rd.vecore.models.AEFragmentInfo;
import com.rd.vecore.models.AnimationGroup;
import com.rd.vecore.models.AnimationObject;
import com.rd.vecore.models.BlendEffectObject;
import com.rd.vecore.models.EffectInfo;
import com.rd.vecore.models.EffectType;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.MediaType;
import com.rd.vecore.models.MusicFilterType;
import com.rd.vecore.models.PermutationMode;
import com.rd.vecore.models.Scene;
import com.rd.vecore.models.Trailer;
import com.rd.vecore.models.Transition;
import com.rd.vecore.models.TransitionType;
import com.rd.vecore.models.VideoConfig;
import com.rd.vecore.models.VisualFilterConfig;
import com.rd.vecore.models.VisualFilterInterface;
import com.rd.vecore.models.Watermark;
import com.rd.vecore.models.WatermarkBuilder;
import com.rd.vecore.models.caption.CaptionLiteObject;
import com.rd.vecore.models.caption.CaptionObject;
import com.rd.vecore.models.dooo.forr;
import com.rd.vecore.models.dooo.iff;
import com.rd.vecore.models.dooo.intt;
//import com.rd.vecore.utils.Log;
import com.rd.vecore.utils.MiscUtils;
import com.rd.vecore.utils.dooo.casee;
import com.rd.vecore.utils.dooo.catchh;
import com.rd.vecore.utils.dooo.constt;
import com.rd.vecore.utils.dooo.doo;
import com.rd.vecore.utils.dooo.finall;
import com.rd.xpk.editor.EnhanceVideoEditor;
import com.rd.xpk.editor.EnhanceVideoEditor.bytee;
import com.rd.xpk.editor.EnhanceVideoEditor.neww;
import com.rd.xpk.editor.modal.AnimationEffects;
import com.rd.xpk.editor.modal.AudioObject;
import com.rd.xpk.editor.modal.BlendVisualM;
import com.rd.xpk.editor.modal.CustomDrawM;
import com.rd.xpk.editor.modal.ImageObject;
import com.rd.xpk.editor.modal.M;
import com.rd.xpk.editor.modal.MGroup;
import com.rd.xpk.editor.modal.SEO;
import com.rd.xpk.editor.modal.T;
import com.rd.xpk.editor.modal.VideoObject;
import com.rd.xpk.editor.modal.VisualM;
import com.rd.xpk.editor.modal.tryy;
import com.rd.xpk.editor.transition.TBlinkBlack;
import com.rd.xpk.editor.transition.TBlinkWhite;
import com.rd.xpk.editor.transition.TDown;
import com.rd.xpk.editor.transition.TGray;
import com.rd.xpk.editor.transition.TLeft;
import com.rd.xpk.editor.transition.TOverlap;
import com.rd.xpk.editor.transition.TRight;
import com.rd.xpk.editor.transition.TUp;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class VirtualVideo implements VisualFilterInterface {
    private static String thing = "VirtualVideo";
    public static final int RESULT_APPVERIFY_ERROR = -2002;
    public static int RESULT_SUCCESS = 0;
    public static int RESULT_SUCCESS_AND_ALL_KEY_FRAMES = 2;
    /**
     * @deprecated
     */
    @Deprecated
    public static int RESULT_SAVE_CANCEL = -8;
    public static int RESULT_EXPORT_CANCEL = -8;
    public static int INFO_WHAT_GET_VIDEO_HIGHTLIGHTS = 201;
    public static final int INFO_WHAT_RESTART_WHILE_AUTO_REPEAT = 202;
    public static final int INFO_WHAT_PLAYBACK_PREPARING = 2;
    public static final int WHAT_INVALID_OPERATION = -2;
    public static final int WHAT_INVALID_PARAM = -4;
    public static final int WHAT_CORE_API_CALL_FAILED = -7;
    public static final int WHAT_EDITOR_NO_MEDIA = -9;
    public static final int WHAT_EDITOR_NO_INITIALIZED = -10;
    public static final int WHAT_CODE_BUILD_FAILED = -11;
    public static final int WHAT_CODE_UNKNOWN = -101;
    public static int RESULT_CORE_ERROR_DECODE_AUDIO = -267;
    public static int RESULT_CORE_ERROR_DECODE_VIDEO = -266;
    public static int RESULT_CORE_ERROR_ENCODE_AUDIO = -265;
    public static int RESULT_CORE_ERROR_ENCODE_VIDEO = -264;
    public static int RESULT_CORE_ERROR_LOW_DISK = -281;
    public static int RESULT_CORE_ERROR_OPEN_AUDIO_DECODER = -263;
    public static int RESULT_CORE_ERROR_OPEN_AUDIO_ENCODER = -261;
    public static int RESULT_CORE_ERROR_OPEN_VIDEO_ENCODER = -260;
    public static int RESULT_CORE_ERROR_OPEN_VIDEO_DECODER = -262;
    public static int RESULT_CORE_ERROR_UNKNOWN = -257;
    public static int RESULT_EDITOR_NO_MEDIA = -9;
    private List<AudioObject> of;
    private List<AudioObject> darkness;
    private List<VideoObject> I;
    private List<AnimationEffects> acknowledge;
    private List<AnimationEffects> mine;
    private List<Music> From;
    private List<intt> The;
    private List<intt> Tempest;
    private Map<EffectType, List<intt>> V;
    private Map<Integer, List<intt>> i;
    private List<SEO> Though;
    private List<M> thiss = new ArrayList();
    private List<VisualM> be = new ArrayList();
    private List<M> madness;
    private List<Scene> yet;
    private List<CaptionLiteObject> there;
    private List<CaptionLiteObject> is;
    private List<CaptionObject> method;
    private List<BlendEffectObject> in;
    private Watermark t;
    private Trailer Hamlet;
    private int II = 0;
    private int ii = 0;
    private boolean What = false;
    private WatermarkBuilder s;
    private boolean a;
    private VirtualVideo.Size name = new VirtualVideo.Size(0, 0);
    private float That = 0.0F;
    private com.rd.vecore.utils.dooo.intt which;
    private int we;
    private doo call;
    private List<com.rd.vecore.models.dooo.doo> rose = new ArrayList();
    private List<MediaObject> By = new ArrayList();
    private CustomDrawM any;
    private boolean other = true;
    private boolean word;
    private List<VisualFilterConfig> would;
    private boolean smell = true;
    private EnhanceVideoEditor as;
    private final Object sweet = new Object();
    private EnhanceVideoEditor Romeo;
    private MusicFilterType and = null;

    public VirtualVideo() {
        VirtualVideo.this.other = true;
        VirtualVideo.this.I = new ArrayList();
        VirtualVideo.this.darkness = new ArrayList();
        VirtualVideo.this.of = new ArrayList();
        VirtualVideo.this.From = new ArrayList();
        VirtualVideo.this.V = new HashMap();
        VirtualVideo.this.i = new HashMap();
        VirtualVideo.this.The = new ArrayList();
        VirtualVideo.this.Tempest = new ArrayList();
        VirtualVideo.this.acknowledge = new ArrayList();
        VirtualVideo.this.mine = new ArrayList();
        VirtualVideo.this.yet = new ArrayList();
        VirtualVideo.this.there = new ArrayList();
        VirtualVideo.this.is = new ArrayList();
        VirtualVideo.this.method = new ArrayList();
        VirtualVideo.this.in = new ArrayList();
        VirtualVideo.this.ii = 0;
        VirtualVideo.this.What = false;
        VirtualVideo.this.would = new ArrayList();
        VirtualVideo.this.Though = new ArrayList();
        VirtualVideo.this.which = new com.rd.vecore.utils.dooo.intt();
        VirtualVideo.this.call = new doo();
    }

    public VirtualVideo setConfiguration() {
        return VirtualVideo.this;
    }

    public void setEnableTitlingAndSpEffectOuter(boolean var1) {
        VirtualVideo.this.other = var1;
    }

    public boolean isEnableTitlingAndSpEffectOuter() {
        return VirtualVideo.this.other;
    }

    public boolean isMVFilterEnabled() {
        return VirtualVideo.this.word;
    }

    public VirtualVideo setMVFilterEnabled(boolean var1) {
        VirtualVideo.this.word = var1;
        return VirtualVideo.this;
    }

    public Music addMusic(String var1, float var2, float var3, int var4) throws InvalidArgumentException {
        return VirtualVideo.this.addMusic(var1, var2, var3, var4, MusicFilterType.MUSIC_FILTER_NORMAL);
    }

    public Music addMusic(String var1, float var2, float var3, int var4, MusicFilterType var5) throws InvalidArgumentException {
        return VirtualVideo.this.This(var1, var2, var3, 0.0F, 0.0F, var4, 1.0F, var5, false);
    }

    public Music addMusic(String var1, float var2, float var3, int var4, float var5, boolean var6) throws InvalidArgumentException {
        return VirtualVideo.this.addMusic(var1, var2, var3, var4, var5, MusicFilterType.MUSIC_FILTER_NORMAL, var6);
    }

    public Music addMusic(String var1, float var2, float var3, int var4, float var5, MusicFilterType var6, boolean var7) throws InvalidArgumentException {
        return VirtualVideo.this.This(var1, 0.0F, 0.0F, var2, var3, var4, var5, var6, var7);
    }

    public Music addMusic(String var1, float var2, float var3, float var4, float var5, int var6, float var7, boolean var8) throws InvalidArgumentException {
        return VirtualVideo.this.This(var1, var2, var3, var4, var5, var6, var7, MusicFilterType.MUSIC_FILTER_NORMAL, var8);
    }

    private Music This(String var1, float var2, float var3, float var4, float var5, int var6, float var7, MusicFilterType var8, boolean var9) throws InvalidArgumentException {
        Music var10 = createMusic(var1);
        var10.setTimeRange(var2, var3);
        var10.setTimelineRange(var4, var5);
        var10.setMixFactor(var6);
        var10.setSpeed(var7);
        var10.setMusicFilter(var8);
        VirtualVideo.this.addMusic(var10, var9);
        return var10;
    }

    public VirtualVideo addMusic(Music var1) throws InvalidArgumentException {
        return VirtualVideo.this.addMusic(var1, false);
    }

    public VirtualVideo addMusic(Music var1, boolean var2) throws InvalidArgumentException {
        if (null == var1) {
            throw new InvalidArgumentException("null music object.");
        } else {
            M var3 = EnhanceVideoEditor.createMediaObject((Context) null, var1.getMusicPath(), true);
            if (var3 != null && var3 instanceof AudioObject) {
                AudioObject var4 = (AudioObject) var3;
                var4.setTimeRange(This(var1.getTrimStart()), This(var1.getTrimEnd()));
                var4.setTimelineRange(This(var1.getTimelineStart()), This(var1.getTimelineEnd()));
                if (var4.getTimelineFrom() >= var4.getTimelineTo() && (var4.getTimelineTo() != var4.getTimelineFrom() || var4.getTimelineFrom() != 0)) {
//                    Log.e(thing, "addMusic invalid timeline: " + var4.getTimelineFrom() + "," + var4.getTimelineTo());
                } else {
                    var4.setMixFactor(var1.getMixFactor());
                    var4.setSpeed(var1.getSpeed());
                    var4.setFadeInOut(This(var1.This()), This(var1.thing()));
                    var4.setAudioFilterType(var1.getMusicFilter().ordinal());
                    var1.This(var4);
                    if (var2) {
                        VirtualVideo.this.of.add(var4);
                    } else {
                        VirtualVideo.this.darkness.add(var4);
                    }

                    VirtualVideo.this.From.add(var1);
                }

                return VirtualVideo.this;
            } else {
                throw new InvalidArgumentException("Add invalid music..");
            }
        }
    }

    public synchronized VirtualVideo addScene(Scene var1) {
        VirtualVideo.this.yet.add(var1);
        List var2 = var1.getAllMedia();

        for (int var3 = 0; null != var2 && var3 < var2.size(); ++var3) {
            ((MediaObject) var2.get(var3)).cleanBindedImageObjectInternal();
        }

        return VirtualVideo.this;
    }

    public synchronized VirtualVideo addBackgroundMedia(MediaObject var1) {
        VirtualVideo.this.By.add(var1);
        return VirtualVideo.this;
    }

    public VirtualVideo addSubtitle(CaptionLiteObject var1) {
        assert var1 != null;

        if (!TextUtils.isEmpty(var1.getPath())) {
            if (var1.isAppliedByMask()) {
                VirtualVideo.this.is.add(var1);
            } else {
                VirtualVideo.this.there.add(var1);
            }
        } else {
//            Log.w(thing, "Add subtitle failed,path not exists.");
        }

        return VirtualVideo.this;
    }

    public VirtualVideo addCaption(CaptionObject var1) {
        VirtualVideo.this.method.add(var1);
        return VirtualVideo.this;
    }

    public float getDuration() {
        float var1 = 0.0F;

        for (int var2 = 0; var2 < VirtualVideo.this.yet.size(); ++var2) {
            Scene var3 = (Scene) VirtualVideo.this.yet.get(var2);
            float var4 = 0.0F;
            if (var2 < VirtualVideo.this.yet.size() - 1) {
                Transition var5 = var3.getTransition();
                Scene var6 = (Scene) VirtualVideo.this.yet.get(var2 + 1);
                if ((double) var3.getDuration() >= 0.5D && (double) var6.getDuration() >= 0.5D && var5 != null && var5.getType() != TransitionType.TRANSITION_BLINK_WHITE && var5.getType() != TransitionType.TRANSITION_BLINK_BLACK && var5.getType() != TransitionType.TRANSITION_NULL) {
                    var4 = var5.getDuration();
                }
            }

            var1 += var3.getDuration() - var4;
        }

        return var1;
    }

    public VirtualVideo addEffect(EffectType var1, float var2, float var3, Object... var4) throws InvalidArgumentException {
        if (var1 != null) {
            intt var5 = new intt(-1, var1, var2, var3, var4);
            VirtualVideo.this.Tempest.add(var5);
//            Object var6;
            List var6;
            if (VirtualVideo.this.V.containsKey(var1)) {
                var6 = (List) VirtualVideo.this.V.get(var1);
            } else {
                var6 = new ArrayList();
            }

            ((List) var6).add(var5);
            VirtualVideo.this.V.put(var1, var6);
        }

        return VirtualVideo.this;
    }

    private Integer This(EffectInfo var1) {
        int var2 = var1.getFilterId();
        if (var2 == -1) {
            var2 = var1.getEffectType().ordinal();
        }

        return var2;
    }

    public VirtualVideo addEffect(EffectInfo var1) throws InvalidArgumentException {
        if (var1 != null && (var1.getFilterId() != -1 || var1.getEffectType() != null)) {
            int var2 = VirtualVideo.this.This(var1);
            intt var3 = new intt(var1);
            VirtualVideo.this.Tempest.add(var3);
//            Object var4;
            List var4;
            if (VirtualVideo.this.i.containsKey(var2)) {
                var4 = (List) VirtualVideo.this.i.get(var2);
            } else {
                var4 = new ArrayList();
            }

            ((List) var4).add(var3);
            VirtualVideo.this.i.put(var2, var4);
        }

        return VirtualVideo.this;
    }

    /**
     * @deprecated
     */
    @Deprecated
    public VirtualVideo addWatermark(Watermark var1) {
        VirtualVideo.this.setWatermark(var1);
        return VirtualVideo.this;
    }

    public VirtualVideo setWatermark(Watermark var1) {
        VirtualVideo.this.t = var1;
        return VirtualVideo.this;
    }

    public VirtualVideo setWatermark(WatermarkBuilder var1) {
        VirtualVideo.this.s = var1;
        return VirtualVideo.this;
    }

    public VirtualVideo setTrailer(Trailer var1) {
        VirtualVideo.this.Hamlet = var1;
        return VirtualVideo.this;
    }

    public VirtualVideo clearEffect(EffectType var1) {
        if (VirtualVideo.this.V.containsKey(var1)) {
            List var2 = (List) VirtualVideo.this.V.get(var1);
            if (var2 != null) {
                Iterator var3 = var2.iterator();

                while (var3.hasNext()) {
                    int var4 = (int) var3.next();
                    VirtualVideo.this.Tempest.remove(var4);
                }

                var2.clear();
            }
        }

        return VirtualVideo.this;
    }

    public VirtualVideo clearEffect(EffectInfo var1) {
        if (VirtualVideo.this.i.containsKey(var1)) {
            int var3 = VirtualVideo.this.This(var1);
            List var2 = (List) VirtualVideo.this.i.get(var3);
            if (var2 != null) {
                Iterator var4 = var2.iterator();

                while (var4.hasNext()) {
                    int var5 = (int) var4.next();
                    VirtualVideo.this.Tempest.remove(var5);
                }

                var2.clear();
            }
        }

        return VirtualVideo.this;
    }

    public VirtualVideo clearEffects() {
        VirtualVideo.this.mine.clear();
        VirtualVideo.this.V.clear();
        VirtualVideo.this.i.clear();
        VirtualVideo.this.Tempest.clear();
        return VirtualVideo.this;
    }

    public VirtualVideo clearEffects(VirtualVideoView var1) {
        if (null != var1 && VirtualVideo.this.mine.size() > 0) {
            Iterator var2 = VirtualVideo.this.mine.iterator();

            while (var2.hasNext()) {
                AnimationEffects var3 = (AnimationEffects) var2.next();
                var1.This(var3, (M) null);
                var3.recycle();
            }
        }

        VirtualVideo.this.clearEffects();
        return VirtualVideo.this;
    }

    public VirtualVideo clearMusic() {
        VirtualVideo.this.of.clear();
        VirtualVideo.this.darkness.clear();
        return VirtualVideo.this;
    }

    public boolean changeFilter(int var1) {
        ArrayList var2 = new ArrayList();
        boolean var3 = true;
        if (var1 == 0) {
            var3 = false;
        }

        var2.add(new VisualFilterConfig(var1));

        try {
            VirtualVideo.this.This((List) var2, var3);
            return true;
        } catch (InvalidArgumentException var5) {
            var5.printStackTrace();
            return false;
        }
    }

    public void changeFilterList(List<VisualFilterConfig> var1) throws InvalidArgumentException {
        VirtualVideo.this.This(var1, true);
    }

    private void This(List<VisualFilterConfig> var1, boolean var2) throws InvalidArgumentException {
        if (null == VirtualVideo.this.would) {
            VirtualVideo.this.would = new ArrayList();
        } else {
            VirtualVideo.this.would.clear();
        }

        VirtualVideo.this.smell = var2;
        if (null != var1 && var1.size() != 0) {
            if (null != var1 && var1.size() > 1) {
                VirtualVideo.this.smell = true;
            }
        } else {
            VirtualVideo.this.smell = false;
        }

        int var3;
        for (var3 = 0; null != var1 && var3 < var1.size(); ++var3) {
            VirtualVideo.this.would.add(var1.get(var3));
        }

        if (null != var1 && var1.size() > 0) {
            for (var3 = 0; var3 < VirtualVideo.this.yet.size(); ++var3) {
                ((Scene) VirtualVideo.this.yet.get(var3)).changeFilterList(VirtualVideo.this.would);
            }
        }

        VirtualVideo.this.acknowledge();
        VirtualVideo.this.mine();
    }

    public void changeFilter(int var1, float... var2) throws InvalidArgumentException {
        VisualFilterConfig var3 = new VisualFilterConfig(var1, var2);
        ArrayList var4 = new ArrayList();
        var4.add(var3);

        try {
            VirtualVideo.this.This((List) var4, var3.getId() != 0);
        } catch (InvalidArgumentException var6) {
            var6.printStackTrace();
        }

    }

    public void changeFilter(VisualFilterConfig var1) throws InvalidArgumentException {
        ArrayList var2 = new ArrayList();
        var2.add(var1);

        try {
            VirtualVideo.this.This((List) var2, var1.getId() != 0);
        } catch (InvalidArgumentException var4) {
            var4.printStackTrace();
        }

    }

    public List<VisualFilterConfig> getFilterList() {
        return VirtualVideo.this.would;
    }

    public void removeMVMusic(boolean var1) {
        VirtualVideo.this.What = var1;
    }

    public void setMV(int var1) {
        VirtualVideo.this.ii = var1;
        VirtualVideo.this.in.clear();
    }

    public int getCurrentMVId() {
        return VirtualVideo.this.ii;
    }

    /**
     * @deprecated
     */
    @Deprecated
    public VirtualVideo build(Context var1) throws InvalidStateException {
        return VirtualVideo.this.This(var1, false, -16777216);
    }

    public void setPreviewAspectRatio(float var1) {
        VirtualVideo.this.That = var1;
    }

    private synchronized VirtualVideo This(Context var1, boolean var2, int var3) throws InvalidStateException {
        if (!RdVECore.isInitialized()) {
            //LogUtil.e("RdVECore  not be initialized.................");
            throw new InvalidStateException("RdVECore  not be initialized.");
        } else {
            if (VirtualVideo.this.as == null) {
                VirtualVideo.this.as = new EnhanceVideoEditor(var1);
            } else {
                VirtualVideo.this.as.reset();
            }

            VirtualVideo.this.name.set(0, 0);
            if (var2 && !VirtualVideo.this.call.This(var1, VirtualVideo.this.ii, VirtualVideo.this.yet, new com.rd.vecore.utils.dooo.doo.dooo() {
                public void This(iff var1) {
                    if (var1 != null) {
                        var1.setUseAllScene(true);
                        VirtualVideo.this.This(var1, 0.0F, 0.0F, true);
                    }

                    synchronized (VirtualVideo.this.sweet) {
                        VirtualVideo.this.sweet.notifyAll();
                    }
                }
            })) {
                synchronized (VirtualVideo.this.sweet) {
                    try {
                        VirtualVideo.this.sweet.wait();
                    } catch (InterruptedException var7) {
                        var7.printStackTrace();
                    }
                }
            }

            VirtualVideo.this.This(var2, var3);
            return VirtualVideo.this;
        }
    }

    private void This(boolean var1, int var2) {
        Iterator var3 = VirtualVideo.this.rose.iterator();
        if (var3.hasNext()) {
            com.rd.vecore.models.dooo.doo var4 = (com.rd.vecore.models.dooo.doo) var3.next();
            float var5 = (float) var4.This().getWidth() / ((float) var4.This().getHeight() + 0.0F);
            VirtualVideo.this.That = var5;
        }

        VirtualVideo.this.This(VirtualVideo.this.as, VirtualVideo.this.That, false, false);
        if (!var1) {
            var3 = VirtualVideo.this.yet.iterator();

            while (var3.hasNext()) {
                Scene var6 = (Scene) var3.next();
                if (var6.getPermutationMode() == PermutationMode.COMBINATION_MODE) {
                    var1 = true;
                    break;
                }
            }
        }

        VirtualVideo.this.as.setSnapshotExMode(var1);
        VirtualVideo.this.as.prepare(true, (float) VirtualVideo.this.name.width / (float) VirtualVideo.this.name.height, false, false, false, var2);
    }

    public synchronized boolean getSnapshot(Context var1, float var2, Bitmap var3, boolean var4) {
        return VirtualVideo.this.getSnapshot(var1, var2, var3, var4, -16777216);
    }

    public synchronized boolean getSnapshot(Context var1, float var2, Bitmap var3, boolean var4, int var5) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
//            Log.w(thing, "Snapshot on main thread.");
            throw new SnapshotOnMainThreadException("Snapshot on main thread.");
        } else {
            if (VirtualVideo.this.as == null) {
                if (null == var1) {
//                    Log.w(thing, "Context is null while snapshot`s not built.");
                    return false;
                }

                try {
                    VirtualVideo.this.This(var1, var4, var5);
                } catch (InvalidStateException var7) {
                    var7.printStackTrace();
                    return false;
                }
            }

            return VirtualVideo.this.as.getSnapshot(This(var2), var3, var4);
        }
    }

    /**
     * @deprecated
     */
    @Deprecated
    public boolean getSnapshot(float var1, Bitmap var2) {
        return VirtualVideo.this.getSnapshot((Context) null, var1, var2);
    }

    public boolean getSnapshot(Context var1, float var2, Bitmap var3) {
        return VirtualVideo.this.getSnapshot(var1, var2, var3, false);
    }

    public static boolean getSnapShot(String var0, float var1, Bitmap var2) {
        return EnhanceVideoEditor.getSnapshot(var0, var2, (int) (var1 * 1000.0F), false);
    }

    public static boolean getSnapShot(String var0, float var1, Bitmap var2, boolean var3) {
        return EnhanceVideoEditor.getSnapshot(var0, var2, (int) (var1 * 1000.0F), var3);
    }

    public static boolean getSnapShot(String var0, String var1, float var2, int var3, int var4) {
        if (var0 != null && !var0.isEmpty() && var1 != null && !var1.isEmpty()) {
            if (var3 <= 0 || var4 <= 0) {
                tryy var5 = new tryy();
                EnhanceVideoEditor.getMediaInfo(var0, var5, (com.rd.xpk.editor.modal.doo) null);
                var3 = var5.getVideoWidth();
                var4 = var5.getVideoHeight();
            }

            if (var2 < 0.0F) {
                var2 = 0.1F;
            }

            Bitmap var9 = Bitmap.createBitmap(var3, var4, Config.ARGB_8888);
            if (EnhanceVideoEditor.getSnapshot(var0, var9, (int) (var2 * 1000.0F), false)) {
                try {
                    String var6 = This(var1);
                    BitmapUtils.saveBitmapToFile(var9, "png".equals(var6), 80, var1);
                    return true;
                } catch (IOException var7) {
                    return false;
                } catch (Exception var8) {
                    var8.printStackTrace();
                }
            }

            return false;
        } else {
            return false;
        }
    }

    public VirtualVideo export(Context var1, final String var2, final VideoConfig var3, final ExportListener var4) {
        if (!RdVECore.isInitialized()) {
            //LogUtil.e("RdVECore not be initialized.................");
            if (var4 != null) {
                var4.onExportEnd(-10);
            }

            return VirtualVideo.this;
        } else if (VirtualVideo.this.a) {
            throw new IllegalArgumentException("Current object using for playback,Please create new one!");
        } else {
            if (VirtualVideo.this.Romeo == null) {
                VirtualVideo.this.Romeo = new EnhanceVideoEditor(var1);
            }

            RdAuth.checkExport();
            VirtualVideo.this.Romeo.reset();
            if (VirtualVideo.this.call.This(var1, VirtualVideo.this.ii, VirtualVideo.this.yet, new com.rd.vecore.utils.dooo.doo.dooo() {
                public void This(iff var1) {
                    if (var1 != null) {
                        var1.setUseAllScene(true);
                        VirtualVideo.this.This(var1, 0.0F, 0.0F, true);
                    }

                    VirtualVideo.this.This(var2, var3, var4);
                }
            })) {
                VirtualVideo.this.This(var2, var3, var4);
            }

            return VirtualVideo.this;
        }
    }

    public void asyncGetPreviewSize(final VirtualVideoView var1, final VirtualVideo.PreviewSizeCallBack var2) throws InvalidArgumentException {
        if (null != var1 && var2 != null && null != VirtualVideo.this.yet && VirtualVideo.this.yet.size() != 0) {
            VirtualVideo.Size var3;
            if (VirtualVideo.this.ii != 0) {
                if (VirtualVideo.this.call.This(var1.getContext(), VirtualVideo.this.ii, VirtualVideo.this.yet, new com.rd.vecore.utils.dooo.doo.dooo() {
                    public void This(iff var1x) {
                        float var2x = 0.0F;
                        if (var1x != null) {
                            var2x = var1x.darkness();
                        }

                        VirtualVideo.Size var3 = new VirtualVideo.Size(0, 0);
                        var3.set(var1.getPreviewMaxWH(), 0);
                        VirtualVideo.getMediaObjectOutSize(VirtualVideo.this.yet, var2x, var3);
                        var2.onPreivewSize(var3);
                    }
                })) {
                    var3 = new VirtualVideo.Size(0, 0);
                    var3.set(var1.getPreviewMaxWH(), 0);
                    getMediaObjectOutSize(VirtualVideo.this.yet, 0.0F, var3);
                    var2.onPreivewSize(var3);
                }
            } else {
                var3 = new VirtualVideo.Size(0, 0);
                var3.set(var1.getPreviewMaxWH(), 0);
                getMediaObjectOutSize(VirtualVideo.this.yet, 0.0F, var3);
                var2.onPreivewSize(var3);
            }

        } else {
            throw new InvalidArgumentException("asyncGetPreviewSize, param is null");
        }
    }

    private void This(String var1, VideoConfig var2, final ExportListener var3) {
        boolean var4 = false;
        if (var2.getAspectRatio() == 0.0F) {
            var4 = var2.isCalcSquareSize();
        }

        VirtualVideo.this.name.set(var2.getVideoWidth(), var2.getVideoHeight());
        VirtualVideo.this.Romeo.setAudioNsLevel(VirtualVideo.this.we);
        VirtualVideo.this.This(VirtualVideo.this.Romeo, var2.getAspectRatio(), var4, var2.isEnableHWEncoder());
        var2.setVideoSize(VirtualVideo.this.name.getWidth(), VirtualVideo.this.name.getHeight());
        if (VirtualVideo.this.s != null) {
            constt.This(VirtualVideo.this.s.getView(), VirtualVideo.this.s.getPath());
            Watermark var5 = new Watermark(VirtualVideo.this.s.getPath());
            var5.setShowRect(VirtualVideo.this.s.getShowRect());
            VirtualVideo.this.This(var5, VirtualVideo.this.Romeo);
        } else if (VirtualVideo.this.t != null) {
            VirtualVideo.this.This(VirtualVideo.this.t, VirtualVideo.this.Romeo);
        }

        if (VirtualVideo.this.Hamlet != null) {
            VirtualVideo.this.This((com.rd.xpk.editor.doo) VirtualVideo.this.Romeo);
        }

        tryy var8 = var2.getVideoConfiguration();
        var8.setBackgroundColor(var2.getBackgroundColor());
        if (!TextUtils.isEmpty(var1)) {
            File var6 = new File(var1);
            File var7 = var6.getParentFile();
            if (null != var7 && !var7.exists()) {
                var7.mkdirs();
            }

            MediaObject var9 = com.rd.vecore.utils.dooo.tryy.This(var2.getAspectRatio(), var2.getVideoWidth(), VirtualVideo.this.ii, VirtualVideo.this.smell, VirtualVideo.this.From, VirtualVideo.this.s, VirtualVideo.this.Hamlet, VirtualVideo.this.yet, VirtualVideo.this.II, VirtualVideo.this.there, VirtualVideo.this.is, VirtualVideo.this.method, VirtualVideo.this.in, VirtualVideo.this.mine, VirtualVideo.this.Tempest, VirtualVideo.this.rose);
            //LogUtil.i(thing, "doExport :" + var1 + ">> " + var9);
            if (null != var9 && var9.getMediaPath().startsWith("/")) {
                var3.onExportStart();
                FileUtils.AsyncCopyFile(new File(var9.getMediaPath()), new File(var1), new IExport2() {
                    public boolean onProgress(int var1, int var2) {
                        if (var1 < var2) {
                            if (!var3.onExporting(var1, var2)) {
                                VirtualVideo.this.of();
                                var3.onExportEnd(VirtualVideo.RESULT_EXPORT_CANCEL);
                                return true;
                            }

                            if (!RdAuth.exportEnable()) {
                                VirtualVideo.this.of();
                                android.util.Log.e(VirtualVideo.thing, "onProgress: executeEx:" + RdAuth.exportFailedMsg());
                                var3.onExportEnd(-2002);
                                return true;
                            }
                        } else {
                            VirtualVideo.this.of();
                            var3.onExportEnd(VirtualVideo.RESULT_SUCCESS);
                        }

                        return false;
                    }

                    public void onError() {
                        VirtualVideo.this.of();
                        var3.onExportEnd(VirtualVideo.RESULT_EXPORT_CANCEL);
                    }
                });
            } else {
                VirtualVideo.this.This(var1, var2, var8, var3);
            }

        } else {
            throw new IllegalArgumentException("Export filepath is null.");
        }
    }

    private void This(String var1, VideoConfig var2, tryy var3, final ExportListener var4) {
        int var5 = VirtualVideo.this.Romeo.save(var1, var2.getVideoDescription(), var3, var2.getAudioConfiguration(), false, new neww() {
            private boolean of;

            public void onSaveStart(EnhanceVideoEditor var1) {
                var4.onExportStart();
            }

            public void onSaving(EnhanceVideoEditor var1, int var2, int var3) {
                if (!this.of) {
                    if (!var4.onExporting(var2, var3)) {
                        this.of = true;
                        VirtualVideo.this.Romeo.cancelSave();
                    }

                    if (!RdAuth.exportEnable()) {
                        this.of = true;
                        VirtualVideo.this.Romeo.cancelSave();
                    }

                }
            }

            public void onSavePost(EnhanceVideoEditor var1, int var2) {
                VirtualVideo.this.of();
                if (RdAuth.exportEnable()) {
                    var4.onExportEnd(var2);
                } else {
                    android.util.Log.e(VirtualVideo.thing, "onSavePost: " + RdAuth.exportFailedMsg());
                    var4.onExportEnd(-2002);
                }

            }
        });
        if (var5 < RESULT_SUCCESS) {
            var4.onExportEnd(var5);
        }

    }

    private void of() {
        if (null != VirtualVideo.this.Romeo) {
            VirtualVideo.this.Romeo.release();
            VirtualVideo.this.Romeo = null;
        }

    }

    /**
     * @deprecated
     */
    @Deprecated
    public void save(Context var1, String var2, VideoConfig var3, ExportListener var4) {
        VirtualVideo.this.export(var1, var2, var3, var4);
    }

    /**
     * @deprecated
     */
    @Deprecated
    public void cancelSave() {
        VirtualVideo.this.cancelExport();
    }

    public VirtualVideo cancelExport() {
        if (VirtualVideo.this.Romeo != null) {
            VirtualVideo.this.Romeo.cancelSave();
        }

        return VirtualVideo.this;
    }

    private void This(Watermark var1, EnhanceVideoEditor var2) {
        if (var1.getPath() != null && !TextUtils.isEmpty(var1.getPath()) && FileUtils.isExist(var2.getContext(), var1.getPath())) {
            tryy var3 = new tryy();
            int var4 = 0;
            int var5 = 0;
            String var6 = var1.getPath();
            if (var6.startsWith("asset")) {
                var6 = var6.replaceFirst("assets://", "");
                var6 = var6.replaceFirst("asset://", "");

                try {
                    InputStream var7 = var2.getContext().getAssets().open(var6);
                    Bitmap var8 = BitmapFactory.decodeStream(var7);
                    if (var8 != null) {
                        var4 = var8.getWidth();
                        var5 = var8.getHeight();
                    }
                } catch (IOException var13) {
                    var13.printStackTrace();
                }
            } else {
                EnhanceVideoEditor.getMediaInfo(var1.getPath(), var3, (com.rd.xpk.editor.modal.doo) null);
                var4 = var3.getVideoWidth();
                var5 = var3.getVideoHeight();
            }

            RectF var14 = var1.getShowRect();
            SEO var15 = new SEO(var1.getPath(), var4, var5);
            Rect var9 = new Rect();
            int var10 = 0;
            int var11 = 0;
            if (var1.isUseLayoutRect()) {
                float var12 = (float) var4 / (float) var5;
                if (var14 != null) {
                    var10 = (int) ((float) VirtualVideo.this.name.width * var14.left);
                    var11 = (int) ((float) VirtualVideo.this.name.height * var14.top);
                    if (var14.width() == 0.0F) {
                        var5 = (int) ((float) VirtualVideo.this.name.height * var14.height());
                        var4 = (int) ((float) var5 * var12);
                        var10 = (int) ((float) (VirtualVideo.this.name.width - var4) * var14.left);
                    } else if (var14.height() == 0.0F) {
                        var4 = (int) ((float) VirtualVideo.this.name.width * var14.width());
                        var5 = (int) ((float) var4 / var12);
                        var11 = (int) ((float) (VirtualVideo.this.name.height - var5) * var14.top);
                    } else {
                        var4 = (int) ((float) VirtualVideo.this.name.width * var14.width());
                        var5 = (int) ((float) VirtualVideo.this.name.height * var14.height());
                    }
                }

                var9.set(var10, var11, var10 + var4, var11 + var5);
                var15.setLayoutMode(0);
            } else if (var1.getShowMode() == Watermark.MODE_DEFAULT) {
                if (var14 != null) {
                    if (var14.right > 0.0F) {
                        var4 = (int) ((float) var4 * var14.right);
                    }

                    if (var14.bottom > 0.0F) {
                        var5 = (int) ((float) var5 * var14.bottom);
                    }

                    var10 = (int) ((float) (VirtualVideo.this.name.width - var4) * var14.left);
                    var11 = (int) ((float) (VirtualVideo.this.name.height - var5) * var14.top);
                }

                var9.set(var10, var11, var10 + var4, var11 + var5);
                var15.setLayoutMode(0);
            } else {
                if (var14 != null) {
                    var10 = (int) ((float) VirtualVideo.this.name.width * var14.left);
                    var11 = (int) ((float) VirtualVideo.this.name.height * var14.top);
                }

                var9.set(var10, var11, (int) ((float) VirtualVideo.this.name.width * var14.right), (int) ((float) VirtualVideo.this.name.height * var14.bottom));
                if (var1.getShowMode() == Watermark.MODE_CUSTOM_RECT_NONE) {
                    var15.setLayoutMode(0);
                } else if (var1.getShowMode() == Watermark.MODE_CUSTOM_RECT_EXPANDING) {
                    var15.setLayoutMode(2);
                } else {
                    var15.setLayoutMode(1);
                }
            }

            var15.setShowRectangle(var9, var9, var4, var5);
            var15.setAnimationType(com.rd.xpk.editor.modal.M.iff.MO_ANIMATION_TYPE_STATIC);
            var15.setTimelineRange((int) (var1.getStartTime() * 1000.0F), (int) (Math.max(var1.getEndTime(), VirtualVideo.this.getDuration()) * 1000.0F));
            var2.addDataSource(var15);
        }
    }

    private void This(com.rd.xpk.editor.doo var1) {
        if (VirtualVideo.this.Hamlet.getPath() != null) {
            ImageObject var2 = (ImageObject) EnhanceVideoEditor.createMediaObject(VirtualVideo.this.Hamlet.getPath());
            if (var2 != null) {
                try {
                    AnimationEffects var3 = new AnimationEffects(65548, -((int) ((VirtualVideo.this.Hamlet.getFadeDuration() + VirtualVideo.this.Hamlet.getTrailerDuration()) * 1000.0F)), 0);
                    var3.setFadeInOut((int) (VirtualVideo.this.Hamlet.getFadeDuration() * 1000.0F), 0);
                    var1.addDataSource(var3);
                    var3 = new AnimationEffects(65547, -((int) (VirtualVideo.this.Hamlet.getTrailerDuration() * 1000.0F)), 0);
                    var1.addDataSource(var3);
                } catch (Exception var4) {
                    var4.printStackTrace();
                }

                SEO var5 = new SEO(VirtualVideo.this.Hamlet.getPath(), var2.getWidth(), var2.getHeight());
                var5.setAnimationType(com.rd.xpk.editor.modal.M.iff.MO_ANIMATION_TYPE_STATIC);
                var5.setTimelineRange(-((int) (VirtualVideo.this.Hamlet.getTrailerDuration() * 1000.0F)), 0);
                var5.setBlendOneMode(true);
                var5.setLayoutMode(1);
                var5.setFadeInOut((int) (VirtualVideo.this.Hamlet.getFadeDuration() * 1000.0F), 0);
                var1.addDataSource(var5);
                var2.recycle();
                var2 = null;
            }
        }

    }

    public synchronized void reset() {
        VirtualVideo.this.That = 0.0F;
        VirtualVideo.this.a = false;
        VirtualVideo.this.What = false;
        VirtualVideo.this.ii = 0;
        VirtualVideo.this.in.clear();
        Iterator var1 = VirtualVideo.this.I.iterator();

        while (var1.hasNext()) {
            VideoObject var2 = (VideoObject) var1.next();
            var2.recycle();
        }

        VirtualVideo.this.I.clear();
        var1 = VirtualVideo.this.of.iterator();

        AudioObject var6;
        while (var1.hasNext()) {
            var6 = (AudioObject) var1.next();
            var6.recycle();
        }

        VirtualVideo.this.of.clear();
        var1 = VirtualVideo.this.darkness.iterator();

        while (var1.hasNext()) {
            var6 = (AudioObject) var1.next();
            var6.recycle();
        }

        VirtualVideo.this.darkness.clear();
        var1 = VirtualVideo.this.mine.iterator();

        AnimationEffects var7;
        while (var1.hasNext()) {
            var7 = (AnimationEffects) var1.next();
            var7.recycle();
        }

        VirtualVideo.this.mine.clear();
        var1 = VirtualVideo.this.acknowledge.iterator();

        while (var1.hasNext()) {
            var7 = (AnimationEffects) var1.next();
            var7.recycle();
        }

        VirtualVideo.this.acknowledge.clear();
        VirtualVideo.this.Tempest.clear();
        VirtualVideo.this.The.clear();
        var1 = VirtualVideo.this.From.iterator();

        while (var1.hasNext()) {
            Music var10 = (Music) var1.next();
            var10.This((AudioObject) null);
        }

        VirtualVideo.this.From.clear();
        VirtualVideo.this.clearEffects();
        var1 = VirtualVideo.this.thiss.iterator();

        while (var1.hasNext()) {
            M var12 = (M) var1.next();
            var12.recycle();
        }

        VirtualVideo.this.thiss.clear();
        int var8 = VirtualVideo.this.yet.size();

        for (int var14 = 0; var14 < var8; ++var14) {
            List var3 = ((Scene) VirtualVideo.this.yet.get(var14)).getAllMedia();
            if (null != var3) {
                int var4 = var3.size();

                for (int var5 = 0; var5 < var4; ++var5) {
                    ((MediaObject) var3.get(var5)).cleanBindedImageObjectInternal();
                }
            }
        }

        VirtualVideo.this.yet.clear();
        VirtualVideo.this.there.clear();
        Iterator var15 = VirtualVideo.this.method.iterator();

        while (var15.hasNext()) {
            CaptionObject var9 = (CaptionObject) var15.next();
            var9.bindInternalObject((Object) null);
        }

        VirtualVideo.this.method.clear();
        var15 = VirtualVideo.this.Though.iterator();

        while (var15.hasNext()) {
            SEO var11 = (SEO) var15.next();
            var11.recycle();
        }

        VirtualVideo.this.Though.clear();
        var15 = VirtualVideo.this.is.iterator();

        while (var15.hasNext()) {
            CaptionLiteObject var13 = (CaptionLiteObject) var15.next();
            var13.bindInternalObject((Object) null);
        }

        VirtualVideo.this.is.clear();
        if (VirtualVideo.this.madness != null) {
            VirtualVideo.this.madness.clear();
            VirtualVideo.this.madness = null;
        }

        if (VirtualVideo.this.Romeo != null) {
            VirtualVideo.this.Romeo.release();
            VirtualVideo.this.Romeo = null;
        }

        if (VirtualVideo.this.as != null) {
            VirtualVideo.this.as.release();
            VirtualVideo.this.as = null;
        }

        VirtualVideo.this.would.clear();
        VirtualVideo.this.By.clear();
        VirtualVideo.this.other = true;
        VirtualVideo.this.clearAEFragments();
        if (VirtualVideo.this.any != null) {
            VirtualVideo.this.any.recycle();
            VirtualVideo.this.any = null;
        }

        VirtualVideo.this.and = null;
        System.gc();
    }

    /**
     * @deprecated
     */
    @Deprecated
    public void setVideoAnimation(boolean var1) {
        VirtualVideo.this.call.This(var1);
    }

    public void setIsZishuo(boolean var1) {
        VirtualVideo.this.call.thing(var1);
    }

    public synchronized void build(final VirtualVideoView var1) throws InvalidStateException {
        if (var1 != null) {
            if (!RdVECore.isInitialized()) {
                //LogUtil.e("RdVECore  not be initialized.................");
                var1.This(-10, 0, "RdVECore  not be initialized");
            } else {
                if (VirtualVideo.this.call.This(var1.getContext(), VirtualVideo.this.ii, VirtualVideo.this.yet, new com.rd.vecore.utils.dooo.doo.dooo() {
                    public void This(iff var1x) {
                        if (var1x != null) {
                            var1.setPreviewAspectRatio(var1x.darkness());
                            var1x.setUseAllScene(true);
                            VirtualVideo.this.This(var1x, 0.0F, 0.0F, true);
                        }

                        try {
                            VirtualVideo.this.This(var1);
                        } catch (InvalidStateException var3) {
                            var1.This(-11, 0, var3.getMessage());
                        }

                    }
                })) {
                    VirtualVideo.this.This(var1);
                }

            }
        }
    }

    void This() {
        if (null != VirtualVideo.this.call) {
            VirtualVideo.this.call.This(VirtualVideo.this.rose);
        }

    }

    private void This(VirtualVideoView var1) throws InvalidStateException {
        if (var1.getVirtualVideo() != VirtualVideo.this) {
            var1.reset();
        }

        VirtualVideo.this.name.set(var1.getPreviewMaxWH(), 0);
        VirtualVideo.this.That = var1.getPreviewAspectRatio();
        getMediaObjectOutSize(VirtualVideo.this.yet, VirtualVideo.this.That, VirtualVideo.this.name);
        Object var2 = null;
        Object var3 = new ArrayList();
        Object var4 = new ArrayList();
        if (!VirtualVideo.this.darkness()) {
            var3 = VirtualVideo.this.This(var1.getContext(), false);
            VirtualVideo.this.be.addAll((Collection) var3);
            var4 = VirtualVideo.this.Tempest();
        }

        VirtualVideo.this.This(var1.getContext(), (List) var3, false);
        VirtualVideo.this.I();
        VirtualVideo.this.This((Context) var1.getContext(), (List) var3);
        List var5 = VirtualVideo.this.thing(VirtualVideo.this.The);
        if (var5.size() > 0) {
            VirtualVideo.this.acknowledge.addAll(var5);
        }

        var5 = VirtualVideo.this.thing(VirtualVideo.this.Tempest);
        if (var5.size() > 0) {
            VirtualVideo.this.mine.addAll(var5);
        }

        Iterator var6 = ((List) var3).iterator();

        VisualM var7;
        while (var6.hasNext()) {
            var7 = (VisualM) var6.next();
            var1.This(var7);
        }

        VirtualVideo.this.Though.clear();
        VirtualVideo.this.Though.addAll(VirtualVideo.this.From());
        SEO var8;
        if (VirtualVideo.this.other) {
            VirtualVideo.this.thing(var1);
            var6 = VirtualVideo.this.Though.iterator();

            while (var6.hasNext()) {
                var8 = (SEO) var6.next();
                if (var8.getTimelineFrom() < var8.getTimelineTo()) {
                    var1.This(var8);
                }
            }
        } else {
            var6 = VirtualVideo.this.Though.iterator();

            while (var6.hasNext()) {
                var8 = (SEO) var6.next();
                if (var8.getTimelineFrom() < var8.getTimelineTo()) {
                    var1.This(var8);
                }
            }

            VirtualVideo.this.thing(var1);
        }

        var6 = VirtualVideo.this.The().iterator();

        while (var6.hasNext()) {
            var7 = (VisualM) var6.next();
            var1.This(var7);
        }

        int var9;
        AudioObject var10;
        for (var9 = 0; var9 < VirtualVideo.this.of.size(); ++var9) {
            var10 = (AudioObject) VirtualVideo.this.of.get(var9);
            var1.This(var10);
        }

        for (var9 = 0; var9 < VirtualVideo.this.darkness.size(); ++var9) {
            var10 = (AudioObject) VirtualVideo.this.darkness.get(var9);
            var1.This(var10);
        }

        var6 = VirtualVideo.this.acknowledge.iterator();

        AnimationEffects var11;
        while (var6.hasNext()) {
            var11 = (AnimationEffects) var6.next();
            var1.This(var11);
        }

        var6 = VirtualVideo.this.mine.iterator();

        while (var6.hasNext()) {
            var11 = (AnimationEffects) var6.next();
            var1.This(var11);
        }

        var6 = ((List) var4).iterator();

        while (var6.hasNext()) {
            T var12 = (T) var6.next();
            var1.This(var12);
        }

        var1.This(VirtualVideo.this.name.max(), var1.getPreviewAspectRatio(), false);
        if (VirtualVideo.this.Hamlet != null) {
            VirtualVideo.this.This((com.rd.xpk.editor.doo) var1.This());
        }

        var1.setAudioNsLevel(VirtualVideo.this.we);
        var1.thing();
        var1.seekTo(0.0F);
        var1.This(VirtualVideo.this);
        VirtualVideo.this.a = true;
    }

    private boolean darkness() {
        Iterator var1 = VirtualVideo.this.rose.iterator();

        com.rd.vecore.models.dooo.doo var2;
        do {
            if (!var1.hasNext()) {
                return false;
            }

            var2 = (com.rd.vecore.models.dooo.doo) var1.next();
        } while (!var2.This.isUseAllScene());

        return true;
    }

    private void This(Context var1, List<VisualM> var2, boolean var3) {
        ArrayList var4 = new ArrayList();
        Iterator var5 = VirtualVideo.this.By.iterator();

        while (true) {
            MediaObject var6;
            Object var7;
            while (true) {
                if (!var5.hasNext()) {
                    var2.addAll(0, var4);
                    return;
                }

                var6 = (MediaObject) var5.next();
                if (var6.getMediaType() == MediaType.MEDIA_IMAGE_TYPE) {
                    var7 = new ImageObject(var6.getMediaPath(), (int) (var6.getIntrinsicDuration() * 1000.0F), var6.getWidthInternal(), var6.getHeightInternal());
                    break;
                }

                if (var6.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                    var7 = new VideoObject(var6.getMediaPath(), (int) (var6.getIntrinsicDuration() * 1000.0F), var6.getWidthInternal(), var6.getHeightInternal(), var6.isHasAudio());
                    break;
                }
            }

            com.rd.vecore.utils.dooo.iff.This(var1, (ImageObject) var7, var6, var3, new Rect(0, 0, VirtualVideo.this.name.width, VirtualVideo.this.name.height), false);
            if (var6.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                VideoObject var8 = (VideoObject) var7;
                var8.setMixFactor(var6.getMixFactor());
                var8.setSpeed(var6.getSpeed());
                var8.enableForceSW(var6.isForceSWDecoder());
                var8.setAudioType(var6.isIndependentMixFactor() ? 2 : 0);
            }

            var4.add(var7);
        }
    }

    private void This(Context var1, List<VisualM> var2) {
        float var3 = 3.4028235E38F;
        float var4 = 1.4E-45F;
        final ArrayList var5 = new ArrayList();
        VirtualVideo.this.call.This(var1, VirtualVideo.this.rose);
        Iterator var6 = VirtualVideo.this.rose.iterator();

        while (var6.hasNext()) {
            com.rd.vecore.models.dooo.doo var7 = (com.rd.vecore.models.dooo.doo) var6.next();
            var3 = Math.min(var3, var7.getStartTime());
            var4 = Math.max(var4, var7.getEndTime());
            var5.add(var7);
            var2.addAll(var7.thing());
            VirtualVideo.this.of.addAll(var7.of());
        }

        if (var5.size() > 0) {
            final float var8 = var4 - var3;
            VirtualVideo.this.any = new CustomDrawM((int) (var8 * 1000.0F)) {
                public void draw(Canvas var1, float var2) {
                    float var3 = var2 * var8;
                    Iterator var4 = var5.iterator();

                    while (var4.hasNext()) {
                        forr var5x = (forr) var4.next();
                        if (var3 >= var5x.getStartTime() && var3 < var5x.getEndTime()) {
                            float var6 = (var3 - var5x.getStartTime()) / var5x.From();
                            var5x.This(var1, var6);
                        }
                    }

                }
            };
            VirtualVideo.this.any.setTimelineRange(0, (int) (var8 * 1000.0F));

            for (int var9 = 0; var9 < VirtualVideo.this.would.size(); ++var9) {
                VirtualVideo.this.any.addFilterType(((VisualFilterConfig) VirtualVideo.this.would.get(var9)).getId(), ((VisualFilterConfig) VirtualVideo.this.would.get(var9)).build(), var9 == 0);
            }

            VirtualVideo.this.any.addFilterTypeFinished();
            var2.add(VirtualVideo.this.any);
        }

    }

    private void I() {
        float var1 = 3.4028235E38F;
        float var2 = 1.4E-45F;
        int var3 = VirtualVideo.this.yet.size();
        int var4 = 0;

        for (int var5 = 0; var5 < var3; ++var5) {
            Scene var6 = (Scene) VirtualVideo.this.yet.get(var5);
            List var7 = var6.getAllAEFragmentList();
            if (null != var7) {
                int var8 = Math.min(1, var7.size());

                for (int var9 = 0; var9 < var8; ++var9) {
                    com.rd.vecore.models.dooo.doo var10 = (com.rd.vecore.models.dooo.doo) var7.get(var9);
                    com.rd.vecore.models.dooo.doo var11 = new com.rd.vecore.models.dooo.doo((iff) var10.This(), (float) var4 + var10.getStartTime(), var10.From(), false);
                    VirtualVideo.this.rose.add(var11);
                }
            }

            var4 = (int) ((float) var4 + var6.getDuration());
        }

    }

    private synchronized void This(EnhanceVideoEditor var1, float var2, boolean var3, boolean var4) {
        getMediaObjectOutSize(VirtualVideo.this.yet, var2, VirtualVideo.this.name, var4, var3);
        Object var5 = null;
        Object var6 = new ArrayList();
        Object var7 = new ArrayList();
        if (!VirtualVideo.this.darkness()) {
            var6 = VirtualVideo.this.This(var1.getContext(), true);
            VirtualVideo.this.be.addAll((Collection) var6);
            var7 = VirtualVideo.this.Tempest();
        }

        VirtualVideo.this.This(var1.getContext(), (List) var6, true);
        VirtualVideo.this.I();
        VirtualVideo.this.This((Context) var1.getContext(), (List) var6);
        List var8 = VirtualVideo.this.thing(VirtualVideo.this.The);
        if (var8.size() > 0) {
            VirtualVideo.this.acknowledge.addAll(var8);
        }

        var8 = VirtualVideo.this.thing(VirtualVideo.this.Tempest);
        if (var8.size() > 0) {
            VirtualVideo.this.mine.addAll(var8);
        }

        Iterator var9 = ((List) var6).iterator();

        VisualM var10;
        while (var9.hasNext()) {
            var10 = (VisualM) var9.next();
            var1.addDataSource(var10);
        }

        int var11;
        AudioObject var12;
        for (var11 = 0; var11 < VirtualVideo.this.of.size(); ++var11) {
            var12 = (AudioObject) VirtualVideo.this.of.get(var11);
            var1.addDataSource(var12);
        }

        for (var11 = 0; var11 < VirtualVideo.this.darkness.size(); ++var11) {
            var12 = (AudioObject) VirtualVideo.this.darkness.get(var11);
            var1.addDataSource(var12);
        }

        VirtualVideo.this.Though.clear();
        VirtualVideo.this.Though.addAll(VirtualVideo.this.From());
        SEO var13;
        if (VirtualVideo.this.other) {
            VirtualVideo.this.thing((com.rd.xpk.editor.doo) var1);
            var9 = VirtualVideo.this.Though.iterator();

            while (var9.hasNext()) {
                var13 = (SEO) var9.next();
                var1.addDataSource(var13);
            }
        } else {
            var9 = VirtualVideo.this.Though.iterator();

            while (var9.hasNext()) {
                var13 = (SEO) var9.next();
                var1.addDataSource(var13);
            }

            VirtualVideo.this.thing((com.rd.xpk.editor.doo) var1);
        }

        var9 = VirtualVideo.this.The().iterator();

        while (var9.hasNext()) {
            var10 = (VisualM) var9.next();
            var1.addDataSource(var10);
        }

        var9 = VirtualVideo.this.acknowledge.iterator();

        AnimationEffects var14;
        while (var9.hasNext()) {
            var14 = (AnimationEffects) var9.next();
            var1.addDataSource(var14);
        }

        var9 = VirtualVideo.this.mine.iterator();

        while (var9.hasNext()) {
            var14 = (AnimationEffects) var9.next();
            var1.addDataSource(var14);
        }

        var9 = ((List) var7).iterator();

        while (var9.hasNext()) {
            T var15 = (T) var9.next();
            var1.addDataSource(var15);
        }

    }

    private void thing(com.rd.xpk.editor.doo var1) {
        VirtualVideo.this.This((com.rd.xpk.editor.doo) var1, (VirtualVideoView) null);
    }

    private void thing(VirtualVideoView var1) {
        VirtualVideo.this.This((com.rd.xpk.editor.doo) null, (VirtualVideoView) var1);
    }

    private void This(com.rd.xpk.editor.doo var1, VirtualVideoView var2) {
        com.rd.vecore.models.ifff.neww var3;
        if (VirtualVideo.this.ii == 0) {
            var3 = new com.rd.vecore.models.ifff.neww();
            com.rd.vecore.models.ifff.doo.This().This(var3, VirtualVideo.this.in);
        } else {
            var3 = RdVECore.getCurrentMV(VirtualVideo.this.ii);
        }

        if (null != var3) {
            VirtualVideo.this.madness = var3.This(true, VirtualVideo.this.What);
            if (null != VirtualVideo.this.madness) {
                Iterator var4;
                M var5;
                if (var1 != null) {
                    var4 = VirtualVideo.this.madness.iterator();

                    while (var4.hasNext()) {
                        var5 = (M) var4.next();
                        var1.addDataSource(var5);
                    }
                } else if (var2 != null) {
                    var4 = VirtualVideo.this.madness.iterator();

                    while (var4.hasNext()) {
                        var5 = (M) var4.next();
                        var2.This(var5);
                    }
                }

                VirtualVideo.this.acknowledge();
            }

            List var8 = RdVECore.This(var3, VirtualVideo.this.What);
            if (null != var8) {
                float var9 = VirtualVideo.this.getDuration();
                Iterator var6 = var8.iterator();

                while (var6.hasNext()) {
                    M var7 = (M) var6.next();
                    if (var9 > 0.0F && var7.getTimelineFrom() == var7.getTimelineTo() && var7.getTimelineTo() == 0) {
                        var7.setTimelineRange(0, (int) (var9 * 1000.0F));
                    }

                    if (null != var1) {
                        var1.addDataSource(var7);
                    } else if (null != var2) {
                        var2.This(var7);
                    }
                }
            }
        }

    }

    private void acknowledge() {
        if (VirtualVideo.this.word && VirtualVideo.this.madness != null && VirtualVideo.this.madness.size() > 0) {
            Iterator var1 = VirtualVideo.this.madness.iterator();

            while (true) {
                M var2;
                do {
                    if (!var1.hasNext()) {
                        return;
                    }

                    var2 = (M) var1.next();
                } while (!(var2 instanceof VisualM));

                VisualM var3 = (VisualM) var2;

                for (int var4 = 0; var4 < VirtualVideo.this.would.size(); ++var4) {
                    var3.addFilterType(((VisualFilterConfig) VirtualVideo.this.would.get(var4)).getId(), ((VisualFilterConfig) VirtualVideo.this.would.get(var4)).build(), var4 == 0);
                }

                var3.addFilterTypeFinished();
            }
        }
    }

    private void mine() {
        if (VirtualVideo.this.any != null) {
            for (int var1 = 0; var1 < VirtualVideo.this.would.size(); ++var1) {
                VirtualVideo.this.any.addFilterType(((VisualFilterConfig) VirtualVideo.this.would.get(var1)).getId(), ((VisualFilterConfig) VirtualVideo.this.would.get(var1)).build(), var1 == 0);
            }

            VirtualVideo.this.any.addFilterTypeFinished();
        }

    }

    public synchronized void updateMusic(VirtualVideoView var1) {
        var1.This((AudioObject) null, true);

        int var2;
        AudioObject var3;
        for (var2 = 0; var2 < VirtualVideo.this.of.size(); ++var2) {
            var3 = (AudioObject) VirtualVideo.this.of.get(var2);
            var1.This(var3, false);
        }

        for (var2 = 0; var2 < VirtualVideo.this.darkness.size(); ++var2) {
            var3 = (AudioObject) VirtualVideo.this.darkness.get(var2);
            var1.This(var3, false);
        }

    }

    public void updateEffects(VirtualVideoView var1) {
        Iterator var2 = VirtualVideo.this.mine.iterator();

        while (var2.hasNext()) {
            AnimationEffects var3 = (AnimationEffects) var2.next();
            var1.This(var3, (M) null);
            var3.recycle();
        }

        VirtualVideo.this.mine.clear();
        List var5 = VirtualVideo.this.thing(VirtualVideo.this.Tempest);
        if (var5.size() > 0) {
            VirtualVideo.this.mine.addAll(var5);
            Iterator var6 = var5.iterator();

            while (var6.hasNext()) {
                AnimationEffects var4 = (AnimationEffects) var6.next();
                var1.This((M) null, var4);
            }
        }

    }

    public void updateEffects(VirtualVideoView var1, MediaObject var2) {
        List var3 = var2.getInternalObj().This();
        if (null != var3) {
            Iterator var4 = var3.iterator();

            while (var4.hasNext()) {
                AnimationEffects var5 = (AnimationEffects) var4.next();
                var1.This(var5, (M) null);
                var5.recycle();
                if (VirtualVideo.this.acknowledge.contains(var5)) {
                    VirtualVideo.this.acknowledge.remove(var5);
                }
            }

            var2.getInternalObj().This((List) null);
        }

        List var7 = VirtualVideo.this.thing(var2.getInternalObj().of());
        if (var7.size() > 0) {
            var2.getInternalObj().This(var7);
            VirtualVideo.this.acknowledge.addAll(var7);
        }

        Iterator var8 = var7.iterator();

        while (var8.hasNext()) {
            AnimationEffects var6 = (AnimationEffects) var8.next();
            var1.This((M) null, var6);
        }

    }

    public void deleteCaption(VirtualVideoView var1, CaptionObject var2) {
        if (null != var2 && null != var1) {
            if (VirtualVideo.this.method.contains(var2)) {
                VirtualVideo.this.method.remove(var2);
            }

            VirtualVideo.this.This(var1, var2);
        }

    }

    private void This(VirtualVideoView var1, CaptionLiteObject var2) {
        Object var3 = var2.getBindInternalObject();
        if (null != var3 && var3 instanceof SEO) {
            SEO var4 = (SEO) var3;
            if (VirtualVideo.this.Though.remove(var4) && var4.getTimelineFrom() < var4.getTimelineTo()) {
                var1.This(var4, (M) null, false);
            }
        }

    }

    public void deleteSubtitleObject(VirtualVideoView var1, CaptionLiteObject var2) {
        if (null != var2 && null != var1) {
            if (VirtualVideo.this.there.contains(var2)) {
                VirtualVideo.this.there.remove(var2);
            }

            VirtualVideo.this.This(var1, var2);
        }

    }

    public void updateSubtitleObject(VirtualVideoView var1, CaptionLiteObject var2) {
        if (null != var2 && null != var1) {
            if (!VirtualVideo.this.there.contains(var2)) {
                VirtualVideo.this.there.add(var2);
            }

            VirtualVideo.this.This(var1, var2);
            SEO var3 = com.rd.vecore.utils.dooo.intt.This(var2, VirtualVideo.this.name);
            if (null != var3) {
                VirtualVideo.this.Though.add(var3);
                var2.bindInternalObject(var3);
                if (var3.getTimelineFrom() < var3.getTimelineTo()) {
                    var1.This((M) null, var3, false);
                }
            }
        }

    }

    private void This(VirtualVideoView var1, CaptionObject var2) {
        Object var3 = var2.getBindInternalObject();
        if (null != var3) {
            var2.bindInternalObject((Object) null);
            HashMap var4 = (HashMap) var3;
            Set var5 = var4.entrySet();
            Iterator var6 = var5.iterator();

            while (true) {
                Entry var7;
                do {
                    if (!var6.hasNext()) {
                        var4.clear();
                        return;
                    }

                    var7 = (Entry) var6.next();
                } while (null == var7);

                Iterator var8 = ((ArrayList) var7.getValue()).iterator();

                while (var8.hasNext()) {
                    SEO var9 = (SEO) var8.next();
                    if (null != var9) {
                        if (VirtualVideo.this.Though.remove(var9)) {
                            var1.This(var9, (M) null, false);
                        }

                        var9.recycle();
                    }
                }

                ((ArrayList) var7.getValue()).clear();
            }
        }
    }

    public void updateCaption(VirtualVideoView var1, CaptionObject var2) {
        if (null != var2 && null != var1) {
            if (!VirtualVideo.this.method.contains(var2)) {
                VirtualVideo.this.method.add(var2);
            }

            VirtualVideo.this.This(var1, var2);
            LinkedHashMap var3 = new LinkedHashMap();
            ArrayList var4 = var2.getList();
            VirtualVideo.this.which.This(VirtualVideo.this.name);
            Iterator var5 = var4.iterator();

            while (var5.hasNext()) {
                CaptionLiteObject var6 = (CaptionLiteObject) var5.next();
                ArrayList var7 = VirtualVideo.this.which.This(var6);
                var3.put(var6.getPath(), var7);
                VirtualVideo.this.Though.addAll(var7);
            }

            var2.bindInternalObject(var3);
            Set var10 = var3.entrySet();
            Iterator var11 = var10.iterator();

            while (true) {
                Entry var12;
                do {
                    if (!var11.hasNext()) {
                        return;
                    }

                    var12 = (Entry) var11.next();
                } while (null == var12);

                Iterator var8 = ((ArrayList) var12.getValue()).iterator();

                while (var8.hasNext()) {
                    SEO var9 = (SEO) var8.next();
                    if (null != var9 && var9.getTimelineFrom() < var9.getTimelineTo()) {
                        var1.This((M) null, var9, false);
                    }
                }
            }
        }
    }

    public boolean setAudioNsLevel(int var1) {
        if (var1 >= 0 && var1 <= 3) {
            VirtualVideo.this.we = var1;
            return true;
        } else {
            return false;
        }
    }

    public int getAudioNsLevel() {
        return VirtualVideo.this.we;
    }

    public VirtualVideo setMusicFilter(String var1, MusicFilterType var2) {
        if (!TextUtils.isEmpty(var1)) {
            var2 = var2 == null ? MusicFilterType.MUSIC_FILTER_NORMAL : var2;

            int var3;
            for (var3 = 0; var3 < VirtualVideo.this.I.size(); ++var3) {
                VideoObject var4 = (VideoObject) VirtualVideo.this.I.get(var3);
                if (var1.equals(var4.getMediaFilePath())) {
                    var4.setAudioFilterType(var2.ordinal());
                }
            }

            for (var3 = 0; var3 < VirtualVideo.this.of.size(); ++var3) {
                AudioObject var5 = (AudioObject) VirtualVideo.this.of.get(var3);
                if (var1.equals(var5.getMediaFilePath())) {
                    var5.setAudioFilterType(var2.ordinal());
                }
            }
        }

        return VirtualVideo.this;
    }

    public VirtualVideo setMusicFilter(MusicFilterType var1) {
        var1 = var1 == null ? MusicFilterType.MUSIC_FILTER_NORMAL : var1;
        VirtualVideo.this.and = var1;

        int var2;
        for (var2 = 0; var2 < VirtualVideo.this.I.size(); ++var2) {
            VideoObject var3 = (VideoObject) VirtualVideo.this.I.get(var2);
            var3.setAudioFilterType(var1.ordinal());
        }

        for (var2 = 0; var2 < VirtualVideo.this.of.size(); ++var2) {
            AudioObject var4 = (AudioObject) VirtualVideo.this.of.get(var2);
            var4.setAudioFilterType(var1.ordinal());
        }

        for (var2 = 0; var2 < VirtualVideo.this.From.size(); ++var2) {
            ((Music) VirtualVideo.this.From.get(var2)).setMusicFilter(var1);
        }

        return VirtualVideo.this;
    }

    public void setOriginalMixFactor(int var1) {
        int var2;
        for (var2 = 0; var2 < VirtualVideo.this.I.size(); ++var2) {
            VideoObject var3 = (VideoObject) VirtualVideo.this.I.get(var2);
            var3.setMixFactor(var1);
        }

        for (var2 = 0; var2 < VirtualVideo.this.of.size(); ++var2) {
            AudioObject var4 = (AudioObject) VirtualVideo.this.of.get(var2);
            var4.setMixFactor(var1);
        }

    }

    public void setOriginalMixFactor(String var1, int var2) {
        if (!TextUtils.isEmpty(var1)) {
            int var3;
            for (var3 = 0; var3 < VirtualVideo.this.I.size(); ++var3) {
                VideoObject var4 = (VideoObject) VirtualVideo.this.I.get(var3);
                if (var1.equals(var4.getMediaFilePath())) {
                    var4.setMixFactor(var2);
                }
            }

            for (var3 = 0; var3 < VirtualVideo.this.of.size(); ++var3) {
                AudioObject var5 = (AudioObject) VirtualVideo.this.of.get(var3);
                if (var1.equals(var5.getMediaFilePath())) {
                    var5.setMixFactor(var2);
                }
            }
        }

    }

    public void setMusicMixFactor(int var1) {
        for (int var2 = 0; var2 < VirtualVideo.this.darkness.size(); ++var2) {
            AudioObject var3 = (AudioObject) VirtualVideo.this.darkness.get(var2);
            var3.setMixFactor(var1);
        }

    }

    private boolean This(Scene var1) {
        boolean var2 = false;
        List var3 = var1.getAllMedia();
        int var4 = var3.size();

        for (int var5 = 0; var5 < var4; ++var5) {
            List var6 = ((MediaObject) var3.get(var5)).getAnimGroupList();
            boolean var7 = null == var6 || var6.size() == 0;
            if (!var7) {
                var2 = true;
                break;
            }
        }

        return var2;
    }

    private List<VisualM> This(Context var1, boolean var2) {
        VirtualVideo.this.be.clear();
        ArrayList var3 = new ArrayList();
        VirtualVideo.this.thiss.clear();
        VirtualVideo.this.I.clear();
        int var4 = 0;
        int var5 = VirtualVideo.this.yet.size();
        int var6 = 0;
        int var7 = 0;

        for (int var8 = 0; var8 < var5; ++var8) {
            Scene var9 = (Scene) VirtualVideo.this.yet.get(var8);
            if (VirtualVideo.this.II != 0 && VirtualVideo.this.II <= var4) {
                break;
            }

            List var10 = var9.getAllMedia();
            if (var8 == 0) {
                List var11;
                com.rd.vecore.models.dooo.doo var12;
                if (var10 == null || var10.size() == 0) {
                    var11 = var9.getAllAEFragmentList();
                    if (null != var11 && var11.size() > 0) {
                        var12 = (com.rd.vecore.models.dooo.doo) var11.get(0);
                        var6 = This(var12.getEndTime());
                        var7 = var6;
                        var4 += var6;
                    }
                    continue;
                }

                var11 = var9.getAllAEFragmentList();
                if (null != var11 && var11.size() > 0) {
                    var12 = (com.rd.vecore.models.dooo.doo) var11.get(0);
                    if (null != var12) {
                        var6 = This(var12.getEndTime());
                        var7 = var6;
                    }
                }
            } else if (var10 == null || var10.size() == 0) {
                continue;
            }

            PermutationMode var37 = var9.getPermutationMode();
            Rect var38 = new Rect(0, 0, VirtualVideo.this.name.width, VirtualVideo.this.name.height);
            if (var37 == PermutationMode.COMBINATION_MODE) {
                MiscUtils.fixClipRect(var9.getDisAspectRatioByCombination(), VirtualVideo.this.name.width, VirtualVideo.this.name.height, var38);
            }

            ArrayList var13 = new ArrayList();
            int var14 = var10.size();
            byte var15 = 0;
            int var16 = 0;
            ArrayList var17 = new ArrayList();
            boolean var18 = VirtualVideo.this.This(var9);

            for (int var19 = 0; var19 < var14; ++var19) {
                MediaObject var20 = (MediaObject) var10.get(var19);
                List var22 = var20.getAnimGroupList();
                boolean var23 = null == var22 || var22.size() == 0;
                boolean var24 = true;
                boolean var25 = false;
                ArrayList var26 = null;
                ArrayList var27 = var20.getEffectInfos();
                int var28;
                int var29;
                if (null != var27 && var27.size() > 0) {
                    var25 = false;
                    var18 = false;
                    var23 = true;
                    var26 = new ArrayList();
                    var28 = var27.size();

                    for (var29 = 0; var29 < var28; ++var29) {
                        EffectInfo var30 = (EffectInfo) var27.get(var29);
                        EffectType var31 = var30.getEffectType();
                        if (var31 != null && var31.ordinal() >= EffectType.SLOW.ordinal() && var31.ordinal() <= EffectType.REVERSE.ordinal()) {
                            var25 = true;
                            break;
                        }
                    }
                }

                int var32;
                AnimationGroup var41;
                ArrayList var42;
                int var43;
                if (var20.getMediaType() == MediaType.MEDIA_IMAGE_TYPE) {
                    if (var23) {
                        if (var18) {
                            var42 = new ArrayList();
                            var28 = com.rd.vecore.utils.dooo.iff.This(var1, var42, var37, var20, var4, VirtualVideo.this.II, var15, true, var2, var38);
                            VirtualVideo.this.This(true, var18, var18 ? var17 : var3, var42, var37, var4, var16, var20);
                        } else if (var25) {
                            var28 = com.rd.vecore.utils.dooo.iff.This(var1, var26, var37, var20, var4, VirtualVideo.this.II, var15, false, var2, var38);
                        } else {
                            var28 = com.rd.vecore.utils.dooo.iff.This(var1, var13, var37, var20, var4, VirtualVideo.this.II, var15, false, var2, var38);
                        }

                        if (var9.getPermutationMode() == PermutationMode.LINEAR_MODE) {
                            var16 += var28;
                            var4 += var28;
                        }
                    } else {
                        var28 = var22.size();
                        ArrayList var44 = new ArrayList();
                        int var46 = 0;

                        for (var32 = 0; var32 < var28; ++var32) {
                            var41 = (AnimationGroup) var22.get(var32);
                            if (var41.isValid()) {
                                List var51 = var41.getAnimationObjectList();
                                int var52;
                                if (!((AnimationObject) var51.get(0)).isShowByRectF()) {
                                    var52 = com.rd.vecore.utils.dooo.iff.thing(var18 ? var44 : var13, var37, var20, var41, VirtualVideo.this.II, var15, var18, var4, var16, var38);
                                } else {
                                    var52 = com.rd.vecore.utils.dooo.iff.This(var18 ? var44 : var13, var37, var20, var41, VirtualVideo.this.II, var15, var18, var4, var16, var38);
                                }

                                var46 = Math.max(var46, var52);
                            }
                        }

                        if (var9.getPermutationMode() == PermutationMode.LINEAR_MODE) {
                            var16 += var46;
                            var4 += var46;
                        }

                        VirtualVideo.this.This(true, var18, var17, var44, var37, var4, var16, var20);
                    }
                } else if (var23) {
                    if (var18) {
                        var42 = new ArrayList();
                        var28 = com.rd.vecore.utils.dooo.iff.This(var1, var42, VirtualVideo.this.I, var37, var20, var4, VirtualVideo.this.II, var15, true, var2, var16, var38, VirtualVideo.this.and);
                        VirtualVideo.this.This(true, var18, var18 ? var17 : var3, var42, var37, var4, var16, var20);
                    } else if (var25) {
                        var28 = com.rd.vecore.utils.dooo.iff.This(var1, var26, VirtualVideo.this.I, var37, var20, var4, VirtualVideo.this.II, var15, false, var2, var16, var38, VirtualVideo.this.and);
                    } else {
                        var28 = com.rd.vecore.utils.dooo.iff.This(var1, var13, VirtualVideo.this.I, var37, var20, var4, VirtualVideo.this.II, var15, false, var2, var16, var38, VirtualVideo.this.and);
                    }

                    if (var9.getPermutationMode() == PermutationMode.LINEAR_MODE) {
                        var16 += var28;
                        var4 += var28;
                    }
                } else {
                    var28 = var22.size();
                    var26 = new ArrayList();
                    var43 = 0;
                    boolean var45 = var20.isAudioMute();
                    var20.setAudioMute(true);

                    for (var32 = 0; var32 < var28; ++var32) {
                        var41 = (AnimationGroup) var22.get(var32);
                        if (var41.isValid()) {
                            List var34 = var41.getAnimationObjectList();
                            int var33;
                            if (!((AnimationObject) var34.get(0)).isShowByRectF()) {
                                var33 = com.rd.vecore.utils.dooo.iff.thing(var18 ? var26 : var13, VirtualVideo.this.I, var37, var20, var41, var4, VirtualVideo.this.II, var15, var18, var16, var38);
                            } else {
                                var33 = com.rd.vecore.utils.dooo.iff.This(var18 ? var26 : var13, VirtualVideo.this.I, var37, var20, var41, var4, VirtualVideo.this.II, var15, var18, var16, var38);
                            }

                            var43 = Math.max(var43, var33);
                        }
                    }

                    if (!var45) {
                        M var49 = EnhanceVideoEditor.createMediaObject((Context) null, var20.getMediaPath(), true);
                        if (var49 instanceof AudioObject) {
                            AudioObject var50 = (AudioObject) var49;
                            var50.setTimeRange(This(var20.getTrimStart()), This(var20.getTrimEnd()));
                            if (var20.getTimelineFrom() < var20.getTimelineTo()) {
                                var50.setTimelineRange(var7 + This(var20.getTimelineFrom()), var7 + This(var20.getTimelineTo()));
                            } else {
                                var50.setTimelineRange(var7 + var16, var7 + var16 + var43);
                            }

                            if (var50.getTimelineFrom() < var50.getTimelineTo() || var50.getTimelineTo() == var50.getTimelineFrom() && var50.getTimelineFrom() == 0) {
                                com.rd.vecore.utils.dooo.iff.This(var50, var20, VirtualVideo.this.and);
                                var50.setMixFactor(var20.getMixFactor());
                                var50.setSpeed(var20.getSpeed());
                                var50.setFadeInOut(100, 100);
                                VirtualVideo.this.of.add(var50);
                            }
                        }
                    }

                    if (var9.getPermutationMode() == PermutationMode.LINEAR_MODE) {
                        var16 += var43;
                        var4 += var43;
                    }

                    VirtualVideo.this.This(true, var18, var17, var26, var37, var4, var16, var20);
                }

                var20.getInternalObj().This(finall.This(var4), finall.This(var4));
                if (var25) {
                    List var47 = var20.getInternalObj().of();
                    if (null != var47) {
                        var29 = var47.size();

                        for (var43 = 0; var43 < var29; ++var43) {
                            intt var48 = (intt) var47.get(var43);
                            if (null != var48) {
                                if (var48.of().ordinal() >= EffectType.SLOW.ordinal() && var48.of().ordinal() <= EffectType.REVERSE.ordinal()) {
                                    catchh.This(var48, var26, var48.thing());
                                } else {
                                    VirtualVideo.this.The.add(var48);
                                }
                            }
                        }
                    }

                    var13.addAll(var26);
                }
            }

            MGroup var39;
            int var40;
            if (var13.size() > 0) {
                var39 = new MGroup(var13);
                var40 = var7 + This(var9.getDuration());
                if (var6 > 0) {
                    var39.setTimelineRange(var7, var40);
                }

                var7 = var40;
                var3.add(var39);
            }

            if (var17.size() > 0) {
                var39 = new MGroup(var17);
                var40 = VirtualVideo.this.This((List) var17);
                int var21 = var7 + var40;
                if (var6 > 0) {
                    var39.setTimelineRange(var7, var21);
                }

                var7 = var21;
                var3.add(var39);
            }

            if (var37 == PermutationMode.COMBINATION_MODE) {
                var4 += This(var9.getDuration());
            }
        }

        Iterator var35 = VirtualVideo.this.Tempest.iterator();

        while (var35.hasNext()) {
            intt var36 = (intt) var35.next();
            if (var36.of().ordinal() >= EffectType.SLOW.ordinal() && var36.of().ordinal() <= EffectType.REVERSE.ordinal()) {
                catchh.This(var36, var3, var36.thing());
                break;
            }
        }

        return var3;
    }

    private int This(List<VisualM> var1) {
        int var2 = 0;
        int var3 = var1.size();

        for (int var4 = 0; var4 < var3; ++var4) {
            VisualM var5 = (VisualM) var1.get(var4);
            var2 = Math.max(var2, var5.getTimelineTo());
        }

        return var2;
    }

    private void This(boolean var1, boolean var2, List<VisualM> var3, List<VisualM> var4, PermutationMode var5, int var6, int var7, MediaObject var8) {
        if (var2) {
            if (null != var4 && var4.size() > 0) {
                MGroup var9 = new MGroup(var4);
                var9.enableMergeMediaLoad(true);
                float var10 = var8.getLineDuration();
                float var11 = var10 > 0.0F ? var10 : var8.getDuration();
                if (var1) {
                    if (var5 == PermutationMode.COMBINATION_MODE) {
                        if (var8.getTimelineFrom() < var8.getTimelineTo()) {
                            var9.setTimelineRange(This(var8.getTimelineFrom()), This(var8.getTimelineTo()));
                        } else {
                            var9.setTimelineRange(0, This(var11));
                        }
                    } else if (var10 > 0.0F) {
                        var9.setTimelineRange(This(var8.getTimelineFrom()), This(var8.getTimelineTo()));
                    } else {
                        var9.setTimelineRange(var7 - This(var11), var7);
                    }
                } else if (var5 == PermutationMode.COMBINATION_MODE) {
                    if (var8.getTimelineFrom() < var8.getTimelineTo()) {
                        var9.setTimelineRange(var6 + This(var8.getTimelineFrom()), var6 + This(var8.getTimelineTo()));
                    } else {
                        var9.setTimelineRange(var6, var6 + This(var11));
                    }
                } else if (var10 > 0.0F) {
                    var9.setTimelineRange(This(var8.getTimelineFrom()), This(var8.getTimelineTo()));
                } else {
                    var9.setTimelineRange(var6 - This(var11), var6);
                }

                var3.add(var9);
            } else {
                android.util.Log.e(thing, "onMediaGroupImp:  mScene：" + var4);
            }
        }

    }

    private static int This(float var0) {
        return finall.This(var0);
    }

    private List<AnimationEffects> thing(List<intt> var1) {
        ArrayList var2 = new ArrayList();
        if (null != var1 && var1.size() > 0) {
            ArrayList var3 = new ArrayList();
            ArrayList var4 = new ArrayList();
            Iterator var5 = var1.iterator();

            while (true) {
                intt var6;
                while (var5.hasNext()) {
                    var6 = (intt) var5.next();
                    EffectType var7 = var6.of();
                    if (null != var7 && -1 == var6.This()) {
                        if (var7.ordinal() >= EffectType.TREMBLE.ordinal() && var7.ordinal() <= EffectType.SPOTLIGHT.ordinal()) {
                            var4.add(var6);
                        }
                    } else if (var6.This() != -1) {
                        var4.add(var6);
                    }
                }

                if (!casee.This(var3, var4) && var4.size() > 0) {
                    var3.add(var4.get(0));
                }

                var5 = var3.iterator();

                while (var5.hasNext()) {
                    var6 = (intt) var5.next();
                    List var8 = casee.This(var6);
                    if (var8 != null) {
                        var2.addAll(var8);
                    }
                }
                break;
            }
        }

        return var2;
    }

    private List<SEO> From() {
        ArrayList var1 = new ArrayList();
        Iterator var2 = VirtualVideo.this.there.iterator();

        while (var2.hasNext()) {
            CaptionLiteObject var3 = (CaptionLiteObject) var2.next();
            if (!TextUtils.isEmpty(var3.getPath())) {
                List var4 = com.rd.vecore.utils.dooo.intt.thing(var3, VirtualVideo.this.name);
                var3.bindInternalObject(var4);
                var1.addAll(var4);
            }
        }

        VirtualVideo.this.which.This(VirtualVideo.this.name);

        for (int var9 = 0; var9 < VirtualVideo.this.method.size(); ++var9) {
            CaptionObject var10 = (CaptionObject) VirtualVideo.this.method.get(var9);
            HashMap var11 = new HashMap();
            ArrayList var5 = var10.getList();
            Iterator var6 = var5.iterator();

            while (var6.hasNext()) {
                CaptionLiteObject var7 = (CaptionLiteObject) var6.next();
                ArrayList var8 = VirtualVideo.this.which.This(var7);
                var1.addAll(var8);
                var11.put(var7.getPath(), var8);
            }

            var10.bindInternalObject(var11);
            VirtualVideo.this.method.set(var9, var10);
        }

        return var1;
    }

    private List<VisualM> The() {
        ArrayList var1 = new ArrayList();
        if (VirtualVideo.this.is.size() > 0) {
            MGroup var2 = (new MGroup(new VisualM[0])).enableRepeat(false);
            VisualFilterConfig var3 = null;
            Iterator var4 = VirtualVideo.this.is.iterator();

            while (var4.hasNext()) {
                CaptionLiteObject var5 = (CaptionLiteObject) var4.next();
                if (var5.getFilterList() != null && var5.getFilterList().size() > 0) {
                    var3 = (VisualFilterConfig) var5.getFilterList().get(0);
                    SEO var6 = com.rd.vecore.utils.dooo.intt.This(var5, VirtualVideo.this.name);
                    var2.addChild(var6);
                }
            }

            if (var3 != null && var2.getChildCount() > 0) {
                BlendVisualM var7 = new BlendVisualM(4, var2);
                var7.setBlendSourceFilterType(var3.getId(), var3.build());
                var1.add(var7);
            }
        }

        return var1;
    }

    public void addMVEffect(BlendEffectObject var1) {
        VirtualVideo.this.in.add(var1);
    }

    public VirtualVideo addAEFragment(AEFragmentInfo var1) {
        return VirtualVideo.this.This(var1, 0.0F, 0.0F, false);
    }

    public VirtualVideo addAEFragment(AEFragmentInfo var1, float var2) {
        return VirtualVideo.this.addAEFragment(var1, var2, 0.0F);
    }

    public VirtualVideo addAEFragment(AEFragmentInfo var1, float var2, float var3) {
        return VirtualVideo.this.This(var1, var2, var3, false);
    }

    private VirtualVideo This(AEFragmentInfo var1, float var2, float var3, boolean var4) {
        VirtualVideo.this.rose.add(new com.rd.vecore.models.dooo.doo((iff) var1, var2, var3, var4));
        if (var1.isUseAllScene() && !var4) {
            VirtualVideo.this.ii = 0;
        }

        return VirtualVideo.this;
    }

    public VirtualVideo clearAEFragments() {
        VirtualVideo.this.call.thing(VirtualVideo.this.rose);
        VirtualVideo.this.rose.clear();
        return VirtualVideo.this;
    }

    private List<T> Tempest() {
        ArrayList var1 = new ArrayList();

        for (int var2 = 0; var2 < VirtualVideo.this.yet.size(); ++var2) {
            try {
                if (var2 >= VirtualVideo.this.yet.size()) {
                    break;
                }

                Transition var3 = ((Scene) VirtualVideo.this.yet.get(var2)).getTransition();
                if (var3 != null) {
                    if (var2 >= VirtualVideo.this.be.size()) {
                        break;
                    }

                    VisualM var4 = (VisualM) VirtualVideo.this.be.get(var2);
                    if (var2 + 1 < VirtualVideo.this.yet.size() && var2 + 1 < VirtualVideo.this.be.size()) {
                        VisualM var5 = (VisualM) VirtualVideo.this.be.get(var2 + 1);
                        if (var4.getDuration() >= 500 && var5.getDuration() >= 500) {
                            int var6 = (int) (var3.getDuration() * 1000.0F);
                            Object var7 = null;
                            if (var3.getType() == TransitionType.TRANSITION_OVERLAP) {
                                var7 = new TOverlap(var4, var5, var6);
                            } else if (var3.getType() == TransitionType.TRANSITION_BLINK_BLACK) {
                                var7 = new TBlinkBlack(var4, var5, var6);
                            } else if (var3.getType() == TransitionType.TRANSITION_BLINK_WHITE) {
                                var7 = new TBlinkWhite(var4, var5, var6);
                            } else if (var3.getType() == TransitionType.TRANSITION_TO_DOWN) {
                                var7 = new TDown(var4, var5, var6);
                            } else if (var3.getType() == TransitionType.TRANSITION_TO_UP) {
                                var7 = new TUp(var4, var5, var6);
                            } else if (var3.getType() == TransitionType.TRANSITION_TO_LEFT) {
                                var7 = new TLeft(var4, var5, var6);
                            } else if (var3.getType() == TransitionType.TRANSITION_TO_RIGHT) {
                                var7 = new TRight(var4, var5, var6);
                            } else if (var3.getType() == TransitionType.TRANSITION_GRAY && var3.getGrayAlphaPath() != null) {
                                var7 = new TGray(var4, var5, var3.getGrayAlphaPath(), var6);
                            }

                            if (var7 != null) {
                                var1.add(var7);
                            }
                        }
                    }
                }
            } catch (Exception var8) {
                var8.printStackTrace();
            }
        }

        return var1;
    }

    public static Scene createScene() {
        return new Scene();
    }

    public static Music createMusic(String var0) {
        return new Music(var0);
    }

    public void setExportDuration(float var1) {
        VirtualVideo.this.II = (int) (var1 * 1000.0F);
    }

    public static float getMediaInfo(String var0, VideoConfig var1) {
        return getMediaInfo(var0, var1, false);
    }

    public static float getMediaInfo(String var0, VideoConfig var1, boolean var2) {
        return constt.This(var0, var1, var2);
    }

    public static float getMediaObjectOutSize(List<Scene> var0, float var1, VirtualVideo.Size var2) {
        return getMediaObjectOutSize(var0, var1, var2, false, false);
    }

    public float getMediaObjectOutSize(float var1, VirtualVideo.Size var2) {
        return null == VirtualVideo.this.yet && VirtualVideo.this.yet.size() <= 0 ? 0.0F : getMediaObjectOutSize(VirtualVideo.this.yet, var1, var2, false, false);
    }

    public static float getMediaObjectOutSize(List<Scene> var0, float var1, VirtualVideo.Size var2, boolean var3, boolean var4) {
        ArrayList var5 = new ArrayList(var0);
        int var6 = 640;
        if (var2.max() > 0) {
            var6 = var2.max();
        }

        return EnhanceVideoEditor.getMediaObjectOutSize(var5, var2, var1, var6, var3, var4);
    }

    public void release() {
        VirtualVideo.this.reset();
    }

    private static String This(String var0) {
        int var1 = var0.lastIndexOf(".");
        return var1 >= 0 ? var0.substring(var1) : "";
    }

    public interface OnInfoListener {
        boolean onInfo(int var1, int var2, Object var3);
    }

    public static class Size extends bytee {
        public Size(int var1, int var2) {
            super(var1, var2);
        }

        public int getWidth() {
            return this.width;
        }

        public int getHeight() {
            return this.height;
        }

        public void set(int var1, int var2) {
            this.width = var1;
            this.height = var2;
        }

        public int max() {
            return Math.max(this.width, this.height);
        }

        public String toString() {
            return super.toString() + " w:" + this.width + ",h:" + this.height;
        }
    }

    public interface PreviewSizeCallBack {
        void onPreivewSize(VirtualVideo.Size var1);
    }
}
