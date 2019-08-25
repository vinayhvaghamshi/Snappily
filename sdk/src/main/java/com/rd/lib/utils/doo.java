package com.rd.lib.utils;

import android.util.Log;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

class doo {
    private RandomAccessFile This;

    doo(String var1) {
        try {
            this.This = new RandomAccessFile(var1, "r");
        } catch (FileNotFoundException var3) {
        }

    }

    public String This(String var1) {
        if (null == this.This) {
            return var1;
        } else {
            try {
                long var2 = this.This.length() - 22L;
                if (var2 < 0L) {
                    throw new Exception("File too short to be a zip file: " + this.This.length());
                } else {
                    this.This.seek(0L);
                    int var4 = Integer.reverseBytes(this.This.readInt());
                    if ((long) var4 == 101010256L) {
                        throw new Exception("Empty zip archive not supported");
                    } else if ((long) var4 != 67324752L) {
                        throw new Exception("Not a zip archive");
                    } else {
                        long var5 = var2 - 65536L;
                        if (var5 < 0L) {
                            var5 = 0L;
                        }

                        do {
                            this.This.seek(var2);
                            if ((long) Integer.reverseBytes(this.This.readInt()) == 101010256L) {
                                this.This.seek(this.This.getFilePointer() + 22L - 6L);
                                byte[] var7 = new byte[2];
                                this.This.read(var7);
                                int var8 = This(var7);
                                if (var8 > 0) {
                                    byte[] var9 = new byte[var8];
                                    this.This.read(var9);
                                    String var10 = new String(var9);
                                    Log.d("Channel", var10);
                                    String var11 = var10.trim();
                                    return var11;
                                }

                                return var1;
                            }

                            --var2;
                        } while (var2 >= var5);

                        throw new Exception("End Of Central Directory signature not found");
                    }
                }
            } catch (Exception var22) {
                String var3 = var1;
                return var3;
            } finally {
                try {
                    this.This.close();
                    this.This = null;
                } catch (IOException var21) {
                }

            }
        }
    }

    private static int This(byte[] var0) {
        return var0[0] & 255 | var0[1] << 8 & '\uff00';
    }

    protected void finalize() throws Throwable {
        super.finalize();
        if (this.This != null) {
            try {
                this.This.close();
                this.This = null;
            } catch (IOException var2) {
            }
        }

    }
}
