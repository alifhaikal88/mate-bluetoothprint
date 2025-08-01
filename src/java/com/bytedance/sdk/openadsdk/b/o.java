/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.adexpress.d.e
 *  com.bytedance.sdk.component.utils.h
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.System
 *  java.util.Iterator
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.b;

import android.os.Handler;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.h;
import com.bytedance.sdk.openadsdk.b.c.e;
import com.bytedance.sdk.openadsdk.core.model.q;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

public class o
implements e {
    private String a = "embeded_ad";
    private q b;
    private Boolean c;
    private Boolean d;
    private Boolean e;
    private JSONObject f;
    private JSONArray g;
    private JSONArray h;

    protected o() {
        Boolean bl;
        this.c = bl = Boolean.valueOf((boolean)false);
        this.d = bl;
        this.e = bl;
    }

    public o(int n2, String string, q q2) {
        Boolean bl;
        this.c = bl = Boolean.valueOf((boolean)false);
        this.d = bl;
        this.e = bl;
        this.a = string;
        this.b = q2;
        this.f = new JSONObject();
        this.g = new JSONArray();
        this.h = new JSONArray();
        this.a(this.f, "webview_source", n2);
    }

    /*
     * Exception decompiling
     */
    private void a(JSONArray var1, Object var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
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

    private void a(JSONObject jSONObject, String string, Object object) {
        this.a(jSONObject, string, object, true);
    }

    /*
     * Exception decompiling
     */
    private void a(JSONObject var1, String var2, Object var3, boolean var4) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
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

    static /* synthetic */ boolean e(o o2) {
        return o2.p();
    }

    static /* synthetic */ String f(o o2) {
        return o2.a;
    }

    private boolean p() {
        return this.e.booleanValue() || this.d.booleanValue() && this.c.booleanValue();
        {
        }
    }

    @Override
    public void a() {
        h.a().post(new Runnable(){

            public void run() {
                long l2 = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", l2);
                o o2 = o.this;
                o2.a(jSONObject, "render_sequence", o2.b.x());
                o.this.a(jSONObject, "webview_count", com.bytedance.sdk.component.adexpress.d.e.a().d());
                o.this.a(jSONObject, "available_cache_count", com.bytedance.sdk.component.adexpress.d.e.a().c());
                o o3 = o.this;
                o3.a(o3.f, "render_start", (Object)jSONObject);
            }
        });
    }

    @Override
    public void a(final int n2) {
        h.a().post(new Runnable(){

            public void run() {
                long l2 = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", l2);
                o.this.a(jSONObject, "isWebViewCache", n2);
                o o2 = o.this;
                o2.a(o2.f, "before_webview_request", (Object)jSONObject);
            }
        });
    }

    @Override
    public void a(final int n2, final String string) {
        h.a().post(new Runnable(){

            public void run() {
                long l2 = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", l2);
                o.this.a(jSONObject, "code", n2);
                String string2 = string;
                if (string2 != null) {
                    o.this.a(jSONObject, "msg", string2);
                }
                o o2 = o.this;
                o2.a(o2.f, "render_error", (Object)jSONObject);
            }
        });
    }

    @Override
    public void a(final String string) {
        h.a().post(new Runnable(){

            public void run() {
                if (TextUtils.isEmpty((CharSequence)string)) {
                    return;
                }
                long l2 = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", l2);
                o.this.a(jSONObject, "jsb", string);
                o o2 = o.this;
                o2.a(o2.f, "webview_jsb_start", (Object)jSONObject);
            }
        });
    }

    @Override
    public void a(final String string, final long l2, final long l3, final int n2) {
        Handler handler = h.a();
        Runnable runnable = new Runnable(){

            public void run() {
                if (!TextUtils.isEmpty((CharSequence)string)) {
                    if (l3 < l2) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    o.this.a(jSONObject, "start_ts", l2);
                    o.this.a(jSONObject, "end_ts", l3);
                    o.this.a(jSONObject, "intercept_type", n2);
                    o.this.a(jSONObject, "type", "intercept_html");
                    o.this.a(jSONObject, "url", string);
                    o.this.a(jSONObject, "duration", l3 - l2);
                    o o2 = o.this;
                    o2.a(o2.h, (Object)jSONObject);
                }
            }
        };
        handler.post(runnable);
    }

    @Override
    public void a(final JSONObject jSONObject) {
        h.a().post(new Runnable(){

            public void run() {
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                long l2 = System.currentTimeMillis();
                o.this.a(jSONObject2, "ts", l2);
                o o2 = o.this;
                o2.a(o2.f, "webview_load_error", (Object)jSONObject2);
            }
        });
    }

    @Override
    public void a(boolean bl) {
        this.e = bl;
    }

    @Override
    public void b() {
        h.a().post(new Runnable(){

            public void run() {
                long l2 = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", l2);
                o o2 = o.this;
                o2.a(o2.f, "render_success", (Object)jSONObject);
            }
        });
    }

    @Override
    public void b(final int n2, final String string) {
        h.a().post(new Runnable(){

            public void run() {
                long l2 = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", l2);
                o.this.a(jSONObject, "code", n2);
                o o2 = o.this;
                o2.a(o2.f, string, (Object)jSONObject);
            }
        });
    }

    @Override
    public void b(final String string) {
        h.a().post(new Runnable(){

            public void run() {
                if (TextUtils.isEmpty((CharSequence)string)) {
                    return;
                }
                long l2 = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", l2);
                o.this.a(jSONObject, "jsb", string);
                o o2 = o.this;
                o2.a(o2.f, "webview_jsb_end", (Object)jSONObject);
            }
        });
    }

    @Override
    public void b(final String string, final long l2, final long l3, final int n2) {
        Handler handler = h.a();
        Runnable runnable = new Runnable(){

            public void run() {
                if (!TextUtils.isEmpty((CharSequence)string)) {
                    if (l3 < l2) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    o.this.a(jSONObject, "start_ts", l2);
                    o.this.a(jSONObject, "end_ts", l3);
                    o.this.a(jSONObject, "intercept_type", n2);
                    o.this.a(jSONObject, "type", "intercept_js");
                    o.this.a(jSONObject, "url", string);
                    o.this.a(jSONObject, "duration", l3 - l2);
                    o o2 = o.this;
                    o2.a(o2.h, (Object)jSONObject);
                }
            }
        };
        handler.post(runnable);
    }

    @Override
    public void b(final JSONObject jSONObject) {
        h.a().post(new Runnable(){

            public void run() {
                if (o.this.f != null) {
                    JSONObject jSONObject2 = jSONObject;
                    if (jSONObject2 == null) {
                        return;
                    }
                    Iterator iterator = jSONObject2.keys();
                    while (iterator.hasNext()) {
                        String string = (String)iterator.next();
                        o o2 = o.this;
                        o2.a(o2.f, string, jSONObject.opt(string));
                    }
                    o.this.d = true;
                    o.this.l();
                }
            }
        });
    }

    @Override
    public void c() {
        h.a().post(new Runnable(){

            public void run() {
                long l2 = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", l2);
                o o2 = o.this;
                o2.a(o2.f, "native_render_start", (Object)jSONObject);
            }
        });
    }

    @Override
    public void c(final String string) {
        h.a().post(new Runnable(){

            public void run() {
                long l2 = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", l2);
                o o2 = o.this;
                o2.a(o2.f, string, (Object)jSONObject);
            }
        });
    }

    @Override
    public void d() {
        h.a().post(new Runnable(){

            public void run() {
                long l2 = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", l2);
                o o2 = o.this;
                o2.a(o2.f, "native_render_end", (Object)jSONObject);
            }
        });
    }

    @Override
    public void d(final String string) {
        h.a().post(new Runnable(){

            public void run() {
                long l2 = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", l2);
                o o2 = o.this;
                o2.a(o2.f, string, (Object)jSONObject);
            }
        });
    }

    @Override
    public void e() {
        h.a().post(new Runnable(){

            public void run() {
                long l2 = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", l2);
                o o2 = o.this;
                o2.a(o2.f, "webview_load_start", (Object)jSONObject, false);
            }
        });
    }

    @Override
    public void e(final String string) {
        h.a().post(new Runnable(){

            public void run() {
                long l2 = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", l2);
                o o2 = o.this;
                o2.a(o2.f, string, (Object)jSONObject);
            }
        });
    }

    @Override
    public void f() {
        h.a().post(new Runnable(){

            public void run() {
                long l2 = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", l2);
                o o2 = o.this;
                o2.a(o2.f, "webview_load_success", (Object)jSONObject);
            }
        });
    }

    @Override
    public void g() {
        h.a().post(new Runnable(){

            public void run() {
                long l2 = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", l2);
                o o2 = o.this;
                o2.a(o2.f, "native_endcard_show", (Object)jSONObject);
            }
        });
    }

    @Override
    public void h() {
        h.a().post(new Runnable(){

            public void run() {
                long l2 = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", l2);
                o o2 = o.this;
                o2.a(o2.f, "native_endcard_close", (Object)jSONObject);
            }
        });
    }

    @Override
    public void i() {
        h.a().post(new Runnable(){

            public void run() {
                long l2 = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", l2);
                o.this.a(jSONObject, "type", "native_enterBackground");
                o o2 = o.this;
                o2.a(o2.g, (Object)jSONObject);
            }
        });
    }

    @Override
    public void j() {
        h.a().post(new Runnable(){

            public void run() {
                long l2 = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", l2);
                o.this.a(jSONObject, "type", "native_enterForeground");
                o o2 = o.this;
                o2.a(o2.g, (Object)jSONObject);
            }
        });
    }

    @Override
    public void k() {
        this.c = true;
    }

    @Override
    public void l() {
        h.a().post(new Runnable(){

            /*
             * Exception decompiling
             */
            public void run() {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
                // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
                // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
                // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
                // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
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
        });
    }

    @Override
    public void m() {
        h.a().post(new Runnable(){

            public void run() {
                long l2 = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", l2);
                o o2 = o.this;
                o2.a(o2.f, "native_render_end", (Object)jSONObject);
                long l3 = System.currentTimeMillis();
                JSONObject jSONObject2 = new JSONObject();
                o.this.a(jSONObject2, "ts", l3);
                o o3 = o.this;
                o3.a(o3.f, "render_success", (Object)jSONObject2);
            }
        });
    }

    @Override
    public void n() {
        h.a().post(new Runnable(){

            public void run() {
                long l2 = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", l2);
                o o2 = o.this;
                o2.a(o2.f, "no_native_render", (Object)jSONObject);
            }
        });
    }

    @Override
    public void o() {
        h.a().post(new Runnable(){

            public void run() {
                long l2 = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                o.this.a(jSONObject, "ts", l2);
                o o2 = o.this;
                o2.a(o2.f, "render_failed", (Object)jSONObject);
            }
        });
    }

}

