/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  com.bytedance.sdk.component.f.a.a
 *  com.bytedance.sdk.component.f.b
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.component.utils.e
 *  com.bytedance.sdk.openadsdk.core.f.a
 *  com.bytedance.sdk.openadsdk.core.h
 *  com.bytedance.sdk.openadsdk.core.j
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService
 *  com.bytedance.sdk.openadsdk.utils.u
 *  com.com.bytedance.overseas.sdk.b.a
 *  java.io.IOException
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.settings;

import android.content.Context;
import android.os.Build;
import com.bytedance.sdk.component.f.b;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.j;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.settings.c;
import com.bytedance.sdk.openadsdk.core.settings.d;
import com.bytedance.sdk.openadsdk.core.settings.e;
import com.bytedance.sdk.openadsdk.core.settings.l;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.u;
import java.io.IOException;
import java.util.Map;
import org.json.JSONObject;

public class m
extends com.bytedance.sdk.component.g.h {
    private final a a;
    private final l b;
    private final d c;

    public m(a a2, l l2, d d2) {
        super("SetF");
        this.a = a2;
        this.b = l2;
        this.c = d2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private JSONObject a(int n2) {
        JSONObject jSONObject;
        int n3;
        Context context;
        e e2;
        block8 : {
            block7 : {
                jSONObject = new JSONObject();
                try {
                    e2 = o.d();
                    jSONObject.put("model", (Object)Build.MODEL);
                    jSONObject.put("device_city", (Object)ac.o());
                    if (e2.A("gaid")) {
                        jSONObject.put("gaid", (Object)com.com.bytedance.overseas.sdk.b.a.a().b());
                    }
                    jSONObject.put("gdpr", h.b().h());
                    jSONObject.put("coppa", h.b().g());
                    jSONObject.put("ccpa", h.b().t());
                    if (e2.A("mcc")) {
                        jSONObject.put("mcc", (Object)u.b());
                    }
                    context = o.a();
                    jSONObject.put("conn_type", ac.g(n2));
                    n3 = 1;
                    jSONObject.put("os", n3);
                    jSONObject.put("oversea_version_type", n3);
                    jSONObject.put("os_version", (Object)Build.VERSION.RELEASE);
                    jSONObject.put("sdk_version", (Object)"5.5.0.9");
                    jSONObject.put("language", (Object)j.a());
                    jSONObject.put("time_zone", (Object)ac.r());
                    jSONObject.put("package_name", (Object)ac.e());
                    if (!ac.a()) break block7;
                    break block8;
                }
                catch (Exception exception) {}
                return jSONObject;
            }
            n3 = 2;
        }
        jSONObject.put("position", n3);
        jSONObject.put("app_version", (Object)ac.g());
        jSONObject.put("vendor", (Object)Build.MANUFACTURER);
        jSONObject.put("uuid", (Object)j.c((Context)context));
        String string = h.b().d();
        if (string != null) {
            jSONObject.put("app_id", (Object)string);
        }
        long l2 = System.currentTimeMillis() / 1000L;
        jSONObject.put("ts", l2);
        String string2 = "";
        if (string != null) {
            string2 = string.concat(String.valueOf((long)l2)).concat("5.5.0.9");
        }
        jSONObject.put("req_sign", (Object)com.bytedance.sdk.component.utils.e.a((String)string2));
        jSONObject.put("tcstring", (Object)com.bytedance.sdk.openadsdk.core.settings.o.c(context));
        jSONObject.put("tcf_gdpr", com.bytedance.sdk.openadsdk.core.settings.o.b(context));
        jSONObject.put("lmt", DeviceUtils.b());
        jSONObject.put("locale_language", (Object)DeviceUtils.c());
        jSONObject.put("channel", (Object)"main");
        JSONObject jSONObject2 = e2.e();
        if (jSONObject2 != null) {
            jSONObject.put("digest", (Object)jSONObject2);
        }
        jSONObject.put("data_time", e2.f());
        jSONObject.put("app_set_id_scope", (Object)c.b());
        jSONObject.put("app_set_id", (Object)c.c());
        jSONObject.put("installed_source", (Object)c.d());
        return jSONObject;
    }

    static /* synthetic */ void a(m m2, String string, Map map) {
        m2.a(string, (Map<String, String>)map);
    }

    /*
     * Exception decompiling
     */
    private void a(String var1, Map<String, String> var2) {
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

    public static boolean a() {
        return BinderPoolService.a;
    }

    private JSONObject b(JSONObject jSONObject) {
        return com.bytedance.sdk.component.utils.a.a(jSONObject);
    }

    public boolean a(JSONObject jSONObject) {
        this.b.a(jSONObject);
        this.c.a(jSONObject);
        return this.b.c;
    }

    /*
     * Exception decompiling
     */
    public void run() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl49.1 : ALOAD_0 : trying to set 1 previously set to 0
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

    public static interface a {
        public void a(boolean var1);
    }

}

