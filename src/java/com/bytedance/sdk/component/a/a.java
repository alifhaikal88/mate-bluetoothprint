/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Handler
 *  android.os.Looper
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.Map
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.a.f;
import com.bytedance.sdk.component.a.g;
import com.bytedance.sdk.component.a.h;
import com.bytedance.sdk.component.a.i;
import com.bytedance.sdk.component.a.j;
import com.bytedance.sdk.component.a.m;
import com.bytedance.sdk.component.a.q;
import com.bytedance.sdk.component.a.s;
import com.bytedance.sdk.component.a.v;
import com.bytedance.sdk.component.a.y;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class a {
    protected Context a;
    protected m b;
    protected h c;
    protected Handler d = new Handler(Looper.getMainLooper());
    protected String e;
    protected volatile boolean f = false;
    g g;
    private final Map<String, g> h = new HashMap();

    protected a() {
    }

    /*
     * Exception decompiling
     */
    private q a(JSONObject var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl66 : ALOAD_1 : trying to set 1 previously set to 0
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

    private g b(String string2) {
        if (!TextUtils.equals((CharSequence)string2, (CharSequence)this.e) && !TextUtils.isEmpty((CharSequence)string2)) {
            return (g)this.h.get((Object)string2);
        }
        return this.g;
    }

    protected abstract Context a(j var1);

    protected abstract String a();

    final void a(j j2, v v2) {
        this.a = this.a(j2);
        this.c = j2.d;
        this.b = j2.i;
        this.g = new g(j2, this, v2);
        this.e = j2.k;
        this.b(j2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected final void a(q q2) {
        if (this.f) {
            return;
        }
        String string2 = this.a();
        if (string2 == null) {
            return;
        }
        g g2 = this.b(q2.g);
        if (g2 == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Received call with unknown namespace, ");
            stringBuilder.append((Object)q2);
            i.b(stringBuilder.toString());
            m m2 = this.b;
            if (m2 != null) {
                m2.a(this.a(), q2.d, 2);
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Namespace ");
            stringBuilder2.append(q2.g);
            stringBuilder2.append(" unknown.");
            this.b(y.a((Throwable)new s(-4, stringBuilder2.toString())), q2);
            return;
        }
        f f2 = new f();
        f2.b = string2;
        f2.a = this.a;
        f2.c = g2;
        try {
            m m3;
            g.a a2 = g2.a(q2, f2);
            if (a2 == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Received call but not registered, ");
                stringBuilder.append((Object)q2);
                i.b(stringBuilder.toString());
                m m4 = this.b;
                if (m4 != null) {
                    m4.a(this.a(), q2.d, 2);
                }
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("Function ");
                stringBuilder3.append(q2.d);
                stringBuilder3.append(" is not registered.");
                this.b(y.a((Throwable)new s(-2, stringBuilder3.toString())), q2);
                return;
            }
            if (a2.a) {
                this.b(a2.b, q2);
            }
            if ((m3 = this.b) == null) return;
            m3.a(this.a(), q2.d);
            return;
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("call finished with error, ");
            stringBuilder.append((Object)q2);
            i.a(stringBuilder.toString(), exception);
            this.b(y.a(exception), q2);
        }
    }

    protected abstract void a(String var1);

    protected void a(String string2, q q2) {
        this.a(string2);
    }

    protected void b() {
        this.g.a();
        Iterator iterator = this.h.values().iterator();
        while (iterator.hasNext()) {
            ((g)iterator.next()).a();
        }
        this.d.removeCallbacksAndMessages(null);
        this.f = true;
    }

    protected abstract void b(j var1);

    /*
     * Exception decompiling
     */
    final void b(String var1, q var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl77 : ALOAD_0 : trying to set 1 previously set to 0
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

    protected void invokeMethod(final String string2) {
        if (this.f) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Received call: ");
        stringBuilder.append(string2);
        i.a(stringBuilder.toString());
        this.d.post(new Runnable(){

            public void run() {
                if (a.this.f) {
                    return;
                }
                q q2 = null;
                try {
                    q2 = a.this.a(new JSONObject(string2));
                }
                catch (JSONException jSONException) {
                    i.b("Exception thrown while parsing function.", jSONException);
                }
                if (q.a(q2)) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("By pass invalid call: ");
                    stringBuilder.append((Object)q2);
                    i.a(stringBuilder.toString());
                    if (q2 != null) {
                        a.this.b(y.a((Throwable)new s(q2.a, "Failed to parse invocation.")), q2);
                    }
                    return;
                }
                a.this.a(q2);
            }
        });
    }

}

