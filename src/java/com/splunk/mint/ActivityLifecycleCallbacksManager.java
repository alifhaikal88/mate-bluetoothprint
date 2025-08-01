/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Application
 *  android.app.Application$ActivityLifecycleCallbacks
 *  android.os.Bundle
 *  java.lang.Object
 */
package com.splunk.mint;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.splunk.mint.ForegroundHandler;

class ActivityLifecycleCallbacksManager
implements Application.ActivityLifecycleCallbacks {
    static ActivityLifecycleCallbacksManager manager;

    private ActivityLifecycleCallbacksManager() {
    }

    static void initialize(Application application) {
        if (manager == null) {
            manager = new ActivityLifecycleCallbacksManager();
            application.registerActivityLifecycleCallbacks((Application.ActivityLifecycleCallbacks)manager);
        }
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    public void onActivityDestroyed(Activity activity) {
    }

    public void onActivityPaused(Activity activity) {
    }

    public void onActivityResumed(Activity activity) {
        ForegroundHandler.activityResumed(activity);
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public void onActivityStarted(Activity activity) {
    }

    public void onActivityStopped(Activity activity) {
    }
}

