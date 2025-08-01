/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.SystemClock
 *  com.applovin.exoplayer2.c.e
 *  com.applovin.exoplayer2.c.h
 *  java.lang.Deprecated
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.applovin.exoplayer2.m;

import android.os.Handler;
import android.os.SystemClock;
import com.applovin.exoplayer2.c.e;
import com.applovin.exoplayer2.c.h;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.m.n$a$$ExternalSyntheticLambda0;
import com.applovin.exoplayer2.m.n$a$$ExternalSyntheticLambda1;
import com.applovin.exoplayer2.m.n$a$$ExternalSyntheticLambda2;
import com.applovin.exoplayer2.m.n$a$$ExternalSyntheticLambda3;
import com.applovin.exoplayer2.m.n$a$$ExternalSyntheticLambda4;
import com.applovin.exoplayer2.m.n$a$$ExternalSyntheticLambda5;
import com.applovin.exoplayer2.m.n$a$$ExternalSyntheticLambda6;
import com.applovin.exoplayer2.m.n$a$$ExternalSyntheticLambda7;
import com.applovin.exoplayer2.m.n$a$$ExternalSyntheticLambda8;
import com.applovin.exoplayer2.m.n$a$$ExternalSyntheticLambda9;
import com.applovin.exoplayer2.m.o;
import com.applovin.exoplayer2.v;

public interface n {
    public void a(int var1, long var2);

    public void a(long var1, int var3);

    public void a(e var1);

    public void a(o var1);

    public void a(v var1, h var2);

    public void a(Exception var1);

    public void a(Object var1, long var2);

    public void a(String var1);

    public void a(String var1, long var2, long var4);

    @Deprecated
    public void a_(v var1);

    public void b(e var1);

    /*
     * Illegal identifiers - consider using --renameillegalidents true
     */
    public static final class a {
        private final Handler a;
        private final n b;

        public static /* synthetic */ void $r8$lambda$1H3HgAEnFuQl4uzx5qfYy7XjZsM(a a2, Exception exception) {
            a2.b(exception);
        }

        public static /* synthetic */ void $r8$lambda$9ly7arCgfwxJmMdReEFk27R4fWo(a a2, String string2, long l2, long l3) {
            a2.b(string2, l2, l3);
        }

        public static /* synthetic */ void $r8$lambda$G_t9j8dbOXIeuAT-aBPQB-kwJjI(a a2, v v2, h h2) {
            a2.b(v2, h2);
        }

        public static /* synthetic */ void $r8$lambda$JzYRRbXlz7KbgQgaU6QXpb2vzrc(a a2, e e2) {
            a2.c(e2);
        }

        public static /* synthetic */ void $r8$lambda$LZy3uunMFhpaGDOzAfgUOxB3VGE(a a2, e e2) {
            a2.d(e2);
        }

        public static /* synthetic */ void $r8$lambda$Q99S3DUuF_XYHe-u0ZZ8FxrXyzA(a a2, String string2) {
            a2.b(string2);
        }

        public static /* synthetic */ void $r8$lambda$Si5hstjtw3hL1-T1c1O3mF4yfz4(a a2, int n2, long l2) {
            a2.b(n2, l2);
        }

        public static /* synthetic */ void $r8$lambda$Tkf2zkRT4TjTA79DJdRxY9LZvuI(a a2, o o2) {
            a2.b(o2);
        }

        public static /* synthetic */ void $r8$lambda$XVE_o9DQ0gG-9UO1kjbRsrJZHOk(a a2, long l2, int n2) {
            a2.b(l2, n2);
        }

        public static /* synthetic */ void $r8$lambda$yDBJYWjZK07tCEwqSzqNnl-rpk4(a a2, Object object, long l2) {
            a2.a(object, l2);
        }

        public a(Handler handler, n n2) {
            Handler handler2 = n2 != null ? com.applovin.exoplayer2.l.a.b(handler) : null;
            this.a = handler2;
            this.b = n2;
        }

        private /* synthetic */ void a(Object object, long l2) {
            ai.a(this.b).a(object, l2);
        }

        private /* synthetic */ void b(int n2, long l2) {
            ai.a(this.b).a(n2, l2);
        }

        private /* synthetic */ void b(long l2, int n2) {
            ai.a(this.b).a(l2, n2);
        }

        private /* synthetic */ void b(o o2) {
            ai.a(this.b).a(o2);
        }

        private /* synthetic */ void b(v v2, h h2) {
            ai.a(this.b).a_(v2);
            ai.a(this.b).a(v2, h2);
        }

        private /* synthetic */ void b(Exception exception) {
            ai.a(this.b).a(exception);
        }

        private /* synthetic */ void b(String string2) {
            ai.a(this.b).a(string2);
        }

        private /* synthetic */ void b(String string2, long l2, long l3) {
            ai.a(this.b).a(string2, l2, l3);
        }

        private /* synthetic */ void c(e e2) {
            e2.a();
            ai.a(this.b).b(e2);
        }

        private /* synthetic */ void d(e e2) {
            ai.a(this.b).a(e2);
        }

        public void a(int n2, long l2) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post((Runnable)new n$a$$ExternalSyntheticLambda0(this, n2, l2));
            }
        }

        public void a(long l2, int n2) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post((Runnable)new n$a$$ExternalSyntheticLambda1(this, l2, n2));
            }
        }

        public void a(e e2) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post((Runnable)new n$a$$ExternalSyntheticLambda3(this, e2));
            }
        }

        public void a(o o2) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post((Runnable)new n$a$$ExternalSyntheticLambda4(this, o2));
            }
        }

        public void a(v v2, h h2) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post((Runnable)new n$a$$ExternalSyntheticLambda5(this, v2, h2));
            }
        }

        public void a(Exception exception) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post((Runnable)new n$a$$ExternalSyntheticLambda6(this, exception));
            }
        }

        public void a(Object object) {
            if (this.a != null) {
                long l2 = SystemClock.elapsedRealtime();
                this.a.post((Runnable)new n$a$$ExternalSyntheticLambda7(this, object, l2));
            }
        }

        public void a(String string2) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post((Runnable)new n$a$$ExternalSyntheticLambda8(this, string2));
            }
        }

        public void a(String string2, long l2, long l3) {
            Handler handler = this.a;
            if (handler != null) {
                n$a$$ExternalSyntheticLambda9 n$a$$ExternalSyntheticLambda9 = new n$a$$ExternalSyntheticLambda9(this, string2, l2, l3);
                handler.post((Runnable)n$a$$ExternalSyntheticLambda9);
            }
        }

        public void b(e e2) {
            e2.a();
            Handler handler = this.a;
            if (handler != null) {
                handler.post((Runnable)new n$a$$ExternalSyntheticLambda2(this, e2));
            }
        }
    }

}

