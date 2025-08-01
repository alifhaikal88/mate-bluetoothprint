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
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.view.View
 *  com.iab.omid.library.adcolony.adsession.a
 *  com.iab.omid.library.adcolony.publisher.AdSessionStatePublisher
 *  java.lang.Object
 *  java.util.Collection
 *  java.util.Iterator
 */
package com.iab.omid.library.adcolony.b;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import com.iab.omid.library.adcolony.publisher.AdSessionStatePublisher;
import java.util.Collection;
import java.util.Iterator;

public class b
implements Application.ActivityLifecycleCallbacks {
    private static b a = new b();
    private boolean b;
    private boolean c;
    private a d;

    private b() {
    }

    public static b a() {
        return a;
    }

    private void a(boolean bl) {
        if (this.c != bl) {
            this.c = bl;
            if (this.b) {
                this.e();
                a a2 = this.d;
                if (a2 != null) {
                    a2.a(bl ^ true);
                }
            }
        }
    }

    private void e() {
        boolean bl = true ^ this.c;
        Iterator iterator = com.iab.omid.library.adcolony.b.a.a().b().iterator();
        while (iterator.hasNext()) {
            ((com.iab.omid.library.adcolony.adsession.a)iterator.next()).getAdSessionStatePublisher().a(bl);
        }
    }

    public void a(Context context) {
        if (context instanceof Application) {
            ((Application)context).registerActivityLifecycleCallbacks((Application.ActivityLifecycleCallbacks)this);
        }
    }

    public void a(a a2) {
        this.d = a2;
    }

    public void b() {
        this.b = true;
        this.c = false;
        this.e();
    }

    public void c() {
        this.b = false;
        this.c = false;
        this.d = null;
    }

    ActivityManager.RunningAppProcessInfo d() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState((ActivityManager.RunningAppProcessInfo)runningAppProcessInfo);
        return runningAppProcessInfo;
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
        this.a(false);
    }

    public void onActivityStopped(Activity activity) {
        if (Build.VERSION.SDK_INT >= 16) {
            int n2 = this.d().importance;
            boolean bl = true;
            boolean bl2 = n2 != 100;
            Iterator iterator = com.iab.omid.library.adcolony.b.a.a().c().iterator();
            boolean bl3 = true;
            while (iterator.hasNext()) {
                View view;
                com.iab.omid.library.adcolony.adsession.a a2 = (com.iab.omid.library.adcolony.adsession.a)iterator.next();
                if (!a2.f() || (view = a2.e()) == null || !view.hasWindowFocus()) continue;
                bl3 = false;
            }
            if (!bl2 || !bl3) {
                bl = false;
            }
            this.a(bl);
        }
    }

    public static interface a {
        public void a(boolean var1);
    }

}

