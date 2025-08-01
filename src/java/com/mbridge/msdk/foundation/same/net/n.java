/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.mbridge.msdk.foundation.same.net.d.b
 *  java.lang.Object
 */
package com.mbridge.msdk.foundation.same.net;

import android.content.Context;
import com.mbridge.msdk.foundation.same.net.d.b;
import com.mbridge.msdk.foundation.same.net.i;
import com.mbridge.msdk.foundation.same.net.j;
import com.mbridge.msdk.foundation.same.net.stack.a;

public final class n {
    private static n d;
    private j a;
    private j b;
    private b c;

    private n() {
    }

    public static b a() {
        n n2;
        n n3 = d;
        if (n3 != null) {
            b b2 = n3.c;
            if (b2 != null) {
                return b2;
            }
            n3.c = new b(n.b(), 3);
            return n.d.c;
        }
        d = n2 = new n();
        if (n2.c == null) {
            n2.c = new b(n.b(), 3);
        }
        return n.d.c;
    }

    public static void a(Context context) {
        if (d == null) {
            n n2;
            d = n2 = new n();
            n2.a = new j(context.getApplicationContext());
            n.d.c = new b(n.b(), 3);
        }
    }

    public static void a(i i2) {
        n n2 = d;
        if (n2 != null) {
            if (n2.b == null) {
                n2.b = new j(com.mbridge.msdk.foundation.controller.b.d().g(), null);
            }
        } else {
            n n3;
            d = n3 = new n();
            if (n3.b == null) {
                n3.b = new j(com.mbridge.msdk.foundation.controller.b.d().g(), null);
            }
        }
        n.d.b.a(i2);
    }

    private static j b() {
        n n2;
        n n3 = d;
        if (n3 != null) {
            j j2 = n3.a;
            if (j2 != null) {
                return j2;
            }
            n3.a = new j(com.mbridge.msdk.foundation.controller.b.d().g());
            return n.d.a;
        }
        d = n2 = new n();
        if (n2.a == null) {
            n2.a = new j(com.mbridge.msdk.foundation.controller.b.d().g());
        }
        return n.d.a;
    }

    public static void b(i i2) {
        n.b().a(i2);
    }
}

