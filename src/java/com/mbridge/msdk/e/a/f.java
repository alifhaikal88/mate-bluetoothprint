/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.concurrent.Executor
 */
package com.mbridge.msdk.e.a;

import android.os.Handler;
import com.mbridge.msdk.e.a.m;
import com.mbridge.msdk.e.a.o;
import com.mbridge.msdk.e.a.q;
import com.mbridge.msdk.e.a.u;
import java.util.concurrent.Executor;

public final class f
implements q {
    private final Executor a;

    public f(final Handler handler) {
        this.a = new Executor(){

            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        };
    }

    public f(Executor executor) {
        this.a = executor;
    }

    @Override
    public final void a(m<?> m2, o<?> o2) {
        this.a(m2, o2, null);
    }

    @Override
    public final void a(m<?> m2, o<?> o2, Runnable runnable) {
        m2.s();
        this.a.execute((Runnable)new a(m2, o2, runnable));
    }

    @Override
    public final void a(m<?> m2, u u2) {
        o o2 = o.a(u2);
        this.a.execute((Runnable)new a(m2, o2, null));
    }

    private static final class a
    implements Runnable {
        private final m a;
        private final o b;
        private final Runnable c;

        public a(m m2, o o2, Runnable runnable) {
            this.a = m2;
            this.b = o2;
            this.c = runnable;
        }

        public final void run() {
            if (this.a.l()) {
                this.a.a("canceled-at-delivery");
                return;
            }
            if (this.b.a()) {
                this.a.a(this.b.a);
            } else {
                this.a.a(this.b.c);
            }
            if (!this.b.d) {
                this.a.a("done");
            }
            Runnable runnable = this.c;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

}

