package com.rd.cache;

import android.annotation.TargetApi;
import android.os.Handler;
import android.os.Message;
import android.os.Process;
import android.util.Log;

import com.rd.lib.utils.CoreUtils;

import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.ThreadPoolExecutor.DiscardOldestPolicy;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class AsyncTask<Params, Progress, Result> {
    private static final ThreadFactory This = new ThreadFactory() {
        private final AtomicInteger This = new AtomicInteger(1);

        public Thread newThread(Runnable var1) {
            return new Thread(var1, "AsyncTask #" + this.This.getAndIncrement());
        }
    };
    private static final BlockingQueue<Runnable> thing = new LinkedBlockingQueue(10);
    public static Executor THREAD_POOL_EXECUTOR;
    public static Executor SERIAL_EXECUTOR;
    public static Executor DUAL_THREAD_EXECUTOR;
    private static final AsyncTask.iff of;
    private static volatile Executor darkness;
    private AsyncTask.intt<Params, Result> I;
    private FutureTask<Result> acknowledge;
    private volatile AsyncTask.Status mine;
    private AtomicBoolean From;
    private AtomicBoolean The;

    public static void init() {
        of.getLooper();
    }

    public static void setDefaultExecutor(Executor var0) {
        darkness = var0;
    }

    public AsyncTask() {
        this.mine = AsyncTask.Status.PENDING;
        this.From = new AtomicBoolean();
        this.The = new AtomicBoolean();
        this.I = new AsyncTask.intt<Params, Result>() {
            public Result call() throws Exception {
                AsyncTask.this.The.set(true);
                Process.setThreadPriority(10);
                return AsyncTask.this.thing(AsyncTask.this.doInBackground(this.thing));
            }
        };
        this.acknowledge = new FutureTask<Result>(this.I) {
            protected void done() {
                try {
                    AsyncTask.this.This(this.get());
                } catch (InterruptedException var2) {
                    Log.w("AsyncTask", var2);
                } catch (ExecutionException var3) {
                    throw new RuntimeException("An error occured while executing doInBackground()", var3.getCause());
                } catch (CancellationException var4) {
                    AsyncTask.this.This((Result) null);
                }

            }
        };
    }

    private void This(Result var1) {
        boolean var2 = this.The.get();
        if (!var2) {
            this.thing(var1);
        }

    }

    private Result thing(Result var1) {
        Message var2 = of.obtainMessage(1, new AsyncTask.doo(this, new Object[]{var1}));
        var2.sendToTarget();
        return var1;
    }

    public final AsyncTask.Status getStatus() {
        return this.mine;
    }

    protected abstract Result doInBackground(Params... var1);

    protected void onPreExecute() {
    }

    protected void onPostExecute(Result var1) {
    }

    protected void onProgressUpdate(Progress... var1) {
    }

    protected void onCancelled(Result var1) {
        this.onCancelled();
    }

    protected void onCancelled() {
    }

    public final boolean isCancelled() {
        return this.From.get();
    }

    public final boolean cancel(boolean var1) {
        this.From.set(true);
        return this.acknowledge.cancel(var1);
    }

    public final Result get() throws InterruptedException, ExecutionException {
        return this.acknowledge.get();
    }

    public final Result get(long var1, TimeUnit var3) throws InterruptedException, ExecutionException, TimeoutException {
        return this.acknowledge.get(var1, var3);
    }

    public final AsyncTask<Params, Progress, Result> execute(Params... var1) {
        return this.executeOnExecutor(darkness, var1);
    }

    public final AsyncTask<Params, Progress, Result> executeOnExecutor(Executor var1, Params... var2) {
        if (this.mine != AsyncTask.Status.PENDING) {
            switch (this.mine.ordinal()) {
                case 1:
                    throw new IllegalStateException("Cannot execute task: the task is already running.");
                case 2:
                    throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
            }
        }

        this.mine = AsyncTask.Status.RUNNING;
        this.onPreExecute();
        this.I.thing = var2;
        var1.execute(this.acknowledge);
        return this;
    }

    public static void execute(Runnable var0) {
        darkness.execute(var0);
    }

    protected final void publishProgress(Progress... var1) {
        if (!this.isCancelled()) {
            of.obtainMessage(2, new AsyncTask.doo(this, var1)).sendToTarget();
        }

    }

    private void of(Result var1) {
        if (this.isCancelled()) {
            this.onCancelled(var1);
        } else {
            this.onPostExecute(var1);
        }

        this.mine = AsyncTask.Status.FINISHED;
    }

    static {
        THREAD_POOL_EXECUTOR = new ThreadPoolExecutor(5, 128, 1L, TimeUnit.SECONDS, thing, This, new DiscardOldestPolicy());
        SERIAL_EXECUTOR = (Executor) (CoreUtils.hasHoneycomb() ? new AsyncTask.forr() : Executors.newSingleThreadExecutor(This));
        DUAL_THREAD_EXECUTOR = Executors.newFixedThreadPool(1, This);
        of = new AsyncTask.iff();
        darkness = SERIAL_EXECUTOR;
    }

    private static class doo<Data> {
        final AsyncTask This;
        final Data[] thing;

        doo(AsyncTask var1, Data... var2) {
            this.This = var1;
            this.thing = var2;
        }
    }

    private abstract static class intt<Params, Result> implements Callable<Result> {
        Params[] thing;

        private intt() {
        }
    }

    private static class iff extends Handler {
        private iff() {
        }

        public void handleMessage(Message var1) {
            AsyncTask.doo var2 = (AsyncTask.doo) var1.obj;
            switch (var1.what) {
                case 1:
                    var2.This.of(var2.thing[0]);
                    break;
                case 2:
                    var2.This.onProgressUpdate(var2.thing);
            }

        }
    }

    public static enum Status {
        PENDING,
        RUNNING,
        FINISHED;

        private Status() {
        }
    }

    @TargetApi(11)
    private static class forr implements Executor {
        final ArrayDeque<Runnable> This;
        Runnable thing;

        private forr() {
            this.This = new ArrayDeque();
        }

        public synchronized void execute(final Runnable var1) {
            this.This.offer(new Runnable() {
                public void run() {
                    try {
                        var1.run();
                    } finally {
                        forr.this.This();
                    }

                }
            });
            if (this.thing == null) {
                this.This();
            }

        }

        protected synchronized void This() {
            if ((this.thing = (Runnable) this.This.poll()) != null) {
                AsyncTask.THREAD_POOL_EXECUTOR.execute(this.thing);
            }

        }
    }
}
