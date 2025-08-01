/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.bytedance.sdk.component.e.a.d
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package com.bytedance.sdk.component.e.a;

import android.content.Context;
import com.bytedance.sdk.component.e.a.a;
import com.bytedance.sdk.component.e.a.c.c;
import com.bytedance.sdk.component.e.a.d;
import com.bytedance.sdk.component.e.a.e;
import com.bytedance.sdk.component.e.a.f;
import com.bytedance.sdk.component.e.a.i;
import java.util.ArrayList;
import java.util.List;

public class b {
    private static volatile List<e> a = new ArrayList();

    public static List<e> a() {
        return a;
    }

    public static void a(a a2, Context context) {
        d.a.a(a2, context);
        c.a("init  end");
    }

    public static void a(com.bytedance.sdk.component.e.a.d.a a2) {
        d.a.a(a2);
    }

    public static void a(String string) {
        d.a.a(string);
    }

    public static void a(String string, List<String> list, boolean bl) {
        d.a.a(string, list, bl);
    }

    public static boolean b() {
        return i.e().m() == null || i.e().d() == null;
        {
        }
    }

    public static void c() {
        c.a("AppLogManager#start");
        d.a.a();
    }

    public static void d() {
        d.a.b();
    }

    public static void e() {
        d.a.c();
    }
}

