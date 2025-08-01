/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.job.JobInfo
 *  android.app.job.JobInfo$Builder
 *  android.app.job.JobParameters
 *  android.app.job.JobScheduler
 *  android.app.job.JobService
 *  android.content.ComponentName
 *  android.content.Context
 *  android.content.Intent
 *  android.os.PersistableBundle
 *  com.mbridge.msdk.playercommon.exoplayer2.scheduler.Scheduler
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.UnsupportedOperationException
 */
package com.mbridge.msdk.playercommon.exoplayer2.scheduler;

import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PersistableBundle;
import com.mbridge.msdk.playercommon.exoplayer2.scheduler.Requirements;
import com.mbridge.msdk.playercommon.exoplayer2.scheduler.Scheduler;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

public final class PlatformScheduler
implements Scheduler {
    private static final String KEY_REQUIREMENTS = "requirements";
    private static final String KEY_SERVICE_ACTION = "service_action";
    private static final String KEY_SERVICE_PACKAGE = "service_package";
    private static final String TAG = "PlatformScheduler";
    private final int jobId;
    private final JobScheduler jobScheduler;
    private final ComponentName jobServiceComponentName;

    public PlatformScheduler(Context context, int n2) {
        this.jobId = n2;
        this.jobServiceComponentName = new ComponentName(context, PlatformSchedulerService.class);
        this.jobScheduler = (JobScheduler)context.getSystemService("jobscheduler");
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static JobInfo buildJobInfo(int n2, ComponentName componentName, Requirements requirements, String string2, String string3) {
        JobInfo.Builder builder = new JobInfo.Builder(n2, componentName);
        int n3 = requirements.getRequiredNetworkType();
        int n4 = 4;
        if (n3 != 0) {
            if (n3 != 1) {
                if (n3 != 2) {
                    if (n3 != 3) {
                        if (n3 != n4) throw new UnsupportedOperationException();
                        if (Util.SDK_INT < 26) {
                            throw new UnsupportedOperationException();
                        }
                    } else {
                        if (Util.SDK_INT < 24) throw new UnsupportedOperationException();
                        n4 = 3;
                    }
                } else {
                    n4 = 2;
                }
            } else {
                n4 = 1;
            }
        } else {
            n4 = 0;
        }
        builder.setRequiredNetworkType(n4);
        builder.setRequiresDeviceIdle(requirements.isIdleRequired());
        builder.setRequiresCharging(requirements.isChargingRequired());
        builder.setPersisted(true);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString(KEY_SERVICE_ACTION, string2);
        persistableBundle.putString(KEY_SERVICE_PACKAGE, string3);
        persistableBundle.putInt(KEY_REQUIREMENTS, requirements.getRequirementsData());
        builder.setExtras(persistableBundle);
        return builder.build();
    }

    private static void logd(String string2) {
    }

    public final boolean cancel() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Canceling job: ");
        stringBuilder.append(this.jobId);
        PlatformScheduler.logd(stringBuilder.toString());
        this.jobScheduler.cancel(this.jobId);
        return true;
    }

    public final boolean schedule(Requirements requirements, String string2, String string3) {
        JobInfo jobInfo = PlatformScheduler.buildJobInfo(this.jobId, this.jobServiceComponentName, requirements, string3, string2);
        int n2 = this.jobScheduler.schedule(jobInfo);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Scheduling job: ");
        stringBuilder.append(this.jobId);
        stringBuilder.append(" result: ");
        stringBuilder.append(n2);
        PlatformScheduler.logd(stringBuilder.toString());
        return n2 == 1;
    }

    public static final class PlatformSchedulerService
    extends JobService {
        public final boolean onStartJob(JobParameters jobParameters) {
            PlatformScheduler.logd("PlatformSchedulerService started");
            PersistableBundle persistableBundle = jobParameters.getExtras();
            if (new Requirements(persistableBundle.getInt(PlatformScheduler.KEY_REQUIREMENTS)).checkRequirements((Context)this)) {
                PlatformScheduler.logd("Requirements are met");
                String string2 = persistableBundle.getString(PlatformScheduler.KEY_SERVICE_ACTION);
                String string3 = persistableBundle.getString(PlatformScheduler.KEY_SERVICE_PACKAGE);
                Intent intent = new Intent(string2).setPackage(string3);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Starting service action: ");
                stringBuilder.append(string2);
                stringBuilder.append(" package: ");
                stringBuilder.append(string3);
                PlatformScheduler.logd(stringBuilder.toString());
                Util.startForegroundService((Context)this, intent);
            } else {
                PlatformScheduler.logd("Requirements are not met");
                this.jobFinished(jobParameters, true);
            }
            return false;
        }

        public final boolean onStopJob(JobParameters jobParameters) {
            return false;
        }
    }

}

