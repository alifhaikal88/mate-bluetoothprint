/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.ActivityManager
 *  android.app.ActivityManager$RunningAppProcessInfo
 *  android.app.Application
 *  android.app.Application$ActivityLifecycleCallbacks
 *  android.content.Context
 *  android.os.Bundle
 *  java.lang.Object
 */
package com.iab.omid.library.bytedance2.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;

public class d
implements Application.ActivityLifecycleCallbacks {
    private boolean a;
    protected boolean b;
    private a c;

    private void a(boolean bl) {
        if (this.b != bl) {
            this.b = bl;
            if (this.a) {
                this.b(bl);
                a a2 = this.c;
                if (a2 != null) {
                    a2.a(bl);
                }
            }
        }
    }

    private boolean a() {
        int n2 = this.b().importance;
        boolean bl = true;
        boolean bl2 = n2 == 100;
        if (!bl2) {
            if (this.d()) {
                return bl;
            }
            bl = false;
        }
        return bl;
    }

    public void a(Context context) {
        if (context instanceof Application) {
            ((Application)context).registerActivityLifecycleCallbacks((Application.ActivityLifecycleCallbacks)this);
        }
    }

    public void a(a a2) {
        this.c = a2;
    }

    ActivityManager.RunningAppProcessInfo b() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState((ActivityManager.RunningAppProcessInfo)runningAppProcessInfo);
        return runningAppProcessInfo;
    }

    protected void b(boolean bl) {
    }

    public boolean c() {
        return this.b;
    }

    protected boolean d() {
        return false;
    }

    public void e() {
        boolean bl;
        this.a = true;
        this.b = bl = this.a();
        this.b(bl);
    }

    public void f() {
        this.a = false;
        this.c = null;
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    public void onActivityDestroyed(Activity activity) {
    }

    public void onActivityPaused(Activity activity) {
    }

    public void onActivityResumed(Activity activity) {
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public void onActivityStarted(Activity activity) {
        this.a(true);
    }

    public void onActivityStopped(Activity activity) {
        this.a(this.a());
    }

    public static interface a {
        public void a(boolean var1);
    }

}

