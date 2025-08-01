/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.List
 *  java.util.concurrent.atomic.AtomicBoolean
 *  java.util.concurrent.atomic.AtomicInteger
 */
package com.bytedance.sdk.openadsdk.b.a;

import android.content.Context;
import com.bytedance.sdk.component.e.a.a;
import com.bytedance.sdk.component.e.a.a.e;
import com.bytedance.sdk.component.e.a.f;
import com.bytedance.sdk.openadsdk.b.a;
import com.bytedance.sdk.openadsdk.b.a.h;
import com.bytedance.sdk.openadsdk.b.a.j;
import com.bytedance.sdk.openadsdk.b.a.k;
import com.bytedance.sdk.openadsdk.b.a.l;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.multipro.b;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class d {
    public static AtomicInteger a = new AtomicInteger(0);
    public static final AtomicBoolean b = new AtomicBoolean(false);

    public static com.bytedance.sdk.openadsdk.j.c.a a() {
        return l.a;
    }

    public static void a(Context context, boolean bl) {
        if (b.compareAndSet(false, true)) {
            com.bytedance.sdk.component.e.a.b.a(new a.a().a(new j()).b(com.bytedance.sdk.component.e.a.d.b.a.c()).c(com.bytedance.sdk.component.e.a.d.b.a.e()).a(com.bytedance.sdk.component.e.a.d.b.a.d()).a(bl).a(new k()).a(h.a).b(o.d().n()).a(o.d().o()).a(), context);
            d.b();
        }
    }

    public static void a(a a2) {
        com.bytedance.sdk.component.e.a.d.a.a a3 = new com.bytedance.sdk.component.e.a.d.a.a(a2.d(), a2);
        byte by = a2.e() ? (byte)1 : 2;
        a3.b(by);
        a3.a((byte)0);
        if (com.bytedance.sdk.component.e.a.b.b()) {
            d.a(o.a(), b.c());
        }
        com.bytedance.sdk.component.e.a.b.a(a3);
    }

    public static void a(String string2) {
        if (com.bytedance.sdk.component.e.a.b.b()) {
            d.a(o.a(), b.c());
        }
        com.bytedance.sdk.component.e.a.b.a(string2);
    }

    public static void a(final List<String> list) {
        if (list == null) {
            return;
        }
        c.a(new com.bytedance.sdk.component.g.h("track"){

            public void run() {
                if (com.bytedance.sdk.component.e.a.b.b()) {
                    d.a(o.a(), b.c());
                }
                com.bytedance.sdk.component.e.a.b.a(com.bytedance.sdk.openadsdk.core.j.a(o.a()), (List<String>)list, true);
            }
        });
    }

    public static void b() {
        com.bytedance.sdk.component.e.a.b.c();
    }

    public static void c() {
        try {
            com.bytedance.sdk.component.e.a.b.d();
            com.bytedance.sdk.component.e.a.b.e();
            return;
        }
        catch (Throwable throwable) {
            com.bytedance.sdk.component.utils.l.e("AdLogSwitchUtils", throwable.getMessage());
            return;
        }
    }

}

