/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.bykv.vk.openvk.preload.geckox.h;

import com.bykv.vk.openvk.preload.geckox.h.a;
import com.bykv.vk.openvk.preload.geckox.h.c;

public final class b {
    private static boolean a;
    private static c b;

    static {
        b = new a();
    }

    public static void a(String string, String string2, Throwable throwable) {
        if (a) {
            c c2 = b;
            if (c2 == null) {
                return;
            }
            c2.a(string, string2, throwable);
        }
    }

    public static /* varargs */ void a(String string, Object ... arrobject) {
        if (a) {
            c c2 = b;
            if (c2 == null) {
                return;
            }
            c2.a(string, arrobject);
        }
    }

    public static void b(String string, String string2, Throwable throwable) {
        if (a) {
            c c2 = b;
            if (c2 == null) {
                return;
            }
            c2.b(string, string2, throwable);
        }
    }
}

