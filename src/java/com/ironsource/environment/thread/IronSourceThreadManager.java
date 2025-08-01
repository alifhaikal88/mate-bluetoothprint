/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.HandlerThread
 *  android.os.Looper
 *  com.ironsource.environment.thread.IronSourceThreadManager$
 *  com.ironsource.environment.thread.IronSourceThreadManager$$ExternalSyntheticLambda0
 *  com.ironsource.environment.thread.IronSourceThreadManager$$ExternalSyntheticLambda1
 *  com.ironsource.environment.thread.d
 *  java.lang.InterruptedException
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.Runtime
 *  java.lang.String
 *  java.util.Iterator
 *  java.util.List
 *  java.util.concurrent.BlockingQueue
 *  java.util.concurrent.CountDownLatch
 *  java.util.concurrent.LinkedBlockingQueue
 *  java.util.concurrent.ScheduledFuture
 *  java.util.concurrent.ThreadPoolExecutor
 *  java.util.concurrent.TimeUnit
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Lambda
 */
package com.ironsource.environment.thread;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.ironsource.environment.thread.IronSourceThreadManager$;
import com.ironsource.environment.thread.b;
import com.ironsource.environment.thread.d;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J$\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00132\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dJ\u0006\u0010\u001f\u001a\u00020 J\u001a\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u001e2\b\b\u0002\u0010#\u001a\u00020$H\u0007J\u001a\u0010%\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u001e2\b\b\u0002\u0010#\u001a\u00020$H\u0007J\u001a\u0010&\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u001e2\b\b\u0002\u0010#\u001a\u00020$H\u0007J\u001a\u0010'\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u001e2\b\b\u0002\u0010#\u001a\u00020$H\u0007J\u000e\u0010(\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u001eJ\u000e\u0010)\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u001eJ\u000e\u0010*\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u001eJ\u0010\u0010+\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u001eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017\u00a8\u0006,"}, d2={"Lcom/ironsource/environment/thread/IronSourceThreadManager;", "", "()V", "adapterBackgroundHandler", "Lcom/ironsource/environment/thread/IronSourceHandlerThread;", "executorService", "Lcom/ironsource/environment/thread/ScheduledExecutorService;", "getExecutorService", "()Lcom/ironsource/environment/thread/ScheduledExecutorService;", "executorService$delegate", "Lkotlin/Lazy;", "initHandler", "Landroid/os/Handler;", "getInitHandler", "()Landroid/os/Handler;", "mediationBackgroundHandler", "publisherCallbackHandler", "uiHandler", "useSharedExecutorService", "", "getUseSharedExecutorService", "()Z", "setUseSharedExecutorService", "(Z)V", "executeTasks", "", "shouldExecuteAsync", "shouldWaitUntilAllOperationsCompleted", "tasks", "", "Ljava/lang/Runnable;", "getThreadPoolExecutor", "Ljava/util/concurrent/ThreadPoolExecutor;", "postAdapterBackgroundTask", "action", "delay", "", "postMediationBackgroundTask", "postOnUiThreadTask", "postPublisherCallback", "removeAdapterBackgroundTask", "removeMediationBackgroundTask", "removeUiThreadTask", "shouldRemoveTaskFromThreadPool", "environment_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class IronSourceThreadManager {
    public static final IronSourceThreadManager INSTANCE = new IronSourceThreadManager();
    private static boolean a;
    private static final Handler b;
    private static final Handler c;
    private static final b d;
    private static final b e;
    private static final b f;
    private static final Lazy g;

    public static /* synthetic */ void $r8$lambda$J39jn4CGjPhik5WTaU7w4mmfzTw(Runnable runnable, CountDownLatch countDownLatch) {
        IronSourceThreadManager.a(runnable, countDownLatch);
    }

    public static /* synthetic */ void $r8$lambda$dP6sSaX7_LanCWgYHE3YnAop4Y4(CountDownLatch countDownLatch) {
        IronSourceThreadManager.a(countDownLatch);
    }

    static {
        b = new Handler(Looper.getMainLooper());
        HandlerThread handlerThread = new HandlerThread("IronSourceInitiatorHandler");
        handlerThread.start();
        c = new Handler(handlerThread.getLooper());
        b b2 = new b("mediationBackground");
        b2.start();
        b2.a();
        d = b2;
        b b3 = new b("adapterBackground");
        b3.start();
        b3.a();
        e = b3;
        b b4 = new b("publisher-callbacks");
        b4.start();
        b4.a();
        f = b4;
        g = LazyKt.lazy((Function0)a.a);
    }

    private IronSourceThreadManager() {
    }

    private static d a() {
        return (d)g.getValue();
    }

    private static final void a(Runnable runnable, CountDownLatch countDownLatch) {
        Intrinsics.checkNotNullParameter((Object)runnable, (String)"$it");
        Intrinsics.checkNotNullParameter((Object)countDownLatch, (String)"$latch");
        runnable.run();
        new $ExternalSyntheticLambda1(countDownLatch).run();
    }

    private static final void a(CountDownLatch countDownLatch) {
        Intrinsics.checkNotNullParameter((Object)countDownLatch, (String)"$latch");
        countDownLatch.countDown();
    }

    private final boolean a(Runnable runnable) {
        return a && IronSourceThreadManager.a().getQueue().contains((Object)runnable);
    }

    public static /* synthetic */ void postAdapterBackgroundTask$default(IronSourceThreadManager ironSourceThreadManager, Runnable runnable, long l2, int n2, Object object) {
        if ((n2 & 2) != 0) {
            l2 = 0L;
        }
        ironSourceThreadManager.postAdapterBackgroundTask(runnable, l2);
    }

    public static /* synthetic */ void postMediationBackgroundTask$default(IronSourceThreadManager ironSourceThreadManager, Runnable runnable, long l2, int n2, Object object) {
        if ((n2 & 2) != 0) {
            l2 = 0L;
        }
        ironSourceThreadManager.postMediationBackgroundTask(runnable, l2);
    }

    public static /* synthetic */ void postOnUiThreadTask$default(IronSourceThreadManager ironSourceThreadManager, Runnable runnable, long l2, int n2, Object object) {
        if ((n2 & 2) != 0) {
            l2 = 0L;
        }
        ironSourceThreadManager.postOnUiThreadTask(runnable, l2);
    }

    public static /* synthetic */ void postPublisherCallback$default(IronSourceThreadManager ironSourceThreadManager, Runnable runnable, long l2, int n2, Object object) {
        if ((n2 & 2) != 0) {
            l2 = 0L;
        }
        ironSourceThreadManager.postPublisherCallback(runnable, l2);
    }

    public final void executeTasks(boolean bl, boolean bl2, List<? extends Runnable> list) {
        Intrinsics.checkNotNullParameter(list, (String)"tasks");
        if (!bl) {
            Iterator iterator = ((Iterable)list).iterator();
            while (iterator.hasNext()) {
                ((Runnable)iterator.next()).run();
            }
            return;
        }
        if (!bl2) {
            for (Runnable runnable : (Iterable)list) {
                IronSourceThreadManager.postMediationBackgroundTask$default(INSTANCE, runnable, 0L, 2, null);
            }
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(list.size());
        for (Runnable runnable : (Iterable)list) {
            IronSourceThreadManager.postMediationBackgroundTask$default(INSTANCE, (Runnable)new $ExternalSyntheticLambda0(runnable, countDownLatch), 0L, 2, null);
        }
        try {
            countDownLatch.await();
        }
        catch (InterruptedException interruptedException) {}
    }

    public final Handler getInitHandler() {
        return c;
    }

    public final ThreadPoolExecutor getThreadPoolExecutor() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(Runtime.getRuntime().availableProcessors(), Runtime.getRuntime().availableProcessors(), Long.MAX_VALUE, TimeUnit.NANOSECONDS, (BlockingQueue)new LinkedBlockingQueue());
        return threadPoolExecutor;
    }

    public final boolean getUseSharedExecutorService() {
        return a;
    }

    public final void postAdapterBackgroundTask(Runnable runnable) {
        Intrinsics.checkNotNullParameter((Object)runnable, (String)"action");
        IronSourceThreadManager.postAdapterBackgroundTask$default(this, runnable, 0L, 2, null);
    }

    public final void postAdapterBackgroundTask(Runnable runnable, long l2) {
        Intrinsics.checkNotNullParameter((Object)runnable, (String)"action");
        if (a) {
            IronSourceThreadManager.a().schedule(runnable, l2, TimeUnit.MILLISECONDS);
            return;
        }
        e.a(runnable, l2);
    }

    public final void postMediationBackgroundTask(Runnable runnable) {
        Intrinsics.checkNotNullParameter((Object)runnable, (String)"action");
        IronSourceThreadManager.postMediationBackgroundTask$default(this, runnable, 0L, 2, null);
    }

    public final void postMediationBackgroundTask(Runnable runnable, long l2) {
        Intrinsics.checkNotNullParameter((Object)runnable, (String)"action");
        if (a) {
            IronSourceThreadManager.a().schedule(runnable, l2, TimeUnit.MILLISECONDS);
            return;
        }
        d.a(runnable, l2);
    }

    public final void postOnUiThreadTask(Runnable runnable) {
        Intrinsics.checkNotNullParameter((Object)runnable, (String)"action");
        IronSourceThreadManager.postOnUiThreadTask$default(this, runnable, 0L, 2, null);
    }

    public final void postOnUiThreadTask(Runnable runnable, long l2) {
        Intrinsics.checkNotNullParameter((Object)runnable, (String)"action");
        b.postDelayed(runnable, l2);
    }

    public final void postPublisherCallback(Runnable runnable) {
        Intrinsics.checkNotNullParameter((Object)runnable, (String)"action");
        IronSourceThreadManager.postPublisherCallback$default(this, runnable, 0L, 2, null);
    }

    public final void postPublisherCallback(Runnable runnable, long l2) {
        Intrinsics.checkNotNullParameter((Object)runnable, (String)"action");
        f.a(runnable, l2);
    }

    public final void removeAdapterBackgroundTask(Runnable runnable) {
        Intrinsics.checkNotNullParameter((Object)runnable, (String)"action");
        if (this.a(runnable)) {
            IronSourceThreadManager.a().remove(runnable);
            return;
        }
        e.a(runnable);
    }

    public final void removeMediationBackgroundTask(Runnable runnable) {
        Intrinsics.checkNotNullParameter((Object)runnable, (String)"action");
        if (this.a(runnable)) {
            IronSourceThreadManager.a().remove(runnable);
            return;
        }
        d.a(runnable);
    }

    public final void removeUiThreadTask(Runnable runnable) {
        Intrinsics.checkNotNullParameter((Object)runnable, (String)"action");
        b.removeCallbacks(runnable);
    }

    public final void setUseSharedExecutorService(boolean bl) {
        a = bl;
    }

}

