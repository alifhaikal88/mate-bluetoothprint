/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.net.Uri
 *  android.text.TextUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONObject
 */
package com.com.bytedance.overseas.sdk.a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.b.l;
import com.bytedance.sdk.openadsdk.core.d;
import com.bytedance.sdk.openadsdk.core.model.c;
import com.bytedance.sdk.openadsdk.core.model.j;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.com.bytedance.overseas.sdk.a.b;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class a
extends b {
    public a(Context context, q q2, String string) {
        super(context, q2, string);
    }

    private static void a(q q2, Map<String, Object> map) {
        if (map == null) {
            return;
        }
        if (q2 != null && q2.be() == 0) {
            boolean bl = q2 != null && !q2.c();
            map.put((Object)"auto_click", (Object)bl);
        }
        map.put((Object)"can_query_install", (Object)0);
    }

    /*
     * Exception decompiling
     */
    public static boolean a(q var0, String var1, Context var2, String var3, Map<String, Object> var4) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl50.1 : ICONST_0 : trying to set 1 previously set to 0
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(String string, Context context, String string2, q q2, Map<String, Object> hashMap) {
        JSONObject jSONObject;
        Intent intent;
        block12 : {
            block10 : {
                intent = null;
                if (TextUtils.isEmpty((CharSequence)string)) break block10;
                Uri uri = Uri.parse((String)string);
                Intent intent2 = new Intent("android.intent.action.VIEW");
                try {
                    intent2.setData(uri);
                    if (!(context instanceof Activity)) {
                        intent2.addFlags(268435456);
                    }
                    if (hashMap == null) {
                        hashMap = new HashMap();
                    }
                    a.a(q2, (Map<String, Object>)hashMap);
                    hashMap.put((Object)"url", (Object)string);
                    com.bytedance.sdk.openadsdk.b.c.a(q2, string2, "open_url_app", (Map<String, Object>)hashMap);
                    a.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent2);
                    l.a().a((Map<String, Object>)hashMap).a(q2, string2);
                    com.bytedance.sdk.openadsdk.b.c.a("dp_start_act_success", q2, string2, (Map<String, Object>)hashMap);
                    return true;
                }
                catch (Throwable throwable) {
                    intent = intent2;
                }
                break block12;
            }
            try {
                d.a(q2, string2, -2, null);
                return false;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        jSONObject = new JSONObject();
        try {
            void var6_10;
            jSONObject.put("exception", (Object)var6_10.getMessage());
            if (intent != null) {
                jSONObject.put("intent", (Object)intent.toString());
            }
            jSONObject.put("can_query_install", 0);
        }
        catch (Exception exception) {}
        d.a(q2, string2, -4, jSONObject);
        return false;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context context, Intent intent) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        context.startActivity(intent);
    }

    @Override
    public boolean a() {
        if (this.a == null) {
            return false;
        }
        q q2 = this.b;
        HashMap hashMap = null;
        if (q2 != null) {
            int n2 = this.b.be();
            hashMap = null;
            if (n2 == 0) {
                hashMap = new HashMap();
                int n3 = this.g;
                boolean bl = false;
                if (n3 >= 11) {
                    bl = true;
                }
                hashMap.put((Object)"dpl_probability_jump", (Object)bl);
            }
        }
        return a.a(this.b, this.a.c(), this.c(), this.c, hashMap);
    }

    @Override
    public boolean b() {
        d.a(this.b, this.c, 1, null);
        if (this.b.ab() != null) {
            HashMap hashMap = new HashMap();
            if (this.b != null && this.b.be() == 0) {
                boolean bl = this.g >= 11;
                hashMap.put((Object)"dpl_probability_jump", (Object)bl);
            }
            if (a.a(this.b.ab().a(), this.c(), this.c, this.b, (Map<String, Object>)hashMap)) {
                return true;
            }
            if (!this.d || this.f.get()) {
                this.d = true;
                a.a(this.b, (Map<String, Object>)hashMap);
                com.bytedance.sdk.openadsdk.b.c.a(this.b, this.c, "open_fallback_url", (Map<String, Object>)hashMap);
                return false;
            }
        } else {
            d.a(this.b, this.c, -1, null);
        }
        return false;
    }
}

