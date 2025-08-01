/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Application
 *  android.app.Application$ActivityLifecycleCallbacks
 *  android.content.Context
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.bytedance.sdk.openadsdk.core;

import android.app.Application;
import android.content.Context;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.o;

public class m {
    private final com.bytedance.sdk.openadsdk.utils.a a = new com.bytedance.sdk.openadsdk.utils.a();
    private boolean b;

    public static m a() {
        return a.a;
    }

    public boolean a(boolean bl) {
        return this.a.a(bl);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b() {
        try {
            Context context = o.a();
            if (context instanceof Application) {
                ((Application)context).registerActivityLifecycleCallbacks((Application.ActivityLifecycleCallbacks)this.a);
            } else {
                if (context == null || context.getApplicationContext() == null) return;
                ((Application)context.getApplicationContext()).registerActivityLifecycleCallbacks((Application.ActivityLifecycleCallbacks)this.a);
            }
            this.b = true;
            return;
        }
        catch (Throwable throwable) {
            ApmHelper.reportCustomError("registerActivityLifecycleError", "registerActivityLifecycle", throwable);
        }
    }

    public boolean c() {
        return this.b;
    }

    public String d() {
        return this.a.c();
    }

    public void e() {
        this.a.b();
    }

    public boolean f() {
        return this.a.a();
    }

    public com.bytedance.sdk.openadsdk.utils.a g() {
        return this.a;
    }

    private static class a {
        private static final m a = new m();
    }

}

