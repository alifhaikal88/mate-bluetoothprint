/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.bytedance.sdk.openadsdk.b.a.d
 *  com.bytedance.sdk.openadsdk.multipro.d.d
 *  com.bytedance.sdk.openadsdk.utils.m
 *  com.bytedance.sdk.openadsdk.utils.r
 *  com.bytedance.sdk.openadsdk.utils.x
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package com.bytedance.sdk.openadsdk.api.init;

import android.content.Context;
import com.bytedance.sdk.component.adexpress.a.b.a;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.bytedance.sdk.openadsdk.core.c;
import com.bytedance.sdk.openadsdk.core.j;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.k.b;
import com.bytedance.sdk.openadsdk.multipro.d.d;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.m;
import com.bytedance.sdk.openadsdk.utils.r;
import com.bytedance.sdk.openadsdk.utils.x;
import java.util.ArrayList;
import java.util.List;

public class PAGInitHelper {
    public static final List<PAGSdk.PAGInitCallback> CALLBACK_LIST = new ArrayList();
    public static float animationScale = 1.0f;

    private static void a(Context context) {
        c.a(context).a("uuid", r.a());
    }

    /*
     * Exception decompiling
     */
    public static void initAnimationScale(Context var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl21 : RETURN : trying to set 0 previously set to 1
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

    public static void initMemoryData() {
        d.a((String)"ttopenadsdk", (String)"a", (int)0);
        d.a((String)"sp_global_file", (String)"a", (int)0);
        d.a((String)"sp_global_privacy", (String)"a", (int)0);
        d.a((String)"sp_global_app_id", (String)"a", (int)0);
        d.a((String)"sp_global_icon_id", (String)"a", (int)0);
        d.a((String)m.a(), (String)"a", (int)0);
        d.a((String)b.a, (String)"a", (int)0);
        d.a((String)"tpl_fetch_model", (String)"a", (int)0);
        d.a((String)"tt_sp", (String)"a", (int)0);
        d.a((String)"tt_sdk_event_net_ad", (String)"a", (int)0);
        d.a((String)"tt_sdk_event_net_state", (String)"a", (int)0);
        d.a((String)"tt_sdk_event_net_trail", (String)"a", (int)0);
        d.a((String)"tt_sdk_event_db_ad", (String)"a", (int)0);
        d.a((String)"tt_sdk_event_db_state", (String)"a", (int)0);
        d.a((String)"tt_sdk_event_db_trail", (String)"a", (int)0);
        o.d();
    }

    public static void maybeAsyncInitTask(Context context) {
        x.a();
        ad.a(context);
        PAGInitHelper.a(context);
        o.e().a();
        com.bytedance.sdk.openadsdk.core.e.c.a(j.a(context));
        com.bytedance.sdk.openadsdk.b.a.d.a(null);
        a.a();
        com.bytedance.sdk.openadsdk.core.video.b.a.a().b();
        PAGInitHelper.initAnimationScale(context);
    }
}

