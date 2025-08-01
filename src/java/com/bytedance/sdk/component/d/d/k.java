/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Future
 */
package com.bytedance.sdk.component.d.d;

import com.bytedance.sdk.component.d.b;
import com.bytedance.sdk.component.d.c;
import com.bytedance.sdk.component.d.d;
import com.bytedance.sdk.component.d.d.a;
import com.bytedance.sdk.component.d.d.h;
import com.bytedance.sdk.component.d.d.i;
import com.bytedance.sdk.component.d.e;
import com.bytedance.sdk.component.d.f;
import com.bytedance.sdk.component.d.g;
import com.bytedance.sdk.component.d.p;
import com.bytedance.sdk.component.d.r;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

public class k
extends a {
    private void a(int n2, String string2, Throwable throwable, com.bytedance.sdk.component.d.c.c c2) {
        c2.a(new h(n2, string2, throwable));
    }

    @Override
    public String a() {
        return "net_request";
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(final com.bytedance.sdk.component.d.c.c c2) {
        final com.bytedance.sdk.component.d.c.f f2 = c2.r();
        d d2 = f2.c();
        c2.a(false);
        try {
            Object t2 = d2.a(new com.bytedance.sdk.component.d.b.c(c2.a(), c2.l(), c2.m()));
            int n2 = t2.b();
            c2.a(t2.a());
            if (t2.b() == 200) {
                final byte[] arrby = (byte[])t2.c();
                c2.a(new com.bytedance.sdk.component.d.d.b(arrby, (f)t2));
                f2.e().submit(new Runnable(){

                    public void run() {
                        String string2 = c2.i();
                        b b2 = c2.s();
                        if (b2.c()) {
                            f2.b(c2.s()).a((Object)string2, (Object)arrby);
                        }
                        if (b2.d()) {
                            f2.c(c2.s()).a((Object)string2, (Object)arrby);
                        }
                    }
                });
                return;
            }
            f2.g().a(String.valueOf(t2));
            Object t3 = t2.c();
            boolean bl = t3 instanceof Throwable;
            Throwable throwable = null;
            if (bl) {
                throwable = (Throwable)t3;
            }
            this.a(n2, t2.d(), throwable, c2);
            return;
        }
        catch (Throwable throwable) {
            this.a(1004, "net request failed!", throwable, c2);
            return;
        }
    }

}

