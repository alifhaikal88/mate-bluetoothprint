/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.vungle.ads.internal.task.JobInfo
 *  com.vungle.ads.internal.task.ThreadPriorityHelper
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.vungle.ads.internal.task;

import com.vungle.ads.internal.task.JobInfo;
import com.vungle.ads.internal.task.ThreadPriorityHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016\u00a8\u0006\u0007"}, d2={"Lcom/vungle/ads/internal/task/JobRunnerThreadPriorityHelper;", "Lcom/vungle/ads/internal/task/ThreadPriorityHelper;", "()V", "makeAndroidThreadPriority", "", "jobInfo", "Lcom/vungle/ads/internal/task/JobInfo;", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class JobRunnerThreadPriorityHelper
implements ThreadPriorityHelper {
    public int makeAndroidThreadPriority(JobInfo jobInfo) {
        Intrinsics.checkNotNullParameter((Object)jobInfo, (String)"jobInfo");
        return Math.min((int)19, (int)(10 + Math.abs((int)Math.min((int)0, (int)(-2 + jobInfo.getPriority())))));
    }
}

