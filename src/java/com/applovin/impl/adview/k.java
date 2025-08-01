/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.y
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Collection
 *  java.util.HashSet
 *  java.util.Set
 *  java.util.concurrent.atomic.AtomicInteger
 */
package com.applovin.impl.adview;

import android.os.Handler;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.y;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

public final class k {
    private final y a;
    private final Handler b;
    private final Set<b> c = new HashSet();
    private final AtomicInteger d = new AtomicInteger();

    public k(Handler handler, o o2) {
        if (handler != null) {
            if (o2 != null) {
                this.b = handler;
                this.a = o2.F();
                return;
            }
            throw new IllegalArgumentException("No sdk specified.");
        }
        throw new IllegalArgumentException("No handler specified.");
    }

    private void a(final b b2, final int n2) {
        this.b.postDelayed(new Runnable(){

            public void run() {
                a a2 = b2.c();
                if (a2.b()) {
                    if (k.this.d.get() == n2) {
                        try {
                            a2.a();
                        }
                        catch (Throwable throwable) {
                            k.this.a;
                            if (y.a()) {
                                y y2 = k.this.a;
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("Encountered error on countdown step for: ");
                                stringBuilder.append(b2.a());
                                y2.b("CountdownManager", stringBuilder.toString(), throwable);
                            }
                            k.this.b();
                            return;
                        }
                        k.this.a(b2, n2);
                        return;
                    }
                    k.this.a;
                    if (y.a()) {
                        y y3 = k.this.a;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Killing duplicate countdown from previous generation: ");
                        stringBuilder.append(b2.a());
                        y3.d("CountdownManager", stringBuilder.toString());
                        return;
                    }
                } else {
                    k.this.a;
                    if (y.a()) {
                        y y4 = k.this.a;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Ending countdown for ");
                        stringBuilder.append(b2.a());
                        y4.b("CountdownManager", stringBuilder.toString());
                    }
                }
            }
        }, b2.b());
    }

    public void a() {
        HashSet hashSet = new HashSet(this.c);
        if (y.a()) {
            y y2 = this.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Starting ");
            stringBuilder.append(hashSet.size());
            stringBuilder.append(" countdowns...");
            y2.b("CountdownManager", stringBuilder.toString());
        }
        int n2 = this.d.incrementAndGet();
        for (b b2 : hashSet) {
            if (y.a()) {
                y y3 = this.a;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Starting countdown: ");
                stringBuilder.append(b2.a());
                stringBuilder.append(" for generation ");
                stringBuilder.append(n2);
                stringBuilder.append("...");
                y3.b("CountdownManager", stringBuilder.toString());
            }
            this.a(b2, n2);
        }
    }

    public void a(String string2, long l2, a a2) {
        if (l2 > 0L) {
            if (this.b != null) {
                if (y.a()) {
                    y y2 = this.a;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Adding countdown: ");
                    stringBuilder.append(string2);
                    y2.b("CountdownManager", stringBuilder.toString());
                }
                b b2 = new b(string2, l2, a2);
                this.c.add((Object)b2);
                return;
            }
            throw new IllegalArgumentException("No handler specified.");
        }
        throw new IllegalArgumentException("Invalid step specified.");
    }

    public void b() {
        if (y.a()) {
            this.a.b("CountdownManager", "Removing all countdowns...");
        }
        this.c();
        this.c.clear();
    }

    public void c() {
        if (y.a()) {
            this.a.b("CountdownManager", "Stopping countdowns...");
        }
        this.d.incrementAndGet();
        this.b.removeCallbacksAndMessages(null);
    }

    public static interface a {
        public void a();

        public boolean b();
    }

    private static class b {
        private final String a;
        private final a b;
        private final long c;

        private b(String string2, long l2, a a2) {
            this.a = string2;
            this.c = l2;
            this.b = a2;
        }

        private String a() {
            return this.a;
        }

        private long b() {
            return this.c;
        }

        private a c() {
            return this.b;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof b)) {
                return false;
            }
            b b2 = (b)object;
            String string2 = this.a;
            String string3 = b2.a;
            if (string2 != null) {
                return string2.equalsIgnoreCase(string3);
            }
            return string3 == null;
        }

        public int hashCode() {
            String string2 = this.a;
            if (string2 != null) {
                return string2.hashCode();
            }
            return 0;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("CountdownProxy{identifier='");
            stringBuilder.append(this.a);
            stringBuilder.append('\'');
            stringBuilder.append(", countdownStepMillis=");
            stringBuilder.append(this.c);
            stringBuilder.append('}');
            return stringBuilder.toString();
        }
    }

}

