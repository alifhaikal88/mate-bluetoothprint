/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  com.applovin.exoplayer2.d.g$a$
 *  com.applovin.exoplayer2.d.g$a$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.d.g$a$$ExternalSyntheticLambda1
 *  com.applovin.exoplayer2.d.g$a$$ExternalSyntheticLambda2
 *  com.applovin.exoplayer2.d.g$a$$ExternalSyntheticLambda3
 *  com.applovin.exoplayer2.d.g$a$$ExternalSyntheticLambda4
 *  com.applovin.exoplayer2.d.g$a$$ExternalSyntheticLambda5
 *  com.applovin.exoplayer2.l.ai
 *  java.lang.Deprecated
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.util.concurrent.CopyOnWriteArrayList
 */
package com.applovin.exoplayer2.d;

import android.os.Handler;
import com.applovin.exoplayer2.d.g$a$;
import com.applovin.exoplayer2.h.p;
import com.applovin.exoplayer2.l.ai;
import java.util.concurrent.CopyOnWriteArrayList;

public interface g {
    public void a(int var1, p.a var2);

    public void a(int var1, p.a var2, int var3);

    public void a(int var1, p.a var2, Exception var3);

    public void b(int var1, p.a var2);

    public void c(int var1, p.a var2);

    public void d(int var1, p.a var2);

    @Deprecated
    public void e(int var1, p.a var2);

    /*
     * Illegal identifiers - consider using --renameillegalidents true
     */
    public static class com.applovin.exoplayer2.d.g$a {
        public final int a;
        public final p.a b;
        private final CopyOnWriteArrayList<a> c;

        public static /* synthetic */ void $r8$lambda$LZWb8gVCI2BXIsKthkvHGXWOQ5U(com.applovin.exoplayer2.d.g$a a2, g g2, Exception exception) {
            a2.a(g2, exception);
        }

        public static /* synthetic */ void $r8$lambda$NOXs6kDRz5DOTRaRjpMgrTy1AAg(com.applovin.exoplayer2.d.g$a a2, g g2, int n2) {
            a2.a(g2, n2);
        }

        public static /* synthetic */ void $r8$lambda$_ZPrPf1ql4qo7e28gkHsv8V3STI(com.applovin.exoplayer2.d.g$a a2, g g2) {
            a2.b(g2);
        }

        public static /* synthetic */ void $r8$lambda$gBZ25-zVkgxGJQDdbRmgAZIUzg4(com.applovin.exoplayer2.d.g$a a2, g g2) {
            a2.e(g2);
        }

        public static /* synthetic */ void $r8$lambda$pRrwV8d8W91ZzygRNx-64jtfenw(com.applovin.exoplayer2.d.g$a a2, g g2) {
            a2.c(g2);
        }

        public static /* synthetic */ void $r8$lambda$uA2wnEaUMF6EMiLPhISyolYzc8E(com.applovin.exoplayer2.d.g$a a2, g g2) {
            a2.d(g2);
        }

        public com.applovin.exoplayer2.d.g$a() {
            this((CopyOnWriteArrayList<a>)new CopyOnWriteArrayList(), 0, null);
        }

        private com.applovin.exoplayer2.d.g$a(CopyOnWriteArrayList<a> copyOnWriteArrayList, int n2, p.a a2) {
            this.c = copyOnWriteArrayList;
            this.a = n2;
            this.b = a2;
        }

        private /* synthetic */ void a(g g2, int n2) {
            g2.e(this.a, this.b);
            g2.a(this.a, this.b, n2);
        }

        private /* synthetic */ void a(g g2, Exception exception) {
            g2.a(this.a, this.b, exception);
        }

        private /* synthetic */ void b(g g2) {
            g2.d(this.a, this.b);
        }

        private /* synthetic */ void c(g g2) {
            g2.c(this.a, this.b);
        }

        private /* synthetic */ void d(g g2) {
            g2.b(this.a, this.b);
        }

        private /* synthetic */ void e(g g2) {
            g2.a(this.a, this.b);
        }

        public com.applovin.exoplayer2.d.g$a a(int n2, p.a a2) {
            return new com.applovin.exoplayer2.d.g$a(this.c, n2, a2);
        }

        public void a() {
            for (a a2 : this.c) {
                g g2 = a2.b;
                ai.a((Handler)a2.a, (Runnable)new a$$ExternalSyntheticLambda1(this, g2));
            }
        }

        public void a(int n2) {
            for (a a2 : this.c) {
                g g2 = a2.b;
                ai.a((Handler)a2.a, (Runnable)new a$$ExternalSyntheticLambda4(this, g2, n2));
            }
        }

        public void a(Handler handler, g g2) {
            com.applovin.exoplayer2.l.a.b(handler);
            com.applovin.exoplayer2.l.a.b(g2);
            this.c.add((Object)new a(handler, g2));
        }

        public void a(g g2) {
            for (a a2 : this.c) {
                if (a2.b != g2) continue;
                this.c.remove((Object)a2);
            }
        }

        public void a(Exception exception) {
            for (a a2 : this.c) {
                g g2 = a2.b;
                ai.a((Handler)a2.a, (Runnable)new a$$ExternalSyntheticLambda5(this, g2, exception));
            }
        }

        public void b() {
            for (a a2 : this.c) {
                g g2 = a2.b;
                ai.a((Handler)a2.a, (Runnable)new a$$ExternalSyntheticLambda3(this, g2));
            }
        }

        public void c() {
            for (a a2 : this.c) {
                g g2 = a2.b;
                ai.a((Handler)a2.a, (Runnable)new a$$ExternalSyntheticLambda2(this, g2));
            }
        }

        public void d() {
            for (a a2 : this.c) {
                g g2 = a2.b;
                ai.a((Handler)a2.a, (Runnable)new a$$ExternalSyntheticLambda0(this, g2));
            }
        }

        private static final class a {
            public Handler a;
            public g b;

            public a(Handler handler, g g2) {
                this.a = handler;
                this.b = g2;
            }
        }

    }

}

