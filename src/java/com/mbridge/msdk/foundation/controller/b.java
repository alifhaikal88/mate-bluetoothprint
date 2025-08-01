/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.graphics.drawable.BitmapDrawable
 *  android.os.Handler
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.controller.authoritycontroller.a
 *  com.mbridge.msdk.foundation.same.report.q
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.foundation.tools.ac
 *  com.mbridge.msdk.foundation.tools.ai
 *  com.mbridge.msdk.foundation.tools.d
 *  com.mbridge.msdk.foundation.tools.w
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.concurrent.ConcurrentHashMap
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.controller;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.ai;
import com.mbridge.msdk.foundation.tools.d;
import com.mbridge.msdk.foundation.tools.w;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

public class b {
    public static final String a = "b";
    public static List<String> b = new ArrayList();
    public static HashMap<String, String> c = new HashMap();
    private static b d;
    private Context e;
    private String f;
    private String g;
    private String h;
    private int i = 0;
    private JSONObject j;
    private int k;
    private boolean l = false;
    private int m;
    private WeakReference<Context> n;
    private WeakReference<Activity> o;
    private JSONObject p = new JSONObject();
    private ConcurrentHashMap<String, String> q = new ConcurrentHashMap();
    private String r;
    private final d s = new d();

    private b() {
    }

    static /* synthetic */ Context a(b b2) {
        return b2.e;
    }

    static /* synthetic */ String b(b b2) {
        return b2.f;
    }

    public static b d() {
        Class<b> class_ = b.class;
        synchronized (b.class) {
            if (d == null) {
                d = new b();
            }
            b b2 = d;
            // ** MonitorExit[var2] (shouldn't be in output)
            return b2;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public final BitmapDrawable a(String string2, int n2) {
        if (TextUtils.isEmpty((CharSequence)string2)) return null;
        ConcurrentHashMap<String, String> concurrentHashMap = this.q;
        if (concurrentHashMap == null) return null;
        if (!concurrentHashMap.containsKey((Object)string2)) return null;
        if (!ac.a().a("w_m_r_l", true)) {
            return null;
        }
        String string3 = (String)this.q.get((Object)string2);
        BitmapDrawable bitmapDrawable = af.n(string3);
        int n3 = TextUtils.isEmpty((CharSequence)string3) ? 2 : 1;
        String string4 = TextUtils.isEmpty((CharSequence)string3) ? "get watermark failed" : (bitmapDrawable != null ? "" : "str to bitmap failed");
        String string5 = string4;
        int n4 = bitmapDrawable == null ? 2 : 1;
        q.a((String)string2, (int)n2, (int)n3, (String)string5, (int)n4, (String)string3);
        return bitmapDrawable;
    }

    public final WeakReference<Activity> a() {
        return this.o;
    }

    public final void a(int n2) {
        this.k = n2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void a(Activity activity) {
        if (activity == null) {
            return;
        }
        String string2 = activity.getClass().getName();
        WeakReference<Context> weakReference = this.n;
        if (weakReference == null) return;
        try {
            Context context = (Context)weakReference.get();
            if (!(context instanceof Activity) || !((Activity)context).getClass().getName().equals((Object)string2)) return;
            this.n.clear();
            return;
        }
        catch (Throwable throwable) {
            aa.d((String)a, (String)throwable.getMessage());
        }
    }

    public final void a(Context context) {
        if (context instanceof Activity) {
            this.n = new WeakReference((Object)context);
        }
    }

    public final void a(a a2, final Handler handler) {
        if (this.l) {
            return;
        }
        try {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.g() && com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a("authority_device_id")) {
                Object object = ai.b((Context)this.e, (String)"ga_id", (Object)"");
                Object object2 = ai.b((Context)this.e, (String)"ga_id_limit", (Object)0);
                if (object instanceof String) {
                    String string2 = (String)object;
                    if (!TextUtils.isEmpty((CharSequence)string2)) {
                        w.a((String)string2);
                    } else {
                        w.a();
                    }
                    if (object2 instanceof Integer) {
                        w.a((int)((Integer)object2));
                    }
                }
            }
        }
        catch (Exception exception) {
            aa.d((String)a, (String)exception.getMessage());
        }
        try {
            JSONObject jSONObject;
            this.j = jSONObject = new JSONObject();
            jSONObject.put("webgl", 0);
        }
        catch (JSONException jSONException) {
            aa.d((String)a, (String)jSONException.getMessage());
        }
        new Thread(new Runnable(){

            /*
             * Exception decompiling
             */
            public final void run() {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl28 : FAKE_TRY : trying to set 1 previously set to 0
                // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
                // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
                // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
                // org.benf.cfr.reader.entities.g.p(Method.java:396)
                // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
                // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
                // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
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
        }).start();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void a(String string2) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        try {
            concurrentHashMap = this.q;
            if (concurrentHashMap == null) return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
        if (!concurrentHashMap.containsKey((Object)string2)) {
            return;
        }
        this.q.remove((Object)string2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(String string2, JSONObject jSONObject) {
        if (!ac.a().a("w_m_r_l", true)) {
            return;
        }
        try {
            if (this.p == null) {
                this.p = jSONObject;
            } else if (jSONObject != null) {
                Iterator iterator = jSONObject.keys();
                while (iterator.hasNext()) {
                    String string3 = (String)iterator.next();
                    this.p.put(string3, jSONObject.get(string3));
                }
            }
            if (!this.p.has("watermark")) return;
            if (this.q == null) {
                this.q = new ConcurrentHashMap();
            }
            this.q.put((Object)string2, (Object)this.p.getString("watermark"));
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public final void a(WeakReference<Activity> weakReference) {
        this.o = weakReference;
    }

    public final void a(JSONObject jSONObject) {
        this.j = jSONObject;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final String b() {
        Context context = this.e;
        if (context == null) return null;
        try {
            return context.getPackageName();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return null;
    }

    public final void b(int n2) {
        this.m = n2;
    }

    public final void b(Context context) {
        this.e = context;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void b(String string2) {
        Context context;
        this.r = string2;
        if (TextUtils.isEmpty((CharSequence)string2) || (context = this.e) == null) return;
        try {
            ai.a((Context)context, (String)"applicationIds", (Object)string2);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public final Context c() {
        WeakReference<Context> weakReference = this.n;
        if (weakReference == null) {
            return null;
        }
        return (Context)weakReference.get();
    }

    public final void c(int n2) {
        this.i = n2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void c(String string2) {
        Context context;
        this.f = string2;
        if (TextUtils.isEmpty((CharSequence)string2) || (context = this.e) == null) return;
        try {
            ai.a((Context)context, (String)"sp_appId", (Object)string2);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void d(String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) return;
        this.h = string2;
        Context context = this.e;
        if (context == null) return;
        try {
            ai.a((Context)context, (String)"sp_wx_appKey", (Object)string2);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public final int e() {
        return this.m;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void e(String string2) {
        Context context;
        this.g = string2;
        if (TextUtils.isEmpty((CharSequence)string2) || (context = this.e) == null) return;
        try {
            ai.a((Context)context, (String)"sp_appKey", (Object)string2);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public final d f() {
        return this.s;
    }

    public final Context g() {
        return this.e;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final String h() {
        if (!TextUtils.isEmpty((CharSequence)this.f)) {
            return this.f;
        }
        Context context = this.e;
        if (context == null) return "";
        try {
            return (String)ai.b((Context)context, (String)"sp_appId", (Object)"");
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return "";
    }

    public final String i() {
        if (!TextUtils.isEmpty((CharSequence)this.h)) {
            return this.h;
        }
        Context context = this.e;
        if (context != null) {
            return (String)ai.b((Context)context, (String)"sp_wx_appKey", (Object)"");
        }
        return null;
    }

    public final String j() {
        if (!TextUtils.isEmpty((CharSequence)this.g)) {
            return this.g;
        }
        Context context = this.e;
        if (context != null) {
            return (String)ai.b((Context)context, (String)"sp_appKey", (Object)"");
        }
        return null;
    }

    public final int k() {
        return this.i;
    }

    public final JSONObject l() {
        return this.j;
    }

    public static interface a {
    }

}

