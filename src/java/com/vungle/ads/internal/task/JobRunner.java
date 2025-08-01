/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.vungle.ads.internal.task.JobInfo
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 */
package com.vungle.ads.internal.task;

import com.vungle.ads.internal.task.JobInfo;
import kotlin.Metadata;

@Metadata(d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&\u00a8\u0006\t"}, d2={"Lcom/vungle/ads/internal/task/JobRunner;", "", "cancelPendingJob", "", "tag", "", "execute", "jobInfo", "Lcom/vungle/ads/internal/task/JobInfo;", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public interface JobRunner {
    public void cancelPendingJob(String var1);

    public void execute(JobInfo var1);
}

