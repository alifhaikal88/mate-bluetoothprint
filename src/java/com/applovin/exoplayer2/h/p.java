/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  com.applovin.exoplayer2.ab
 *  com.applovin.exoplayer2.ba
 *  com.applovin.exoplayer2.d.g
 *  com.applovin.exoplayer2.h.q
 *  com.applovin.exoplayer2.k.aa
 *  com.applovin.exoplayer2.k.b
 *  java.io.IOException
 *  java.lang.Object
 */
package com.applovin.exoplayer2.h;

import android.os.Handler;
import com.applovin.exoplayer2.ab;
import com.applovin.exoplayer2.ba;
import com.applovin.exoplayer2.d.g;
import com.applovin.exoplayer2.h.n;
import com.applovin.exoplayer2.h.o;
import com.applovin.exoplayer2.h.q;
import com.applovin.exoplayer2.k.aa;
import java.io.IOException;

public interface p {
    public void a(Handler var1, g var2);

    public void a(Handler var1, q var2);

    public void a(g var1);

    public void a(n var1);

    public void a(b var1);

    public void a(b var1, aa var2);

    public void a(q var1);

    public n b(a var1, com.applovin.exoplayer2.k.b var2, long var3);

    public void b(b var1);

    public void c(b var1);

    public void e() throws IOException;

    public ab g();

    public ba h();

    public boolean i();

    public static final class a
    extends o {
        public a(o o2) {
            super(o2);
        }

        public a(Object object) {
            super(object);
        }

        public a(Object object, int n2, int n3, long l2) {
            super(object, n2, n3, l2);
        }

        public a(Object object, long l2, int n2) {
            super(object, l2, n2);
        }

        @Override
        public /* synthetic */ o a(Object object) {
            return this.b(object);
        }

        public a b(Object object) {
            return new a(super.a(object));
        }
    }

    public static interface b {
        public void onSourceInfoRefreshed(p var1, ba var2);
    }

}

