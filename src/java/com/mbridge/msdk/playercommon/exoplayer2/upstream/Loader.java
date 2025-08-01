/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.Message
 *  android.os.SystemClock
 *  android.util.Log
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.LoaderErrorThrower
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Assertions
 *  java.io.IOException
 *  java.lang.Class
 *  java.lang.Error
 *  java.lang.InterruptedException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.lang.annotation.Annotation
 *  java.util.concurrent.ExecutorService
 */
package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.LoaderErrorThrower;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.util.concurrent.ExecutorService;

public final class Loader
implements LoaderErrorThrower {
    public static final int DONT_RETRY = 2;
    public static final int DONT_RETRY_FATAL = 3;
    public static final int RETRY = 0;
    public static final int RETRY_RESET_ERROR_COUNT = 1;
    private LoadTask<? extends Loadable> currentTask;
    private final ExecutorService downloadExecutorService;
    private IOException fatalError;

    public Loader(String string2) {
        this.downloadExecutorService = Util.newSingleThreadExecutor(string2);
    }

    public final void cancelLoading() {
        this.currentTask.cancel(false);
    }

    public final boolean isLoading() {
        return this.currentTask != null;
    }

    public final void maybeThrowError() throws IOException {
        this.maybeThrowError(Integer.MIN_VALUE);
    }

    public final void maybeThrowError(int n2) throws IOException {
        IOException iOException = this.fatalError;
        if (iOException == null) {
            LoadTask<? extends Loadable> loadTask = this.currentTask;
            if (loadTask != null) {
                if (n2 == Integer.MIN_VALUE) {
                    n2 = loadTask.defaultMinRetryCount;
                }
                loadTask.maybeThrowError(n2);
            }
            return;
        }
        throw iOException;
    }

    public final void release() {
        this.release(null);
    }

    public final void release(ReleaseCallback releaseCallback) {
        LoadTask<? extends Loadable> loadTask = this.currentTask;
        if (loadTask != null) {
            loadTask.cancel(true);
        }
        if (releaseCallback != null) {
            this.downloadExecutorService.execute((Runnable)new ReleaseTask(releaseCallback));
        }
        this.downloadExecutorService.shutdown();
    }

    public final <T extends Loadable> long startLoading(T t2, Callback<T> callback, int n2) {
        Looper looper = Looper.myLooper();
        boolean bl = looper != null;
        Assertions.checkState((boolean)bl);
        this.fatalError = null;
        long l2 = SystemClock.elapsedRealtime();
        LoadTask loadTask = new LoadTask(this, looper, t2, callback, n2, l2);
        loadTask.start(0L);
        return l2;
    }

    public static interface Callback<T extends Loadable> {
        public void onLoadCanceled(T var1, long var2, long var4, boolean var6);

        public void onLoadCompleted(T var1, long var2, long var4);

        public int onLoadError(T var1, long var2, long var4, IOException var6);
    }

    private final class LoadTask<T extends Loadable>
    extends Handler
    implements Runnable {
        private static final int MSG_CANCEL = 1;
        private static final int MSG_END_OF_SOURCE = 2;
        private static final int MSG_FATAL_ERROR = 4;
        private static final int MSG_IO_EXCEPTION = 3;
        private static final int MSG_START = 0;
        private static final String TAG = "LoadTask";
        private Callback<T> callback;
        private volatile boolean canceled;
        private IOException currentError;
        public final int defaultMinRetryCount;
        private int errorCount;
        private volatile Thread executorThread;
        private final T loadable;
        private volatile boolean released;
        private final long startTimeMs;
        final /* synthetic */ Loader this$0;

        /*
         * WARNING - Possible parameter corruption
         */
        public LoadTask(Looper looper, T t2, Callback<T> callback, int n2, long l3) {
            void var6_6;
            void var2_2;
            void var4_4;
            void var3_3;
            void var5_5;
            this.this$0 = (Loader)l2;
            super((Looper)var2_2);
            this.loadable = var3_3;
            this.callback = var4_4;
            this.defaultMinRetryCount = var5_5;
            this.startTimeMs = var6_6;
        }

        private void execute() {
            this.currentError = null;
            this.this$0.downloadExecutorService.execute((Runnable)this.this$0.currentTask);
        }

        private void finish() {
            this.this$0.currentTask = null;
        }

        private long getRetryDelayMillis() {
            return Math.min((int)(1000 * (-1 + this.errorCount)), (int)5000);
        }

        public final void cancel(boolean bl) {
            this.released = bl;
            this.currentError = null;
            if (this.hasMessages(0)) {
                this.removeMessages(0);
                if (!bl) {
                    this.sendEmptyMessage(1);
                }
            } else {
                this.canceled = true;
                this.loadable.cancelLoad();
                if (this.executorThread != null) {
                    this.executorThread.interrupt();
                }
            }
            if (bl) {
                this.finish();
                long l2 = SystemClock.elapsedRealtime();
                this.callback.onLoadCanceled(this.loadable, l2, l2 - this.startTimeMs, true);
                this.callback = null;
            }
        }

        /*
         * Enabled force condition propagation
         * Lifted jumps to return sites
         */
        public final void handleMessage(Message message) {
            if (this.released) {
                return;
            }
            if (message.what == 0) {
                this.execute();
                return;
            }
            if (message.what == 4) throw (Error)message.obj;
            this.finish();
            long l2 = SystemClock.elapsedRealtime();
            long l3 = l2 - this.startTimeMs;
            if (this.canceled) {
                this.callback.onLoadCanceled(this.loadable, l2, l3, false);
                return;
            }
            int n2 = message.what;
            int n3 = 1;
            if (n2 != n3) {
                if (n2 != 2) {
                    IOException iOException;
                    if (n2 != 3) {
                        return;
                    }
                    this.currentError = iOException = (IOException)((Object)message.obj);
                    int n4 = this.callback.onLoadError(this.loadable, l2, l3, iOException);
                    if (n4 == 3) {
                        this.this$0.fatalError = this.currentError;
                        return;
                    }
                    if (n4 == 2) return;
                    if (n4 != n3) {
                        n3 += this.errorCount;
                    }
                    this.errorCount = n3;
                    this.start(this.getRetryDelayMillis());
                    return;
                }
                try {
                    this.callback.onLoadCompleted(this.loadable, l2, l3);
                    return;
                }
                catch (RuntimeException runtimeException) {
                    Log.e((String)TAG, (String)"Unexpected exception handling load completed", (Throwable)runtimeException);
                    this.this$0.fatalError = new UnexpectedLoaderException(runtimeException);
                    return;
                }
            }
            this.callback.onLoadCanceled(this.loadable, l2, l3, false);
        }

        public final void maybeThrowError(int n2) throws IOException {
            IOException iOException = this.currentError;
            if (iOException != null) {
                if (this.errorCount <= n2) {
                    return;
                }
                throw iOException;
            }
        }

        /*
         * Exception decompiling
         */
        public final void run() {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl114 : RETURN : trying to set 1 previously set to 0
            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
            // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
            // org.benf.cfr.reader.entities.g.p(Method.java:396)
            // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
            // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
            // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
            // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
            // org.benf.cfr.reader.b.a(Driver.java:128)
            // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
            // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
            // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
            // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
            // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
            // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
            // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
            // java.lang.Thread.run(Thread.java:929)
            throw new IllegalStateException("Decompilation failed");
        }

        public final void start(long l2) {
            boolean bl = this.this$0.currentTask == null;
            Assertions.checkState((boolean)bl);
            this.this$0.currentTask = this;
            if (l2 > 0L) {
                this.sendEmptyMessageDelayed(0, l2);
                return;
            }
            this.execute();
        }
    }

    public static interface Loadable {
        public void cancelLoad();

        public void load() throws IOException, InterruptedException;
    }

    public static interface ReleaseCallback {
        public void onLoaderReleased();
    }

    private static final class ReleaseTask
    implements Runnable {
        private final ReleaseCallback callback;

        public ReleaseTask(ReleaseCallback releaseCallback) {
            this.callback = releaseCallback;
        }

        public final void run() {
            this.callback.onLoaderReleased();
        }
    }

    public static @interface RetryAction {
    }

    public static final class UnexpectedLoaderException
    extends IOException {
        public UnexpectedLoaderException(Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unexpected ");
            stringBuilder.append(throwable.getClass().getSimpleName());
            stringBuilder.append(": ");
            stringBuilder.append(throwable.getMessage());
            super(stringBuilder.toString(), throwable);
        }
    }

}

