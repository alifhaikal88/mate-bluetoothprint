/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.pm.PackageManager
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.component.utils.w
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.settings.AppSetIdAndScope
 *  com.google.android.gms.appset.AppSet
 *  com.google.android.gms.appset.AppSetIdInfo
 *  com.google.android.gms.tasks.OnSuccessListener
 *  com.google.android.gms.tasks.Task
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.bytedance.sdk.openadsdk.core.settings;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.w;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.settings.AppSetIdAndScope;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;

public class c {
    private static volatile String a = "";
    private static volatile String b = "";
    private static String c;
    private static int d;

    static /* synthetic */ int a(int n2) {
        d = n2;
        return n2;
    }

    static /* synthetic */ String a(String string) {
        a = string;
        return string;
    }

    public static void a() {
        if (w.a((String)"androidx.appcompat.app.AppCompatActivity") != null) {
            try {
                Context context = o.a();
                Class.forName((String)"com.google.android.gms.appset.AppSet");
                AppSet.getClient((Context)context).getAppSetIdInfo().addOnSuccessListener((OnSuccessListener)new OnSuccessListener<AppSetIdInfo>(){

                    public void onSuccess(AppSetIdInfo appSetIdInfo) {
                        c.a(java.lang.Integer.toString((int)appSetIdInfo.getScope()));
                        c.b(appSetIdInfo.getId());
                        c.a(1);
                    }
                });
                return;
            }
            catch (Throwable throwable) {
                l.b((String)"AppSetIdAndScope", (String)"if you want to use appSetId, you must add 'com.google.android.gms:play-services-appset:x.x.x' into your build.gradle ");
                d = 2;
                return;
            }
        }
        d = 2;
    }

    public static String b() {
        if (d != 0) {
            return a;
        }
        c.a();
        return a;
    }

    static /* synthetic */ String b(String string) {
        b = string;
        return string;
    }

    public static String c() {
        if (d != 0) {
            return b;
        }
        c.a();
        return b;
    }

    public static String d() {
        if (TextUtils.isEmpty((CharSequence)c)) {
            c = o.a().getPackageManager().getInstallerPackageName(ac.e());
        }
        if (c == null) {
            c = "";
        }
        return c;
    }
}

