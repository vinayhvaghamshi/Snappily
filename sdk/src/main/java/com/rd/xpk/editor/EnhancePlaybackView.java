package com.rd.xpk.editor;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.media.AudioManager.OnAudioFocusChangeListener;
import android.util.AttributeSet;
import android.view.SurfaceHolder;

import com.rd.xpk.editor.EnhanceVideoEditor.charr;
import com.rd.xpk.editor.EnhanceVideoEditor.forr;
import com.rd.xpk.editor.EnhanceVideoEditor.iff;
import com.rd.xpk.editor.EnhanceVideoEditor.intt;
import com.rd.xpk.editor.EnhanceVideoEditor.tryy;
import com.rd.xpk.editor.modal.AudioObject;
import com.rd.xpk.editor.modal.M;
import com.rd.xpk.editor.modal.VisualM;
import com.rd.xpk.editor.utils.EditorUtils;
import com.rd.xpk.view.GL2ViewBase;

import java.util.ArrayList;
import java.util.Iterator;

public class EnhancePlaybackView extends GL2ViewBase implements com.rd.xpk.editor.doo {
    public static final int INFO_WHAT_PLAYBACK_PREPARING = 2;
    private SurfaceRenderer This;
    private EnhanceVideoEditor thing;
    private boolean of;
    private boolean darkness;
    private boolean I;
    protected EnhancePlaybackView.doo m_listener;
    protected int m_nVideoWidth;
    protected int m_nVideoHeight;
    private charr acknowledge;
    private ArrayList<AudioObject> mine;
    private boolean From;
    private boolean The;
    private boolean Tempest;
    protected boolean m_bGotError;
    private int V = -1;
    private boolean i;
    private float Though = 0.0F;
    private forr thiss;
    private int be = 640;
    private AudioManager madness;
    private boolean yet;
    private int there = 409600;
    private boolean is = true;
    private int method;
    private int in = 0;
    private int t = 0;
    private int Hamlet = 16;
    private intt II;
    private tryy ii;
    private com.rd.xpk.editor.EnhanceVideoEditor.doo What;
    private iff s;
    private Runnable a;
    private OnAudioFocusChangeListener name;

    public int getPreviewFrameRate() {
        return EnhancePlaybackView.this.in;
    }

    public EnhancePlaybackView setPreviewFrameRate(int var1) {
        EnhancePlaybackView.this.in = var1;
        return EnhancePlaybackView.this;
    }

    public int getGetProgressDelayTime() {
        return EnhancePlaybackView.this.Hamlet;
    }

    public EnhancePlaybackView setGetProgressDelayTime(int var1) {
        EnhancePlaybackView.this.Hamlet = var1;
        return EnhancePlaybackView.this;
    }

    public void setAutoRepeat(boolean var1) {
        EnhancePlaybackView.this.Tempest = var1;
        if (EnhancePlaybackView.this.of && EnhancePlaybackView.this.thing != null) {
            EnhancePlaybackView.this.thing.setAutoRepeat(var1);
        }

    }

    public boolean getAutoRepeat() {
        return EnhancePlaybackView.this.Tempest;
    }

    public int getVideoWidth() {
        return EnhancePlaybackView.this.m_nVideoWidth;
    }

    public int getVideoHeight() {
        return EnhancePlaybackView.this.m_nVideoHeight;
    }

    public void setFixedAspectRatio(float var1) {
        EnhancePlaybackView.this.Though = var1;
    }

    public int getMaximumＷＨ() {
        return EnhancePlaybackView.this.be;
    }

    public void setMaximumWH(int var1) {
        EnhancePlaybackView.this.be = var1;
    }

    public boolean isCalcSquare() {
        return EnhancePlaybackView.this.is;
    }

    public void setCalcSquare(boolean var1) {
        EnhancePlaybackView.this.is = var1;
    }

    /**
     * @deprecated
     */
    @Deprecated
    public boolean setFilterType(int var1) {
        return EnhancePlaybackView.this.thing != null ? EnhancePlaybackView.this.thing.setFilterType(var1) : false;
    }

    public boolean isClearFirst() {
        return EnhancePlaybackView.this.This != null ? EnhancePlaybackView.this.This.This() : false;
    }

    public void setClearFirst(boolean var1) {
        if (EnhancePlaybackView.this.This != null) {
            EnhancePlaybackView.this.This.This(var1);
        }

    }

    public void setLayoutMode(int var1) {
        if (EnhancePlaybackView.this.This != null) {
            EnhancePlaybackView.this.This.thing(var1);
        }

    }

    public int getSWDecoderSize() {
        return EnhancePlaybackView.this.there;
    }

    public void setSWDecoderSize(int var1) {
        EnhancePlaybackView.this.there = var1;
    }

    @SuppressLint("WrongConstant")
    public EnhancePlaybackView(Context var1, AttributeSet var2) {
        super(var1, var2);
        EnhancePlaybackView.this.II = new intt() {
            public void onPrepared(EnhanceVideoEditor var1) {
                EnhancePlaybackView.this.onPrepared(var1);
            }
        };
        EnhancePlaybackView.this.ii = new tryy() {
            public void onVideoSizeChanged(EnhanceVideoEditor var1, int var2, int var3) {
                EnhancePlaybackView.this.m_nVideoWidth = var2;
                EnhancePlaybackView.this.m_nVideoHeight = var3;
                if (null != EnhancePlaybackView.this.This) {
                    EnhancePlaybackView.this.This.This((float) EnhancePlaybackView.this.m_nVideoWidth / (float) EnhancePlaybackView.this.m_nVideoHeight);
                }

            }
        };
        EnhancePlaybackView.this.What = new com.rd.xpk.editor.EnhanceVideoEditor.doo() {
            public void onCompletion(EnhanceVideoEditor var1) {
                EnhancePlaybackView.this.onCompletion(var1);
            }
        };
        EnhancePlaybackView.this.s = new iff() {
            public boolean onError(EnhanceVideoEditor var1, int var2, int var3) {
                EnhancePlaybackView.this.darkness = false;
                EnhancePlaybackView.this.m_bGotError = true;
                EnhancePlaybackView.this.removeCallbacks(EnhancePlaybackView.this.a);
                return EnhancePlaybackView.this.m_listener != null ? EnhancePlaybackView.this.m_listener.onPlayerError(EnhancePlaybackView.this, var2, var3) : false;
            }
        };
        EnhancePlaybackView.this.a = new Runnable() {
            public void run() {
                if (EnhancePlaybackView.this.m_listener != null) {
                    EnhancePlaybackView.this.m_listener.onGetCurrentPosition(EnhancePlaybackView.this, EnhancePlaybackView.this.getCurrentPosition());
                    if (EnhancePlaybackView.this.isPlaying()) {
                        EnhancePlaybackView.this.postDelayed(this, (long) EnhancePlaybackView.this.Hamlet);
                    }
                }

            }
        };
        EnhancePlaybackView.this.name = new OnAudioFocusChangeListener() {
            public void onAudioFocusChange(int var1) {
                if (var1 == -2) {
                    if (EnhancePlaybackView.this.isPlaying()) {
                        EnhancePlaybackView.this.pause();
                    }
                } else if (var1 == 1) {
                    EnhancePlaybackView.this.start();
                } else if (var1 == -1) {
                    if (EnhancePlaybackView.this.isPlaying()) {
                        EnhancePlaybackView.this.pause();
                    }

                    EnhancePlaybackView.this.I();
                } else if (var1 == 1) {
                    if (EnhancePlaybackView.this.isPlaying()) {
                        EnhancePlaybackView.this.pause();
                    }
                } else if (var1 == 0 && EnhancePlaybackView.this.isPlaying()) {
                    EnhancePlaybackView.this.pause();
                }

            }
        };
        EnhancePlaybackView.this.mine = new ArrayList();
        if (EditorUtils.hasMarshmallow()) {
            EnhancePlaybackView.this.madness = (AudioManager) var1.getSystemService(AudioManager.class);
        } else {
            EnhancePlaybackView.this.madness = (AudioManager) var1.getSystemService("audio");
        }

    }

    public void onPause() {
    }

    public void onResume() {
    }

    public synchronized boolean addDataSource(M var1) {
        if (!EnhancePlaybackView.this.of && var1 != null) {
            if (null == EnhancePlaybackView.this.acknowledge) {
                EnhancePlaybackView.this.acknowledge = new charr();
            }

            return EnhancePlaybackView.this.acknowledge.add(var1);
        } else {
            return false;
        }
    }

    public synchronized boolean addAudioSource(AudioObject var1, boolean var2) {
        if (var2) {
            if (EnhancePlaybackView.this.acknowledge != null) {
                ArrayList var3 = new ArrayList();
                Iterator var4 = EnhancePlaybackView.this.acknowledge.iterator();

                M var5;
                while (var4.hasNext()) {
                    var5 = (M) var4.next();
                    if (var5 instanceof AudioObject) {
                        var3.add(var5);
                    }
                }

                var4 = var3.iterator();

                while (var4.hasNext()) {
                    var5 = (M) var4.next();
                    EnhancePlaybackView.this.acknowledge.remove(var5);
                }
            }

            EnhancePlaybackView.this.mine.clear();
        }

        if (null != var1) {
            EnhancePlaybackView.this.mine.add(var1);
        }

        return EnhancePlaybackView.this.thing != null ? EnhancePlaybackView.this.thing.addAudioSource(var1, var2) : false;
    }

    public boolean updatePreparedSource(M var1, boolean var2) {
        return EnhancePlaybackView.this.updatePreparedSource((M) null, var1, var2);
    }

    public boolean updatePreparedSource(M var1, M var2, boolean var3) {
        if (EnhancePlaybackView.this.of && EnhancePlaybackView.this.thing != null) {
            boolean var4 = false;
            if (var2 != null) {
                var4 = var2 instanceof VisualM && ((VisualM) var2).getParentGroup() != null;
                if (!var4) {
                    EnhancePlaybackView.this.acknowledge.add(var2);
                    if (null == var1) {
                        var1 = EnhancePlaybackView.this.acknowledge.This(var2.getId());
                    }
                }
            }

            if (var4 && var1 != null && var2.getId() == var1.getId()) {
                var1 = null;
            }

            boolean var5 = EnhancePlaybackView.this.thing.isPlaying();

            boolean var6;
            try {
                if (var5) {
                    EnhancePlaybackView.this.thing.pause();
                }

                var6 = EnhancePlaybackView.this.thing.This(var1, var2, var3);
            } finally {
                if (var1 != null && var2 != null && var1.getId() != var2.getId()) {
                    EnhancePlaybackView.this.acknowledge.remove(var1);
                }

                if (var5) {
                    EnhancePlaybackView.this.thing.start();
                }

            }

            return var6;
        } else {
            return false;
        }
    }

    public boolean refresh() {
        return EnhancePlaybackView.this.of && EnhancePlaybackView.this.thing != null ? EnhancePlaybackView.this.thing.This() : false;
    }

    public void setBackgroundColor(int var1) {
        if (null != EnhancePlaybackView.this.This) {
            EnhancePlaybackView.this.This.This(var1);
        }

    }

    public void setBackground(Drawable var1) {
    }

    public void start() {
        EnhancePlaybackView.this.This(false);
    }

    private void This(boolean var1) {
        try {
            if (EnhancePlaybackView.this.of && null != EnhancePlaybackView.this.thing) {
                if (!var1) {
                    EnhancePlaybackView.this.darkness();
                    EnhancePlaybackView.this.setKeepScreenOn(true);
                    EnhancePlaybackView.this.removeCallbacks(EnhancePlaybackView.this.a);
                    EnhancePlaybackView.this.postDelayed(EnhancePlaybackView.this.a, (long) EnhancePlaybackView.this.Hamlet);
                    EnhancePlaybackView.this.This(3);
                }

                if (!EnhancePlaybackView.this.isPlaying()) {
                    EnhancePlaybackView.this.thing.start();
                }
            } else {
                EnhancePlaybackView.this.From = true;
                EnhancePlaybackView.this.of();
            }
        } catch (Exception var3) {
            var3.printStackTrace();
        }

    }

    public boolean isPlaying() {
        return null != EnhancePlaybackView.this.thing ? EnhancePlaybackView.this.thing.isPlaying() : false;
    }

    public void pause() {
        if (!EnhancePlaybackView.this.of) {
            EnhancePlaybackView.this.of();
            EnhancePlaybackView.this.The = true;
        } else if (EnhancePlaybackView.this.thing != null) {
            EnhancePlaybackView.this.thing.pause();
            EnhancePlaybackView.this.removeCallbacks(EnhancePlaybackView.this.a);
            EnhancePlaybackView.this.setKeepScreenOn(false);
            EnhancePlaybackView.this.The = false;
        }

    }

    public void stop() {
        if (EnhancePlaybackView.this.of && EnhancePlaybackView.this.thing != null) {
            EnhancePlaybackView.this.thing.stop();
        }

        EnhancePlaybackView.this.removeCallbacks(EnhancePlaybackView.this.a);
        EnhancePlaybackView.this.setKeepScreenOn(false);
        EnhancePlaybackView.this.This(-2147483648);
    }

    public void reset() {
        if (null != EnhancePlaybackView.this.acknowledge) {
            EnhancePlaybackView.this.acknowledge.resetSortWeight();
            EnhancePlaybackView.this.acknowledge.clear();
            EnhancePlaybackView.this.acknowledge = null;
        }

        EnhancePlaybackView.this.mine.clear();
        EnhancePlaybackView.this.removeCallbacks(EnhancePlaybackView.this.a);
        EnhancePlaybackView.this.thing(false);
    }

    public boolean setAudioNsLevel(int var1) {
        if (EnhancePlaybackView.this.of && EnhancePlaybackView.this.thing != null) {
            return EnhancePlaybackView.this.thing.setAudioNsLevel(var1);
        } else if (var1 >= 0 && var1 <= 3) {
            EnhancePlaybackView.this.method = var1;
            return true;
        } else {
            return false;
        }
    }

    public int getAudioNsLevel() {
        return EnhancePlaybackView.this.of && EnhancePlaybackView.this.thing != null ? EnhancePlaybackView.this.thing.getAudioNsLevel() : EnhancePlaybackView.this.method;
    }

    public int registerCustomFilter(com.rd.xpk.editor.modal.iff var1) {
        return EnhancePlaybackView.this.of && EnhancePlaybackView.this.thing != null ? EnhancePlaybackView.this.thing.registerCustomFilter(var1) : -4;
    }

    public void seekTo(int var1, int var2) {
        if (!EnhancePlaybackView.this.of) {
            EnhancePlaybackView.this.of();
            EnhancePlaybackView.this.V = var1;
            EnhancePlaybackView.this.t = var2;
        } else if (EnhancePlaybackView.this.thing != null) {
            EnhancePlaybackView.this.thing.seekTo(var1, var2);
        }

    }

    public int getCurrentPosition() {
        return EnhancePlaybackView.this.of && EnhancePlaybackView.this.thing != null ? EnhancePlaybackView.this.thing.getCurrentPostion() : 0;
    }

    public int getDuration() {
        return null != EnhancePlaybackView.this.thing ? EnhancePlaybackView.this.thing.getDuration() : 0;
    }

    public EnhanceVideoEditor getVideoEditor() {
        return EnhancePlaybackView.this.thing;
    }

    public boolean getSnapshot(int var1, Bitmap var2) {
        return EnhancePlaybackView.this.thing != null ? EnhancePlaybackView.this.thing.getSnapshot(var1, var2) : false;
    }

    public void setOnPlaybackListener(EnhancePlaybackView.doo var1) {
        EnhancePlaybackView.this.m_listener = var1;
    }

    private synchronized boolean of() {
        if (EnhancePlaybackView.this.I && !EnhancePlaybackView.this.darkness && !EnhancePlaybackView.this.i && EnhancePlaybackView.this.acknowledge != null) {
            if (EnhancePlaybackView.this.acknowledge.size() <= 0) {
                EnhancePlaybackView.this.darkness = false;
                EnhancePlaybackView.this.m_bGotError = true;
                EnhancePlaybackView.this.removeCallbacks(EnhancePlaybackView.this.a);
                return EnhancePlaybackView.this.m_listener != null ? EnhancePlaybackView.this.m_listener.onPlayerError(EnhancePlaybackView.this, -275, 0) : false;
            } else {
                if (null != EnhancePlaybackView.this.thiss) {
                    EnhancePlaybackView.this.thiss.onInfo((EnhanceVideoEditor) null, 2, 0, (Object) null);
                }

                EnhancePlaybackView.this.This(false, false);
                EnhancePlaybackView.this.thing = new EnhanceVideoEditor(EnhancePlaybackView.this.getContext());
                EnhancePlaybackView.this.thing.setOnPreparedListener(EnhancePlaybackView.this.II);
                EnhancePlaybackView.this.thing.setOnVideoSizeChangedListener(EnhancePlaybackView.this.ii);
                EnhancePlaybackView.this.thing.setOnCompletionListener(EnhancePlaybackView.this.What);
                EnhancePlaybackView.this.thing.setOnErrorListener(EnhancePlaybackView.this.s);
                EnhancePlaybackView.this.thing.setOnInfoListener(EnhancePlaybackView.this.thiss);
                EnhanceVideoEditor.sortDataSources(EnhancePlaybackView.this.acknowledge);

                int var1;
                for (var1 = 0; var1 < EnhancePlaybackView.this.acknowledge.size(); ++var1) {
                    EnhancePlaybackView.this.thing.addDataSource((M) EnhancePlaybackView.this.acknowledge.get(var1));
                }

                Iterator var3 = EnhancePlaybackView.this.mine.iterator();

                while (var3.hasNext()) {
                    AudioObject var2 = (AudioObject) var3.next();
                    EnhancePlaybackView.this.thing.addDataSource(var2);
                }

                EnhancePlaybackView.this.thing.setDisplay(EnhancePlaybackView.this.This);
                EnhancePlaybackView.this.thing.setMaximumWH(EnhancePlaybackView.this.be);
                EnhancePlaybackView.this.thing.setAudioNsLevel(EnhancePlaybackView.this.method);
                var1 = EnhancePlaybackView.this.in <= 0 ? This() : EnhancePlaybackView.this.in;
                EnhancePlaybackView.this.thing.This(EnhancePlaybackView.this.Tempest, EnhancePlaybackView.this.Though, var1, EnhancePlaybackView.this.there, false, EnhancePlaybackView.this.isCalcSquare());
                EnhancePlaybackView.this.darkness = true;
                EnhancePlaybackView.this.of = false;
                return true;
            }
        } else {
            return false;
        }
    }

    static int This() {
        return EditorUtils.hasKITKAT() ? 30 : 20;
    }

    protected void onCompletion(EnhanceVideoEditor var1) {
        if (EnhancePlaybackView.this.m_listener != null) {
            if (!EnhancePlaybackView.this.m_bGotError) {
                EnhancePlaybackView.this.m_listener.onGetCurrentPosition(EnhancePlaybackView.this, EnhancePlaybackView.this.getDuration());
            }

            EnhancePlaybackView.this.m_listener.onPlayerCompletion(EnhancePlaybackView.this);
        }

        EnhancePlaybackView.this.removeCallbacks(EnhancePlaybackView.this.a);
        EnhancePlaybackView.this.This(-2147483648);
    }

    private void This(int var1) {
        if (EnhancePlaybackView.this.getContext() instanceof Activity) {
            Activity var2 = (Activity) EnhancePlaybackView.this.getContext();
            var2.setVolumeControlStream(var1);
        }

    }

    protected void onPrepared(EnhanceVideoEditor var1) {
        synchronized (EnhancePlaybackView.this) {
            EnhancePlaybackView.this.of = true;
            EnhancePlaybackView.this.darkness = false;
            if (EnhancePlaybackView.this.V >= 0) {
                EnhancePlaybackView.this.seekTo(EnhancePlaybackView.this.V, EnhancePlaybackView.this.t);
                EnhancePlaybackView.this.V = -1;
            } else if (!EnhancePlaybackView.this.The && !EnhancePlaybackView.this.From) {
                EnhancePlaybackView.this.seekTo(0, 0);
            }

            if (EnhancePlaybackView.this.From) {
                EnhancePlaybackView.this.From = false;
                EnhancePlaybackView.this.start();
            }

            if (EnhancePlaybackView.this.The) {
                EnhancePlaybackView.this.pause();
            }

            if (EnhancePlaybackView.this.m_listener != null) {
                EnhancePlaybackView.this.m_listener.onPlayerPrepared(EnhancePlaybackView.this);
            }

        }
    }

    public void cleanUp() {
        EnhancePlaybackView.this.stop();
        EnhancePlaybackView.this.reset();
        if (null != EnhancePlaybackView.this.This) {
            EnhancePlaybackView.this.This.release();
            EnhancePlaybackView.this.This = null;
        }

        EnhancePlaybackView.this.thing(true);
    }

    private void thing(boolean var1) {
        EnhancePlaybackView.this.This(var1, true);
    }

    private void This(boolean var1, boolean var2) {
        synchronized (EnhancePlaybackView.this) {
            EnhancePlaybackView.this.i = true;
            EnhancePlaybackView.this.m_bGotError = false;
            if (var2) {
                EnhancePlaybackView.this.The = false;
                EnhancePlaybackView.this.From = false;
                EnhancePlaybackView.this.V = -1;
            }

            if (EnhancePlaybackView.this.thing != null) {
                if (EnhancePlaybackView.this.thing.isPlaying()) {
                    EnhancePlaybackView.this.thing.stop();
                }

                EnhancePlaybackView.this.thing.reset();
                EnhancePlaybackView.this.thing.release();
                EnhancePlaybackView.this.thing = null;
                EnhancePlaybackView.this.removeCallbacks(EnhancePlaybackView.this.a);
                EnhancePlaybackView.this.of = false;
                EnhancePlaybackView.this.darkness = false;
            }

            if (var1) {
                EnhancePlaybackView.this.a = null;
                EnhancePlaybackView.this.m_listener = null;
                EnhancePlaybackView.this.thiss = null;
            }

            EnhancePlaybackView.this.method = 0;
            EnhancePlaybackView.this.setKeepScreenOn(false);
            EnhancePlaybackView.this.i = false;
            EnhancePlaybackView.this.I();
        }

        System.gc();
    }

    protected void initRenderer(boolean var1, int var2, int var3) {
        if (!com.rd.xpk.editor.utils.doo.isLibraryLoaded()) {
            throw new IllegalStateException("RdVECore not initialized!");
        } else {
            EnhancePlaybackView.this.setEGLContextClientVersion(3);
            EnhancePlaybackView.this.setEGLConfigChooser(var1, var2, var3);
            EnhancePlaybackView.this.This = new SurfaceRenderer(EnhancePlaybackView.this);
            EnhancePlaybackView.this.setRenderer(EnhancePlaybackView.this.This);
        }
    }

    public void surfaceCreated(SurfaceHolder var1) {
        super.surfaceCreated(var1);
        EnhancePlaybackView.this.I = true;
        EnhancePlaybackView.this.of();
    }

    public void surfaceDestroyed(SurfaceHolder var1) {
        EnhancePlaybackView.this.I = false;
        EnhancePlaybackView.this.thing(false);
        super.surfaceDestroyed(var1);
    }

    public void setOnInfoListener(forr var1) {
        EnhancePlaybackView.this.thiss = var1;
    }

    public boolean isRequestAudioFocus() {
        return EnhancePlaybackView.this.yet;
    }

    public void setRequestAudioFocus(boolean var1) {
        EnhancePlaybackView.this.yet = var1;
    }

    private boolean darkness() {
        if (EnhancePlaybackView.this.yet) {
            return EnhancePlaybackView.this.madness.requestAudioFocus(EnhancePlaybackView.this.name, 3, 1) == 1;
        } else {
            return false;
        }
    }

    private void I() {
        if (EnhancePlaybackView.this.yet) {
            EnhancePlaybackView.this.madness.abandonAudioFocus(EnhancePlaybackView.this.name);
        }

    }

    public interface doo {
        void onPlayerPrepared(EnhancePlaybackView var1);

        boolean onPlayerError(EnhancePlaybackView var1, int var2, int var3);

        void onPlayerCompletion(EnhancePlaybackView var1);

        void onGetCurrentPosition(EnhancePlaybackView var1, int var2);
    }
}
