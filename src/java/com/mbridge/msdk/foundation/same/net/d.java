/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  com.mbridge.msdk.foundation.same.net.c
 *  com.mbridge.msdk.foundation.same.net.i
 *  com.mbridge.msdk.foundation.same.net.k
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.concurrent.Executor
 */
package com.mbridge.msdk.foundation.same.net;

import android.os.Handler;
import com.mbridge.msdk.foundation.same.net.c;
import com.mbridge.msdk.foundation.same.net.i;
import com.mbridge.msdk.foundation.same.net.k;
import java.util.concurrent.Executor;

public class d
implements c {
    private final String a = "d";
    private final Executor b;

    public d(final Handler handler) {
        this.b = new Executor(){

            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        };
    }

    public final void a(final i<?> i2) {
        Executor executor = this.b;
        if (executor != null) {
            executor.execute(new Runnable(){

                public final void run() {
                    i2.p();
                }
            });
        }
    }

    public final void a(final i<?> i2, final long l2, final long l3) {
        Executor executor = this.b;
        if (executor != null) {
            Runnable runnable = new Runnable(){

                public final void run() {
                    i2.a(l2, l3);
                }
            };
            executor.execute(runnable);
        }
    }

    public final void a(i<?> i2, com.mbridge.msdk.foundation.same.net.a.a a2) {
        if (this.b != null) {
            k k2 = k.a((com.mbridge.msdk.foundation.same.net.a.a)a2);
            this.b.execute((Runnable)new a(i2, k2));
        }
    }

    public final void a(i<?> i2, k<?> k2) {
        Executor executor = this.b;
        if (executor != null) {
            executor.execute((Runnable)new a(i2, k2));
        }
    }

    public final void b(final i<?> i2) {
        Executor executor = this.b;
        if (executor != null) {
            executor.execute(new Runnable(){

                public final void run() {
                    i2.n();
                }
            });
        }
    }

    public final void c(final i<?> i2) {
        Executor executor = this.b;
        if (executor != null) {
            executor.execute(new Runnable(){

                public final void run() {
                    i2.o();
                }
            });
        }
    }

    public final void d(final i<?> i2) {
        Executor executor = this.b;
        if (executor != null) {
            executor.execute(new Runnable(){

                public final void run() {
                    i2.r();
                }
            });
        }
    }

    public final void e(final i<?> i2) {
        Executor executor = this.b;
        if (executor != null) {
            executor.execute(new Runnable(){

                public final void run() {
                    i2.q();
                }
            });
        }
    }

    private final class a
    implements Runnable {
        private final i b;
        private final k c;

        public a(i i2, k k2) {
            this.b = i2;
            this.c = k2;
        }

        public final void run() {
            if (this.b.c()) {
                this.b.a("canceled-at-delivery");
                this.b.n();
                return;
            }
            boolean bl = this.c.b == null;
            if (bl) {
                this.b.a(this.c);
            } else {
                this.b.a(this.c.b);
            }
            this.b.a("done");
            this.b.p();
        }
    }

}

