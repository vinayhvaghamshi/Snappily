package com.rd.vecore.models;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.util.Log;

import com.rd.lib.utils.FileUtils;
import com.rd.lib.utils.FileUtils.IExport2;
import com.rd.vecore.RdVECore;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.models.dooo.neww;
import com.rd.vecore.utils.dooo.constt;
import com.rd.vecore.utils.dooo.finall;
import com.rd.xpk.editor.EnhanceVideoEditor;
import com.rd.xpk.editor.modal.ImageObject;
import com.rd.xpk.editor.modal.M;
import com.rd.xpk.editor.modal.VideoObject;
import com.rd.xpk.editor.modal.forr;
import com.rd.xpk.editor.modal.VisualM.doo;

import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class MediaObject implements Parcelable, VisualFilterInterface, forr {
        private MediaType This;
        private String thing;
        private float of;
        private float darkness;
        private boolean I;
        private int acknowledge;
        private float mine;
        private AspectRatioFitMode From;
        private int The;
        private int Tempest;
        private FlipType V;
        private RectF i;
        private RectF Though;
        private int thiss;
        private int be;
        private boolean madness;
        private int yet;
        private float there;
        private Object is;
        private boolean method;
        private float in;
        private MaskObject t;
        private boolean Hamlet;
        private MediaObject.BlendFactorType II;
        private MediaObject.BlendFactorType ii;
        private MediaObject.BlendEquationMode What;
        private MusicFilterType s;
        private boolean a;
        private PointF name;
        private PointF That;
        private PointF which;
        private PointF we;
        private neww call;
        private ArrayList<EffectInfo> rose;
        private boolean By;
        private boolean any;
        private int other;
        private float word;
        /**
         * @deprecated
         */
        @Deprecated
        private List<AnimationObject> would;
        private List<AnimationGroup> smell;
        private List<VisualFilterConfig> as;
        private ImageObject sweet;
        private List<ImageObject> Romeo;
        private float and;
        private String Juliet;
        private float b;
        private float c;
        private boolean d;
        public static final Creator<MediaObject> CREATOR = new Creator<MediaObject>() {
                public MediaObject createFromParcel(Parcel var1) {
                        return new MediaObject(var1);
                }

                public MediaObject[] newArray(int var1) {
                        return new MediaObject[var1];
                }
        };

        public MediaObject(Context var1, String var2) throws InvalidArgumentException {
                MediaObject.this.acknowledge = 50;
                MediaObject.this.mine = 1.0F;
                MediaObject.this.From = AspectRatioFitMode.KEEP_ASPECTRATIO;
                MediaObject.this.The = 0;
                MediaObject.this.Tempest = 0;
                MediaObject.this.V = FlipType.FLIP_TYPE_NONE;
                MediaObject.this.i = new RectF();
                MediaObject.this.Though = new RectF();
                MediaObject.this.madness = false;
                MediaObject.this.yet = 0;
                MediaObject.this.there = 0.0F;
                MediaObject.this.is = null;
                MediaObject.this.in = 1.0F;
                MediaObject.this.II = MediaObject.BlendFactorType.BLEND_GL_SRC_ALPHA;
                MediaObject.this.ii = MediaObject.BlendFactorType.BLEND_GL_ONE_MINUS_SRC_ALPHA;
                MediaObject.this.What = MediaObject.BlendEquationMode.EQUATION_GL_FUNC_ADD;
                MediaObject.this.s = null;
                MediaObject.this.a = true;
                MediaObject.this.rose = null;
                MediaObject.this.By = false;
                MediaObject.this.any = true;
                MediaObject.this.other = 65548;
                MediaObject.this.word = 0.1F;
                MediaObject.this.and = 0.0F;
                MediaObject.this.Juliet = "MediaObject";
                MediaObject.this.b = 0.0F;
                MediaObject.this.c = 0.0F;
                MediaObject.this.d = false;
                M var3 = EnhanceVideoEditor.createMediaObject(var1, var2);

                try {
                        if (var3 == null) {
                                throw new InvalidArgumentException(var2 + " is not image or video");
                        }

                        if (var2.endsWith("png")) {
                                MediaObject.this.setBlendEnabled(true);
                        }

                        MediaObject.this.yet = var3.getId();
                        MediaObject.this.there = (float) var3.getIntrinsicDuration() / 1000.0F;
                        MediaObject.this.of = 0.0F;
                        MediaObject.this.darkness = MediaObject.this.there;
                        if (var3 instanceof VideoObject) {
                                MediaObject.this.This = MediaType.MEDIA_VIDEO_TYPE;
                                MediaObject.this.I = ((VideoObject) var3).isHasAudio();
                        } else {
                                if (!(var3 instanceof ImageObject)) {
                                        throw new InvalidArgumentException(var2 + " is not image or video");
                                }

                                MediaObject.this.This = MediaType.MEDIA_IMAGE_TYPE;
                        }

                        MediaObject.this.Tempest = ((ImageObject) var3).getAngle();
                        MediaObject.this.thiss = ((ImageObject) var3).getIntrinsicWidth();
                        MediaObject.this.be = ((ImageObject) var3).getIntrinsicHeight();
                } finally {
                        if (null != var3) {
                                var3.recycle();
                                var3 = null;
                        }

                }

                MediaObject.this.thing = var2;
                MediaObject.this.call = new neww(MediaObject.this);
        }

        public MediaObject(String var1) throws InvalidArgumentException {
                this((Context) null, var1);
        }

        private MediaObject() {
                MediaObject.this.acknowledge = 50;
                MediaObject.this.mine = 1.0F;
                MediaObject.this.From = AspectRatioFitMode.KEEP_ASPECTRATIO;
                MediaObject.this.The = 0;
                MediaObject.this.Tempest = 0;
                MediaObject.this.V = FlipType.FLIP_TYPE_NONE;
                MediaObject.this.i = new RectF();
                MediaObject.this.Though = new RectF();
                MediaObject.this.madness = false;
                MediaObject.this.yet = 0;
                MediaObject.this.there = 0.0F;
                MediaObject.this.is = null;
                MediaObject.this.in = 1.0F;
                MediaObject.this.II = MediaObject.BlendFactorType.BLEND_GL_SRC_ALPHA;
                MediaObject.this.ii = MediaObject.BlendFactorType.BLEND_GL_ONE_MINUS_SRC_ALPHA;
                MediaObject.this.What = MediaObject.BlendEquationMode.EQUATION_GL_FUNC_ADD;
                MediaObject.this.s = null;
                MediaObject.this.a = true;
                MediaObject.this.rose = null;
                MediaObject.this.By = false;
                MediaObject.this.any = true;
                MediaObject.this.other = 65548;
                MediaObject.this.word = 0.1F;
                MediaObject.this.and = 0.0F;
                MediaObject.this.Juliet = "MediaObject";
                MediaObject.this.b = 0.0F;
                MediaObject.this.c = 0.0F;
                MediaObject.this.d = false;
                MediaObject.this.call = new neww(MediaObject.this);
        }

        public MediaObject setShowPointFs(PointF var1, PointF var2, PointF var3, PointF var4) {
                MediaObject.this.name = var1;
                MediaObject.this.That = var2;
                MediaObject.this.which = var3;
                MediaObject.this.we = var4;
                MediaObject.this.a = false;
                return MediaObject.this;
        }

        public String toString() {
                return "MediaObject{mMediaPath='" + MediaObject.this.thing + '\'' + '}';
        }

        public PointF getLt() {
                return MediaObject.this.name;
        }

        public PointF getRt() {
                return MediaObject.this.That;
        }

        public PointF getLb() {
                return MediaObject.this.which;
        }

        public PointF getRb() {
                return MediaObject.this.we;
        }

        public boolean isShowByRectF() {
                return MediaObject.this.a;
        }

        public float getAlpha() {
                return MediaObject.this.in;
        }

        public MediaObject setAlpha(float var1) {
                MediaObject.this.in = Math.min(1.0F, Math.max(0.0F, var1));
                return MediaObject.this;
        }

        public boolean isBackgroundVisiable() {
                return MediaObject.this.any;
        }

        public int getBackgroundFilterType() {
                return MediaObject.this.other;
        }

        public float getBackgroundFilterParam() {
                return MediaObject.this.word;
        }

        public MediaObject setBackgroundVisiable(boolean var1) {
                MediaObject.this.any = var1;
                return MediaObject.this;
        }

        public MediaObject setBackgroundFilterType(int var1) {
                return MediaObject.this.setBackgroundFilterType(var1, 0.0F / 0.0F);
        }

        public MediaObject setBackgroundFilterType(int var1, float var2) {
                if (var1 != 65548 && var1 != 65547) {
                        Log.e("MediaObject", "setBackgroundFilterType failed,only support FILTER_ID_GAUSSIAN_BLUR / FILTER_ID_DARK");
                } else {
                        MediaObject.this.other = var1;
                        if (Float.isNaN(var2)) {
                                MediaObject.this.word = 0.0F / 0.0F;
                        } else {
                                MediaObject.this.word = Math.min(1.0F, Math.max(var2, 0.0F));
                        }
                }

                return MediaObject.this;
        }

        public MediaObject setAnimationList(List<AnimationObject> var1) {
                MediaObject.this.clearAnimationGroup();
                if (null != var1 && var1.size() > 0) {
                        MediaObject.this.smell.add(new AnimationGroup(var1));
                }

                return MediaObject.this;
        }

        public MediaObject clearAnimationGroup() {
                if (null == MediaObject.this.smell) {
                        MediaObject.this.smell = new ArrayList();
                } else {
                        MediaObject.this.smell.clear();
                }

                return MediaObject.this;
        }

        public List<AnimationGroup> getAnimGroupList() {
                return MediaObject.this.smell;
        }

        public MediaObject addAnimationGroup(AnimationGroup var1) {
                if (null == MediaObject.this.smell) {
                        MediaObject.this.smell = new ArrayList();
                }

                if (null != var1 && var1.isValid()) {
                        MediaObject.this.smell.add(var1);
                }

                return MediaObject.this;
        }

        public List<VisualFilterConfig> getFilterList() {
                return MediaObject.this.as;
        }

        public float getOutputAspectRatio() {
                return MediaObject.this.and;
        }

        public void bindImageObjectInternal(ImageObject var1, float var2) {
                MediaObject.this.sweet = var1;
                MediaObject.this.and = constt.This(var2, 2);
                if (MediaObject.this.sweet != null) {
                        MediaObject.this.Romeo = null;
                }

                MediaObject.this.thing();
        }

        public void cleanBindedImageObjectInternal() {
                MediaObject.this.Romeo = null;
                MediaObject.this.sweet = null;
                MediaObject.this.and = 0.0F;
        }

        public void addBindedImageObjectInternal(ImageObject var1, float var2) {
                if (var1 != null) {
                        if (null == MediaObject.this.Romeo) {
                                MediaObject.this.Romeo = new ArrayList();
                        }

                        MediaObject.this.Romeo.add(var1);
                        MediaObject.this.and = constt.This(var2, 2);
                        MediaObject.this.sweet = null;
                }

        }

        public void changeFilterList(List<VisualFilterConfig> var1) throws InvalidArgumentException {
                MediaObject.this.This();

                for (int var3 = 0; null != var1 && var3 < var1.size(); ++var3) {
                        VisualFilterConfig var2 = (VisualFilterConfig) var1.get(var3);
                        if (null != var2) {
                                MediaObject.this.as.add(var2);
                        }
                }

                MediaObject.this.thing();
        }

        public void changeFilter(int var1, float... var2) throws InvalidArgumentException {
                MediaObject.this.This();
                MediaObject.this.as.add(new VisualFilterConfig(var1, var2));
                MediaObject.this.thing();
        }

        private void This() {
                if (null == MediaObject.this.as) {
                        MediaObject.this.as = new ArrayList();
                } else {
                        MediaObject.this.as.clear();
                }

        }

        public void changeFilter(VisualFilterConfig var1) throws InvalidArgumentException {
                MediaObject.this.This();
                if (null != var1) {
                        MediaObject.this.as.add(var1);
                }

                MediaObject.this.thing();
        }

        private void thing() {
                if (MediaObject.this.as == null || MediaObject.this.as.size() == 0) {
                        MediaObject.this.as = new ArrayList();
                        MediaObject.this.as.add(new VisualFilterConfig(0));
                }

                constt.This(MediaObject.this.sweet, MediaObject.this, MediaObject.this.and);
                if (null != MediaObject.this.Romeo) {
                        Iterator var1 = MediaObject.this.Romeo.iterator();

                        while (true) {
                                ImageObject var2;
                                do {
                                        if (!var1.hasNext()) {
                                                return;
                                        }

                                        var2 = (ImageObject) var1.next();
                                } while (null == var2);

                                boolean var4 = true;

                                int var5;
                                for (var5 = 0; var5 < MediaObject.this.as.size(); ++var5) {
                                        VisualFilterConfig var3 = (VisualFilterConfig) MediaObject.this.as.get(var5);
                                        var2.addFilterType(var3.getId(), var3.build(), var4);
                                        var4 = false;
                                }

                                if (null != MediaObject.this.rose) {
                                        var5 = MediaObject.this.rose.size();

                                        for (int var6 = 0; var6 < var5; ++var6) {
                                                EffectInfo var7 = (EffectInfo) MediaObject.this.rose.get(var6);
                                                if (var7.getFilterId() != -1) {
                                                        if (var7.getStartTime() < var7.getEndTime() && var7.getEndTime() > 0.0F) {
                                                                var2.addFilterType(var7.getFilterId(), (new doo()).setTimelineRange(finall.This(var7.getStartTime()), finall.This(var7.getEndTime())), var4);
                                                        } else {
                                                                var2.addFilterType(var7.getFilterId(), new doo(), var4);
                                                        }

                                                        var4 = false;
                                                }
                                        }
                                }

                                var2.addFilterTypeFinished();
                        }
                }
        }

        public int getId() {
                return MediaObject.this.yet;
        }

        public MediaType getMediaType() {
                return MediaObject.this.This;
        }

        public float getDuration() {
                float var1 = MediaObject.this.darkness - MediaObject.this.of;
                if (var1 == 0.0F) {
                        var1 = MediaObject.this.getIntrinsicDuration();
                }

                return var1 / MediaObject.this.mine;
        }

        public MediaObject setIntrinsicDuration(float var1) {
                MediaObject.this.there = var1;
                if (MediaObject.this.This == MediaType.MEDIA_IMAGE_TYPE) {
                        MediaObject.this.of = 0.0F;
                        MediaObject.this.darkness = MediaObject.this.there;
                }

                return MediaObject.this;
        }

        public float getIntrinsicDuration() {
                return MediaObject.this.there;
        }

        public RectF getShowRectF() {
                return MediaObject.this.i;
        }

        public MediaObject setShowRectF(RectF var1) {
                MediaObject.this.i = new RectF(var1);
                MediaObject.this.a = true;
                return MediaObject.this;
        }

        public RectF getClipRectF() {
                return MediaObject.this.Though;
        }

        public MediaObject setClipRectF(RectF var1) {
                MediaObject.this.Though = new RectF(var1);
                return MediaObject.this;
        }

        public MediaObject setClipRect(Rect var1) {
                MediaObject.this.Though = new RectF(var1);
                return MediaObject.this;
        }

        public int getAngle() {
                return MediaObject.this.The;
        }

        public int getAngleInternal() {
                return MediaObject.this.The + MediaObject.this.Tempest;
        }

        public int getOriginalAngle() {
                return MediaObject.this.Tempest;
        }

        public MediaObject setAngle(int var1) {
                MediaObject.this.The = (360 + var1) % 360;
                return MediaObject.this;
        }

        public FlipType getFlipType() {
                return MediaObject.this.V;
        }

        public MediaObject setFlipType(FlipType var1) {
                MediaObject.this.V = var1;
                return MediaObject.this;
        }

        public AspectRatioFitMode getAspectRatioFitMode() {
                return MediaObject.this.From;
        }

        public void setAspectRatioFitMode(AspectRatioFitMode var1) {
                MediaObject.this.From = var1;
        }

        public int getMixFactor() {
                return MediaObject.this.acknowledge;
        }

        public MediaObject setAudioMute(boolean var1) {
                MediaObject.this.madness = var1;
                return MediaObject.this;
        }

        public boolean isAudioMute() {
                return MediaObject.this.madness;
        }

        public int getWidth() {
                return MediaObject.this.Tempest % 180 == 0 ? MediaObject.this.thiss : MediaObject.this.be;
        }

        public int getHeight() {
                return MediaObject.this.Tempest % 180 == 0 ? MediaObject.this.be : MediaObject.this.thiss;
        }

        public int getWidthInternal() {
                return MediaObject.this.thiss;
        }

        public int getHeightInternal() {
                return MediaObject.this.be;
        }

        public MediaObject setMixFactor(int var1) {
                MediaObject.this.acknowledge = var1;
                if (null != MediaObject.this.sweet && MediaObject.this.sweet instanceof VideoObject) {
                        VideoObject var2 = (VideoObject) MediaObject.this.sweet;
                        var2.setMixFactor(var1);
                }

                if (null != MediaObject.this.Romeo && MediaObject.this.Romeo.size() > 0) {
                        Iterator var5 = MediaObject.this.Romeo.iterator();

                        while (var5.hasNext()) {
                                ImageObject var3 = (ImageObject) var5.next();
                                if (null != var3 && var3 instanceof VideoObject) {
                                        VideoObject var4 = (VideoObject) var3;
                                        var4.setMixFactor(var1);
                                }
                        }
                }

                return MediaObject.this;
        }

        public String getMediaPath() {
                return MediaObject.this.thing;
        }

        public float getTrimStart() {
                return MediaObject.this.of;
        }

        public float getTrimEnd() {
                return MediaObject.this.darkness;
        }

        public MediaObject setTimeRange(float var1, float var2) {
                MediaObject.this.of = Math.min(MediaObject.this.getIntrinsicDuration(), var1);
                MediaObject.this.darkness = Math.min(MediaObject.this.getIntrinsicDuration(), var2);
                return MediaObject.this;
        }

        public MediaObject setTimelineRange(float var1, float var2) {
                MediaObject.this.b = var1;
                MediaObject.this.c = var2;
                float var3 = MediaObject.this.c - MediaObject.this.b;
                if (MediaObject.this.This == MediaType.MEDIA_IMAGE_TYPE) {
                        if (var3 > 0.0F) {
                                MediaObject.this.setIntrinsicDuration(var3);
                        }
                } else if (MediaObject.this.This == MediaType.MEDIA_VIDEO_TYPE && var3 > 0.0F) {
                        MediaObject.this.darkness = Math.min(MediaObject.this.getIntrinsicDuration(), MediaObject.this.of + var3);
                }

                return MediaObject.this;
        }

        public float getTimelineFrom() {
                return MediaObject.this.b;
        }

        public float getTimelineTo() {
                return MediaObject.this.c;
        }

        public float getLineDuration() {
                float var1 = MediaObject.this.c - MediaObject.this.b;
                BigDecimal var2 = new BigDecimal((double) var1);
                return var2.setScale(3, 4).floatValue();
        }

        public float getSpeed() {
                return MediaObject.this.mine;
        }

        public MediaObject setSpeed(float var1) {
                MediaObject.this.mine = var1;
                return MediaObject.this;
        }

        public boolean isHasAudio() {
                return MediaObject.this.I;
        }

        public MediaObject setHasAudio(boolean var1) {
                MediaObject.this.I = var1;
                return MediaObject.this;
        }

        public MediaObject setMaskObject(MaskObject var1) {
                MediaObject.this.t = var1;
                return MediaObject.this;
        }

        public MaskObject getMaskObject() {
                return MediaObject.this.t;
        }

        public void setBlendEnabled(boolean var1) {
                MediaObject.this.Hamlet = var1;
        }

        public boolean isBlendEnabled() {
                return MediaObject.this.Hamlet;
        }

        public boolean setBlendParameters(MediaObject.BlendFactorType var1) {
                return MediaObject.this.setBlendParameters(var1, MediaObject.BlendFactorType.BLEND_GL_ONE_MINUS_SRC_ALPHA);
        }

        public boolean setBlendParameters(MediaObject.BlendFactorType var1, MediaObject.BlendFactorType var2) {
                return MediaObject.this.setBlendParameters(var1, var2, MediaObject.BlendEquationMode.EQUATION_GL_FUNC_ADD);
        }

        public boolean setBlendParameters(MediaObject.BlendFactorType var1, MediaObject.BlendFactorType var2, MediaObject.BlendEquationMode var3) {
                MediaObject.this.II = var1;
                MediaObject.this.ii = var2;
                MediaObject.this.What = var3;
                return true;
        }

        public MediaObject.BlendFactorType getBlendSrcFactor() {
                return MediaObject.this.II;
        }

        public MediaObject.BlendFactorType getBlendDstFactor() {
                return MediaObject.this.ii;
        }

        public MediaObject.BlendEquationMode getBlendMode() {
                return MediaObject.this.What;
        }

        public void setTag(Object var1) {
                MediaObject.this.is = var1;
        }

        public Object getTag() {
                return MediaObject.this.is;
        }

        public boolean isForceSWDecoder() {
                return RdVECore.isForceSWDecoder() ? true : MediaObject.this.d;
        }

        public MediaObject setForceSWDecoder(boolean var1) {
                MediaObject.this.d = var1;
                return MediaObject.this;
        }

        public static void getClipSrcRect(int var0, int var1, float var2, Rect var3) {
                M.getClipSrcRect(var0, var1, var2, var3);
        }

        public float getDisAspectRatio(float var1) {
                float var2 = var1;
                if (!MediaObject.this.i.isEmpty() && (MediaObject.this.i.width() != MediaObject.this.i.height() || MediaObject.this.i.width() != 1.0F)) {
                        var2 = MediaObject.this.i.width() / MediaObject.this.i.height();
                } else if (!MediaObject.this.Though.isEmpty()) {
                        var2 = MediaObject.this.Though.width() / MediaObject.this.Though.height();
                } else if (MediaObject.this.getWidth() != 0 && MediaObject.this.getHeight() != 0) {
                        if (MediaObject.this.getAngle() % 180 != 0) {
                                var2 = (float) MediaObject.this.getHeight() / (float) MediaObject.this.getWidth();
                        } else {
                                var2 = (float) MediaObject.this.getWidth() / (float) MediaObject.this.getHeight();
                        }
                }

                return constt.This(var2, 2);
        }

        public boolean isIndependentMixFactor() {
                return MediaObject.this.method;
        }

        public MediaObject setIndependentMixFactor(boolean var1) {
                MediaObject.this.method = var1;
                return MediaObject.this;
        }

        public MediaObject clone() {
                MediaObject var1 = new MediaObject();
                var1.setClipRectF(null != MediaObject.this.Though ? new RectF(MediaObject.this.Though) : null);
                var1.setSpeed(MediaObject.this.mine);
                var1.setAspectRatioFitMode(MediaObject.this.getAspectRatioFitMode());
                var1.setShowRectF(null != MediaObject.this.i ? new RectF(MediaObject.this.i) : null);
                var1.setMixFactor(MediaObject.this.acknowledge);
                var1.setAngle(MediaObject.this.The);
                var1.Tempest = MediaObject.this.Tempest;
                var1.setFlipType(MediaObject.this.V);
                var1.setHasAudio(MediaObject.this.I);
                var1.setTimeRange(MediaObject.this.of, MediaObject.this.darkness);
                var1.setAudioMute(MediaObject.this.madness);
                var1.setIntrinsicDuration(MediaObject.this.there);
                var1.be = MediaObject.this.be;
                var1.thiss = MediaObject.this.thiss;
                var1.thing = MediaObject.this.thing;
                var1.This = MediaObject.this.This;
                var1.yet = MediaObject.this.yet;
                var1.in = MediaObject.this.in;
                var1.setTag(MediaObject.this.is);
                var1.setTimelineRange(MediaObject.this.b, MediaObject.this.c);
                var1.setMaskObject(null != MediaObject.this.t ? MediaObject.this.t.clone() : null);

                try {
                        var1.changeFilterList(MediaObject.this.getFilterList());
                } catch (InvalidArgumentException var4) {
                }

                var1.setShowPointFs(MediaObject.this.name, MediaObject.this.That, MediaObject.this.which, MediaObject.this.we);
                var1.a = MediaObject.this.a;
                var1.any = MediaObject.this.any;
                var1.setBackgroundFilterType(MediaObject.this.other, MediaObject.this.word);
                var1.Hamlet = MediaObject.this.Hamlet;
                if (null != MediaObject.this.smell) {
                        int var2 = MediaObject.this.smell.size();

                        for (int var3 = 0; var3 < var2; ++var3) {
                                var1.addAnimationGroup(((AnimationGroup) MediaObject.this.smell.get(var3)).clone());
                        }
                }

                if (null != MediaObject.this.rose) {
                        var1.setEffectInfos(MediaObject.this.rose);
                }

                var1.setMusicFilterType(MediaObject.this.s);
                var1.setClearImageDefaultAnimation(MediaObject.this.By);
                return var1;
        }

        public int describeContents() {
                return 0;
        }

        public void writeToParcel(Parcel var1, int var2) {
                var1.writeString("181224mediaobj");
                var1.writeInt(3);
                var1.writeByte((byte) (MediaObject.this.By ? 1 : 0));
                var1.writeInt(MediaObject.this.s == null ? -1 : MediaObject.this.s.ordinal());
                var1.writeTypedList(MediaObject.this.rose);
                var1.writeString(MediaObject.this.thing);
                var1.writeFloat(MediaObject.this.of);
                var1.writeFloat(MediaObject.this.darkness);
                var1.writeByte((byte) (MediaObject.this.I ? 1 : 0));
                var1.writeInt(MediaObject.this.acknowledge);
                var1.writeFloat(MediaObject.this.mine);
                var1.writeInt(MediaObject.this.From == null ? -1 : MediaObject.this.From.ordinal());
                var1.writeInt(MediaObject.this.The);
                var1.writeInt(MediaObject.this.Tempest);
                var1.writeInt(MediaObject.this.V == null ? -1 : MediaObject.this.V.ordinal());
                var1.writeParcelable(MediaObject.this.i, var2);
                var1.writeParcelable(MediaObject.this.Though, var2);
                var1.writeInt(MediaObject.this.thiss);
                var1.writeInt(MediaObject.this.be);
                var1.writeInt(MediaObject.this.This == null ? -1 : MediaObject.this.This.ordinal());
                var1.writeByte((byte) (MediaObject.this.madness ? 1 : 0));
                var1.writeInt(MediaObject.this.yet);
                var1.writeFloat(MediaObject.this.there);
                var1.writeFloat(MediaObject.this.b);
                var1.writeFloat(MediaObject.this.c);
                var1.writeFloat(MediaObject.this.in);
                var1.writeTypedList(MediaObject.this.getFilterList());
                var1.writeTypedList(MediaObject.this.would);
                if (MediaObject.this.is instanceof Parcelable) {
                        var1.writeParcelable((Parcelable) MediaObject.this.is, var2);
                } else {
                        var1.writeParcelable((Parcelable) null, var2);
                }

                var1.writeParcelable(MediaObject.this.t, var2);
                var1.writeParcelable(MediaObject.this.name, var2);
                var1.writeParcelable(MediaObject.this.That, var2);
                var1.writeParcelable(MediaObject.this.which, var2);
                var1.writeParcelable(MediaObject.this.we, var2);
                var1.writeByte((byte) (MediaObject.this.a ? 1 : 0));
                var1.writeByte((byte) (MediaObject.this.any ? 1 : 0));
                var1.writeInt(MediaObject.this.other);
                var1.writeFloat(MediaObject.this.word);
                var1.writeTypedList(MediaObject.this.smell);
        }

        protected MediaObject(Parcel var1) {
                MediaObject.this.acknowledge = 50;
                MediaObject.this.mine = 1.0F;
                MediaObject.this.From = AspectRatioFitMode.KEEP_ASPECTRATIO;
                MediaObject.this.The = 0;
                MediaObject.this.Tempest = 0;
                MediaObject.this.V = FlipType.FLIP_TYPE_NONE;
                MediaObject.this.i = new RectF();
                MediaObject.this.Though = new RectF();
                MediaObject.this.madness = false;
                MediaObject.this.yet = 0;
                MediaObject.this.there = 0.0F;
                MediaObject.this.is = null;
                MediaObject.this.in = 1.0F;
                MediaObject.this.II = MediaObject.BlendFactorType.BLEND_GL_SRC_ALPHA;
                MediaObject.this.ii = MediaObject.BlendFactorType.BLEND_GL_ONE_MINUS_SRC_ALPHA;
                MediaObject.this.What = MediaObject.BlendEquationMode.EQUATION_GL_FUNC_ADD;
                MediaObject.this.s = null;
                MediaObject.this.a = true;
                MediaObject.this.rose = null;
                MediaObject.this.By = false;
                MediaObject.this.any = true;
                MediaObject.this.other = 65548;
                MediaObject.this.word = 0.1F;
                MediaObject.this.and = 0.0F;
                MediaObject.this.Juliet = "MediaObject";
                MediaObject.this.b = 0.0F;
                MediaObject.this.c = 0.0F;
                MediaObject.this.d = false;
                MediaObject.this.call = new neww(MediaObject.this);
                int var2 = var1.dataPosition();
                String var3 = var1.readString();
                int var4;
                int var5;
                if ("181224mediaobj".equals(var3)) {
                        var4 = var1.readInt();
                        if (var4 >= 3) {
                                MediaObject.this.By = var1.readByte() == 1;
                        }

                        if (var4 >= 2) {
                                var5 = var1.readInt();
                                MediaObject.this.s = var5 == -1 ? null : MusicFilterType.values()[var5];
                        }

                        MediaObject.this.rose = var1.createTypedArrayList(EffectInfo.CREATOR);
                } else {
                        MediaObject.this.rose = null;
                        var1.setDataPosition(var2);
                }

                MediaObject.this.thing = var1.readString();
                MediaObject.this.of = var1.readFloat();
                MediaObject.this.darkness = var1.readFloat();
                MediaObject.this.I = var1.readByte() != 0;
                MediaObject.this.acknowledge = var1.readInt();
                MediaObject.this.mine = var1.readFloat();
                var4 = var1.readInt();
                MediaObject.this.setAspectRatioFitMode(var4 == -1 ? null : AspectRatioFitMode.values()[var4]);
                MediaObject.this.The = var1.readInt();
                MediaObject.this.Tempest = var1.readInt();
                var5 = var1.readInt();
                MediaObject.this.V = var5 == -1 ? null : FlipType.values()[var5];
                MediaObject.this.i = (RectF) var1.readParcelable(RectF.class.getClassLoader());
                MediaObject.this.Though = (RectF) var1.readParcelable(RectF.class.getClassLoader());
                MediaObject.this.thiss = var1.readInt();
                MediaObject.this.be = var1.readInt();
                int var6 = var1.readInt();
                MediaObject.this.This = var6 == -1 ? null : MediaType.values()[var6];
                MediaObject.this.madness = var1.readByte() != 0;
                MediaObject.this.yet = var1.readInt();
                MediaObject.this.there = var1.readFloat();
                MediaObject.this.b = var1.readFloat();
                MediaObject.this.c = var1.readFloat();
                MediaObject.this.in = var1.readFloat();
                MediaObject.this.as = var1.createTypedArrayList(VisualFilterConfig.CREATOR);
                MediaObject.this.would = var1.createTypedArrayList(AnimationObject.CREATOR);
                MediaObject.this.is = var1.readParcelable(MediaObject.this.getClass().getClassLoader());
                MediaObject.this.t = (MaskObject) var1.readParcelable(MaskObject.class.getClassLoader());
                MediaObject.this.name = (PointF) var1.readParcelable(PointF.class.getClassLoader());
                MediaObject.this.That = (PointF) var1.readParcelable(PointF.class.getClassLoader());
                MediaObject.this.which = (PointF) var1.readParcelable(PointF.class.getClassLoader());
                MediaObject.this.we = (PointF) var1.readParcelable(PointF.class.getClassLoader());
                MediaObject.this.a = var1.readByte() != 0;
                MediaObject.this.any = var1.readByte() != 0;
                MediaObject.this.other = var1.readInt();
                MediaObject.this.word = var1.readFloat();
                MediaObject.this.smell = var1.createTypedArrayList(AnimationGroup.CREATOR);
        }

        public MediaObject moveToDraft(String var1) {
                if (FileUtils.isExist(var1)) {
                        if (!MediaObject.this.thing.contains(var1)) {
                                File var2 = new File(MediaObject.this.thing);
                                File var3 = new File(var1, var2.getName());
                                FileUtils.syncCopyFile(var2, var3, (IExport2) null);
                                MediaObject var4 = MediaObject.this.clone();
                                var4.thing = var3.getAbsolutePath();
                                return var4;
                        } else {
                                return MediaObject.this.clone();
                        }
                } else {
                        return null;
                }
        }

        public MusicFilterType getMusicFilterType() {
                return MediaObject.this.s;
        }

        public void setMusicFilterType(MusicFilterType var1) {
                if (MediaObject.this.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                        MediaObject.this.s = var1;
                        if (null != MediaObject.this.sweet) {
                                int var2 = null != var1 ? var1.ordinal() : MusicFilterType.MUSIC_FILTER_NORMAL.ordinal();
                                ((VideoObject) MediaObject.this.sweet).setAudioFilterType(var2);
                        }
                }

        }

        public neww getInternalObj() {
                return MediaObject.this.call;
        }

        public ArrayList<EffectInfo> getEffectInfos() {
                ArrayList var1 = new ArrayList();
                if (null != MediaObject.this.rose) {
                        var1.addAll(MediaObject.this.rose);
                }

                return var1;
        }

        public void setEffectInfos(ArrayList<EffectInfo> var1) {
                if (null == MediaObject.this.rose) {
                        MediaObject.this.rose = new ArrayList();
                } else {
                        MediaObject.this.rose.clear();
                }

                MediaObject.this.call.This(var1, MediaObject.this.rose, MediaObject.this.sweet);
        }

        public boolean isClearImageDefaultAnimation() {
                return MediaObject.this.By;
        }

        public void setClearImageDefaultAnimation(boolean var1) {
                MediaObject.this.By = var1;
        }

        public static enum BlendEquationMode {
                EQUATION_GL_FUNC_ADD;

                private BlendEquationMode() {
                }
        }

        public static enum BlendFactorType {
                BLEND_GL_ZERO,
                BLEND_GL_ONE,
                BLEND_GL_SRC_ALPHA,
                BLEND_GL_ONE_MINUS_SRC_ALPHA;

                private BlendFactorType() {
                }
        }
}
