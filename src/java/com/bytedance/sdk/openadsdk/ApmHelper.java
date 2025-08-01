/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  com.apm.insight.AttachUserData
 *  com.apm.insight.CrashType
 *  com.apm.insight.ICrashCallback
 *  com.apm.insight.MonitorCrash
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.openadsdk.InitConfig
 *  com.bytedance.sdk.openadsdk.b.b.a
 *  com.bytedance.sdk.openadsdk.core.j
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  com.bytedance.sdk.openadsdk.utils.b
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Map
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.apm.insight.AttachUserData;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.MonitorCrash;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.InitConfig;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.core.j;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.settings.e;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ac;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class ApmHelper {
    private static boolean a;
    private static String b;
    private static boolean c;
    private static boolean d;
    private static b e;
    private static a f;

    static /* synthetic */ a a(a a2) {
        f = a2;
        return a2;
    }

    static /* synthetic */ b a(b b2) {
        e = b2;
        return b2;
    }

    static /* synthetic */ String a(String string) {
        b = string;
        return string;
    }

    static /* synthetic */ void a(String string, String string2) {
        ApmHelper.c(string, string2);
    }

    static /* synthetic */ boolean a() {
        return a;
    }

    static /* synthetic */ boolean a(boolean bl) {
        c = bl;
        return bl;
    }

    private static void b(String string, String string2) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("https://");
            stringBuilder.append(string2);
            stringBuilder.append("/monitor/collect/c/session?version_code=");
            stringBuilder.append(5509);
            stringBuilder.append("&device_platform=android&aid=");
            stringBuilder.append("10000001");
            String string3 = stringBuilder.toString();
            JSONObject jSONObject = ApmHelper.c(string);
            o.c().a(jSONObject, string3);
        }
    }

    static /* synthetic */ boolean b() {
        return c;
    }

    static /* synthetic */ boolean b(boolean bl) {
        a = bl;
        return bl;
    }

    private static JSONObject c(String string) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("sdk_version", (Object)"5.5.0.9");
            jSONObject3.put("host_app_id", (Object)b);
            jSONObject2.putOpt("custom", (Object)jSONObject3);
            jSONObject2.put("os", (Object)"Android");
            jSONObject2.put("os_version", (Object)Build.VERSION.RELEASE);
            jSONObject2.put("device_model", (Object)Build.MODEL);
            jSONObject2.put("device_brand", (Object)Build.BRAND);
            jSONObject2.put("sdk_version_name", (Object)"0.0.5");
            jSONObject2.put("channel", (Object)ApmHelper.j());
            jSONObject2.put("aid", (Object)"10000001");
            jSONObject2.put("update_version_code", 5509);
            jSONObject2.put("bd_did", (Object)string);
            jSONObject.putOpt("header", (Object)jSONObject2);
            jSONObject.putOpt("local_time", (Object)System.currentTimeMillis());
            JSONArray jSONArray = new JSONArray();
            jSONArray.put((Object)new JSONObject().put("local_time_ms", System.currentTimeMillis()));
            jSONObject.putOpt("launch", (Object)jSONArray);
            return jSONObject;
        }
        catch (JSONException jSONException) {
            l.e((String)"ApmHelper", (String)jSONException.getMessage());
            return jSONObject;
        }
    }

    private static void c(String string, String string2) {
        ApmHelper.b(string, string2);
    }

    static /* synthetic */ String d() {
        return b;
    }

    private static void d(final String string) {
        final q q2 = com.bytedance.sdk.openadsdk.utils.b.a();
        if (q2 != null) {
            String string2 = ac.a(q2);
            if (TextUtils.isEmpty((CharSequence)string2)) {
                return;
            }
            c.a(System.currentTimeMillis(), q2, string2, "sdk_crash_info", new JSONObject(), null, new com.bytedance.sdk.openadsdk.b.b.a(){

                public void a(JSONObject jSONObject) throws JSONException {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("type", (Object)string);
                    jSONObject2.put("material", (Object)com.bytedance.sdk.component.utils.a.a(q2.ao()).toString());
                    jSONObject.put("ad_extra_data", (Object)jSONObject2.toString());
                }
            });
        }
    }

    static /* synthetic */ String e() {
        return ApmHelper.j();
    }

    static /* synthetic */ a g() {
        return f;
    }

    static /* synthetic */ b h() {
        return e;
    }

    private static Map<String, String> i() {
        HashMap hashMap = new HashMap();
        q q2 = com.bytedance.sdk.openadsdk.utils.b.a();
        if (q2 != null) {
            hashMap.put((Object)"adType", (Object)String.valueOf((int)q2.aT()));
            hashMap.put((Object)"aid", (Object)String.valueOf((long)q2.aU()));
            hashMap.put((Object)"cid", (Object)q2.Y());
            hashMap.put((Object)"reqId", (Object)q2.bc());
            hashMap.put((Object)"rit", (Object)q2.x("-1"));
            int n2 = q2.x();
            if (q2.u() != 2) {
                n2 = -1;
            }
            hashMap.put((Object)"render_type", (Object)String.valueOf((int)n2));
        }
        return hashMap;
    }

    public static void initApm(final Context context, final InitConfig initConfig) {
        aa.b((h)new h("init-apm"){

            /*
             * Exception decompiling
             */
            public void run() {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl153 : RETURN : trying to set 1 previously set to 0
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

        });
    }

    public static boolean isIsInit() {
        return a;
    }

    private static String j() {
        e e2 = o.d();
        if (e2 != null) {
            if (e2.l()) {
                return "support_mem_dynamic_1";
            }
            return "support_mem_dynamic_0";
        }
        return "release";
    }

    public static void reportCustomError(String string, String string2, Throwable throwable) {
        b b2 = e;
        if (b2 != null) {
            b2.a(string, string2, throwable);
            return;
        }
        f = new a(string, string2, throwable);
    }

    public static void reportPvFromBackGround() {
        if (c) {
            e e2 = o.d();
            ApmHelper.b(j.a((Context)o.a()), e2.I());
        }
    }

    private static class a {
        public final String a;
        public final String b;
        public final Throwable c;

        public a(String string, String string2, Throwable throwable) {
            this.a = string;
            this.b = string2;
            this.c = throwable;
        }
    }

    private static interface b {
        public void a(String var1, String var2, Throwable var3);
    }

}

