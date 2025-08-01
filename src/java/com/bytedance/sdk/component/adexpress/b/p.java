/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.Throwable
 *  java.util.concurrent.ScheduledFuture
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bytedance.sdk.component.adexpress.b;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.b.d;
import com.bytedance.sdk.component.adexpress.b.g;
import com.bytedance.sdk.component.adexpress.b.h;
import com.bytedance.sdk.component.adexpress.b.i;
import com.bytedance.sdk.component.adexpress.b.j;
import com.bytedance.sdk.component.adexpress.b.m;
import com.bytedance.sdk.component.adexpress.b.n;
import com.bytedance.sdk.component.adexpress.b.o;
import com.bytedance.sdk.component.g.f;
import com.bytedance.sdk.component.utils.l;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public class p
implements j {
    private Context a;
    private com.bytedance.sdk.component.adexpress.d.a b;
    private h c;
    private m d;
    private ScheduledFuture<?> e;
    private AtomicBoolean f;

    public p(Context context, m m2, com.bytedance.sdk.component.adexpress.d.a a2, h h2) {
        this.a = context;
        this.d = m2;
        this.c = h2;
        this.f = new AtomicBoolean(false);
        this.b = a2;
        a2.a(this.c);
    }

    private void a(j.a a2, int n2) {
        if (a2.c()) {
            return;
        }
        if (this.f.get()) {
            return;
        }
        this.e();
        this.d.e().a(n2);
        if (a2.b(this)) {
            a2.a(this);
        } else {
            o o2 = a2.b();
            if (o2 == null) {
                return;
            }
            o2.a_(n2);
        }
        this.f.getAndSet(true);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void e() {
        try {
            ScheduledFuture<?> scheduledFuture = this.e;
            if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
                this.e.cancel(false);
                this.e = null;
            }
            l.b("RenderInterceptor", "WebView Render cancel timeout timer");
            return;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return;
        }
    }

    @Override
    public void a() {
        this.b.d();
        this.e();
    }

    @Override
    public boolean a(final j.a a2) {
        int n2 = this.d.f();
        if (n2 < 0) {
            this.a(a2, 107);
            return true;
        }
        this.e = f.f().schedule((Runnable)new a(1, a2), (long)n2, TimeUnit.MILLISECONDS);
        this.b.a(new g(){

            @Override
            public void a(int n2) {
                p.this.a(a2, n2);
            }

            @Override
            public void a(View view, n n2) {
                p.this.e();
                if (a2.c()) {
                    return;
                }
                o o2 = a2.b();
                if (o2 == null) {
                    return;
                }
                o2.a(p.this.b, n2);
                a2.a(true);
            }
        });
        return true;
    }

    @Override
    public void b() {
        this.b.h();
    }

    @Override
    public void c() {
        this.b.i();
    }

    public com.bytedance.sdk.component.adexpress.d.a d() {
        return this.b;
    }

    private class a
    implements Runnable {
        j.a a;
        private int c;

        public a(int n2, j.a a2) {
            this.c = n2;
            this.a = a2;
        }

        public void run() {
            if (this.c == 1) {
                l.b("RenderInterceptor", "WebView Render timeout");
                p.this.b.a(true);
                p.this.a(this.a, 107);
            }
        }
    }

}

