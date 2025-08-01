/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.ComponentName
 *  android.content.Context
 *  android.content.Intent
 *  android.content.pm.ActivityInfo
 *  android.content.pm.PackageManager
 *  android.content.pm.ResolveInfo
 *  android.net.Uri
 *  android.os.Bundle
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.Message
 *  android.text.TextUtils
 *  android.view.ContextThemeWrapper
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.c$a
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.foundation.same.f.b
 *  com.mbridge.msdk.foundation.same.report.p
 *  com.safedk.android.analytics.brandsafety.BrandSafetyUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.ClassNotFoundException
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.reflect.Method
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 */
package com.mbridge.msdk.click;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.c;
import com.mbridge.msdk.c.d;
import com.mbridge.msdk.foundation.same.report.p;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.u;
import com.mbridge.msdk.foundation.tools.w;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class b {
    static Handler a = new Handler(Looper.getMainLooper()){

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public final void handleMessage(Message message) {
            String string;
            int n2;
            String string2;
            int n3;
            String string3;
            block4 : {
                block3 : {
                    block2 : {
                        super.handleMessage(message);
                        try {
                            if (message.what != 1000) break block2;
                            n3 = message.arg1;
                            n2 = message.arg2;
                            Bundle bundle = message.getData();
                            if (bundle == null) break block3;
                            String string4 = bundle.getString("rid");
                            String string5 = bundle.getString("cid_n");
                            string3 = bundle.getString("cid");
                            string2 = string4;
                            string = string5;
                            break block4;
                        }
                        catch (Throwable throwable) {
                            if (!MBridgeConstans.DEBUG) break block2;
                            throwable.printStackTrace();
                        }
                    }
                    return;
                }
                string3 = string = (string2 = "");
            }
            new p(com.mbridge.msdk.foundation.controller.b.d().g()).a(n3, n2, string2, string, string3);
        }
    };

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static String a(String string, String string2, String string3) {
        String string4;
        block7 : {
            if (!TextUtils.isEmpty((CharSequence)string)) break block7;
            return string;
        }
        String string5 = Uri.parse((String)string).getHost();
        c c2 = d.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
        if (c2 == null) return string;
        Map map = c2.am();
        if (map == null) return string;
        if (TextUtils.isEmpty((CharSequence)string5)) return string;
        Iterator iterator = map.entrySet().iterator();
        do {
            if (!iterator.hasNext()) return string;
        } while (TextUtils.isEmpty((CharSequence)(string4 = (String)((Map.Entry)iterator.next()).getKey())) || !string5.contains((CharSequence)string4));
        c.a a2 = (c.a)map.get((Object)string4);
        if (a2 == null) return string;
        try {
            string = b.a(string, (List<String>)a2.d(), String.valueOf((float)w.m(com.mbridge.msdk.foundation.controller.b.d().g())));
            string = b.a(string, (List<String>)a2.c(), String.valueOf((float)w.l(com.mbridge.msdk.foundation.controller.b.d().g())));
            string = b.a(string, (List<String>)a2.a(), string2);
            return b.a(string, (List<String>)a2.b(), string3);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return string;
    }

    private static String a(String string, List<String> list, String string2) {
        if (list != null) {
            for (String string3 : list) {
                if (TextUtils.isEmpty((CharSequence)string3)) continue;
                string = string.replaceAll(string3, string2);
            }
        }
        return string;
    }

    public static void a(final Context context, int n2, final String string) {
        if (n2 == 0) {
            return;
        }
        try {
            com.mbridge.msdk.foundation.same.f.b.a().execute(new Runnable(){

                /*
                 * Enabled aggressive block sorting
                 * Enabled unnecessary exception pruning
                 * Enabled aggressive exception aggregation
                 */
                public final void run() {
                    try {
                        Method method = Class.forName((String)"com.mbridge.msdk.foundation.tools.r").getMethod("mia", new Class[]{Context.class, String.class});
                        Context context2 = context;
                        if (context2 != null) {
                            Object[] arrobject = new Object[]{context2, string};
                            method.invoke(null, arrobject);
                            return;
                        }
                        aa.d("CommonClickUtil", "Context is null");
                        return;
                    }
                    catch (Throwable throwable) {
                        aa.d("CommonClickUtil", throwable.getMessage());
                        return;
                    }
                }
            });
            return;
        }
        catch (Throwable throwable) {
            aa.d("CommonClickUtil", throwable.getMessage());
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Context context, String string) {
        if (string != null) {
            if (context == null) {
                return;
            }
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse((String)string));
                intent.addFlags(268435456);
                ResolveInfo resolveInfo = context.getPackageManager().resolveActivity(intent, 65536);
                if (resolveInfo != null) {
                    intent.setClassName(resolveInfo.activityInfo.packageName, resolveInfo.activityInfo.name);
                }
                b.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse((String)string));
                    intent.addFlags(268435456);
                    b.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                    return;
                }
                catch (Exception exception2) {
                    exception2.printStackTrace();
                }
            }
        }
    }

    private static boolean a(Context context, Intent intent) {
        block5 : {
            if (!(context instanceof Activity)) break block5;
            b.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
            return true;
        }
        try {
            if (com.mbridge.msdk.foundation.controller.b.d().c() != null) {
                Context context2 = com.mbridge.msdk.foundation.controller.b.d().c();
                if (context2 instanceof Activity) {
                    b.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context2, intent);
                    return true;
                }
                return false;
            }
        }
        catch (Throwable throwable) {
            aa.b("CommonClickUtil", throwable.getMessage(), throwable);
        }
        return false;
    }

    public static void b(Context context, String string) {
        if (context != null) {
            if (string == null) {
                return;
            }
            try {
                Class.forName((String)"com.mbridge.msdk.activity.MBCommonActivity");
                Intent intent = new Intent(context, Class.forName((String)"com.mbridge.msdk.activity.MBCommonActivity"));
                intent.putExtra("url", string);
                if (!(context instanceof ContextThemeWrapper)) {
                    intent.setFlags(268435456);
                }
                b.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                return;
            }
            catch (Throwable throwable) {
                aa.d("CommonClickUtil", throwable.getMessage());
                return;
            }
            catch (ClassNotFoundException classNotFoundException) {
                aa.d("CommonClickUtil", classNotFoundException.getMessage());
            }
        }
    }

    /*
     * Exception decompiling
     */
    public static boolean c(Context var0, String var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl24.1 : ICONST_0 : trying to set 1 previously set to 0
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

    public static boolean d(Context context, String string) {
        block3 : {
            Intent intent;
            block4 : {
                if (TextUtils.isEmpty((CharSequence)string)) break block3;
                Uri uri = Uri.parse((String)string);
                intent = new Intent("android.intent.action.VIEW", uri);
                intent.setData(uri);
                if (!uri.getScheme().startsWith(u.b("L7QthdSsLkP8")) || !b.a(context, intent)) break block4;
                return true;
            }
            try {
                intent.setFlags(268435456);
                b.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                return true;
            }
            catch (Throwable throwable) {
                aa.b("CommonClickUtil", throwable.getMessage(), throwable);
            }
        }
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void e(Context context, String string) {
        ResolveInfo resolveInfo;
        Intent intent;
        if (TextUtils.isEmpty((CharSequence)string) || !b.c(context, string) || (intent = context.getPackageManager().getLaunchIntentForPackage(string)) == null) return;
        List list = context.getPackageManager().queryIntentActivities(intent, 0);
        if (list.size() <= 0 || (resolveInfo = (ResolveInfo)list.iterator().next()) == null) return;
        try {
            ComponentName componentName = new ComponentName(resolveInfo.activityInfo.packageName, resolveInfo.activityInfo.name);
            Intent intent2 = new Intent();
            intent2.setComponent(componentName);
            intent2.addFlags(268435456);
            b.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent2);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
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

}

