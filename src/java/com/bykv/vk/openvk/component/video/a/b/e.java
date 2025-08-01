/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.util.Log
 *  com.bykv.vk.openvk.component.video.a.b.a.b
 *  com.bykv.vk.openvk.component.video.a.b.a.c
 *  com.bykv.vk.openvk.component.video.a.b.a.c$a
 *  com.bykv.vk.openvk.component.video.a.b.b.c
 *  com.bykv.vk.openvk.component.video.a.b.d
 *  com.bykv.vk.openvk.component.video.a.b.f
 *  com.bytedance.sdk.component.utils.l
 *  java.io.File
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Collection
 *  java.util.Set
 */
package com.bykv.vk.openvk.component.video.a.b;

import android.content.Context;
import android.util.Log;
import com.bykv.vk.openvk.component.video.a.b.a.b;
import com.bykv.vk.openvk.component.video.a.b.a.c;
import com.bykv.vk.openvk.component.video.a.b.b.c;
import com.bykv.vk.openvk.component.video.a.b.d;
import com.bykv.vk.openvk.component.video.a.b.f;
import com.bytedance.sdk.component.utils.l;
import java.io.File;
import java.util.Collection;
import java.util.Set;

public class e {
    static volatile b a;
    static volatile com.bykv.vk.openvk.component.video.a.b.a.c b;
    public static final boolean c;
    public static volatile boolean d;
    static volatile boolean e;
    static volatile boolean f;
    static volatile int g;
    public static volatile int h;
    public static volatile Integer i;
    private static volatile c j;
    private static volatile Context k;

    static {
        c = l.d();
        e = true;
        g = 0;
        h = 3;
    }

    public static Context a() {
        return k;
    }

    public static void a(int n2) {
        g = n2;
    }

    public static void a(com.bykv.vk.openvk.component.video.a.b.a.c c2, Context context) {
        if (c2 != null && context != null) {
            k = context.getApplicationContext();
            if (b != null) {
                return;
            }
            b b2 = a;
            if (b2 != null && b2.a.getAbsolutePath().equals((Object)c2.a.getAbsolutePath())) {
                throw new IllegalArgumentException("DiskLruCache and DiskCache can't use the same dir");
            }
            b = c2;
            j = c.a((Context)context);
            b.a(new c.a(){

                public void a(String string) {
                    if (e.c) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("new cache created: ");
                        stringBuilder.append(string);
                        Log.i((String)"TAG_PROXY_DiskLruCache", (String)stringBuilder.toString());
                    }
                }

                public void a(Set<String> set) {
                    j.a(set, 0);
                    if (e.c) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("cache file removed, ");
                        stringBuilder.append(set);
                        Log.i((String)"TAG_PROXY_DiskLruCache", (String)stringBuilder.toString());
                    }
                }
            });
            f f2 = f.a();
            f2.a(c2);
            f2.a(j);
            d d2 = d.c();
            d2.a(c2);
            d2.a(j);
            return;
        }
        throw new IllegalArgumentException("DiskLruCache and Context can't be null !!!");
    }

    public static void a(boolean bl) {
        e = bl;
    }

    public static com.bykv.vk.openvk.component.video.a.b.a.c b() {
        return b;
    }

    public static void b(boolean bl) {
        f = bl;
    }

    public static b c() {
        return a;
    }

}

