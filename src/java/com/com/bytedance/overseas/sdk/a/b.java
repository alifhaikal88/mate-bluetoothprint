/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.ComponentName
 *  android.content.Context
 *  android.content.Intent
 *  android.content.pm.PackageManager
 *  android.net.Uri
 *  android.text.TextUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONObject
 */
package com.com.bytedance.overseas.sdk.a;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.b.l;
import com.bytedance.sdk.openadsdk.core.d;
import com.bytedance.sdk.openadsdk.core.model.j;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.z;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.com.bytedance.overseas.sdk.a.c;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class b
implements c {
    protected static Boolean e;
    protected com.bytedance.sdk.openadsdk.core.model.c a;
    protected q b;
    protected String c;
    protected boolean d = false;
    protected final AtomicBoolean f = new AtomicBoolean(false);
    protected int g;
    private final WeakReference<Context> h;
    private boolean i = false;

    public b(Context context, q q2, String string) {
        this.h = new WeakReference((Object)context);
        this.b = q2;
        this.a = q2.aa();
        this.c = string;
        Object[] arrobject = new Object[2];
        arrobject[0] = string;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("====tag===");
        stringBuilder.append(string);
        arrobject[1] = stringBuilder.toString();
        com.bytedance.sdk.component.utils.l.b("GPDownLoader", arrobject);
        if (o.a() == null) {
            o.a(context);
        }
    }

    /*
     * Exception decompiling
     */
    public static void a(Context var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl36 : ICONST_0 : trying to set 1 previously set to 0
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

    private void a(Map<String, Object> map) {
        q q2;
        q q3 = this.b;
        if (q3 != null && q3.be() == 0) {
            q q4 = this.b;
            boolean bl = q4 != null && !q4.c();
            map.put((Object)"auto_click", (Object)bl);
        }
        if ((q2 = this.b) != null && q2.be() == 0) {
            int n2 = this.g;
            boolean bl = false;
            if (n2 >= 11) {
                bl = true;
            }
            map.put((Object)"dpl_probability_jump", (Object)bl);
        }
        map.put((Object)"can_query_install", (Object)1);
    }

    /*
     * Exception decompiling
     */
    public static boolean a(Context var0, String var1, String var2, String var3, q var4) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl215 : ICONST_0 : trying to set 1 previously set to 0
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

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context context, Intent intent) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        context.startActivity(intent);
    }

    @Override
    public void a(int n2) {
        this.g = n2;
    }

    @Override
    public void a(boolean bl) {
        this.i = bl;
    }

    @Override
    public boolean a() {
        if (this.a == null) {
            return false;
        }
        q q2 = this.b;
        if (q2 != null && q2.ap() == 0) {
            return false;
        }
        String string = this.a.c();
        if (!TextUtils.isEmpty((CharSequence)string) && ac.b(this.c(), string)) {
            Intent intent = ac.a(this.c(), string);
            if (intent == null) {
                return false;
            }
            intent.putExtra("START_ONLY_FOR_ANDROID", true);
            try {
                b.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.c(), intent);
                HashMap hashMap = new HashMap();
                this.a((Map<String, Object>)hashMap);
                com.bytedance.sdk.openadsdk.b.c.a(this.b, this.c, "click_open", (Map<String, Object>)hashMap);
                return true;
            }
            catch (Throwable throwable) {
                com.bytedance.sdk.component.utils.l.e("GPDownLoader", throwable.getMessage());
            }
        }
        return false;
    }

    public boolean a(Context context, String string, String string2) {
        return b.a(context, string, string2, this.c, this.b);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b() {
        d.a(this.b, this.c, 1, null);
        if (this.b.ab() == null) {
            d.a(this.b, this.c, -1, null);
            return false;
        }
        String string = this.b.ab().a();
        if (!TextUtils.isEmpty((CharSequence)string)) {
            Uri uri = Uri.parse((String)string);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            ac.b b2 = ac.a(this.c(), intent);
            if (b2.b > 0) {
                if (!(this.c() instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                try {
                    HashMap hashMap = new HashMap();
                    this.a((Map<String, Object>)hashMap);
                    ComponentName componentName = intent.resolveActivity(this.c().getPackageManager());
                    if (componentName != null) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(componentName.getPackageName());
                        stringBuilder.append("/");
                        stringBuilder.append(componentName.getClassName());
                        hashMap.put((Object)"resolved_activity", (Object)stringBuilder.toString());
                    }
                    hashMap.put((Object)"matched_count", (Object)b2.b);
                    hashMap.put((Object)"url", (Object)string);
                    if (b2.a != null) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(b2.a.getPackageName());
                        stringBuilder.append("/");
                        stringBuilder.append(b2.a.getClassName());
                        hashMap.put((Object)"target_component", (Object)stringBuilder.toString());
                        intent.setComponent(b2.a);
                    }
                    com.bytedance.sdk.openadsdk.b.c.a(this.b, this.c, "open_url_app", (Map<String, Object>)hashMap);
                    b.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.c(), intent);
                    l.a().a((Map<String, Object>)hashMap).a(this.b, this.c);
                    com.bytedance.sdk.openadsdk.b.c.a("dp_start_act_success", this.b, this.c, (Map<String, Object>)hashMap);
                    return true;
                }
                catch (Throwable throwable) {
                    JSONObject jSONObject;
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("exception", (Object)throwable.getMessage());
                        jSONObject.put("intent", (Object)intent.toString());
                        jSONObject.put("can_query_install", 1);
                    }
                    catch (Exception exception) {}
                    d.a(this.b, this.c, -4, jSONObject);
                }
            } else {
                JSONObject jSONObject;
                jSONObject = new JSONObject();
                try {
                    jSONObject.put("intent", (Object)intent.toString());
                    jSONObject.put("can_query_install", 1);
                }
                catch (Exception exception) {}
                d.a(this.b, this.c, -3, jSONObject);
            }
        } else {
            q q2 = this.b;
            d.a(q2, this.c, -2, q2.ab().d());
        }
        if (this.d) {
            if (!this.f.get()) return false;
        }
        this.d = true;
        HashMap hashMap = new HashMap();
        this.a((Map<String, Object>)hashMap);
        com.bytedance.sdk.openadsdk.b.c.a(this.b, this.c, "open_fallback_url", (Map<String, Object>)hashMap);
        return false;
    }

    protected Context c() {
        WeakReference<Context> weakReference = this.h;
        if (weakReference != null && weakReference.get() != null) {
            return (Context)this.h.get();
        }
        return o.a();
    }

    @Override
    public void d() {
        if (this.c() == null) {
            return;
        }
        if (this.b()) {
            this.f.set(true);
            this.b.c(true);
            return;
        }
        if (this.a()) {
            this.b.c(true);
            return;
        }
        if (this.e()) {
            this.b.c(true);
            return;
        }
        if (this.b.aa() == null && this.b.P() != null) {
            z.a(this.c(), this.b.P(), this.b, ac.a(this.c), this.c, true);
            this.b.c(true);
        }
    }

    @Override
    public boolean e() {
        this.f.set(true);
        return this.a != null && this.a(this.c(), this.a.a(), this.a.c());
    }
}

