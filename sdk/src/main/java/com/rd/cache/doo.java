package com.rd.cache;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

class doo implements Closeable {
    private InputStream This;
    private Charset thing;
    private byte[] of;
    private int darkness;
    private int I;

    public doo(InputStream var1, Charset var2) {
        this(var1, 8192, var2);
    }

    public doo(InputStream var1, int var2, Charset var3) {
        if (var1 != null && var3 != null) {
            if (var2 < 0) {
                throw new IllegalArgumentException("capacity <= 0");
            } else if (!var3.equals(iff.This)) {
                throw new IllegalArgumentException("Unsupported encoding");
            } else {
                this.This = var1;
                this.thing = var3;
                this.of = new byte[var2];
            }
        } else {
            throw new NullPointerException();
        }
    }

    public void close() throws IOException {
        synchronized (this.This) {
            if (this.of != null) {
                this.of = null;
                this.This.close();
            }

        }
    }

    public String This() throws IOException {
        synchronized (this.This) {
            if (this.of == null) {
                throw new IOException("LineReader is closed");
            } else {
                if (this.darkness >= this.I) {
                    this.thing();
                }

                int var3;
                for (int var2 = this.darkness; var2 != this.I; ++var2) {
                    if (this.of[var2] == 10) {
                        var3 = var2 != this.darkness && this.of[var2 - 1] == 13 ? var2 - 1 : var2;
                        String var4 = new String(this.of, this.darkness, var3 - this.darkness, this.thing.name());
                        this.darkness = var2 + 1;
                        return var4;
                    }
                }

                ByteArrayOutputStream var7 = new ByteArrayOutputStream(this.I - this.darkness + 80) {
                    public String toString() {
                        int var1 = this.count > 0 && this.buf[this.count - 1] == 13 ? this.count - 1 : this.count;

                        try {
                            return new String(this.buf, 0, var1, doo.this.thing.name());
                        } catch (UnsupportedEncodingException var3) {
                            throw new AssertionError(var3);
                        }
                    }
                };

                while (true) {
                    var7.write(this.of, this.darkness, this.I - this.darkness);
                    this.I = -1;
                    this.thing();

                    for (var3 = this.darkness; var3 != this.I; ++var3) {
                        if (this.of[var3] == 10) {
                            if (var3 != this.darkness) {
                                var7.write(this.of, this.darkness, var3 - this.darkness);
                            }

                            this.darkness = var3 + 1;
                            return var7.toString();
                        }
                    }
                }
            }
        }
    }

    private void thing() throws IOException {
        int var1 = this.This.read(this.of, 0, this.of.length);
        if (var1 == -1) {
            throw new EOFException();
        } else {
            this.darkness = 0;
            this.I = var1;
        }
    }
}
