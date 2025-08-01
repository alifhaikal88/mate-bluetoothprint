/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  com.applovin.impl.sdk.w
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
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.w;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

public final class j {
    private final w a;
    private final Handler b;
    private final Set<b> c = new HashSet();
    private final AtomicInteger d = new AtomicInteger();

    public j(Handler handler, n n2) {
        if (handler != null) {
            if (n2 != null) {
                this.b = handler;
                this.a = n2.A();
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
                    if (j.this.d.get() == n2) {
                        try {
                            a2.a();
                        }
                        catch (Throwable throwable) {
                            if (w.a()) {
                                w w2 = j.this.a;
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("Encountered error on countdown step for: ");
                                stringBuilder.append(b2.a());
                                w2.b("CountdownManager", stringBuilder.toString(), throwable);
                            }
                            j.this.b();
                            return;
                        }
                        j.this.a(b2, n2);
                        return;
                    }
                    if (w.a()) {
                        w w3 = j.this.a;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Killing duplicate countdown from previous generation: ");
                        stringBuilder.append(b2.a());
                        w3.d("CountdownManager", stringBuilder.toString());
                        return;
                    }
                } else if (w.a()) {
                    w w4 = j.this.a;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Ending countdown for ");
                    stringBuilder.append(b2.a());
                    w4.b("CountdownManager", stringBuilder.toString());
                }
            }
        }, b2.b());
    }

    public void a() {
        HashSet hashSet = new HashSet(this.c);
        if (w.a()) {
            w w2 = this.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Starting ");
            stringBuilder.append(hashSet.size());
            stringBuilder.append(" countdowns...");
            w2.b("CountdownManager", stringBuilder.toString());
        }
        int n2 = this.d.incrementAndGet();
        for (b b2 : hashSet) {
            if (w.a()) {
                w w3 = this.a;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Starting countdown: ");
                stringBuilder.append(b2.a());
                stringBuilder.append(" for generation ");
                stringBuilder.append(n2);
                stringBuilder.append("...");
                w3.b("CountdownManager", stringBuilder.toString());
            }
            this.a(b2, n2);
        }
    }

    public void a(String string, long l2, a a2) {
        if (l2 > 0L) {
            if (this.b != null) {
                if (w.a()) {
                    w w2 = this.a;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Adding countdown: ");
                    stringBuilder.append(string);
                    w2.b("CountdownManager", stringBuilder.toString());
                }
                b b2 = new b(string, l2, a2);
                this.c.add((Object)b2);
                return;
            }
            throw new IllegalArgumentException("No handler specified.");
        }
        throw new IllegalArgumentException("Invalid step specified.");
    }

    public void b() {
        if (w.a()) {
            this.a.b("CountdownManager", "Removing all countdowns...");
        }
        this.c();
        this.c.clear();
    }

    public void c() {
        if (w.a()) {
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

        private b(String string, long l2, a a2) {
            this.a = string;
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
            String string = this.a;
            String string2 = b2.a;
            if (string != null) {
                return string.equalsIgnoreCase(string2);
            }
            return string2 == null;
        }

        public int hashCode() {
            String string = this.a;
            if (string != null) {
                return string.hashCode();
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

