/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.openadsdk.j.b
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runtime
 *  java.lang.String
 *  java.lang.Throwable
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.utils;

import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.j.b;
import com.bytedance.sdk.openadsdk.utils.aa;
import org.json.JSONObject;

public class n {
    public static final long a = n.a(0.05f);

    public static int a() {
        int n2;
        long l2;
        n2 = 2;
        try {
            l2 = Runtime.getRuntime().maxMemory() / 0x2000000L;
        }
        catch (Throwable throwable) {}
        int n3 = (int)l2;
        if (n3 <= n2) {
            return n2;
        }
        if (n3 >= 5) {
            return 5;
        }
        n2 = n3;
        return n2;
    }

    public static long a(float f2) {
        return Double.valueOf((double)(f2 * (float)Runtime.getRuntime().maxMemory())).longValue();
    }

    public static boolean a(long l2, String string) {
        if (o.d().l()) {
            if (Runtime.getRuntime().maxMemory() - (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) >= l2) {
                return true;
            }
            n.b(l2, string);
            return false;
        }
        return true;
    }

    private static void b(final long l2, final String string) {
        aa.b((h)new h("isMemoryEnough"){

            public void run() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("scene", (Object)string);
                    jSONObject.put("mem_size", l2);
                    b.a().a("dynamic_mem_not_enough", jSONObject);
                    l.b("MemoryUtils", new Object[]{"dynamic_mem_not_enough", jSONObject});
                    return;
                }
                catch (Exception exception) {
                    l.c("MemoryUtils", "run: ", exception);
                    return;
                }
            }
        }, (int)5);
    }

}

