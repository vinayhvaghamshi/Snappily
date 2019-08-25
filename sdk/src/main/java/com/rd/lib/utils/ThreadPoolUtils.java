package com.rd.lib.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Handler.Callback;
import android.util.Log;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class ThreadPoolUtils {
    private static int This = 2;
    private static BlockingQueue<Runnable> thing = new ArrayBlockingQueue(100);
    private static BlockingQueue<Runnable> of = new ArrayBlockingQueue(100);
    private static final AtomicInteger darkness = new AtomicInteger();
    private static ThreadFactory I = new ThreadFactory() {
        public Thread newThread(Runnable var1) {
            Thread var2 = new Thread(var1, "RdThreadPool thread:" + ThreadPoolUtils.darkness.getAndIncrement());
            return var2;
        }
    };
    private static ThreadPoolExecutor acknowledge;
    private static ThreadPoolExecutor mine;

    private ThreadPoolUtils() {
    }

    public static void execute(Runnable var0) {
        acknowledge.execute(var0);
    }

    public static void executeEx(Runnable var0) {
        mine.execute(var0);
    }

    static {
        RejectedExecutionHandler var0 = new RejectedExecutionHandler() {
            public void rejectedExecution(Runnable var1, ThreadPoolExecutor var2) {
                Log.e("rejectedExecution", "there are too many runnable waiting for it,current hashcode :" + var1.hashCode());
            }
        };
        acknowledge = new ThreadPoolExecutor(4, 5, (long)This, TimeUnit.SECONDS, thing, I, var0);
        mine = new ThreadPoolExecutor(4, 7, (long)This, TimeUnit.SECONDS, of, var0);
    }

    public abstract static class ThreadPoolRunnable implements Runnable {
        Handler From = new Handler(Looper.getMainLooper(), new Callback() {
            public boolean handleMessage(Message var1) {
                if (var1.what == 0) {
                    ThreadPoolRunnable.this.onStart();
                } else if (var1.what == 1) {
                    ThreadPoolRunnable.this.darkness = false;
                    ThreadPoolRunnable.this.onEnd();
                } else if (var1.what == 2) {
                    ThreadPoolRunnable.this.onprogressUpdate(Integer.parseInt(var1.obj.toString()));
                }

                return false;
            }
        });
        private final int This = 0;
        private final int thing = 1;
        private final int of = 2;
        private boolean darkness = false;

        public ThreadPoolRunnable() {
        }

        public void onStart() {
        }

        public void onEnd() {
        }

        public void onprogressUpdate(int var1) {
        }

        public abstract void onBackground();

        protected final void publishProgress(int var1) {
            if (this.darkness) {
                Message var2 = this.From.obtainMessage(2);
                var2.obj = var1;
                var2.sendToTarget();
            }

        }

        public void run() {
            this.darkness = true;
            this.From.sendEmptyMessage(0);
            this.onBackground();
            this.From.sendEmptyMessage(1);
        }
    }
}
