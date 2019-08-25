package com.rd.cache;

import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class DiskLruCache implements Closeable {
    static  Pattern This = Pattern.compile("[a-z0-9_-]{1,64}");
    private  File of;
    private  File darkness;
    private  File I;
    private  File acknowledge;
    private  int mine;
    private long From;
    private  int The;
    private long Tempest = 0L;
    private Writer V;
    private  LinkedHashMap<String, DiskLruCache.doo> i = new LinkedHashMap(0, 0.75F, true);
    private int Though;
    private long thiss = 0L;
     ThreadPoolExecutor thing;
    private  Callable<Void> be;
    private static  OutputStream madness = new OutputStream() {
        public void write(int var1) throws IOException {
        }
    };

    private DiskLruCache(File var1, int var2, int var3, long var4) {
        DiskLruCache.this.thing = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        DiskLruCache.this.be = new Callable<Void>() {
            @Override
            public Void call() throws Exception {
                return null;
            }

            public Void This() throws Exception {
                synchronized(DiskLruCache.this) {
                    if (DiskLruCache.this.V == null) {
                        return null;
                    } else {
                        DiskLruCache.this.mine();
                        if (DiskLruCache.this.I()) {
                            DiskLruCache.this.darkness();
                            DiskLruCache.this.Though = 0;
                        }

                        return null;
                    }
                }
            }
        };
        DiskLruCache.this.of = var1;
        DiskLruCache.this.mine = var2;
        DiskLruCache.this.darkness = new File(var1, "journal");
        DiskLruCache.this.I = new File(var1, "journal.tmp");
        DiskLruCache.this.acknowledge = new File(var1, "journal.bkp");
        DiskLruCache.this.The = var3;
        DiskLruCache.this.From = var4;
    }

    public static DiskLruCache open(File var0, int var1, int var2, long var3) throws IOException {
        if (var3 <= 0L) {
            throw new IllegalArgumentException("maxSize <= 0");
        } else if (var2 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        } else {
            File var5 = new File(var0, "journal.bkp");
            if (var5.exists()) {
                File var6 = new File(var0, "journal");
                if (var6.exists()) {
                    var5.delete();
                } else {
                    This(var5, var6, false);
                }
            }

            DiskLruCache var9 = new DiskLruCache(var0, var1, var2, var3);
            if (var9.darkness.exists()) {
                try {
                    var9.thing();
                    var9.of();
                    var9.V = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(var9.darkness, true), iff.This));
                    return var9;
                } catch (IOException var8) {
                    System.out.println("DiskLruCache " + var0 + " is corrupt: " + var8.getMessage() + ", removing");
                    var9.delete();
                }
            }

            var0.mkdirs();
            var9 = new DiskLruCache(var0, var1, var2, var3);
            var9.darkness();
            return var9;
        }
    }

    private void thing() throws IOException {
        com.rd.cache.doo var1 = new com.rd.cache.doo(new FileInputStream(DiskLruCache.this.darkness), iff.This);

        try {
            String var2 = var1.This();
            String var3 = var1.This();
            String var4 = var1.This();
            String var5 = var1.This();
            String var6 = var1.This();
            if ("libcore.io.DiskLruCache".equals(var2) && "1".equals(var3) && Integer.toString(DiskLruCache.this.mine).equals(var4) && Integer.toString(DiskLruCache.this.The).equals(var5) && "".equals(var6)) {
                int var7 = 0;

                while(true) {
                    try {
                        DiskLruCache.this.This(var1.This());
                        ++var7;
                    } catch (EOFException var12) {
                        DiskLruCache.this.Though = var7 - DiskLruCache.this.i.size();
                        return;
                    }
                }
            } else {
                throw new IOException("unexpected journal header: [" + var2 + ", " + var3 + ", " + var5 + ", " + var6 + "]");
            }
        } finally {
            iff.This(var1);
        }
    }

    private void This(String var1) throws IOException {
        int var2 = var1.indexOf(32);
        if (var2 == -1) {
            throw new IOException("unexpected journal line: " + var1);
        } else {
            int var3 = var2 + 1;
            int var4 = var1.indexOf(32, var3);
            String var5;
            if (var4 == -1) {
                var5 = var1.substring(var3);
                if (var2 == "REMOVE".length() && var1.startsWith("REMOVE")) {
                    DiskLruCache.this.i.remove(var5);
                    return;
                }
            } else {
                var5 = var1.substring(var3, var4);
            }

            DiskLruCache.doo var6 = (DiskLruCache.doo)DiskLruCache.this.i.get(var5);
            if (var6 == null) {
                var6 = new DiskLruCache.doo(var5);
                DiskLruCache.this.i.put(var5, var6);
            }

            if (var4 != -1 && var2 == "CLEAN".length() && var1.startsWith("CLEAN")) {
                String[] var7 = var1.substring(var4 + 1).split(" ");
                var6.darkness = true;
                var6.I = null;
                var6.This(var7);
            } else if (var4 == -1 && var2 == "DIRTY".length() && var1.startsWith("DIRTY")) {
                var6.I = new DiskLruCache.Editor(var6);
            } else if (var4 != -1 || var2 != "READ".length() || !var1.startsWith("READ")) {
                throw new IOException("unexpected journal line: " + var1);
            }

        }
    }

    private void of() throws IOException {
        This(DiskLruCache.this.I);
        Iterator var1 = DiskLruCache.this.i.values().iterator();

        while(true) {
            while(var1.hasNext()) {
                DiskLruCache.doo var2 = (DiskLruCache.doo)var1.next();
                int var3;
                if (var2.I == null) {
                    for(var3 = 0; var3 < DiskLruCache.this.The; ++var3) {
                        DiskLruCache.this.Tempest += var2.of[var3];
                    }
                } else {
                    var2.I = null;

                    for(var3 = 0; var3 < DiskLruCache.this.The; ++var3) {
                        This(var2.This(var3));
                        This(var2.thing(var3));
                    }

                    var1.remove();
                }
            }

            return;
        }
    }

    private synchronized void darkness() throws IOException {
        if (DiskLruCache.this.V != null) {
            DiskLruCache.this.V.close();
        }

        BufferedWriter var1 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(DiskLruCache.this.I), iff.This));

        try {
            var1.write("libcore.io.DiskLruCache");
            var1.write("\n");
            var1.write("1");
            var1.write("\n");
            var1.write(Integer.toString(DiskLruCache.this.mine));
            var1.write("\n");
            var1.write(Integer.toString(DiskLruCache.this.The));
            var1.write("\n");
            var1.write("\n");
            Iterator var2 = DiskLruCache.this.i.values().iterator();

            while(var2.hasNext()) {
                DiskLruCache.doo var3 = (DiskLruCache.doo)var2.next();
                if (var3.I != null) {
                    var1.write("DIRTY " + var3.thing + '\n');
                } else {
                    var1.write("CLEAN " + var3.thing + var3.This() + '\n');
                }
            }
        } finally {
            var1.close();
        }

        if (DiskLruCache.this.darkness.exists()) {
            This(DiskLruCache.this.darkness, DiskLruCache.this.acknowledge, true);
        }

        This(DiskLruCache.this.I, DiskLruCache.this.darkness, false);
        DiskLruCache.this.acknowledge.delete();
        DiskLruCache.this.V = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(DiskLruCache.this.darkness, true), iff.This));
    }

    private static void This(File var0) throws IOException {
        if (var0.exists() && !var0.delete()) {
            throw new IOException();
        }
    }

    private static void This(File var0, File var1, boolean var2) throws IOException {
        if (var2) {
            This(var1);
        }

        if (!var0.renameTo(var1)) {
            throw new IOException();
        }
    }

    public synchronized DiskLruCache.Snapshot get(String var1) throws IOException {
        DiskLruCache.this.acknowledge();
        DiskLruCache.this.thing(var1);
        DiskLruCache.doo var2 = (DiskLruCache.doo)DiskLruCache.this.i.get(var1);
        if (var2 == null) {
            return null;
        } else if (!var2.darkness) {
            return null;
        } else {
            InputStream[] var3 = new InputStream[DiskLruCache.this.The];

            try {
                for(int var4 = 0; var4 < DiskLruCache.this.The; ++var4) {
                    var3[var4] = new FileInputStream(var2.This(var4));
                }
            } catch (FileNotFoundException var6) {
                for(int var5 = 0; var5 < DiskLruCache.this.The && var3[var5] != null; ++var5) {
                    iff.This(var3[var5]);
                }

                return null;
            }

            ++DiskLruCache.this.Though;
            DiskLruCache.this.V.append("READ " + var1 + '\n');
            if (DiskLruCache.this.I()) {
                DiskLruCache.this.thing.submit(DiskLruCache.this.be);
            }

            return new DiskLruCache.Snapshot(var1, var2.acknowledge, var3, var2.of);
        }
    }

    public DiskLruCache.Editor edit(String var1) throws IOException {
        return DiskLruCache.this.This(var1, -1L);
    }

    private synchronized DiskLruCache.Editor This(String var1, long var2) throws IOException {
        DiskLruCache.this.acknowledge();
        DiskLruCache.this.thing(var1);
        DiskLruCache.doo var4 = (DiskLruCache.doo)DiskLruCache.this.i.get(var1);
        if (var2 == -1L || var4 != null && var4.acknowledge == var2) {
            if (var4 == null) {
                var4 = new DiskLruCache.doo(var1);
                DiskLruCache.this.i.put(var1, var4);
            } else if (var4.I != null) {
                return null;
            }

            DiskLruCache.Editor var5 = new DiskLruCache.Editor(var4);
            var4.I = var5;
            DiskLruCache.this.V.write("DIRTY " + var1 + '\n');
            DiskLruCache.this.V.flush();
            return var5;
        } else {
            return null;
        }
    }

    public File getDirectory() {
        return DiskLruCache.this.of;
    }

    public synchronized long getMaxSize() {
        return DiskLruCache.this.From;
    }

    public synchronized void setMaxSize(long var1) {
        DiskLruCache.this.From = var1;
        DiskLruCache.this.thing.submit(DiskLruCache.this.be);
    }

    public synchronized long size() {
        return DiskLruCache.this.Tempest;
    }

    private synchronized void This(DiskLruCache.Editor var1, boolean var2) throws IOException {
        DiskLruCache.doo var3 = var1.thing;
        if (var3.I != var1) {
            throw new IllegalStateException();
        } else {
            int var4;
            if (var2 && !var3.darkness) {
                for(var4 = 0; var4 < DiskLruCache.this.The; ++var4) {
                    if (!var1.of[var4]) {
                        var1.abort();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + var4);
                    }

                    if (!var3.thing(var4).exists()) {
                        var1.abort();
                        return;
                    }
                }
            }

            for(var4 = 0; var4 < DiskLruCache.this.The; ++var4) {
                File var5 = var3.thing(var4);
                if (var2) {
                    if (var5.exists()) {
                        File var6 = var3.This(var4);
                        var5.renameTo(var6);
                        long var7 = var3.of[var4];
                        long var9 = var6.length();
                        var3.of[var4] = var9;
                        DiskLruCache.this.Tempest = DiskLruCache.this.Tempest - var7 + var9;
                    }
                } else {
                    This(var5);
                }
            }

            ++DiskLruCache.this.Though;
            var3.I = null;
            if (var3.darkness | var2) {
                var3.darkness = true;
                DiskLruCache.this.V.write("CLEAN " + var3.thing + var3.This() + '\n');
                if (var2) {
                    var3.acknowledge = (long)(DiskLruCache.this.thiss++);
                }
            } else {
                DiskLruCache.this.i.remove(var3.thing);
                DiskLruCache.this.V.write("REMOVE " + var3.thing + '\n');
            }

            DiskLruCache.this.V.flush();
            if (DiskLruCache.this.Tempest > DiskLruCache.this.From || DiskLruCache.this.I()) {
                DiskLruCache.this.thing.submit(DiskLruCache.this.be);
            }

        }
    }

    private boolean I() {
        boolean var1 = true;
        return DiskLruCache.this.Though >= 2000 && DiskLruCache.this.Though >= DiskLruCache.this.i.size();
    }

    public synchronized boolean remove(String var1) throws IOException {
        DiskLruCache.this.acknowledge();
        DiskLruCache.this.thing(var1);
        DiskLruCache.doo var2 = (DiskLruCache.doo)DiskLruCache.this.i.get(var1);
        if (var2 != null && var2.I == null) {
            for(int var3 = 0; var3 < DiskLruCache.this.The; ++var3) {
                File var4 = var2.This(var3);
                if (var4.exists() && !var4.delete()) {
                    throw new IOException("failed to delete " + var4);
                }

                DiskLruCache.this.Tempest -= var2.of[var3];
                var2.of[var3] = 0L;
            }

            ++DiskLruCache.this.Though;
            DiskLruCache.this.V.append("REMOVE " + var1 + '\n');
            DiskLruCache.this.i.remove(var1);
            if (DiskLruCache.this.I()) {
                DiskLruCache.this.thing.submit(DiskLruCache.this.be);
            }

            return true;
        } else {
            return false;
        }
    }

    public synchronized boolean isClosed() {
        return DiskLruCache.this.V == null;
    }

    private void acknowledge() {
        if (DiskLruCache.this.V == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public synchronized void flush() throws IOException {
        DiskLruCache.this.acknowledge();
        DiskLruCache.this.mine();
        DiskLruCache.this.V.flush();
    }

    public synchronized void close() throws IOException {
        if (DiskLruCache.this.V != null) {
            Iterator var1 = (new ArrayList(DiskLruCache.this.i.values())).iterator();

            while(var1.hasNext()) {
                DiskLruCache.doo var2 = (DiskLruCache.doo)var1.next();
                if (var2.I != null) {
                    var2.I.abort();
                }
            }

            DiskLruCache.this.mine();
            DiskLruCache.this.V.close();
            DiskLruCache.this.V = null;
        }
    }

    private void mine() throws IOException {
        while(DiskLruCache.this.Tempest > DiskLruCache.this.From) {
            Entry var1 = (Entry)DiskLruCache.this.i.entrySet().iterator().next();
            DiskLruCache.this.remove((String)var1.getKey());
        }

    }

    public void delete() throws IOException {
        DiskLruCache.this.close();
        iff.This(DiskLruCache.this.of);
    }

    private void thing(String var1) {
        Matcher var2 = This.matcher(var1);
        if (!var2.matches()) {
            throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,64}: \"" + var1 + "\"");
        }
    }

    private static String thing(InputStream var0) throws IOException {
        return iff.This(new InputStreamReader(var0, iff.thing));
    }

    private final class doo {
        private final String thing;
        private final long[] of;
        private boolean darkness;
        private DiskLruCache.Editor I;
        private long acknowledge;

        private doo(String var2) {
            this.thing = var2;
            this.of = new long[DiskLruCache.this.The];
        }

        public String This() throws IOException {
            StringBuilder var1 = new StringBuilder();
            long[] var2 = this.of;
            int var3 = var2.length;

            for(int var4 = 0; var4 < var3; ++var4) {
                long var5 = var2[var4];
                var1.append(' ').append(var5);
            }

            return var1.toString();
        }

        private void This(String[] var1) throws IOException {
            if (var1.length != DiskLruCache.this.The) {
                throw this.thing(var1);
            } else {
                try {
                    for(int var2 = 0; var2 < var1.length; ++var2) {
                        this.of[var2] = Long.parseLong(var1[var2]);
                    }

                } catch (NumberFormatException var3) {
                    throw this.thing(var1);
                }
            }
        }

        private IOException thing(String[] var1) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(var1));
        }

        public File This(int var1) {
            return new File(DiskLruCache.this.of, this.thing + "." + var1);
        }

        public File thing(int var1) {
            return new File(DiskLruCache.this.of, this.thing + "." + var1 + ".tmp");
        }
    }

    public final class Editor {
        private final DiskLruCache.doo thing;
        private final boolean[] of;
        private boolean darkness;
        private boolean I;

        private Editor(DiskLruCache.doo var2) {
            this.thing = var2;
            this.of = var2.darkness ? null : new boolean[DiskLruCache.this.The];
        }

        public InputStream newInputStream(int var1) throws IOException {
            synchronized(DiskLruCache.this) {
                if (this.thing.I != this) {
                    throw new IllegalStateException();
                } else if (!this.thing.darkness) {
                    return null;
                } else {
                    FileInputStream var10000;
                    try {
                        var10000 = new FileInputStream(this.thing.This(var1));
                    } catch (FileNotFoundException var5) {
                        return null;
                    }

                    return var10000;
                }
            }
        }

        public String getString(int var1) throws IOException {
            InputStream var2 = this.newInputStream(var1);
            return var2 != null ? DiskLruCache.thing(var2) : null;
        }

        public OutputStream newOutputStream(int var1) throws IOException {
            synchronized(DiskLruCache.this) {
                if (this.thing.I != this) {
                    throw new IllegalStateException();
                } else {
                    if (!this.thing.darkness) {
                        this.of[var1] = true;
                    }

                    File var3 = this.thing.thing(var1);

                    FileOutputStream var4;
                    try {
                        var4 = new FileOutputStream(var3);
                    } catch (FileNotFoundException var9) {
                        DiskLruCache.this.of.mkdirs();

                        try {
                            var4 = new FileOutputStream(var3);
                        } catch (FileNotFoundException var8) {
                            return DiskLruCache.madness;
                        }
                    }

                    return new DiskLruCache.Editor.doo(var4);
                }
            }
        }

        public void set(int var1, String var2) throws IOException {
            OutputStreamWriter var3 = null;

            try {
                var3 = new OutputStreamWriter(this.newOutputStream(var1), iff.thing);
                var3.write(var2);
            } finally {
                iff.This(var3);
            }

        }

        public void commit() throws IOException {
            if (this.darkness) {
                DiskLruCache.this.This(this, false);
                DiskLruCache.this.remove(this.thing.thing);
            } else {
                DiskLruCache.this.This(this, true);
            }

            this.I = true;
        }

        public void abort() throws IOException {
            DiskLruCache.this.This(this, false);
        }

        public void abortUnlessCommitted() {
            if (!this.I) {
                try {
                    this.abort();
                } catch (IOException var2) {
                }
            }

        }

        private class doo extends FilterOutputStream {
            private doo(OutputStream var2) {
                super(var2);
            }

            public void write(int var1) {
                try {
                    this.out.write(var1);
                } catch (IOException var3) {
                    Editor.this.darkness = true;
                }

            }

            public void write(byte[] var1, int var2, int var3) {
                try {
                    this.out.write(var1, var2, var3);
                } catch (IOException var5) {
                    Editor.this.darkness = true;
                }

            }

            public void close() {
                try {
                    this.out.close();
                } catch (IOException var2) {
                    Editor.this.darkness = true;
                }

            }

            public void flush() {
                try {
                    this.out.flush();
                } catch (IOException var2) {
                    Editor.this.darkness = true;
                }

            }
        }
    }

    public final class Snapshot implements Closeable {
        private final String thing;
        private final long of;
        private final InputStream[] darkness;
        private final long[] I;

        private Snapshot(String var2, long var3, InputStream[] var5, long[] var6) {
            this.thing = var2;
            this.of = var3;
            this.darkness = var5;
            this.I = var6;
        }

        public DiskLruCache.Editor edit() throws IOException {
            return DiskLruCache.this.This(this.thing, this.of);
        }

        public InputStream getInputStream(int var1) {
            return this.darkness[var1];
        }

        public String getString(int var1) throws IOException {
            return DiskLruCache.thing(this.getInputStream(var1));
        }

        public long getLength(int var1) {
            return this.I[var1];
        }

        public void close() {
            InputStream[] var1 = this.darkness;
            int var2 = var1.length;

            for(int var3 = 0; var3 < var2; ++var3) {
                InputStream var4 = var1[var3];
                iff.This(var4);
            }

        }
    }
}
