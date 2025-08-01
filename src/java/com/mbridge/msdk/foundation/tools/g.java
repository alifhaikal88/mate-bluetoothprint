/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentResolver
 *  android.content.Context
 *  android.provider.Settings
 *  android.provider.Settings$Secure
 *  android.provider.Settings$SettingNotFoundException
 *  android.text.TextUtils
 *  com.google.android.gms.ads.identifier.AdvertisingIdClient
 *  com.google.android.gms.ads.identifier.AdvertisingIdClient$Info
 *  com.mbridge.msdk.foundation.controller.authoritycontroller.a
 *  com.mbridge.msdk.foundation.controller.b
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.foundation.tools.ai
 *  com.mbridge.msdk.foundation.tools.ak
 *  com.mbridge.msdk.foundation.tools.b
 *  com.mbridge.msdk.foundation.tools.b$a
 *  com.mbridge.msdk.foundation.tools.u
 *  com.mbridge.msdk.foundation.tools.w
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.lang.reflect.Method
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.tools;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.mbridge.msdk.foundation.controller.authoritycontroller.a;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ai;
import com.mbridge.msdk.foundation.tools.ak;
import com.mbridge.msdk.foundation.tools.b;
import com.mbridge.msdk.foundation.tools.u;
import com.mbridge.msdk.foundation.tools.w;
import java.lang.reflect.Method;
import org.json.JSONObject;

public class g {
    private static volatile String a;
    private static String b;
    private static String c = "";
    private static String d = "";
    private static boolean e;
    private static boolean f;
    private static int g;

    public static String a() {
        if (!a.a().a("authority_device_id")) {
            return "";
        }
        if (!a.g()) {
            if (TextUtils.isEmpty((CharSequence)a)) {
                return "";
            }
            return a;
        }
        if (TextUtils.isEmpty((CharSequence)a)) {
            w.z();
            if (!f) {
                g.b(com.mbridge.msdk.foundation.controller.b.d().g());
                f = true;
            }
            if (TextUtils.isEmpty((CharSequence)a)) {
                return "";
            }
            return a;
        }
        if (!a.h()) {
            if (g == 0) {
                return a;
            }
            return "";
        }
        return a;
    }

    public static void a(int n2) {
        g = n2;
    }

    public static void a(Context context) {
        if (context == null) {
            return;
        }
        try {
            Class class_ = Class.forName((String)"com.mbridge.msdk.mbsignalcommon.webEnvCheck.WebEnvCheckEntry");
            Object object = class_.newInstance();
            class_.getMethod("check", new Class[]{Context.class}).invoke(object, new Object[]{context});
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    static /* synthetic */ void a(Context context, String string2, int n2) {
        try {
            if (ak.b((String)string2)) {
                ai.a((Context)context, (String)"ga_id", (Object)string2);
            }
            ai.a((Context)context, (String)"ga_id_limit", (Object)n2);
            return;
        }
        catch (Exception exception) {
            aa.d((String)"DomainSameDiTool", (String)exception.getMessage());
            return;
        }
    }

    public static void a(String string2) {
        b = u.a((String)string2);
        a = string2;
    }

    public static int b() {
        return g;
    }

    public static void b(final Context context) {
        new Thread(new Runnable(){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public final void run() {
                if (a.a().a("authority_device_id") && a.g()) {
                    int n2 = 1;
                    try {
                        Class.forName((String)"com.google.android.gms.ads.identifier.AdvertisingIdClient");
                        AdvertisingIdClient.Info info = AdvertisingIdClient.getAdvertisingIdInfo((Context)context);
                        g.a(info.getId());
                        int n3 = info.isLimitAdTrackingEnabled() ? 1 : 0;
                        g = n3;
                        g.a(context, info.getId(), g);
                        return;
                    }
                    catch (Throwable throwable) {
                        aa.d((String)"DomainSameDiTool", (String)throwable.getMessage());
                        return;
                    }
                    catch (Exception exception) {
                        aa.c((String)"DomainSameDiTool", (String)exception.getMessage());
                        try {
                            b.a a2 = new b().a(context);
                            g.a(a2.a());
                            if (!a2.b()) {
                                n2 = 0;
                            }
                            g = n2;
                            g.a(context, a2.a(), g);
                            return;
                        }
                        catch (Exception exception2) {
                            aa.c((String)"DomainSameDiTool", (String)exception2.getMessage());
                        }
                    }
                }
            }
        }).start();
    }

    public static String c() {
        if (!a.a().a("authority_device_id")) {
            return "";
        }
        if (!a.g()) {
            if (TextUtils.isEmpty((CharSequence)b)) {
                return "";
            }
            return b;
        }
        if (TextUtils.isEmpty((CharSequence)b)) {
            if (!f) {
                g.b(com.mbridge.msdk.foundation.controller.b.d().g());
                f = true;
            }
            return "";
        }
        if (!a.h()) {
            if (g == 0) {
                return b;
            }
            return "";
        }
        return b;
    }

    public static String d() {
        if (!a.a().a("authority_device_id")) {
            return "";
        }
        if (e) {
            return c;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            ContentResolver contentResolver = com.mbridge.msdk.foundation.controller.b.d().g().getContentResolver();
            int n2 = Settings.Secure.getInt((ContentResolver)contentResolver, (String)"limit_ad_tracking");
            String string2 = Settings.Secure.getString((ContentResolver)contentResolver, (String)"advertising_id");
            jSONObject.put("status", n2);
            jSONObject.put("amazonId", (Object)string2);
            String string3 = jSONObject.toString();
            if (!TextUtils.isEmpty((CharSequence)string3)) {
                d = string3;
                c = u.a((String)string3);
            }
        }
        catch (Settings.SettingNotFoundException settingNotFoundException) {
            try {
                aa.d((String)"DomainSameDiTool", (String)settingNotFoundException.getMessage());
            }
            catch (Throwable throwable) {
                aa.d((String)"DomainSameDiTool", (String)throwable.getMessage());
            }
        }
        e = true;
        return c;
    }

    public static String e() {
        if (TextUtils.isEmpty((CharSequence)d) && !e) {
            g.d();
        }
        return d;
    }

}

