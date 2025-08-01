/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.concurrent.TimeUnit
 */
package com.bykv.vk.openvk.component.video.api;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.b.a.j;
import java.io.File;
import java.util.concurrent.TimeUnit;

public class c {
    public static boolean a = false;
    private static Context b;
    private static String c;
    private static boolean d = false;
    private static j e;
    private static int f = 1;

    public static Context a() {
        return b;
    }

    public static void a(int n2) {
        f = n2;
    }

    public static void a(Context context, String string2) {
        b = context;
        c = string2;
    }

    public static void a(j j2) {
        e = j2;
    }

    public static void a(boolean bl) {
        d = bl;
    }

    public static String b() {
        if (TextUtils.isEmpty((CharSequence)c)) {
            try {
                File file = new File(c.a().getFilesDir(), "ttad_dir");
                if (!file.exists()) {
                    file.mkdirs();
                }
                c = file.getAbsolutePath();
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
        return c;
    }

    public static boolean c() {
        return d;
    }

    public static j d() {
        if (e == null) {
            e = new j.a("v_config").a(10000L, TimeUnit.MILLISECONDS).b(10000L, TimeUnit.MILLISECONDS).c(10000L, TimeUnit.MILLISECONDS).a();
        }
        return e;
    }

    public static boolean e() {
        return a;
    }

    public static int f() {
        return f;
    }
}

