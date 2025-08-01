/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.component.d;

import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.v;
import com.bytedance.sdk.openadsdk.j.b;
import com.bytedance.sdk.openadsdk.utils.ab;
import org.json.JSONException;
import org.json.JSONObject;

public class a {
    public static void a(final int n2, final int n3) {
        b.a("openad_load_ad_timeout", false, new com.bytedance.sdk.openadsdk.j.a(){

            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("timeout_type", n2);
                jSONObject.put("user_timeout_time", n3);
                return com.bytedance.sdk.openadsdk.j.a.b.b().a("openad_load_ad_timeout").b(jSONObject.toString());
            }
        });
    }

    public static void a(q q2) {
        c.b(q2, "cache_expire", null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(q q2, int n2, int n3, float f2) {
        JSONObject jSONObject = new JSONObject();
        try {
            a.a(jSONObject, q2);
            String string2 = q.c(q2) ? "video_normal_ad" : "image_normal_ad";
            jSONObject.put("openad_creative_type", (Object)string2);
            jSONObject.put("skip_time", n2);
            jSONObject.put("skip_show_time", n3);
            jSONObject.put("total_time", (double)f2);
        }
        catch (JSONException jSONException) {
            l.c("TTAppOpenAdReport", "reportSkip json error", jSONException);
        }
        c.a(q2, "skip", (long)n2, jSONObject);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(q q2, int n2, v v2) {
        JSONObject jSONObject = new JSONObject();
        long l2 = 0L;
        try {
            String string2 = q.c(q2) ? "video_normal_ad" : "image_normal_ad";
            jSONObject.put("openad_creative_type", (Object)string2);
            jSONObject.put("open_ad_cache_type", n2);
            if (v2 != null) {
                v2.b(ab.a());
                a.a(jSONObject, q2);
                jSONObject.put("client_start_time", v2.b());
                jSONObject.put("sever_time", v2.d());
                jSONObject.put("network_time", v2.c());
                jSONObject.put("client_end_time", v2.e());
                jSONObject.put("download_resource_duration", v2.g());
                jSONObject.put("resource_source", v2.h());
                int n3 = v2.a ? 1 : 0;
                jSONObject.put("is_bidding", n3);
                if (v2.a) {
                    jSONObject.put("load_wait_time", v2.b);
                }
                l2 = v2.f();
            }
        }
        catch (JSONException jSONException) {
            l.c("TTAppOpenAdReport", "reportLoadNetDuration json error", jSONException);
        }
        c.a(q2, "load_net_duration", l2, jSONObject);
    }

    /*
     * Exception decompiling
     */
    public static void a(q var0, long var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl23 : ALOAD_0 : trying to set 1 previously set to 0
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static void a(q var0, long var1_1, float var3_2, boolean var4_3) {
        block4 : {
            var5_4 = new JSONObject();
            a.a(var5_4, var0);
            var7_5 = q.c(var0) != false ? "video_normal_ad" : "image_normal_ad";
            var5_4.put("openad_creative_type", (Object)var7_5);
            if (!var4_3) ** GOTO lbl18
            var10_6 = var3_2;
            var5_4.put("video_duration", var10_6);
            var13_7 = var1_1;
            Double.isNaN((double)var13_7);
            var16_8 = var13_7 * 1.0 / 10.0;
            Double.isNaN((double)var10_6);
            var19_9 = (int)(var16_8 / var10_6);
            try {
                var5_4.put("video_percent", var19_9);
                break block4;
lbl18: // 1 sources:
                var5_4.put("image_duration", (double)var3_2);
            }
            catch (JSONException var6_10) {
                l.c("TTAppOpenAdReport", "reportDestroy json error", var6_10);
            }
        }
        c.b(var0, "destroy", var5_4);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(q q2, long l2, boolean bl) {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        int n2 = bl ? 1 : 2;
        try {
            jSONObject.put("order", n2);
        }
        catch (JSONException jSONException) {}
        c.a(q2, "download_image_duration", l2, jSONObject);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void a(JSONObject jSONObject, q q2) {
        int n2;
        block4 : {
            block3 : {
                if (q2 != null) {
                    try {
                        if (!q2.br()) break block3;
                        n2 = 1;
                        break block4;
                    }
                    catch (JSONException jSONException) {
                        l.e("TTAppOpenAdReport", jSONException.getMessage());
                        return;
                    }
                }
            }
            n2 = 0;
        }
        jSONObject.put("is_icon_only", n2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(q q2) {
        JSONObject jSONObject = new JSONObject();
        try {
            String string2 = q.c(q2) ? "video_normal_ad" : "image_normal_ad";
            jSONObject.put("openad_creative_type", (Object)string2);
        }
        catch (JSONException jSONException) {
            l.c("TTAppOpenAdReport", "reportCacheLoss json error", jSONException);
        }
        c.b(q2, "cache_loss", jSONObject);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(q q2, long l2, boolean bl) {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        try {
            jSONObject.put("size", q2.K().e());
            jSONObject.put("video_duration", q2.K().f());
            int n2 = bl ? 1 : 2;
            jSONObject.put("order", n2);
        }
        catch (JSONException jSONException) {}
        c.a(q2, "download_video_duration", l2, jSONObject);
    }

}

