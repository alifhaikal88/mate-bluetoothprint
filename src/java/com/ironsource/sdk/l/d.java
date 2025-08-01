/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Looper
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Thread
 *  java.util.concurrent.TimeUnit
 *  org.json.JSONObject
 */
package com.ironsource.sdk.l;

import android.os.Handler;
import android.os.Looper;
import com.ironsource.sdk.l.a;
import com.ironsource.sdk.l.c;
import com.ironsource.sdk.l.f;
import com.ironsource.sdk.l.g;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

public final class d {
    private static d d;
    public c a;
    public final String b;
    private final JSONObject c;
    private Thread e;

    private d(String string, com.ironsource.environment.thread.a a2, JSONObject jSONObject) {
        this.b = string;
        this.a = new c(com.ironsource.environment.thread.a.a());
        this.c = jSONObject;
        IronSourceStorageUtils.deleteFolder(this.c());
        IronSourceStorageUtils.makeDir(this.c());
    }

    public static d a(String string, com.ironsource.environment.thread.a a2, JSONObject jSONObject) {
        Class<d> class_ = d.class;
        synchronized (d.class) {
            if (d == null) {
                d = new d(string, a2, jSONObject);
            }
            d d2 = d;
            // ** MonitorExit[var5_3] (shouldn't be in output)
            return d2;
        }
    }

    private static Thread a(a a2, Handler handler) {
        return new Thread((Runnable)new g(a2, handler));
    }

    private String c() {
        return IronSourceStorageUtils.buildAbsolutePathToDirInCache(this.b, "temp");
    }

    public Thread a(com.ironsource.sdk.h.c c2, String string, int n2, int n3, Handler handler) {
        if (n2 <= 0) {
            n2 = this.c.optInt("connectionTimeout", 5);
        }
        if (n3 <= 0) {
            n3 = this.c.optInt("readTimeout", 5);
        }
        a a2 = new a(c2, string, (int)TimeUnit.SECONDS.toMillis((long)n2), (int)TimeUnit.SECONDS.toMillis((long)n3), this.c());
        return d.a(a2, handler);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a() {
        d d2 = this;
        synchronized (d2) {
            d = null;
            c c2 = this.a;
            if (c2 != null) {
                c2.a = null;
                this.a = null;
            }
            return;
        }
    }

    public final void a(com.ironsource.sdk.h.c c2, String string) {
        Thread thread;
        int n2 = this.c.optInt("connectionTimeout", 5);
        int n3 = this.c.optInt("readTimeout", 5);
        a a2 = new a(c2, string, (int)TimeUnit.SECONDS.toMillis((long)n2), (int)TimeUnit.SECONDS.toMillis((long)n3), this.c());
        this.e = thread = d.a(a2, this.a);
        thread.start();
    }

    public final boolean b() {
        Thread thread = this.e;
        return thread != null && thread.isAlive();
    }
}

