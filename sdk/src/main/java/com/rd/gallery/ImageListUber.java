package com.rd.gallery;

import android.net.Uri;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.PriorityQueue;

public class ImageListUber implements IImageList {
    private  IImageList[] This;
    private  PriorityQueue<ImageListUber.forr> thing;
    private long[] of;
    private int darkness;
    private int[] I;
    private int acknowledge;
    private boolean mine;

    public ImageListUber(IImageList[] var1, int var2, boolean var3) {
        this.This = (IImageList[])var1.clone();
        this.thing = new PriorityQueue(4, (Comparator)(var2 == 1 ? new ImageListUber.doo() : new ImageListUber.iff()));
        this.of = new long[16];
        this.darkness = 0;
        this.I = new int[this.This.length];
        this.acknowledge = -1;
        this.thing.clear();
        this.mine = var3;
        if (!this.mine) {
            int var4 = 0;

            for(int var5 = this.This.length; var4 < var5; ++var4) {
                IImageList var6 = this.This[var4];
                ImageListUber.forr var7 = new ImageListUber.forr(var6, var4);
                if (var7.This()) {
                    this.thing.add(var7);
                }
            }
        }

    }

    public HashMap<String, String> getBucketIds() {
        HashMap var1 = new HashMap();
        IImageList[] var2 = this.This;
        int var3 = var2.length;

        for(int var4 = 0; var4 < var3; ++var4) {
            IImageList var5 = var2[var4];
            var1.putAll(var5.getBucketIds());
        }

        return var1;
    }

    public HashMap<String, String> getDCIMBucketIds() {
        LinkedHashMap var1 = new LinkedHashMap();
        IImageList[] var2 = this.This;
        int var3 = var2.length;

        for(int var4 = 0; var4 < var3; ++var4) {
            IImageList var5 = var2[var4];
            var1.putAll(var5.getDCIMBucketIds());
        }

        return var1;
    }

    public int getCount() {
        int var1 = 0;
        IImageList[] var2 = this.This;
        int var3 = var2.length;

        for(int var4 = 0; var4 < var3; ++var4) {
            IImageList var5 = var2[var4];
            var1 += var5.getCount();
        }

        return var1;
    }

    public boolean isEmpty() {
        IImageList[] var1 = this.This;
        int var2 = var1.length;

        for(int var3 = 0; var3 < var2; ++var3) {
            IImageList var4 = var1[var3];
            if (!var4.isEmpty()) {
                return false;
            }
        }

        return true;
    }

    public IImage getImageAt(int var1) {
        int var4;
        int var5;
        if (this.mine) {
            IImage var11 = null;
            IImageList[] var12 = this.This;
            var4 = var12.length;

            for(var5 = 0; var5 < var4; ++var5) {
                IImageList var15 = var12[var5];
                if (var1 >= 0 && var1 < var15.getCount() && (var11 == null || var15.getImageAt(var1).getDateTaken() > var11.getDateTaken())) {
                    var11 = var15.getImageAt(var1);
                }
            }

            return var11;
        } else if (var1 >= 0 && var1 <= this.getCount()) {
            int[] var2 = this.I;
            Arrays.fill(var2, 0);
            int var3 = 0;
            var4 = 0;

            for(var5 = this.darkness; var4 < var5; ++var4) {
                long var6 = this.of[var4];
                int var8 = (int)(var6 & -1L);
                int var9 = (int)(var6 >> 32);
                if (var3 + var8 > var1) {
                    int var10 = this.I[var9] + (var1 - var3);
                    return this.This[var9].getImageAt(var10);
                }

                var3 += var8;
                int[] var10000 = this.I;
                var10000[var9] += var8;
            }

            while(true) {
                ImageListUber.forr var13 = this.This();
                if (var13 == null) {
                    return null;
                }

                if (var3 == var1) {
                    IImage var14 = var13.of;
                    if (var13.This()) {
                        this.thing.add(var13);
                    }

                    return var14;
                }

                if (var13.This()) {
                    this.thing.add(var13);
                }

                ++var3;
            }
        } else {
            throw new IndexOutOfBoundsException("index " + var1 + " out of range max is " + this.getCount());
        }
    }

    private ImageListUber.forr This() {
        ImageListUber.forr var1 = (ImageListUber.forr)this.thing.poll();
        if (var1 == null) {
            return null;
        } else {
            if (var1.This == this.acknowledge) {
                int var2 = this.darkness - 1;
                int var10002 = (int) this.of[var2]++;
            } else {
                this.acknowledge = var1.This;
                if (this.of.length == this.darkness) {
                    long[] var3 = new long[this.darkness * 2];
                    System.arraycopy(this.of, 0, var3, 0, this.darkness);
                    this.of = var3;
                }

                this.of[this.darkness++] = (long)this.acknowledge << 32 | 1L;
            }

            return var1;
        }
    }

    public IImage getImageForUri(Uri var1) {
        IImageList[] var2 = this.This;
        int var3 = var2.length;

        for(int var4 = 0; var4 < var3; ++var4) {
            IImageList var5 = var2[var4];
            IImage var6 = var5.getImageForUri(var1);
            if (var6 != null) {
                return var6;
            }
        }

        return null;
    }

    private void This(int var1) {
        int var2 = 0;
        int var3 = 0;

        for(int var4 = this.darkness; var3 < var4; ++var3) {
            long var5 = this.of[var3];
            int var7 = (int)(var5 & -1L);
            if (var2 + var7 > var1) {
                this.of[var3] = var5 - 1L;
                break;
            }

            var2 += var7;
        }

    }

    private boolean This(IImage var1, int var2) {
        IImageList var3 = var1.getContainer();
        if (var3 != null && var3.removeImage(var1)) {
            this.This(var2);
            return true;
        } else {
            return false;
        }
    }

    public boolean removeImage(IImage var1) {
        return this.This(var1, this.getImageIndex(var1));
    }

    public boolean removeImageAt(int var1) {
        IImage var2 = this.getImageAt(var1);
        return var2 == null ? false : this.This(var2, var1);
    }

    public synchronized int getImageIndex(IImage var1) {
        IImageList var2 = var1.getContainer();
        int var3 = Util.indexOf(this.This, var2);
        if (var3 == -1) {
            throw new IllegalArgumentException();
        } else {
            int var4 = var2.getImageIndex(var1);
            int var5 = 0;
            int var6 = 0;

            for(int var7 = this.darkness; var6 < var7; ++var6) {
                long var8 = this.of[var6];
                int var10 = (int)(var8 & -1L);
                int var11 = (int)(var8 >> 32);
                if (var11 == var3) {
                    if (var4 < var10) {
                        return var5 + var4;
                    }

                    var4 -= var10;
                }

                var5 += var10;
            }

            while(true) {
                ImageListUber.forr var12 = this.This();
                if (var12 == null) {
                    return -1;
                }

                if (var12.of == var1) {
                    if (var12.This()) {
                        this.thing.add(var12);
                    }

                    return var5;
                }

                if (var12.This()) {
                    this.thing.add(var12);
                }

                ++var5;
            }
        }
    }

    public void close() {
        int var1 = 0;

        for(int var2 = this.This.length; var1 < var2; ++var1) {
            this.This[var1].close();
        }

    }

    private static class forr {
        private int darkness = -1;
        private final IImageList I;
        int This;
        long thing;
        IImage of;

        public forr(IImageList var1, int var2) {
            this.I = var1;
            this.This = var2;
        }

        public boolean This() {
            if (this.darkness >= this.I.getCount() - 1) {
                return false;
            } else {
                this.of = this.I.getImageAt(++this.darkness);
                this.thing = this.of.getDateTaken();
                return true;
            }
        }
    }

    private static class doo implements Comparator<ImageListUber.forr> {
        private doo() {
        }

        public int This(ImageListUber.forr var1, ImageListUber.forr var2) {
            if (var1.thing != var2.thing) {
                return var1.thing < var2.thing ? -1 : 1;
            } else {
                return var1.This - var2.This;
            }
        }

        @Override
        public int compare(forr obj1, forr obj2) {
            if (obj1 == obj2) {
                return 0;
            }
            if (obj1 == null) {
                return -1;
            }
            if (obj2 == null) {
                return 1;
            }
            return 0;
        }
    }

    private static class iff implements Comparator<ImageListUber.forr> {
        private iff() {
        }

        public int This(ImageListUber.forr var1, ImageListUber.forr var2) {
            if (var1.thing != var2.thing) {
                return var1.thing < var2.thing ? 1 : -1;
            } else {
                return var1.This - var2.This;
            }
        }

        @Override
        public int compare(forr obj1, forr obj2) {
            if (obj1 == obj2) {
                return 0;
            }
            if (obj1 == null) {
                return -1;
            }
            if (obj2 == null) {
                return 1;
            }
            return 0;
        }
    }
}
