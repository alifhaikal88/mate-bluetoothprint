/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  com.applovin.exoplayer2.k.aa
 *  com.applovin.exoplayer2.k.d$a$a$
 *  com.applovin.exoplayer2.k.d$a$a$$ExternalSyntheticLambda0
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.util.concurrent.CopyOnWriteArrayList
 */
package com.applovin.exoplayer2.k;

import android.os.Handler;
import com.applovin.exoplayer2.k.aa;
import com.applovin.exoplayer2.k.d$a$a$;
import java.util.concurrent.CopyOnWriteArrayList;

public interface d {
    public aa a();

    public void a(Handler var1, a var2);

    public void a(a var1);

    public static interface com.applovin.exoplayer2.k.d$a {
        public void b(int var1, long var2, long var4);

        public static final class com.applovin.exoplayer2.k.d$a$a {
            private final CopyOnWriteArrayList<a> a = new CopyOnWriteArrayList();

            public static /* synthetic */ void $r8$lambda$O92mDE_by3QqFgydQODUl_Vr7Ug(a a2, int n2, long l2, long l3) {
                com.applovin.exoplayer2.k.d$a$a.a(a2, n2, l2, l3);
            }

            private static /* synthetic */ void a(a a2, int n2, long l2, long l3) {
                a2.b.b(n2, l2, l3);
            }

            public void a(int n2, long l2, long l3) {
                for (a a2 : this.a) {
                    if (a2.c) continue;
                    Handler handler = a2.a;
                    a$a$$ExternalSyntheticLambda0 externalSyntheticLambda0 = new a$a$$ExternalSyntheticLambda0(a2, n2, l2, l3);
                    handler.post((Runnable)externalSyntheticLambda0);
                }
            }

            public void a(Handler handler, com.applovin.exoplayer2.k.d$a a2) {
                com.applovin.exoplayer2.l.a.b(handler);
                com.applovin.exoplayer2.l.a.b(a2);
                this.a(a2);
                this.a.add((Object)new a(handler, a2));
            }

            public void a(com.applovin.exoplayer2.k.d$a a2) {
                for (a a3 : this.a) {
                    if (a3.b != a2) continue;
                    a3.a();
                    this.a.remove((Object)a3);
                }
            }

            private static final class a {
                private final Handler a;
                private final com.applovin.exoplayer2.k.d$a b;
                private boolean c;

                public a(Handler handler, com.applovin.exoplayer2.k.d$a a2) {
                    this.a = handler;
                    this.b = a2;
                }

                public void a() {
                    this.c = true;
                }
            }

        }

    }

}

