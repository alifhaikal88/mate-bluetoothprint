/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  com.bykv.vk.openvk.component.video.api.f.a
 *  com.bykv.vk.openvk.component.video.api.f.c
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  org.json.JSONObject
 */
package com.bykv.vk.openvk.component.video.a;

import android.content.Context;
import android.os.Build;
import com.bykv.vk.openvk.component.video.api.a.b;
import com.bykv.vk.openvk.component.video.api.f.c;
import org.json.JSONObject;

public class a {
    public static int a = 10;
    public static int b = 10;
    public static int c = 10;
    public static int d = 10;
    private static b e;

    public static void a() {
        b b2 = e;
        if (b2 != null) {
            b2.d();
        }
    }

    public static void a(Context context) {
        com.bykv.vk.openvk.component.video.api.f.a.a((Context)context);
        if (Build.VERSION.SDK_INT < 23) {
            com.bykv.vk.openvk.component.video.a.b.f.a.a();
        }
    }

    public static void a(b b2) {
        e = b2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            int n2;
            a = jSONObject.optInt("splash", 10);
            b = jSONObject.optInt("reward", 10);
            c = jSONObject.optInt("brand", 10);
            d = n2 = jSONObject.optInt("other", 10);
            if (a < 0) {
                a = 10;
            }
            if (b < 0) {
                b = 10;
            }
            if (c < 0) {
                c = 10;
            }
            if (n2 < 0) {
                d = 10;
            }
            Object[] arrobject = new Object[]{"splash=", a, ",reward=", b, ",brand=", c, ",other=", d};
            c.b((String)"MediaConfig", (Object[])arrobject);
            return;
        }
        catch (Throwable throwable) {
            c.c((String)"MediaConfig", (String)throwable.getMessage());
            return;
        }
    }

    public static int b() {
        return a;
    }

    public static int c() {
        return b;
    }

    public static int d() {
        return c;
    }

    public static int e() {
        return d;
    }
}

