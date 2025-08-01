/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Application
 *  android.content.Context
 *  com.adcolony.sdk.AdColonyAppOptions
 *  com.adcolony.sdk.c0
 *  com.adcolony.sdk.e0
 *  com.adcolony.sdk.e0$a
 *  com.adcolony.sdk.f1
 *  com.adcolony.sdk.j0
 *  com.adcolony.sdk.k
 *  java.io.File
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.adcolony.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.adcolony.sdk.AdColonyAppOptions;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.i0;
import com.adcolony.sdk.j0;
import com.adcolony.sdk.k;
import com.adcolony.sdk.q;
import com.adcolony.sdk.t0;
import java.io.File;

class a {
    private static Context a;
    private static k b;
    static boolean c;
    static boolean d;
    static boolean e;

    static Context a() {
        return a;
    }

    static j0 a(String string2, j0 j02, boolean bl) {
        a.b().r().a(string2, j02);
        return j02;
    }

    static void a(Context context) {
        a = context;
    }

    static void a(Context context, AdColonyAppOptions adColonyAppOptions, boolean bl) {
        Object object = bl && context instanceof Activity ? ((Activity)context).getApplication() : context;
        a.a(object);
        d = true;
        if (b == null) {
            b = new k();
            adColonyAppOptions.b(context);
            b.a(adColonyAppOptions, bl);
        } else {
            adColonyAppOptions.b(context);
            b.a(adColonyAppOptions);
        }
        a.a(adColonyAppOptions);
        q q2 = b.n();
        q2.a(context);
        q2.b(context);
        new e0.a().a("Configuring AdColony").a(e0.d);
        b.c(false);
        b.x().g(false);
        b.d(true);
        b.x().c(false);
        b.x().d(true);
    }

    static void a(AdColonyAppOptions adColonyAppOptions) {
        boolean bl = adColonyAppOptions.getIsChildDirectedApp() && (!adColonyAppOptions.isPrivacyFrameworkRequiredSet("COPPA") || adColonyAppOptions.getPrivacyFrameworkRequired("COPPA"));
        e = bl;
    }

    static void a(String string2, f1 f12) {
        if (f12 == null) {
            f12 = c0.b();
        }
        c0.a((f1)f12, (String)"m_type", (String)string2);
        a.b().r().c(f12);
    }

    static void a(String string2, j0 j02) {
        a.b().r().a(string2, j02);
    }

    static k b() {
        if (!a.d()) {
            Context context = a.a();
            if (context != null) {
                b = new k();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(context.getFilesDir().getAbsolutePath());
                stringBuilder.append("/adc3/AppInfo");
                String string2 = c0.h((f1)c0.c((String)stringBuilder.toString()), (String)"appId");
                AdColonyAppOptions adColonyAppOptions = new AdColonyAppOptions().a(string2);
                b.a(adColonyAppOptions, false);
            } else {
                return new k();
            }
        }
        return b;
    }

    static void b(String string2, j0 j02) {
        a.b().r().b(string2, j02);
    }

    static boolean c() {
        return a != null;
    }

    static boolean d() {
        return b != null;
    }

    static boolean e() {
        return c;
    }

    static void f() {
        a.b().r().j();
    }
}

