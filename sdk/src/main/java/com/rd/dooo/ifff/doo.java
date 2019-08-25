package com.rd.dooo.ifff;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.BitmapFactory.Options;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.LruCache;

import com.rd.dooo.neww;
import com.rd.xpk.editor.modal.MGroup;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public class doo {
    private String This = "ImageAssetManager";
    private static final Object thing = new Object();
    private static final Object of = new Object();
    private Context darkness;
    private String I;
    private com.rd.dooo.doo acknowledge;
    private Map<String, neww> mine;
    private Map<String, Bitmap> From = new HashMap();
    private LruCache<String, Bitmap> The;
    private ArrayList<String> Tempest = null;
    private final int V = 20971520;
    private final int i = 10485760;
    private boolean Though = true;
    private LruCache<String, Bitmap> thiss;

    public void This(ArrayList<String> var1) {
        doo.this.Tempest = var1;
    }

    private void thing() {
        doo.this.thiss = new LruCache<String, Bitmap>(20971520) {
            protected int This(String var1, Bitmap var2) {
                if (null != var2 && !var2.isRecycled()) {
                    int var3 = var2.getByteCount();
                    return var3;
                } else {
                    return 0;
                }
            }

            protected void This(boolean var1, String var2, Bitmap var3, Bitmap var4) {
                super.entryRemoved(var1, var2, var3, var4);
                if (null != var3) {
                    var3.recycle();
                }

            }
        };
        doo.this.The = new LruCache<String, Bitmap>(10485760) {
            protected int This(String var1, Bitmap var2) {
                if (null != var2 && !var2.isRecycled()) {
                    int var3 = var2.getByteCount();
                    return var3;
                } else {
                    return 0;
                }
            }

            protected void This(boolean var1, String var2, Bitmap var3, Bitmap var4) {
                super.entryRemoved(var1, var2, var3, var4);
                if (null != var3) {
                    var3.recycle();
                }

            }
        };
    }

    public doo(Context var1, com.rd.dooo.doo var2, Map<String, neww> var3) {
        doo.this.darkness = var1;
        if (doo.this.Though) {
            doo.this.thing();
        }

        doo.this.mine = var3;
        doo.this.This(var2);
    }

    public void This(String var1) {
        doo.this.I = var1;
        if (!TextUtils.isEmpty(var1) && doo.this.I.charAt(doo.this.I.length() - 1) != '/') {
            doo.this.I = doo.this.I + '/';
        }

    }

    public void This(com.rd.dooo.doo var1) {
        doo.this.acknowledge = var1;
    }

    public void thing(String var1) {
        doo.this.acknowledge(var1);
    }

    public void of(String var1) {
        doo.this.I(var1);
    }

    public com.rd.dooo.doo.dooo darkness(String var1) {
        com.rd.dooo.doo.dooo var2;
        if (null != doo.this.Tempest && doo.this.Tempest.contains(var1)) {
            var2 = doo.this.acknowledge(var1);
        } else {
            var2 = doo.this.I(var1);
        }

        return var2;
    }

    private com.rd.dooo.doo.dooo I(String var1) {
        Bitmap var2;
        if (doo.this.Though) {
            var2 = (Bitmap) doo.this.thiss.get(var1);
        } else {
            var2 = (Bitmap) doo.this.From.get(var1);
        }

        if (var2 != null) {
            return new com.rd.dooo.ifff.doo.dooo(var2);
        } else {
            neww var3 = (neww) doo.this.mine.get(var1);
            if (var3 == null) {
                return null;
            } else if (doo.this.acknowledge != null) {
                com.rd.dooo.doo.dooo var10 = doo.this.acknowledge.This(var3);
                if (var10 != null && var10 instanceof com.rd.dooo.ifff.doo.dooo) {
                    doo.this.This(var1, ((com.rd.dooo.ifff.doo.dooo) var10).of());
                }

                return var10;
            } else {
                String var4 = var3.darkness();
                Options var5 = new Options();
                var5.inScaled = true;
                var5.inDensity = 160;
                if (var4.startsWith("data:") && var4.indexOf("base64,") > 0) {
                    byte[] var11;
                    try {
                        var11 = Base64.decode(var4.substring(var4.indexOf(44) + 1), 0);
                    } catch (IllegalArgumentException var8) {
                        Log.w("LOTTIE", "data URL did not have correct base64 format.", var8);
                        return null;
                    }

                    var2 = BitmapFactory.decodeByteArray(var11, 0, var11.length, var5);
                    return new com.rd.dooo.ifff.doo.dooo(doo.this.This(var1, var2));
                } else {
                    InputStream var6;
                    try {
                        if (TextUtils.isEmpty(doo.this.I)) {
                            throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
                        }

                        var6 = doo.this.darkness.getAssets().open(doo.this.I + var4);
                    } catch (IOException var9) {
                        Log.w("LOTTIE", "Unable to open asset.", var9);
                        return null;
                    }

                    var2 = BitmapFactory.decodeStream(var6, (Rect) null, var5);
                    doo.this.This(var1, var2);
                    return new com.rd.dooo.ifff.doo.dooo(var2);
                }
            }
        }
    }

    private com.rd.dooo.doo.dooo acknowledge(String var1) {
        Bitmap var2 = (Bitmap) doo.this.The.get(var1);
        if (var2 != null) {
            return new com.rd.dooo.ifff.doo.dooo(var2);
        } else {
            neww var3 = (neww) doo.this.mine.get(var1);
            if (var3 == null) {
                return null;
            } else if (doo.this.acknowledge != null) {
                com.rd.dooo.doo.dooo var10 = doo.this.acknowledge.thing(var3);
                if (var10 != null && var10 instanceof com.rd.dooo.ifff.doo.dooo) {
                    doo.this.This(var1, ((com.rd.dooo.ifff.doo.dooo) var10).of());
                }

                return var10;
            } else {
                String var4 = var3.darkness();
                Options var5 = new Options();
                var5.inScaled = true;
                var5.inDensity = 160;
                if (var4.startsWith("data:") && var4.indexOf("base64,") > 0) {
                    byte[] var11;
                    try {
                        var11 = Base64.decode(var4.substring(var4.indexOf(44) + 1), 0);
                    } catch (IllegalArgumentException var8) {
                        Log.w("LOTTIE", "data URL did not have correct base64 format.", var8);
                        return null;
                    }

                    var2 = BitmapFactory.decodeByteArray(var11, 0, var11.length, var5);
                    return new com.rd.dooo.ifff.doo.dooo(doo.this.thing(var1, var2));
                } else {
                    InputStream var6;
                    try {
                        if (TextUtils.isEmpty(doo.this.I)) {
                            throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
                        }

                        var6 = doo.this.darkness.getAssets().open(doo.this.I + var4);
                    } catch (IOException var9) {
                        Log.w("LOTTIE", "Unable to open asset.", var9);
                        return null;
                    }

                    var2 = BitmapFactory.decodeStream(var6, (Rect) null, var5);
                    doo.this.thing(var1, var2);
                    return new com.rd.dooo.ifff.doo.dooo(var2);
                }
            }
        }
    }

    public void This() {
        synchronized (thing) {
            if (doo.this.Though) {
                doo.this.thiss.evictAll();
            } else {
                Iterator var2 = doo.this.From.entrySet().iterator();

                while (var2.hasNext()) {
                    Entry var3 = (Entry) var2.next();
                    ((Bitmap) var3.getValue()).recycle();
                    var2.remove();
                }
            }
        }

        synchronized (of) {
            doo.this.The.evictAll();
        }

        if (null != doo.this.Tempest) {
            doo.this.Tempest.clear();
            doo.this.Tempest = null;
        }

    }

    public boolean This(Context var1) {
        return var1 == null && doo.this.darkness == null || var1 != null && doo.this.darkness.equals(var1);
    }

    private Bitmap This(String var1, Bitmap var2) {
        synchronized (thing) {
            if (var2 != null && !var2.isRecycled()) {
                return doo.this.Though ? (Bitmap) doo.this.thiss.put(var1, var2) : (Bitmap) doo.this.From.put(var1, var2);
            } else {
                return null;
            }
        }
    }

    private Bitmap thing(String var1, Bitmap var2) {
        synchronized (of) {
            return var2 != null && !var2.isRecycled() ? (Bitmap) doo.this.The.put(var1, var2) : null;
        }
    }

    public static class iff extends com.rd.dooo.doo.dooo<MGroup> {
        private MGroup thing;

        public iff(MGroup var1) {
            this.thing = var1;
        }

        public MGroup of() {
            return this.thing;
        }

        @Override
        public MGroup This() {
            return thing;
        }
    }

    public static class dooo extends com.rd.dooo.doo.dooo<Bitmap> {
        private Bitmap thing;

        public com.rd.dooo.ifff.doo.dooo This(Bitmap var1) {
            this.thing = var1;
            if (var1 != null) {
                this.This.set(var1.getWidth(), var1.getHeight());
            }

            return this;
        }

        public dooo(Bitmap var1) {
            this.This(var1);
        }

        public Bitmap of() {
            return this.thing;
        }

        @Override
        public Bitmap This() {
            return this.thing;
        }
    }
}
