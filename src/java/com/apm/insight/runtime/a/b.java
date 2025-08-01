/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Application
 *  android.app.Application$ActivityLifecycleCallbacks
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.os.SystemClock
 *  com.apm.insight.i
 *  com.apm.insight.l.b
 *  java.lang.Class
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Date
 *  java.util.Iterator
 *  java.util.LinkedList
 *  java.util.List
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.apm.insight.runtime.a;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import com.apm.insight.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class b {
    private static boolean a = true;
    private static boolean b = false;
    private static boolean c = false;
    private static int d = 1;
    private static boolean e = false;
    private static long f = -1L;
    private static volatile b z;
    private int A = 50;
    private int B;
    private Application g;
    private Context h;
    private List<String> i = new ArrayList();
    private List<Long> j = new ArrayList();
    private List<String> k = new ArrayList();
    private List<Long> l = new ArrayList();
    private LinkedList<a> m = new LinkedList();
    private String n;
    private long o;
    private String p;
    private long q;
    private String r;
    private long s;
    private String t;
    private long u;
    private String v;
    private long w;
    private boolean x = false;
    private long y = -1L;

    private b(Application application) {
        this.h = application;
        this.g = application;
        try {
            this.m();
        }
        catch (Throwable throwable) {}
    }

    private a a(String string, String string2, long l2) {
        a a2;
        if (this.m.size() >= this.A) {
            a2 = (a)this.m.poll();
            if (a2 != null) {
                this.m.add((Object)a2);
            }
        } else {
            a2 = null;
        }
        if (a2 == null) {
            a2 = new a(string, string2, l2);
            this.m.add((Object)a2);
        }
        return a2;
    }

    private JSONObject a(String string, long l2) {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        try {
            jSONObject.put("name", (Object)string);
            jSONObject.put("time", l2);
        }
        catch (JSONException jSONException) {}
        return jSONObject;
    }

    public static void a() {
        e = true;
    }

    private void a(String string, long l2, String string2) {
        try {
            a a2 = this.a(string, string2, l2);
            a2.b = string2;
            a2.a = string;
            a2.c = l2;
        }
        catch (Throwable throwable) {}
    }

    public static int b() {
        int n = d;
        int n2 = 1;
        if (n == n2) {
            if (e) {
                n2 = 2;
            }
            return n2;
        }
        return n;
    }

    public static long c() {
        return f;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static b d() {
        if (z != null) return z;
        Class<b> class_ = b.class;
        synchronized (b.class) {
            if (z != null) return z;
            z = new b(i.h());
            // ** MonitorExit[var1] (shouldn't be in output)
            return z;
        }
    }

    static /* synthetic */ int g(b b2) {
        int n = b2.B;
        b2.B = n + 1;
        return n;
    }

    static /* synthetic */ int l(b b2) {
        int n = b2.B;
        b2.B = n - 1;
        return n;
    }

    private void m() {
        if (Build.VERSION.SDK_INT >= 14 && this.g != null) {
            Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = new Application.ActivityLifecycleCallbacks(){

                public void onActivityCreated(Activity activity, Bundle bundle) {
                    b.this.n = activity.getClass().getName();
                    b.this.o = System.currentTimeMillis();
                    boolean bl = bundle != null;
                    b = bl;
                    c = true;
                    b.this.i.add((Object)b.this.n);
                    b.this.j.add((Object)b.this.o);
                    b b2 = b.this;
                    b2.a(b2.n, b.this.o, "onCreate");
                }

                public void onActivityDestroyed(Activity activity) {
                    String string = activity.getClass().getName();
                    int n = b.this.i.indexOf((Object)string);
                    if (n > -1 && n < b.this.i.size()) {
                        b.this.i.remove(n);
                        b.this.j.remove(n);
                    }
                    b.this.k.add((Object)string);
                    long l2 = System.currentTimeMillis();
                    b.this.l.add((Object)l2);
                    b.this.a(string, l2, "onDestroy");
                }

                /*
                 * Enabled aggressive block sorting
                 */
                public void onActivityPaused(Activity activity) {
                    block3 : {
                        block2 : {
                            b.this.t = activity.getClass().getName();
                            b.this.u = System.currentTimeMillis();
                            b.l(b.this);
                            if (b.this.B == 0) break block2;
                            if (b.this.B >= 0) break block3;
                            b.this.B = 0;
                        }
                        b.this.x = false;
                        c = false;
                        b.this.y = SystemClock.uptimeMillis();
                    }
                    b b2 = b.this;
                    b2.a(b2.t, b.this.u, "onPause");
                }

                public void onActivityResumed(Activity activity) {
                    b.this.r = activity.getClass().getName();
                    b.this.s = System.currentTimeMillis();
                    b.g(b.this);
                    if (!b.this.x) {
                        if (a) {
                            a = false;
                            d = 1;
                            f = b.this.s;
                        }
                        if (!b.this.r.equals((Object)b.this.t)) {
                            return;
                        }
                        if (c && !b) {
                            d = 4;
                            f = b.this.s;
                            return;
                        }
                        if (!c) {
                            d = 3;
                            f = b.this.s;
                            return;
                        }
                    }
                    b.this.x = true;
                    b b2 = b.this;
                    b2.a(b2.r, b.this.s, "onResume");
                }

                public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                }

                public void onActivityStarted(Activity activity) {
                    b.this.p = activity.getClass().getName();
                    b.this.q = System.currentTimeMillis();
                    b b2 = b.this;
                    b2.a(b2.p, b.this.q, "onStart");
                }

                public void onActivityStopped(Activity activity) {
                    b.this.v = activity.getClass().getName();
                    b.this.w = System.currentTimeMillis();
                    b b2 = b.this;
                    b2.a(b2.v, b.this.w, "onStop");
                }
            };
            this.g.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    /*
     * Exception decompiling
     */
    private JSONArray n() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl40.1 : ALOAD_1 : trying to set 0 previously set to 1
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Exception decompiling
     */
    private JSONArray o() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl40.1 : ALOAD_1 : trying to set 0 previously set to 1
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public long e() {
        return SystemClock.uptimeMillis() - this.y;
    }

    public boolean f() {
        return this.x;
    }

    public JSONObject g() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        try {
            jSONObject.put("last_create_activity", (Object)this.a(this.n, this.o));
            jSONObject.put("last_start_activity", (Object)this.a(this.p, this.q));
            jSONObject.put("last_resume_activity", (Object)this.a(this.r, this.s));
            jSONObject.put("last_pause_activity", (Object)this.a(this.t, this.u));
            jSONObject.put("last_stop_activity", (Object)this.a(this.v, this.w));
            jSONObject.put("alive_activities", (Object)this.n());
            jSONObject.put("finish_activities", (Object)this.o());
        }
        catch (JSONException jSONException) {}
        return jSONObject;
    }

    public String h() {
        return String.valueOf((Object)this.r);
    }

    public JSONArray i() {
        JSONArray jSONArray = new JSONArray();
        Iterator iterator = new ArrayList(this.m).iterator();
        while (iterator.hasNext()) {
            jSONArray.put((Object)((a)iterator.next()).toString());
        }
        return jSONArray;
    }

    private static class a {
        String a;
        String b;
        long c;

        a(String string, String string2, long l2) {
            this.b = string2;
            this.c = l2;
            this.a = string;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(com.apm.insight.l.b.a().format(new Date(this.c)));
            stringBuilder.append(" : ");
            stringBuilder.append(this.a);
            stringBuilder.append(' ');
            stringBuilder.append(this.b);
            return stringBuilder.toString();
        }
    }

}

