/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  com.applovin.exoplayer2.h.q$a$
 *  com.applovin.exoplayer2.h.q$a$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.h.q$a$$ExternalSyntheticLambda1
 *  com.applovin.exoplayer2.h.q$a$$ExternalSyntheticLambda2
 *  com.applovin.exoplayer2.h.q$a$$ExternalSyntheticLambda3
 *  com.applovin.exoplayer2.h.q$a$$ExternalSyntheticLambda4
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.util.concurrent.CopyOnWriteArrayList
 */
package com.applovin.exoplayer2.h;

import android.os.Handler;
import com.applovin.exoplayer2.h;
import com.applovin.exoplayer2.h.j;
import com.applovin.exoplayer2.h.m;
import com.applovin.exoplayer2.h.p;
import com.applovin.exoplayer2.h.q$a$;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.v;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

public interface q {
    public void a(int var1, p.a var2, j var3, m var4);

    public void a(int var1, p.a var2, j var3, m var4, IOException var5, boolean var6);

    public void a(int var1, p.a var2, m var3);

    public void b(int var1, p.a var2, j var3, m var4);

    public void c(int var1, p.a var2, j var3, m var4);

    /*
     * Illegal identifiers - consider using --renameillegalidents true
     */
    public static class com.applovin.exoplayer2.h.q$a {
        public final int a;
        public final p.a b;
        private final CopyOnWriteArrayList<a> c;
        private final long d;

        public static /* synthetic */ void $r8$lambda$BT8fnZmInhJnthnZdwSEfEAuW0Q(com.applovin.exoplayer2.h.q$a a2, q q2, j j2, m m2) {
            a2.c(q2, j2, m2);
        }

        public static /* synthetic */ void $r8$lambda$BVDxWAVEJWEgC_hJOHRr-nb4QT4(com.applovin.exoplayer2.h.q$a a2, q q2, j j2, m m2) {
            a2.a(q2, j2, m2);
        }

        public static /* synthetic */ void $r8$lambda$ITsJWI0-hLUuGLjUTR_i35ykUYA(com.applovin.exoplayer2.h.q$a a2, q q2, m m2) {
            a2.a(q2, m2);
        }

        public static /* synthetic */ void $r8$lambda$qqIPc1nnVzIyoZItoZxi1zNhy_k(com.applovin.exoplayer2.h.q$a a2, q q2, j j2, m m2, IOException iOException, boolean bl) {
            a2.a(q2, j2, m2, iOException, bl);
        }

        public static /* synthetic */ void $r8$lambda$z2AJHxiwslSUb8go-c8LXuBtTh4(com.applovin.exoplayer2.h.q$a a2, q q2, j j2, m m2) {
            a2.b(q2, j2, m2);
        }

        public com.applovin.exoplayer2.h.q$a() {
            this((CopyOnWriteArrayList<a>)new CopyOnWriteArrayList(), 0, null, 0L);
        }

        private com.applovin.exoplayer2.h.q$a(CopyOnWriteArrayList<a> copyOnWriteArrayList, int n2, p.a a2, long l2) {
            this.c = copyOnWriteArrayList;
            this.a = n2;
            this.b = a2;
            this.d = l2;
        }

        private long a(long l2) {
            long l3 = h.a(l2);
            if (l3 == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return l3 + this.d;
        }

        private /* synthetic */ void a(q q2, j j2, m m2) {
            q2.c(this.a, this.b, j2, m2);
        }

        private /* synthetic */ void a(q q2, j j2, m m2, IOException iOException, boolean bl) {
            q2.a(this.a, this.b, j2, m2, iOException, bl);
        }

        private /* synthetic */ void a(q q2, m m2) {
            q2.a(this.a, this.b, m2);
        }

        private /* synthetic */ void b(q q2, j j2, m m2) {
            q2.b(this.a, this.b, j2, m2);
        }

        private /* synthetic */ void c(q q2, j j2, m m2) {
            q2.a(this.a, this.b, j2, m2);
        }

        public com.applovin.exoplayer2.h.q$a a(int n2, p.a a2, long l2) {
            com.applovin.exoplayer2.h.q$a a3 = new com.applovin.exoplayer2.h.q$a(this.c, n2, a2, l2);
            return a3;
        }

        public void a(int n2, v v2, int n3, Object object, long l2) {
            m m2 = new m(1, n2, v2, n3, object, this.a(l2), -9223372036854775807L);
            this.a(m2);
        }

        public void a(Handler handler, q q2) {
            com.applovin.exoplayer2.l.a.b(handler);
            com.applovin.exoplayer2.l.a.b(q2);
            this.c.add((Object)new a(handler, q2));
        }

        public void a(j j2, int n2, int n3, v v2, int n4, Object object, long l2, long l3) {
            m m2 = new m(n2, n3, v2, n4, object, this.a(l2), this.a(l3));
            this.a(j2, m2);
        }

        public void a(j j2, int n2, int n3, v v2, int n4, Object object, long l2, long l3, IOException iOException, boolean bl) {
            m m2 = new m(n2, n3, v2, n4, object, this.a(l2), this.a(l3));
            this.a(j2, m2, iOException, bl);
        }

        public void a(j j2, m m2) {
            for (a a2 : this.c) {
                q q2 = a2.b;
                ai.a(a2.a, (Runnable)new a$$ExternalSyntheticLambda0(this, q2, j2, m2));
            }
        }

        public void a(j j2, m m2, IOException iOException, boolean bl) {
            for (a a2 : this.c) {
                q q2 = a2.b;
                Handler handler = a2.a;
                a$$ExternalSyntheticLambda3 externalSyntheticLambda3 = new a$$ExternalSyntheticLambda3(this, q2, j2, m2, iOException, bl);
                ai.a(handler, (Runnable)externalSyntheticLambda3);
            }
        }

        public void a(m m2) {
            for (a a2 : this.c) {
                q q2 = a2.b;
                ai.a(a2.a, (Runnable)new a$$ExternalSyntheticLambda4(this, q2, m2));
            }
        }

        public void a(q q2) {
            for (a a2 : this.c) {
                if (a2.b != q2) continue;
                this.c.remove((Object)a2);
            }
        }

        public void b(j j2, int n2, int n3, v v2, int n4, Object object, long l2, long l3) {
            m m2 = new m(n2, n3, v2, n4, object, this.a(l2), this.a(l3));
            this.b(j2, m2);
        }

        public void b(j j2, m m2) {
            for (a a2 : this.c) {
                q q2 = a2.b;
                ai.a(a2.a, (Runnable)new a$$ExternalSyntheticLambda2(this, q2, j2, m2));
            }
        }

        public void c(j j2, int n2, int n3, v v2, int n4, Object object, long l2, long l3) {
            m m2 = new m(n2, n3, v2, n4, object, this.a(l2), this.a(l3));
            this.c(j2, m2);
        }

        public void c(j j2, m m2) {
            for (a a2 : this.c) {
                q q2 = a2.b;
                ai.a(a2.a, (Runnable)new a$$ExternalSyntheticLambda1(this, q2, j2, m2));
            }
        }

        private static final class a {
            public Handler a;
            public q b;

            public a(Handler handler, q q2) {
                this.a = handler;
                this.b = q2;
            }
        }

    }

}

