/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.util.Log
 *  com.vungle.ads.internal.task.Job
 *  com.vungle.ads.internal.task.JobInfo
 *  com.vungle.ads.internal.task.JobRunner
 *  com.vungle.ads.internal.util.PathProvider
 *  dalvik.annotation.SourceDebugExtension
 *  java.io.File
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 */
package com.vungle.ads.internal.task;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.vungle.ads.internal.task.Job;
import com.vungle.ads.internal.task.JobInfo;
import com.vungle.ads.internal.task.JobRunner;
import com.vungle.ads.internal.util.FileUtility;
import com.vungle.ads.internal.util.PathProvider;
import dalvik.annotation.SourceDebugExtension;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0002J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/vungle/ads/internal/task/CleanupJob;", "Lcom/vungle/ads/internal/task/Job;", "context", "Landroid/content/Context;", "pathProvider", "Lcom/vungle/ads/internal/util/PathProvider;", "(Landroid/content/Context;Lcom/vungle/ads/internal/util/PathProvider;)V", "getContext", "()Landroid/content/Context;", "getPathProvider", "()Lcom/vungle/ads/internal/util/PathProvider;", "dropOldFilesData", "", "onRunJob", "", "bundle", "Landroid/os/Bundle;", "jobRunner", "Lcom/vungle/ads/internal/task/JobRunner;", "Companion", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class CleanupJob
implements Job {
    private static final String AD_ID_KEY = "AD_ID_KEY";
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "CleanupJob";
    private final Context context;
    private final PathProvider pathProvider;

    public CleanupJob(Context context, PathProvider pathProvider) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        Intrinsics.checkNotNullParameter((Object)pathProvider, (String)"pathProvider");
        this.context = context;
        this.pathProvider = pathProvider;
    }

    private final void dropOldFilesData() {
        File file;
        Log.d((String)TAG, (String)"CleanupJob: drop old files data");
        File file2 = Build.VERSION.SDK_INT >= 21 ? new File(this.context.getNoBackupFilesDir(), "vungle_db") : null;
        if (file2 != null && file2.exists()) {
            FileUtility.delete(file2);
            String string = file2.getPath();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string);
            stringBuilder.append("-journal");
            FileUtility.delete(new File(stringBuilder.toString()));
        } else {
            this.context.deleteDatabase("vungle_db");
        }
        SharedPreferences sharedPreferences = this.context.getSharedPreferences("com.vungle.sdk", 0);
        String string = sharedPreferences.getString("cache_path", null);
        if (Build.VERSION.SDK_INT >= 24) {
            this.context.deleteSharedPreferences("com.vungle.sdk");
        } else {
            sharedPreferences.edit().clear().apply();
        }
        if (Build.VERSION.SDK_INT >= 21) {
            file = this.context.getNoBackupFilesDir();
            Intrinsics.checkNotNullExpressionValue((Object)file, (String)"{\n            context.noBackupFilesDir\n        }");
        } else {
            file = this.context.getFilesDir();
            Intrinsics.checkNotNullExpressionValue((Object)file, (String)"{\n            context.filesDir\n        }");
        }
        FileUtility.delete(new File(file, "vungle_settings"));
        if (string != null) {
            FileUtility.delete(new File(string));
        }
    }

    public final Context getContext() {
        return this.context;
    }

    public final PathProvider getPathProvider() {
        return this.pathProvider;
    }

    public int onRunJob(Bundle bundle, JobRunner jobRunner) {
        File file;
        Intrinsics.checkNotNullParameter((Object)bundle, (String)"bundle");
        Intrinsics.checkNotNullParameter((Object)jobRunner, (String)"jobRunner");
        File file2 = this.pathProvider.getDownloadsDir$vungle_ads_release();
        String string = bundle.getString(AD_ID_KEY);
        if (string == null || (file = this.pathProvider.getDownloadsDirForAd(string)) == null) {
            file = file2;
        }
        try {
            if (Intrinsics.areEqual((Object)file, (Object)file2)) {
                this.dropOldFilesData();
                FileUtility.deleteContents(file);
            } else {
                FileUtility.delete(file);
            }
            return 0;
        }
        catch (IOException iOException) {
            return 1;
        }
    }

    @SourceDebugExtension(value="SMAP\nCleanupJob.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CleanupJob.kt\ncom/vungle/ads/internal/task/CleanupJob$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,99:1\n1#2:100\n*E\n")
    @Metadata(d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/vungle/ads/internal/task/CleanupJob$Companion;", "", "()V", "AD_ID_KEY", "", "TAG", "makeJobInfo", "Lcom/vungle/ads/internal/task/JobInfo;", "adId", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ JobInfo makeJobInfo$default(Companion companion, String string, int n, Object object) {
            if ((n & 1) != 0) {
                string = null;
            }
            return companion.makeJobInfo(string);
        }

        public final JobInfo makeJobInfo(String string) {
            JobInfo jobInfo = new JobInfo(CleanupJob.TAG).setPriority(0);
            Bundle bundle = new Bundle();
            if (string != null) {
                bundle.putString(CleanupJob.AD_ID_KEY, string);
            }
            JobInfo jobInfo2 = jobInfo.setExtras(bundle);
            boolean bl = false;
            if (string == null) {
                bl = true;
            }
            return jobInfo2.setUpdateCurrent(bl);
        }
    }

}

