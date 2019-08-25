package com.rd.xpk.dooo.dooo;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcel;
import android.util.SparseArray;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public final class iff {
    private Parcel This = Parcel.obtain();

    public static iff This() {
        return new iff();
    }

    private iff() {
    }

    public void thing() {
        this.This.recycle();
    }

    public byte[] of() {
        return this.This.marshall();
    }

    public void This(byte[] var1, int var2, int var3) {
        this.This.unmarshall(var1, var2, var3);
    }

    public iff This(int var1) {
        this.This.writeInt(var1);
        return this;
    }

    public iff This(String var1) {
        this.This.writeString(var1);
        return this;
    }

    public iff This(Object var1) {
        if (var1 == null) {
            this.This(-1);
        } else if (var1 instanceof String) {
            this.This(0);
            this.This((String) var1);
        } else if (var1 instanceof Integer) {
            this.This(1);
            this.This((int) var1);
        } else if (var1 instanceof Map) {
            this.This(2);
            this.This((Map) var1);
        } else if (var1 instanceof Short) {
            this.This(4);
            this.This(((Short) var1).intValue());
        } else if (var1 instanceof Long) {
            this.This(5);
            this.This((long) var1);
        } else if (var1 instanceof Float) {
            this.This(6);
            this.This((float) var1);
        } else if (var1 instanceof Double) {
            this.This(7);
            this.This((float) var1);
        } else if (var1 instanceof Boolean) {
            this.This(8);
            this.This((Boolean) var1 ? 1 : 0);
        } else if (var1 instanceof Byte) {
            this.This(3);
            this.This((byte) var1);
        } else if (var1 instanceof CharSequence) {
            this.This(9);
            this.This((CharSequence) var1);
        } else if (var1 instanceof List) {
            this.This(20);
            this.This((List) var1);
        } else if (var1 instanceof SparseArray) {
            this.This(21);
            this.This((SparseArray) var1);
        } else if (var1 instanceof boolean[]) {
            this.This(28);
            this.This.writeBooleanArray((boolean[]) ((boolean[]) var1));
        } else if (var1 instanceof byte[]) {
            this.This(22);
            this.This.writeByteArray((byte[]) ((byte[]) var1));
        } else if (var1 instanceof String[]) {
            this.This(23);
            this.This.writeStringArray((String[]) ((String[]) var1));
        } else if (var1 instanceof CharSequence[]) {
            this.This(29);
            this.This((CharSequence[]) ((CharSequence[]) var1));
        } else {
            int var4;
            if (!(var1 instanceof int[]) && !(var1 instanceof Integer[])) {
                if (!(var1 instanceof long[]) && !(var1 instanceof Long[])) {
                    if (!(var1 instanceof double[]) && !(var1 instanceof Double[])) {
                        if (!(var1 instanceof float[]) && !(var1 instanceof Float[])) {
                            if (var1 instanceof Point) {
                                this.This(40);
                                ((Point) var1).writeToParcel(this.This, 0);
                            } else if (var1 instanceof PointF) {
                                this.This(41);
                                ((PointF) var1).writeToParcel(this.This, 0);
                            } else if (var1 instanceof Rect) {
                                this.This(42);
                                ((Rect) var1).writeToParcel(this.This, 0);
                            } else if (var1 instanceof RectF) {
                                this.This(43);
                                ((RectF) var1).writeToParcel(this.This, 0);
                            } else {
                                Class var9 = var1.getClass();
                                if (!var9.isArray() || var9.getComponentType() != Object.class) {
                                    throw new RuntimeException("Parcel: unable to marshal value " + var1);
                                }

                                this.This(30);
                                this.This((Object[]) ((Object[]) var1));
                            }
                        } else {
                            this.This(26);
                            if (var1 instanceof Float[]) {
                                Float[] var7 = (Float[]) ((Float[]) var1);
                                float[] var11 = new float[var7.length];

                                for (var4 = 0; var4 < var11.length; ++var4) {
                                    var11[var4] = var7[var4];
                                }

                                this.This(var11);
                            } else {
                                this.This((float[]) ((float[]) var1));
                            }
                        }
                    } else {
                        this.This(27);
                        if (var1 instanceof Double[]) {
                            Double[] var6 = (Double[]) ((Double[]) var1);
                            double[] var10 = new double[var6.length];

                            for (var4 = 0; var4 < var10.length; ++var4) {
                                var10[var4] = var6[var4];
                            }

                            this.This(var10);
                        } else {
                            this.This((double[]) ((double[]) var1));
                        }
                    }
                } else {
                    this.This(25);
                    if (var1 instanceof Long[]) {
                        Long[] var5 = (Long[]) ((Long[]) var1);
                        long[] var8 = new long[var5.length];

                        for (var4 = 0; var4 < var8.length; ++var4) {
                            var8[var4] = var5[var4];
                        }

                        this.This.writeLongArray(var8);
                    } else {
                        this.This.writeLongArray((long[]) ((long[]) var1));
                    }
                }
            } else {
                this.This(24);
                if (var1 instanceof Integer[]) {
                    Integer[] var2 = (Integer[]) ((Integer[]) var1);
                    int[] var3 = new int[var2.length];

                    for (var4 = 0; var4 < var3.length; ++var4) {
                        var3[var4] = var2[var4];
                    }

                    this.This.writeIntArray(var3);
                } else {
                    this.This.writeIntArray((int[]) ((int[]) var1));
                }
            }
        }

        return this;
    }

    public iff This(double[] var1) {
        this.This.writeDoubleArray(var1);
        return this;
    }

    public iff This(float[] var1) {
        this.This.writeFloatArray(var1);
        return this;
    }

    public iff This(double var1) {
        this.This.writeDouble(var1);
        return this;
    }

    public iff This(float var1) {
        this.This.writeFloat(var1);
        return this;
    }

    public iff This(long var1) {
        this.This.writeLong(var1);
        return this;
    }

    private void This(CharSequence[] var1) {
        if (var1 != null) {
            int var2 = var1.length;
            this.This(var2);

            for (int var3 = 0; var3 < var2; ++var3) {
                this.This(var1[var3]);
            }
        } else {
            this.This(-1);
        }

    }

    public final void This(CharSequence var1) {
        this.This.writeInt(1);
        if (var1 != null) {
            this.This.writeString(var1.toString());
        } else {
            this.This.writeString((String) null);
        }

    }

    public iff This(Map var1) {
        if (var1 == null) {
            this.This(-1);
            return this;
        } else {
            Set var2 = var1.entrySet();
            this.This(var2.size());
            Iterator var3 = var2.iterator();

            while (var3.hasNext()) {
                Entry var4 = (Entry) var3.next();
                this.This(var4.getKey());
                this.This(var4.getValue());
            }

            return this;
        }
    }

    public final iff This(List var1) {
        if (var1 == null) {
            this.This(-1);
            return this;
        } else {
            int var2 = var1.size();
            int var3 = 0;
            this.This(var2);

            while (var3 < var2) {
                this.This(var1.get(var3));
                ++var3;
            }

            return this;
        }
    }

    public final iff This(SparseArray<?> var1) {
        if (var1 == null) {
            this.This(-1);
            return this;
        } else {
            int var2 = var1.size();
            this.This(var2);

            for (int var3 = 0; var3 < var2; ++var3) {
                this.This(var1.keyAt(var3));
                this.This(var1.valueAt(var3));
            }

            return this;
        }
    }

    public final void This(Object[] var1) {
        if (var1 == null) {
            this.This(-1);
        } else {
            int var2 = var1.length;
            int var3 = 0;
            this.This(var2);

            while (var3 < var2) {
                this.This(var1[var3]);
                ++var3;
            }

        }
    }

    public iff This(boolean var1) {
        this.This.writeInt(var1 ? 1 : 0);
        return this;
    }
}
