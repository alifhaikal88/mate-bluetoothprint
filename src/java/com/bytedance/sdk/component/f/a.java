/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.bytedance.sdk.component.f.c.a
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Objects
 *  java.util.concurrent.TimeUnit
 */
package com.bytedance.sdk.component.f;

import android.content.Context;
import com.bytedance.sdk.component.b.a.h;
import com.bytedance.sdk.component.b.a.j;
import com.bytedance.sdk.component.f.b.d;
import com.bytedance.sdk.component.f.c.e;
import com.bytedance.sdk.component.f.c.f;
import com.bytedance.sdk.component.f.c.g;
import com.bytedance.sdk.component.f.d.b;
import com.bytedance.sdk.component.utils.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

public class a {
    private j a;
    private f b;
    private int c;

    private a(a a2) {
        j.a a3 = new j.a().a(a2.a, TimeUnit.MILLISECONDS).c(a2.c, TimeUnit.MILLISECONDS).b(a2.b, TimeUnit.MILLISECONDS);
        if (a2.d) {
            f f2;
            this.b = f2 = new f();
            a3.a(f2);
        }
        if (a2.e != null && a2.e.size() > 0) {
            Iterator iterator = a2.e.iterator();
            while (iterator.hasNext()) {
                a3.a((h)iterator.next());
            }
        }
        this.a = a3.a();
    }

    public static void a() {
        b.a(b.a.a);
    }

    private static boolean a(Context context) {
        String string = q.b(context);
        return string != null && (string.endsWith(":push") || string.endsWith(":pushservice"));
    }

    public void a(Context context, boolean bl) {
        com.bytedance.sdk.component.f.c.a.b((boolean)true);
        if (a.a(context) || !q.a(context) && bl) {
            g.a().a(this.c, context).d();
            g.a().a(this.c, context).a();
        }
        if (!q.a(context)) {
            return;
        }
        g.a().a(this.c, context).d();
        g.a().a(this.c, context).a();
    }

    public void a(Context context, boolean bl, com.bytedance.sdk.component.f.c.b b2) {
        if (context != null) {
            if (b2 != null) {
                int n2;
                this.c = n2 = b2.a();
                f f2 = this.b;
                if (f2 != null) {
                    f2.a(n2);
                }
                g.a().a(this.c).a(bl);
                g.a().a(this.c).a(b2);
                g.a().a(this.c).a(context, q.a(context));
                return;
            }
            throw new IllegalArgumentException("tryInitAdTTNet ITTAdNetDepend is null");
        }
        throw new IllegalArgumentException("tryInitAdTTNet context is null");
    }

    public d b() {
        return new d(this.a);
    }

    public com.bytedance.sdk.component.f.b.b c() {
        return new com.bytedance.sdk.component.f.b.b(this.a);
    }

    public com.bytedance.sdk.component.f.b.a d() {
        return new com.bytedance.sdk.component.f.b.a(this.a);
    }

    public j e() {
        return this.a;
    }

    public static final class a {
        int a = 10000;
        int b = 10000;
        int c = 10000;
        boolean d = true;
        final List<h> e = new ArrayList();

        private static int a(String string, long l2, TimeUnit timeUnit) {
            if (l2 >= 0L) {
                Objects.requireNonNull((Object)timeUnit, (String)"unit == null");
                long l3 = timeUnit.toMillis(l2);
                if (l3 <= Integer.MAX_VALUE) {
                    if (l3 == 0L && l2 > 0L) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(string);
                        stringBuilder.append(" too small.");
                        throw new IllegalArgumentException(stringBuilder.toString());
                    }
                    return (int)l3;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string);
                stringBuilder.append(" too large.");
                throw new IllegalArgumentException(stringBuilder.toString());
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string);
            stringBuilder.append(" < 0");
            throw new IllegalArgumentException(stringBuilder.toString());
        }

        public a a(long l2, TimeUnit timeUnit) {
            this.a = a.a("timeout", l2, timeUnit);
            return this;
        }

        public a a(boolean bl) {
            this.d = bl;
            return this;
        }

        public a a() {
            return new a(this);
        }

        public a b(long l2, TimeUnit timeUnit) {
            this.b = a.a("timeout", l2, timeUnit);
            return this;
        }

        public a c(long l2, TimeUnit timeUnit) {
            this.c = a.a("timeout", l2, timeUnit);
            return this;
        }
    }

}

