/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.SystemClock
 *  android.util.Log
 *  com.vungle.ads.internal.task.JobCreator
 *  com.vungle.ads.internal.task.JobInfo
 *  com.vungle.ads.internal.task.JobRunner
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Iterator
 *  java.util.List
 *  java.util.concurrent.CopyOnWriteArrayList
 *  java.util.concurrent.Executor
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 */
package com.vungle.ads.internal.task;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import com.vungle.ads.internal.task.JobCreator;
import com.vungle.ads.internal.task.JobInfo;
import com.vungle.ads.internal.task.JobRunnable;
import com.vungle.ads.internal.task.JobRunner;
import com.vungle.ads.internal.task.ThreadPriorityHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u001b2\u00020\u0001:\u0003\u001b\u001c\u001dB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0011H\u0002J\r\u0010\u0018\u001a\u00020\u0019H\u0001\u00a2\u0006\u0002\b\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2={"Lcom/vungle/ads/internal/task/VungleJobRunner;", "Lcom/vungle/ads/internal/task/JobRunner;", "creator", "Lcom/vungle/ads/internal/task/JobCreator;", "executor", "Ljava/util/concurrent/Executor;", "threadPriorityHelper", "Lcom/vungle/ads/internal/task/ThreadPriorityHelper;", "(Lcom/vungle/ads/internal/task/JobCreator;Ljava/util/concurrent/Executor;Lcom/vungle/ads/internal/task/ThreadPriorityHelper;)V", "nextCheck", "", "pendingJobs", "", "Lcom/vungle/ads/internal/task/VungleJobRunner$PendingJob;", "pendingRunnable", "Ljava/lang/Runnable;", "cancelPendingJob", "", "tag", "", "execute", "jobInfo", "Lcom/vungle/ads/internal/task/JobInfo;", "executePendingJobs", "getPendingJobSize", "", "getPendingJobSize$vungle_ads_release", "Companion", "PendingJob", "PendingRunnable", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class VungleJobRunner
implements JobRunner {
    public static final Companion Companion = new Companion(null);
    private static final String TAG;
    private static final Handler handler;
    private final JobCreator creator;
    private final Executor executor;
    private long nextCheck;
    private final List<PendingJob> pendingJobs;
    private final Runnable pendingRunnable;
    private final ThreadPriorityHelper threadPriorityHelper;

    static {
        handler = new Handler(Looper.getMainLooper());
        TAG = "VungleJobRunner";
    }

    public VungleJobRunner(JobCreator jobCreator, Executor executor, ThreadPriorityHelper threadPriorityHelper) {
        Intrinsics.checkNotNullParameter((Object)jobCreator, (String)"creator");
        Intrinsics.checkNotNullParameter((Object)executor, (String)"executor");
        this.creator = jobCreator;
        this.executor = executor;
        this.threadPriorityHelper = threadPriorityHelper;
        this.nextCheck = Long.MAX_VALUE;
        this.pendingJobs = (List)new CopyOnWriteArrayList();
        this.pendingRunnable = new PendingRunnable((WeakReference<VungleJobRunner>)new WeakReference((Object)this));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void executePendingJobs() {
        VungleJobRunner vungleJobRunner = this;
        synchronized (vungleJobRunner) {
            long l = SystemClock.uptimeMillis();
            Iterator iterator = this.pendingJobs.iterator();
            long l2 = Long.MAX_VALUE;
            while (iterator.hasNext()) {
                PendingJob pendingJob = (PendingJob)iterator.next();
                if (l >= pendingJob.getUptimeMillis()) {
                    this.pendingJobs.remove((Object)pendingJob);
                    JobInfo jobInfo = pendingJob.getInfo();
                    if (jobInfo == null) continue;
                    this.executor.execute((Runnable)new JobRunnable(jobInfo, this.creator, this, this.threadPriorityHelper));
                    continue;
                }
                l2 = Math.min((long)l2, (long)pendingJob.getUptimeMillis());
            }
            if (l2 != Long.MAX_VALUE && l2 != this.nextCheck) {
                Handler handler = VungleJobRunner.handler;
                handler.removeCallbacks(this.pendingRunnable);
                handler.postAtTime(this.pendingRunnable, (Object)TAG, l2);
            }
            this.nextCheck = l2;
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void cancelPendingJob(String string) {
        VungleJobRunner vungleJobRunner = this;
        synchronized (vungleJobRunner) {
            Intrinsics.checkNotNullParameter((Object)string, (String)"tag");
            List list = (List)new ArrayList();
            Iterator iterator = this.pendingJobs.iterator();
            do {
                if (!iterator.hasNext()) {
                    this.pendingJobs.removeAll((Collection)list);
                    return;
                }
                PendingJob pendingJob = (PendingJob)iterator.next();
                JobInfo jobInfo = pendingJob.getInfo();
                String string2 = jobInfo != null ? jobInfo.getJobTag() : null;
                if (!Intrinsics.areEqual((Object)string2, (Object)string)) continue;
                list.add((Object)pendingJob);
            } while (true);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public void execute(JobInfo var1_1) {
        block5 : {
            block6 : {
                var19_2 = this;
                // MONITORENTER : var19_2
                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"jobInfo");
                var3_3 = var1_1.copy();
                if (var3_3 == null) break block5;
                var4_4 = var3_3.getJobTag();
                var5_5 = var3_3.getDelay();
                var3_3.setDelay(0L);
                if (var3_3.getUpdateCurrent()) {
                    var9_6 = this.pendingJobs.iterator();
lbl12: // 3 sources:
                    ** while (var9_6.hasNext())
                }
                break block6;
                {
                    catch (Throwable var2_12) {
                        // MONITOREXIT : var19_2
                        throw var2_12;
lbl17: // 1 sources:
                        break block6;
                    }
                }
lbl18: // 1 sources:
                var10_7 = (PendingJob)var9_6.next();
                var11_8 = var10_7.getInfo();
                var12_9 = var11_8 != null ? var11_8.getJobTag() : null;
                if (!Intrinsics.areEqual((Object)var12_9, (Object)var4_4)) ** GOTO lbl12
                var13_10 = VungleJobRunner.TAG;
                var14_11 = new StringBuilder();
                var14_11.append("replacing pending job with new ");
                var14_11.append(var4_4);
                Log.d((String)var13_10, (String)var14_11.toString());
                this.pendingJobs.remove((Object)var10_7);
                ** GOTO lbl12
            }
            this.pendingJobs.add((Object)new PendingJob(var5_5 + SystemClock.uptimeMillis(), var3_3));
            this.executePendingJobs();
        }
        // MONITOREXIT : var19_2
    }

    public final int getPendingJobSize$vungle_ads_release() {
        return this.pendingJobs.size();
    }

    @Metadata(d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lcom/vungle/ads/internal/task/VungleJobRunner$Companion;", "", "()V", "TAG", "", "kotlin.jvm.PlatformType", "handler", "Landroid/os/Handler;", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\r"}, d2={"Lcom/vungle/ads/internal/task/VungleJobRunner$PendingJob;", "", "uptimeMillis", "", "info", "Lcom/vungle/ads/internal/task/JobInfo;", "(JLcom/vungle/ads/internal/task/JobInfo;)V", "getInfo", "()Lcom/vungle/ads/internal/task/JobInfo;", "setInfo", "(Lcom/vungle/ads/internal/task/JobInfo;)V", "getUptimeMillis", "()J", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
    private static final class PendingJob {
        private JobInfo info;
        private final long uptimeMillis;

        public PendingJob(long l, JobInfo jobInfo) {
            this.uptimeMillis = l;
            this.info = jobInfo;
        }

        public final JobInfo getInfo() {
            return this.info;
        }

        public final long getUptimeMillis() {
            return this.uptimeMillis;
        }

        public final void setInfo(JobInfo jobInfo) {
            this.info = jobInfo;
        }
    }

    @Metadata(d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\b\u0010\t\u001a\u00020\nH\u0016R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005\u00a8\u0006\u000b"}, d2={"Lcom/vungle/ads/internal/task/VungleJobRunner$PendingRunnable;", "Ljava/lang/Runnable;", "runner", "Ljava/lang/ref/WeakReference;", "Lcom/vungle/ads/internal/task/VungleJobRunner;", "(Ljava/lang/ref/WeakReference;)V", "getRunner", "()Ljava/lang/ref/WeakReference;", "setRunner", "run", "", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
    private static final class PendingRunnable
    implements Runnable {
        private WeakReference<VungleJobRunner> runner;

        public PendingRunnable(WeakReference<VungleJobRunner> weakReference) {
            Intrinsics.checkNotNullParameter(weakReference, (String)"runner");
            this.runner = weakReference;
        }

        public final WeakReference<VungleJobRunner> getRunner() {
            return this.runner;
        }

        public void run() {
            VungleJobRunner vungleJobRunner = (VungleJobRunner)this.runner.get();
            if (vungleJobRunner != null) {
                vungleJobRunner.executePendingJobs();
            }
        }

        public final void setRunner(WeakReference<VungleJobRunner> weakReference) {
            Intrinsics.checkNotNullParameter(weakReference, (String)"<set-?>");
            this.runner = weakReference;
        }
    }

}

