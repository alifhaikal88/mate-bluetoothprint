/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.content.pm.ActivityInfo
 *  android.content.pm.PackageManager
 *  android.content.pm.ResolveInfo
 *  android.net.Uri
 *  android.text.TextUtils
 *  android.util.Log
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.same.b.c
 *  com.mbridge.msdk.foundation.same.b.e
 *  com.mbridge.msdk.foundation.same.report.m
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.foundation.tools.ao
 *  com.mbridge.msdk.foundation.webview.BrowserView
 *  com.mbridge.msdk.foundation.webview.BrowserView$a
 *  com.mbridge.msdk.out.Campaign
 *  com.mbridge.msdk.out.NativeListener
 *  com.mbridge.msdk.out.NativeListener$NativeTrackingListener
 *  com.mbridge.msdk.out.NativeListener$TrackingExListener
 *  com.safedk.android.analytics.brandsafety.BrandSafetyUtils
 *  com.safedk.android.utils.Logger
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 */
package com.mbridge.msdk.foundation.tools;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.entity.AabEntity;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.b.c;
import com.mbridge.msdk.foundation.same.b.e;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ao;
import com.mbridge.msdk.foundation.tools.i;
import com.mbridge.msdk.foundation.tools.t;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.foundation.webview.BrowserView;
import com.mbridge.msdk.out.BaseTrackingListener;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.NativeListener;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class ae
extends i {
    public static boolean a;
    public static char[] b;
    public static LinearLayout c;

    static {
        b = new char[]{'a', 'n', 'd', 'r', 'o', 'i', 'd', 'c', 'o', 'n', 't', 'e', 'n', 't', 'p', 'm', 'g', 'e', 't', 'C', 'o', 'n', 't', 'e', 'x', 't'};
    }

    public static String a(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return null;
        }
        File file = e.a((c)c.f);
        boolean bl = TextUtils.isEmpty((CharSequence)string);
        String string2 = "";
        if (!bl) {
            if (string.lastIndexOf("/") == -1) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string.hashCode());
                stringBuilder.append(string2);
                string2 = stringBuilder.toString();
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string.hashCode() + string.substring(1 + string.lastIndexOf("/")).hashCode());
                stringBuilder.append(string2);
                string2 = stringBuilder.toString();
            }
        }
        return new File(file, string2).getAbsolutePath();
    }

    public static void a(Context context, String string, CampaignEx campaignEx, com.mbridge.msdk.click.a a2, BaseTrackingListener baseTrackingListener) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"type", (Object)"4");
        try {
            BrowserView browserView = new BrowserView(b.d().g(), campaignEx);
            browserView.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(w.l(context), w.m(context)));
            com.mbridge.msdk.foundation.webview.a a3 = new com.mbridge.msdk.foundation.webview.a(context, campaignEx, a2, browserView, baseTrackingListener);
            browserView.setListener((BrowserView.a)a3);
            browserView.loadUrl(string);
            hashMap.put((Object)"result", (Object)"1");
        }
        catch (Exception exception) {
            aa.d((String)"SDKUtil", (String)exception.getMessage());
            hashMap.put((Object)"result", (Object)"2");
        }
        try {
            m.a().a("2000150", campaignEx, (Map)hashMap);
        }
        catch (Exception exception) {}
    }

    /*
     * Exception decompiling
     */
    public static void a(Context var0, String var1, CampaignEx var2, NativeListener.NativeTrackingListener var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl110 : FAKE_TRY : trying to set 1 previously set to 0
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

    public static void a(Context context, String string, BaseTrackingListener baseTrackingListener) {
        ae.a(context, string, baseTrackingListener, "");
    }

    /*
     * Exception decompiling
     */
    public static void a(Context var0, String var1, BaseTrackingListener var2, String var3) {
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

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static void a(Context var0, String var1_1, NativeListener.NativeTrackingListener var2_2) {
        var3_3 = new Intent("android.intent.action.VIEW", Uri.parse((String)var1_1));
        var3_3.addFlags(268435456);
        var6_4 = var0.getPackageManager().queryIntentActivities(var3_3, 0);
        var7_5 = var6_4.size();
        var8_6 = false;
        if (var7_5 > 0) {
            var8_6 = true;
        }
        if (!(var9_7 = var1_1.startsWith("market://"))) ** GOTO lbl34
        if (!var8_6) {
            var20_8 = var1_1.replace((CharSequence)"market://details?id=", (CharSequence)"");
            var21_9 = new StringBuilder();
            var21_9.append("https://play.google.com/store/apps/details?id=");
            var21_9.append(var20_8);
            ae.a(var0, var21_9.toString(), (BaseTrackingListener)var2_2);
            return;
        }
        var14_10 = var6_4.iterator();
        while (var14_10.hasNext()) {
            if (!((ResolveInfo)var14_10.next()).activityInfo.packageName.equals((Object)"com.android.vending")) continue;
            var3_3.setClassName("com.android.vending", "com.android.vending.AssetBrowserActivity");
            break;
        }
        try {
            ae.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(var0, var3_3);
            ae.a((BaseTrackingListener)var2_2);
            return;
        }
        catch (Exception v0) {
            try {
                var15_11 = var1_1.replace((CharSequence)"market://details?id=", (CharSequence)"");
                var16_12 = new StringBuilder();
                var16_12.append("https://play.google.com/store/apps/details?id=");
                var16_12.append(var15_11);
                ae.a(var0, var16_12.toString(), (BaseTrackingListener)var2_2);
                return;
lbl34: // 1 sources:
                if (var1_1.startsWith("https://play.google.com/") == false) return;
                var10_13 = var1_1.replace((CharSequence)"https://play.google.com/store/apps/details?id=", (CharSequence)"");
                var11_14 = new StringBuilder();
                var11_14.append("market://details?id=");
                var11_14.append(var10_13);
                ae.a(var0, var11_14.toString(), var2_2);
                return;
            }
            catch (Exception var4_15) {
                aa.d((String)"SDKUtil", (String)var4_15.getMessage());
            }
        }
    }

    public static void a(BaseTrackingListener baseTrackingListener) {
        if (baseTrackingListener instanceof NativeListener.TrackingExListener) {
            ((NativeListener.TrackingExListener)baseTrackingListener).onLeaveApp();
        }
    }

    public static void a(Campaign campaign, ViewGroup viewGroup) {
        ae.a(campaign, viewGroup, 0, 0);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Campaign campaign, ViewGroup viewGroup, int n2, int n3) {
        CampaignEx campaignEx;
        if (campaign != null && (campaignEx = (CampaignEx)campaign).getLinkType() == 8 && campaignEx.getAabEntity() != null) {
            if (campaignEx.getAabEntity().getHlp() != 1) {
                return;
            }
            if (viewGroup == null) {
                aa.c((String)"SDKUtil", (String)"show linkType==8 loading view failed. viewGroup is null");
                return;
            }
            try {
                if (c == null) {
                    Context context = b.d().g();
                    boolean bl = context instanceof Activity;
                    c = bl ? (LinearLayout)LayoutInflater.from((Context)context.getApplicationContext()).inflate(t.a(context.getApplicationContext(), "mbridge_cm_loading_layout", "layout"), null) : (LinearLayout)LayoutInflater.from((Context)context).inflate(t.a(context, "mbridge_cm_loading_layout", "layout"), null);
                }
                int n4 = Math.min((int)viewGroup.getWidth(), (int)viewGroup.getHeight());
                int n5 = Math.min((int)Math.max((int)(n4 / 4), (int)70), (int)n4);
                if (viewGroup instanceof FrameLayout) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(n5, n5);
                    layoutParams.gravity = 17;
                    ao.a((View)c);
                    viewGroup.addView((View)c, (ViewGroup.LayoutParams)layoutParams);
                    return;
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(n5, n5);
                if (n3 == 0 && n2 == 0) {
                    layoutParams.addRule(13);
                } else {
                    layoutParams.leftMargin = n3;
                    layoutParams.topMargin = n2;
                }
                ao.a((View)c);
                viewGroup.addView((View)c, (ViewGroup.LayoutParams)layoutParams);
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public static void b(Campaign campaign, ViewGroup viewGroup) {
        CampaignEx campaignEx;
        if (campaign != null && (campaignEx = (CampaignEx)campaign).getLinkType() == 8 && campaignEx.getAabEntity() != null) {
            LinearLayout linearLayout;
            block6 : {
                if (campaignEx.getAabEntity().getHlp() != 1) {
                    return;
                }
                if (viewGroup == null) {
                    aa.c((String)"SDKUtil", (String)"hide linkType==8 loading view failed. viewGroup is null");
                    return;
                }
                linearLayout = c;
                if (linearLayout != null) break block6;
                return;
            }
            try {
                viewGroup.removeView((View)linearLayout);
                return;
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context context, Intent intent) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick((Intent)intent, (String)"com.mintegral.msdk");
        context.startActivity(intent);
    }

    public static final class a {
        private static Intent a(Context context) {
            return new Intent("android.intent.action.VIEW", Uri.parse((String)"market://details?id=com.package.name"));
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public static boolean a(Context context, String string, NativeListener.NativeTrackingListener nativeTrackingListener) {
            List<ResolveInfo> list;
            block6 : {
                block7 : {
                    try {
                        list = a.b(context);
                        if (list == null) {
                            return false;
                        }
                        if (list.size() <= 0) {
                            return false;
                        }
                        if (a.b(string)) break block6;
                        if (!a.c(string)) break block7;
                        String string2 = string.substring(string.indexOf("details?id="));
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("market://");
                        stringBuilder.append(string2);
                        string = stringBuilder.toString();
                        break block6;
                    }
                    catch (Throwable throwable) {
                        aa.d((String)"SDKUtil", (String)Log.getStackTraceString((Throwable)throwable));
                        return false;
                    }
                }
                string = null;
            }
            if (TextUtils.isEmpty((CharSequence)string)) {
                return false;
            }
            Intent intent = a.a(context);
            intent.setData(Uri.parse((String)string));
            intent.addFlags(268435456);
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                if (!((ResolveInfo)iterator.next()).activityInfo.packageName.equals((Object)"com.android.vending")) continue;
                intent.setPackage("com.android.vending");
                break;
            }
            a.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
            ae.a((BaseTrackingListener)nativeTrackingListener);
            return true;
        }

        public static boolean a(String string) {
            return a.b(string) || a.c(string);
            {
            }
        }

        private static List<ResolveInfo> b(Context context) {
            try {
                List list = context.getPackageManager().queryIntentActivities(a.a(context), 0);
                return list;
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return null;
            }
        }

        public static boolean b(String string) {
            try {
                if (!TextUtils.isEmpty((CharSequence)string)) {
                    boolean bl = Uri.parse((String)string).getScheme().equals((Object)"market");
                    return bl;
                }
            }
            catch (Throwable throwable) {
                aa.d((String)"SDKUtil", (String)Log.getStackTraceString((Throwable)throwable));
            }
            return false;
        }

        private static boolean c(String string) {
            block5 : {
                boolean bl;
                block6 : {
                    if (TextUtils.isEmpty((CharSequence)string)) break block5;
                    Uri uri = Uri.parse((String)string);
                    bl = false;
                    if (uri == null) break block6;
                    boolean bl2 = TextUtils.isEmpty((CharSequence)uri.getHost());
                    bl = false;
                    if (bl2) break block6;
                    try {
                        if (!uri.getHost().equals((Object)"play.google.com")) {
                            boolean bl3 = uri.getHost().equals((Object)"market.android.com");
                            bl = false;
                            if (!bl3) break block6;
                        }
                        bl = true;
                    }
                    catch (Throwable throwable) {
                        aa.d((String)"SDKUtil", (String)Log.getStackTraceString((Throwable)throwable));
                    }
                }
                return bl;
            }
            return false;
        }

        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context context, Intent intent) {
            Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (intent == null) {
                return;
            }
            BrandSafetyUtils.detectAdClick((Intent)intent, (String)"com.mintegral.msdk");
            context.startActivity(intent);
        }
    }

}

