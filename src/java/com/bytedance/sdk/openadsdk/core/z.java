/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.net.Uri
 *  android.text.TextUtils
 *  com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity
 *  com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity
 *  com.bytedance.sdk.openadsdk.api.PangleAd
 *  com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.a
 *  com.bytedance.sdk.openadsdk.core.bannerexpress.c
 *  com.bytedance.sdk.openadsdk.multipro.b
 *  com.com.bytedance.overseas.sdk.a.b
 *  com.com.bytedance.overseas.sdk.a.c
 *  com.safedk.android.analytics.brandsafety.BrandSafetyUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.b;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.bannerexpress.c;
import com.bytedance.sdk.openadsdk.core.g.a;
import com.bytedance.sdk.openadsdk.core.model.j;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.s;
import com.bytedance.sdk.openadsdk.multipro.b;
import com.bytedance.sdk.openadsdk.multipro.b.a;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public class z {
    private static boolean a;

    private static Intent a(Context context, String string, q q2, int n2, PAGNativeAd pAGNativeAd, PangleAd pangleAd, String string2, boolean bl) {
        return z.a(context, string, q2, n2, pAGNativeAd, pangleAd, string2, bl, false);
    }

    private static Intent a(Context context, String string, q q2, int n2, PAGNativeAd pAGNativeAd, PangleAd pangleAd, String string2, boolean bl, boolean bl2) {
        Intent intent;
        if (!bl2 && t.b(q2) && (pAGNativeAd != null || pangleAd != null)) {
            intent = new Intent(context, TTPlayableLandingPageActivity.class);
            intent.putExtra("ad_pending_download", z.a(q2, bl));
            String string3 = t.e(q2);
            if (!TextUtils.isEmpty((CharSequence)string3)) {
                if (string3.contains((CharSequence)"?")) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string3);
                    stringBuilder.append("&orientation=portrait");
                    string = stringBuilder.toString();
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string3);
                    stringBuilder.append("?orientation=portrait");
                    string = stringBuilder.toString();
                }
            }
        } else {
            intent = !bl2 && q2.M() == 3 && (q2.o() == 2 || q2.o() == 1 && a) && !q2.bn() ? new Intent(context, TTVideoLandingPageLink2Activity.class) : new Intent(context, TTLandingPageActivity.class);
        }
        intent.putExtra("url", string);
        intent.putExtra("gecko_id", q2.af());
        intent.putExtra("web_title", q2.V());
        intent.putExtra("sdk_version", 5509);
        intent.putExtra("adid", q2.Y());
        intent.putExtra("log_extra", q2.ac());
        String string4 = q2.N() == null ? null : q2.N().a();
        intent.putExtra("icon_url", string4);
        intent.putExtra("event_tag", string2);
        intent.putExtra("source", n2);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        if (b.c()) {
            intent.putExtra("multi_process_materialmeta", q2.ao().toString());
        } else {
            s.a().f();
            s.a().a(q2);
        }
        if (q2.ad() == 5 || q2.ad() == 15 || q2.ad() == 50) {
            com.bytedance.sdk.openadsdk.multipro.b.a a2 = null;
            if (pAGNativeAd != null) {
                if (pAGNativeAd instanceof a.a) {
                    a2 = ((a.a)((Object)pAGNativeAd)).g();
                } else {
                    boolean bl3 = pAGNativeAd instanceof com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.a;
                    a2 = null;
                    if (bl3) {
                        a2 = ((com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.a)pAGNativeAd).b();
                    }
                }
                if (a2 != null) {
                    intent.putExtra("multi_process_data", a2.a().toString());
                }
            }
            if (pangleAd instanceof c && (a2 = ((c)pangleAd).c()) != null) {
                intent.putExtra("multi_process_data", a2.a().toString());
            }
            if (a2 != null) {
                intent.putExtra("video_is_auto_play", a2.d);
                if (l.d()) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("videoDataModel=");
                    stringBuilder.append(a2.a().toString());
                    l.c("videoDataModel", stringBuilder.toString());
                }
            }
        }
        return intent;
    }

    private static String a(q q2) {
        if (q2.at() && q2.au() != null) {
            return q2.au().i();
        }
        return q2.P();
    }

    public static void a(boolean bl) {
        a = bl;
    }

    public static boolean a(Context context, q q2, int n2, PAGNativeAd pAGNativeAd, PangleAd pangleAd, String string, com.com.bytedance.overseas.sdk.a.c c2, boolean bl, int n3) {
        if (context != null && q2 != null && n2 != -1) {
            String string2;
            j j2 = q2.ab();
            HashMap hashMap = new HashMap();
            if (q2.be() == 0) {
                boolean bl2 = n3 >= 11;
                hashMap.put((Object)"dpl_probability_jump", (Object)bl2);
            }
            if (n3 != 0 && q2.at()) {
                hashMap.put((Object)"dsp_click_type", (Object)n3);
            }
            if (j2 != null && !TextUtils.isEmpty((CharSequence)j2.a())) {
                if (z.a(context, q2, n2, string, bl, (Map<String, Object>)hashMap)) {
                    com.bytedance.sdk.openadsdk.b.c.a(q2, string, 0, 2, false);
                    return true;
                }
                if (j2.c() == 2 && q2.ad() != 5 && q2.ad() != 15) {
                    string2 = null;
                    if (c2 != null) {
                        if (!c2.a()) {
                            if (c2.e()) {
                                com.bytedance.sdk.openadsdk.b.c.a(q2, string, "open_fallback_url", (Map<String, Object>)hashMap);
                                com.bytedance.sdk.openadsdk.b.c.a(q2, string, 0, 3, false);
                                return true;
                            }
                            com.bytedance.sdk.openadsdk.b.c.a(q2, string, "open_fallback_url", (Map<String, Object>)hashMap);
                            com.bytedance.sdk.openadsdk.b.c.a(q2, string, 0, 3, false);
                            return false;
                        }
                        com.bytedance.sdk.openadsdk.b.c.a(q2, string, "open_fallback_url", (Map<String, Object>)hashMap);
                        com.bytedance.sdk.openadsdk.b.c.a(q2, string, 0, 3, false);
                        return true;
                    }
                } else {
                    string2 = j2.c() == 1 && !TextUtils.isEmpty((CharSequence)j2.b()) ? j2.b() : z.a(q2);
                }
                com.bytedance.sdk.openadsdk.b.c.a(q2, string, "open_fallback_url", (Map<String, Object>)hashMap);
            } else {
                string2 = z.a(q2);
            }
            if (q2.be() == 0 && !TextUtils.isEmpty((CharSequence)string2) && string2.contains((CharSequence)"play.google.com/store")) {
                String string3 = string2.substring(4 + string2.indexOf("?id="));
                com.bytedance.sdk.openadsdk.b.c.a(q2, string, 0, 4, false);
                return com.com.bytedance.overseas.sdk.a.b.a((Context)context, (String)string2, (String)string3, (String)string, (q)q2);
            }
            return z.a(context, q2, n2, pAGNativeAd, pangleAd, string, bl, string2);
        }
        com.bytedance.sdk.openadsdk.b.c.a(q2, string, 0, 1, false);
        return false;
    }

    public static boolean a(Context context, final q q2, int n2, PAGNativeAd pAGNativeAd, PangleAd pangleAd, final String string, boolean bl, String string2) {
        block6 : {
            block5 : {
                if (TextUtils.isEmpty((CharSequence)string2) && !t.b(q2)) {
                    com.bytedance.sdk.openadsdk.b.c.a(q2, string, 0, 5, false);
                    return false;
                }
                if (q2.M() != 2) break block5;
                if (!com.bytedance.sdk.component.utils.o.a(string2)) {
                    com.bytedance.sdk.openadsdk.b.c.a(q2, string, 0, 5, false);
                    return false;
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                try {
                    intent.setData(Uri.parse((String)string2));
                }
                catch (Exception exception) {
                    com.bytedance.sdk.openadsdk.b.c.a(q2, string, 0, 6, false, exception.toString());
                    return false;
                }
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                com.bytedance.sdk.component.utils.b.a(context, intent, new b.a(ac.b(o.a(), intent)){
                    final /* synthetic */ int c;
                    {
                        this.c = n2;
                    }

                    @Override
                    public void a() {
                        com.bytedance.sdk.openadsdk.b.c.a(q2, string, this.c, 0, true);
                    }

                    @Override
                    public void a(Throwable throwable) {
                        com.bytedance.sdk.openadsdk.b.c.a(q2, string, this.c, 6, false, throwable.toString());
                    }
                });
                break block6;
            }
            com.bytedance.sdk.component.utils.b.a(context, z.a(context, string2, q2, n2, pAGNativeAd, pangleAd, string, bl), null);
            a = false;
        }
        return true;
    }

    /*
     * Exception decompiling
     */
    public static boolean a(Context var0, q var1, int var2, String var3, boolean var4, Map<String, Object> var5) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl189.1 : ALOAD_1 : trying to set 1 previously set to 0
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

    public static boolean a(Context context, String string, q q2, int n2, String string2, boolean bl) {
        try {
            z.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, z.a(context, string, q2, n2, null, null, string2, bl));
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static boolean a(q q2, boolean bl) {
        if (!bl) {
            return false;
        }
        if (q2 != null) {
            if (q2.M() != 4) {
                return false;
            }
            return t.b(q2);
        }
        return false;
    }

    public static boolean b(Context context, String string, q q2, int n2, String string2, boolean bl) {
        try {
            z.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, z.a(context, string, q2, n2, null, null, string2, bl, true));
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context context, Intent intent) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick((Intent)intent, (String)"com.bytedance.sdk.openadsdk");
        context.startActivity(intent);
    }

}

