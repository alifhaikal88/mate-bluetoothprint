/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.bytedance.sdk.component.f.c.a
 *  com.bytedance.sdk.openadsdk.multipro.b
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.core.f;

import android.content.Context;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.k.b;
import com.bytedance.sdk.openadsdk.k.c;

public class a {
    public static boolean a;
    private static final int b;

    static {
        b = Integer.parseInt((String)"1371");
    }

    public static void a() {
        if (!o.d().i()) {
            return;
        }
        if (a) {
            return;
        }
        Context context = o.a();
        if (context == null) {
            return;
        }
        try {
            l.c("TncHelper", "initTTAdNet: support TNC");
            c.a().b().a(context, true, new b(context));
            c.a().b().a(context, com.bytedance.sdk.openadsdk.multipro.b.c());
            a = true;
            return;
        }
        catch (Exception exception) {
            Object[] arrobject = new Object[]{"initTTAdNet: ", exception.getMessage()};
            l.d("TncHelper", arrobject);
            return;
        }
    }

    public static void b() {
        if (a && o.d().i()) {
            Context context = o.a();
            if (context == null) {
                return;
            }
            com.bytedance.sdk.component.f.c.a.a((Context)context, (int)b);
        }
    }
}

