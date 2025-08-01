/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.com.bytedance.overseas.sdk.a.c
 *  com.com.bytedance.overseas.sdk.a.d
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.g;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.g.b;
import com.bytedance.sdk.openadsdk.g.c;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.com.bytedance.overseas.sdk.a.d;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class a
implements c {
    private final q a;
    private final b b;
    private final Map<String, com.com.bytedance.overseas.sdk.a.c> c = new HashMap();

    private a(b b2, q q2) {
        this.b = b2;
        this.a = q2;
    }

    /*
     * Exception decompiling
     */
    private q a(JSONObject var1, String var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl73.1 : ALOAD_0 : trying to set 1 previously set to 0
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

    public static a a(b b2, q q2) {
        return new a(b2, q2);
    }

    private com.com.bytedance.overseas.sdk.a.c a(Context context, q q2, JSONObject jSONObject, String string, boolean bl) {
        com.com.bytedance.overseas.sdk.a.c c2 = d.a((Context)context, (q)q2, (String)string);
        c2.a(true);
        return c2;
    }

    private void a(Context context, q q2, String string) {
        if (context != null) {
            if (q2 == null) {
                return;
            }
            d.a((Context)context, (q)q2, (String)string).d();
            if (context instanceof com.bytedance.sdk.openadsdk.core.video.c.b) {
                ((com.bytedance.sdk.openadsdk.core.video.c.b)context).r();
            }
        }
    }

    private void a(Context context, q q2, JSONObject jSONObject, int n2, boolean bl) {
        if (context != null && q2 != null && q2.aa() != null && jSONObject != null) {
            if (this.b == null) {
                return;
            }
            if ((com.com.bytedance.overseas.sdk.a.c)this.c.get((Object)q2.aa().a()) != null) {
                return;
            }
            String string = ac.b(n2);
            if (TextUtils.isEmpty((CharSequence)string)) {
                return;
            }
            com.com.bytedance.overseas.sdk.a.c c2 = this.a(context, q2, jSONObject, string, bl);
            this.c.put((Object)q2.aa().a(), (Object)c2);
        }
    }

    private void a(q q2, JSONObject jSONObject) {
        if (this.b != null && q2 != null) {
            if (q2.aa() == null) {
                return;
            }
            String string = q2.aa().a();
            if (this.c.containsKey((Object)string)) {
                this.c.remove((Object)string);
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("message", (Object)"success");
                    jSONObject2.put("status", (Object)"unsubscribed");
                    jSONObject2.put("appad", (Object)jSONObject);
                    this.b.a("app_ad_event", jSONObject2);
                    return;
                }
                catch (JSONException jSONException) {
                    l.e("JsAppAdDownloadManager", jSONException.getMessage());
                }
            }
        }
    }

    @Override
    public void a() {
    }

    @Override
    public void a(Context context, JSONObject jSONObject, String string) {
        this.a(context, this.a, string);
    }

    @Override
    public void a(Context context, JSONObject jSONObject, String string, int n2, boolean bl) {
        if (context != null) {
            if (jSONObject == null) {
                return;
            }
            JSONObject jSONObject2 = jSONObject.optJSONObject("data");
            if (jSONObject2 != null) {
                this.a(context, this.a(jSONObject2, string), jSONObject2, n2, bl);
            }
        }
    }

    @Override
    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObject2 = jSONObject.optJSONObject("data");
        if (jSONObject2 != null) {
            this.a(this.a(jSONObject2, null), jSONObject2);
        }
    }

    @Override
    public void b() {
    }

    @Override
    public void b(JSONObject jSONObject) {
    }

    @Override
    public void c() {
        this.c.clear();
    }
}

