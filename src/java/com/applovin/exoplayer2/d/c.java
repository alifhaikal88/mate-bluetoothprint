/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.media.ResourceBusyException
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.Message
 *  android.os.SystemClock
 *  com.applovin.exoplayer2.common.a.aq
 *  com.applovin.exoplayer2.common.a.ax
 *  com.applovin.exoplayer2.common.a.w
 *  com.applovin.exoplayer2.d.b
 *  com.applovin.exoplayer2.d.b$a
 *  com.applovin.exoplayer2.d.b$b
 *  com.applovin.exoplayer2.d.c$e$
 *  com.applovin.exoplayer2.d.c$e$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.d.c$e$$ExternalSyntheticLambda1
 *  com.applovin.exoplayer2.d.c$g$
 *  com.applovin.exoplayer2.d.c$g$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.d.h
 *  com.applovin.exoplayer2.d.h$a
 *  com.applovin.exoplayer2.d.l
 *  com.applovin.exoplayer2.d.m
 *  com.applovin.exoplayer2.d.m$b
 *  com.applovin.exoplayer2.d.m$c
 *  com.applovin.exoplayer2.d.n
 *  com.applovin.exoplayer2.d.r
 *  com.applovin.exoplayer2.h
 *  com.applovin.exoplayer2.k.r
 *  com.applovin.exoplayer2.k.v
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.q
 *  com.applovin.exoplayer2.l.u
 *  com.applovin.exoplayer2.v
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Set
 *  java.util.UUID
 */
package com.applovin.exoplayer2.d;

import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.applovin.exoplayer2.common.a.aq;
import com.applovin.exoplayer2.common.a.ax;
import com.applovin.exoplayer2.common.a.s;
import com.applovin.exoplayer2.common.a.w;
import com.applovin.exoplayer2.d.b;
import com.applovin.exoplayer2.d.c$e$;
import com.applovin.exoplayer2.d.c$g$;
import com.applovin.exoplayer2.d.e;
import com.applovin.exoplayer2.d.f;
import com.applovin.exoplayer2.d.g;
import com.applovin.exoplayer2.d.h;
import com.applovin.exoplayer2.d.l;
import com.applovin.exoplayer2.d.m;
import com.applovin.exoplayer2.d.n;
import com.applovin.exoplayer2.d.o;
import com.applovin.exoplayer2.d.r;
import com.applovin.exoplayer2.h;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.u;
import com.applovin.exoplayer2.v;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public class c
implements com.applovin.exoplayer2.d.h {
    volatile c a;
    private final UUID d;
    private final m.c e;
    private final r f;
    private final HashMap<String, String> g;
    private final boolean h;
    private final int[] i;
    private final boolean j;
    private final f k;
    private final com.applovin.exoplayer2.k.v l;
    private final g m;
    private final long n;
    private final List<com.applovin.exoplayer2.d.b> o;
    private final Set<e> p;
    private final Set<com.applovin.exoplayer2.d.b> q;
    private int r;
    private m s;
    private com.applovin.exoplayer2.d.b t;
    private com.applovin.exoplayer2.d.b u;
    private Looper v;
    private Handler w;
    private int x;
    private byte[] y;

    private c(UUID uUID, m.c c2, r r2, HashMap<String, String> hashMap, boolean bl, int[] arrn, boolean bl2, com.applovin.exoplayer2.k.v v2, long l2) {
        com.applovin.exoplayer2.l.a.b(uUID);
        com.applovin.exoplayer2.l.a.a(true ^ h.b.equals((Object)uUID), (Object)"Use C.CLEARKEY_UUID instead");
        this.d = uUID;
        this.e = c2;
        this.f = r2;
        this.g = hashMap;
        this.h = bl;
        this.i = arrn;
        this.j = bl2;
        this.l = v2;
        this.k = new f();
        this.m = new g();
        this.x = 0;
        this.o = new ArrayList();
        this.p = aq.b();
        this.q = aq.b();
        this.n = l2;
    }

    private com.applovin.exoplayer2.d.b a(List<e.a> list, boolean bl, g.a a2) {
        com.applovin.exoplayer2.l.a.b(this.s);
        boolean bl2 = bl | this.j;
        com.applovin.exoplayer2.d.b b2 = new com.applovin.exoplayer2.d.b(this.d, this.s, (b.a)this.k, (b.b)this.m, list, this.x, bl2, bl, this.y, this.g, this.f, com.applovin.exoplayer2.l.a.b(this.v), this.l);
        b2.a(a2);
        if (this.n != -9223372036854775807L) {
            b2.a(null);
        }
        return b2;
    }

    private com.applovin.exoplayer2.d.b a(List<e.a> list, boolean bl, g.a a2, boolean bl2) {
        com.applovin.exoplayer2.d.b b2 = this.a(list, bl, a2);
        if (c.a((com.applovin.exoplayer2.d.f)b2) && !this.q.isEmpty()) {
            this.c();
            this.a((com.applovin.exoplayer2.d.f)b2, a2);
            b2 = this.a(list, bl, a2);
        }
        if (c.a((com.applovin.exoplayer2.d.f)b2) && bl2 && !this.p.isEmpty()) {
            this.d();
            if (!this.q.isEmpty()) {
                this.c();
            }
            this.a((com.applovin.exoplayer2.d.f)b2, a2);
            b2 = this.a(list, bl, a2);
        }
        return b2;
    }

    private com.applovin.exoplayer2.d.f a(int n2, boolean bl) {
        m m2 = com.applovin.exoplayer2.l.a.b(this.s);
        boolean bl2 = m2.d() == 2 && n.a;
        if (!bl2 && ai.a((int[])this.i, (int)n2) != -1) {
            if (m2.d() == 1) {
                return null;
            }
            com.applovin.exoplayer2.d.b b2 = this.t;
            if (b2 == null) {
                com.applovin.exoplayer2.d.b b3 = this.a(s.<e.a>g(), true, null, bl);
                this.o.add((Object)b3);
                this.t = b3;
            } else {
                b2.a(null);
            }
            return this.t;
        }
        return null;
    }

    private com.applovin.exoplayer2.d.f a(Looper looper, g.a a2, v v2, boolean bl) {
        List<e.a> list;
        com.applovin.exoplayer2.d.b b2;
        block10 : {
            this.b(looper);
            if (v2.o == null) {
                return this.a(u.e((String)v2.l), bl);
            }
            if (this.y == null) {
                list = c.a(com.applovin.exoplayer2.l.a.b(v2.o), this.d, false);
                if (list.isEmpty()) {
                    d d2 = new d(this.d);
                    q.c((String)"DefaultDrmSessionMgr", (String)"DRM error", (Throwable)d2);
                    if (a2 != null) {
                        a2.a(d2);
                    }
                    return new l(new f.a((Throwable)d2, 6003));
                }
            } else {
                list = null;
            }
            if (!this.h) {
                b2 = this.u;
            } else {
                com.applovin.exoplayer2.d.b b3;
                Iterator iterator = this.o.iterator();
                do {
                    boolean bl2 = iterator.hasNext();
                    b2 = null;
                    if (!bl2) break block10;
                    b3 = (com.applovin.exoplayer2.d.b)iterator.next();
                } while (!ai.a((Object)b3.a, list));
                b2 = b3;
            }
        }
        if (b2 == null) {
            com.applovin.exoplayer2.d.b b4 = this.a(list, false, a2, bl);
            if (!this.h) {
                this.u = b4;
            }
            this.o.add((Object)b4);
            return b4;
        }
        b2.a(a2);
        return b2;
    }

    private static List<e.a> a(com.applovin.exoplayer2.d.e e2, UUID uUID, boolean bl) {
        ArrayList arrayList = new ArrayList(e2.b);
        for (int i2 = 0; i2 < e2.b; ++i2) {
            e.a a2 = e2.a(i2);
            boolean bl2 = a2.a(uUID) || h.c.equals((Object)uUID) && a2.a(h.b);
            if (!bl2 || a2.d == null && !bl) continue;
            arrayList.add((Object)a2);
        }
        return arrayList;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Looper looper) {
        c c2 = this;
        synchronized (c2) {
            Looper looper2 = this.v;
            if (looper2 == null) {
                this.v = looper;
                this.w = new Handler(looper);
            } else {
                boolean bl = looper2 == looper;
                com.applovin.exoplayer2.l.a.b(bl);
                com.applovin.exoplayer2.l.a.b(this.w);
            }
            return;
        }
    }

    private void a(com.applovin.exoplayer2.d.f f2, g.a a2) {
        f2.b(a2);
        if (this.n != -9223372036854775807L) {
            f2.b(null);
        }
    }

    private boolean a(com.applovin.exoplayer2.d.e e2) {
        String string;
        if (this.y != null) {
            return true;
        }
        if (c.a(e2, this.d, true).isEmpty()) {
            if (e2.b == 1 && e2.a(0).a(h.b)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("DrmInitData only contains common PSSH SchemeData. Assuming support for: ");
                stringBuilder.append((Object)this.d);
                q.c((String)"DefaultDrmSessionMgr", (String)stringBuilder.toString());
            } else {
                return false;
            }
        }
        if ((string = e2.a) != null) {
            if ("cenc".equals((Object)string)) {
                return true;
            }
            if ("cbcs".equals((Object)string)) {
                return ai.a >= 25;
            }
            if (!"cbc1".equals((Object)string)) {
                return !"cens".equals((Object)string);
            }
            return false;
        }
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean a(com.applovin.exoplayer2.d.f f2) {
        int n2;
        int n3 = f2.c();
        if (n3 != (n2 = 1)) return (boolean)0;
        if (ai.a < 19) return (boolean)n2;
        if (!(com.applovin.exoplayer2.l.a.b(f2.e()).getCause() instanceof ResourceBusyException)) return (boolean)0;
        return (boolean)n2;
    }

    private void b(Looper looper) {
        if (this.a == null) {
            this.a = new c(looper);
        }
    }

    private void c() {
        ax ax2 = w.a(this.q).a();
        while (ax2.hasNext()) {
            ((com.applovin.exoplayer2.d.f)ax2.next()).b(null);
        }
    }

    private void d() {
        ax ax2 = w.a(this.p).a();
        while (ax2.hasNext()) {
            ((e)ax2.next()).release();
        }
    }

    private void e() {
        if (this.s != null && this.r == 0 && this.o.isEmpty() && this.p.isEmpty()) {
            com.applovin.exoplayer2.l.a.b(this.s).c();
            this.s = null;
        }
    }

    public int a(v v2) {
        int n2 = com.applovin.exoplayer2.l.a.b(this.s).d();
        if (v2.o == null) {
            int n3 = u.e((String)v2.l);
            if (ai.a((int[])this.i, (int)n3) != -1) {
                return n2;
            }
            return 0;
        }
        if (this.a(v2.o)) {
            return n2;
        }
        return 1;
    }

    public h.a a(Looper looper, g.a a2, v v2) {
        boolean bl = this.r > 0;
        com.applovin.exoplayer2.l.a.b(bl);
        this.a(looper);
        e e2 = new e(a2);
        e2.a(v2);
        return e2;
    }

    public final void a() {
        int n2 = this.r;
        this.r = n2 + 1;
        if (n2 != 0) {
            return;
        }
        if (this.s == null) {
            m m2;
            this.s = m2 = this.e.acquireExoMediaDrm(this.d);
            m2.a((m.b)new b());
            return;
        }
        if (this.n != -9223372036854775807L) {
            for (int i2 = 0; i2 < this.o.size(); ++i2) {
                ((com.applovin.exoplayer2.d.b)this.o.get(i2)).a(null);
            }
        }
    }

    public void a(int n2, byte[] arrby) {
        com.applovin.exoplayer2.l.a.b(this.o.isEmpty());
        if (n2 == 1 || n2 == 3) {
            com.applovin.exoplayer2.l.a.b(arrby);
        }
        this.x = n2;
        this.y = arrby;
    }

    public com.applovin.exoplayer2.d.f b(Looper looper, g.a a2, v v2) {
        boolean bl = this.r > 0;
        com.applovin.exoplayer2.l.a.b(bl);
        this.a(looper);
        return this.a(looper, a2, v2, true);
    }

    public final void b() {
        int n2;
        this.r = n2 = -1 + this.r;
        if (n2 != 0) {
            return;
        }
        if (this.n != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.o);
            for (int i2 = 0; i2 < arrayList.size(); ++i2) {
                ((com.applovin.exoplayer2.d.b)arrayList.get(i2)).b(null);
            }
        }
        this.d();
        this.e();
    }

    public static final class a {
        private final HashMap<String, String> a = new HashMap();
        private UUID b = h.d;
        private m.c c = o.a;
        private boolean d;
        private int[] e = new int[0];
        private boolean f;
        private com.applovin.exoplayer2.k.v g = new com.applovin.exoplayer2.k.r();
        private long h = 300000L;

        public a a(UUID uUID, m.c c2) {
            this.b = com.applovin.exoplayer2.l.a.b(uUID);
            this.c = com.applovin.exoplayer2.l.a.b(c2);
            return this;
        }

        public a a(boolean bl) {
            this.d = bl;
            return this;
        }

        public /* varargs */ a a(int ... arrn) {
            int n2 = arrn.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                int n3 = arrn[i2];
                int n4 = 1;
                if (n3 != 2 && n3 != n4) {
                    n4 = 0;
                }
                com.applovin.exoplayer2.l.a.a((boolean)n4);
            }
            this.e = (int[])arrn.clone();
            return this;
        }

        public c a(r r2) {
            c c2 = new c(this.b, this.c, r2, this.a, this.d, this.e, this.f, this.g, this.h);
            return c2;
        }

        public a b(boolean bl) {
            this.f = bl;
            return this;
        }
    }

    private class b
    implements m.b {
        private b() {
        }

        public void a(m m2, byte[] arrby, int n2, int n3, byte[] arrby2) {
            com.applovin.exoplayer2.l.a.b(c.this.a).obtainMessage(n2, (Object)arrby).sendToTarget();
        }
    }

    private class c
    extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        public void handleMessage(Message message) {
            byte[] arrby = (byte[])message.obj;
            if (arrby == null) {
                return;
            }
            for (com.applovin.exoplayer2.d.b b2 : c.this.o) {
                if (!b2.a(arrby)) continue;
                b2.a(message.what);
                break;
            }
        }
    }

    public static final class d
    extends Exception {
        private d(UUID uUID) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Media does not support uuid: ");
            stringBuilder.append((Object)uUID);
            super(stringBuilder.toString());
        }
    }

    /*
     * Illegal identifiers - consider using --renameillegalidents true
     */
    private class e
    implements h.a {
        private final g.a c;
        private com.applovin.exoplayer2.d.f d;
        private boolean e;

        public static /* synthetic */ void $r8$lambda$OtL_IdS5lqtj6Dk8Hgb1CkJdi3c(e e2) {
            e2.a();
        }

        public static /* synthetic */ void $r8$lambda$p5dpd2SSjUDHalkedv2V-PxcxAo(e e2, v v2) {
            e2.b(v2);
        }

        public e(g.a a2) {
            this.c = a2;
        }

        private /* synthetic */ void a() {
            if (this.e) {
                return;
            }
            com.applovin.exoplayer2.d.f f2 = this.d;
            if (f2 != null) {
                f2.b(this.c);
            }
            c.this.p.remove((Object)this);
            this.e = true;
        }

        private /* synthetic */ void b(v v2) {
            if (c.this.r != 0) {
                if (this.e) {
                    return;
                }
                c c2 = c.this;
                this.d = c2.a(com.applovin.exoplayer2.l.a.b(c2.v), this.c, v2, false);
                c.this.p.add((Object)this);
            }
        }

        public void a(v v2) {
            com.applovin.exoplayer2.l.a.b(c.this.w).post((Runnable)new e$$ExternalSyntheticLambda1(this, v2));
        }

        public void release() {
            ai.a((Handler)com.applovin.exoplayer2.l.a.b(c.this.w), (Runnable)new e$$ExternalSyntheticLambda0(this));
        }
    }

    private class f
    implements b.a {
        private final Set<com.applovin.exoplayer2.d.b> b = new HashSet();
        private com.applovin.exoplayer2.d.b c;

        public void a() {
            this.c = null;
            s<com.applovin.exoplayer2.d.b> s2 = s.a(this.b);
            this.b.clear();
            ax<com.applovin.exoplayer2.d.b> ax2 = s2.a();
            while (ax2.hasNext()) {
                ((com.applovin.exoplayer2.d.b)ax2.next()).b();
            }
        }

        public void a(com.applovin.exoplayer2.d.b b2) {
            this.b.add((Object)b2);
            if (this.c != null) {
                return;
            }
            this.c = b2;
            b2.a();
        }

        public void a(Exception exception, boolean bl) {
            this.c = null;
            s<com.applovin.exoplayer2.d.b> s2 = s.a(this.b);
            this.b.clear();
            ax<com.applovin.exoplayer2.d.b> ax2 = s2.a();
            while (ax2.hasNext()) {
                ((com.applovin.exoplayer2.d.b)ax2.next()).a(exception, bl);
            }
        }

        public void b(com.applovin.exoplayer2.d.b b2) {
            this.b.remove((Object)b2);
            if (this.c == b2) {
                this.c = null;
                if (!this.b.isEmpty()) {
                    com.applovin.exoplayer2.d.b b3;
                    this.c = b3 = (com.applovin.exoplayer2.d.b)this.b.iterator().next();
                    b3.a();
                }
            }
        }
    }

    private class g
    implements b.b {
        public static /* synthetic */ void $r8$lambda$pfmcnHTy2QMj4dIvUUnaCuDRl2k(com.applovin.exoplayer2.d.b b2) {
            b2.b(null);
        }

        private g() {
        }

        public void a(com.applovin.exoplayer2.d.b b2, int n2) {
            if (c.this.n != -9223372036854775807L) {
                c.this.q.remove((Object)b2);
                com.applovin.exoplayer2.l.a.b(c.this.w).removeCallbacksAndMessages((Object)b2);
            }
        }

        public void b(com.applovin.exoplayer2.d.b b2, int n2) {
            if (n2 == 1 && c.this.r > 0 && c.this.n != -9223372036854775807L) {
                c.this.q.add((Object)b2);
                com.applovin.exoplayer2.l.a.b(c.this.w).postAtTime((Runnable)new g$$ExternalSyntheticLambda0(b2), (Object)b2, SystemClock.uptimeMillis() + c.this.n);
            } else if (n2 == 0) {
                c.this.o.remove((Object)b2);
                if (c.this.t == b2) {
                    c.this.t = null;
                }
                if (c.this.u == b2) {
                    c.this.u = null;
                }
                c.this.k.b(b2);
                if (c.this.n != -9223372036854775807L) {
                    com.applovin.exoplayer2.l.a.b(c.this.w).removeCallbacksAndMessages((Object)b2);
                    c.this.q.remove((Object)b2);
                }
            }
            c.this.e();
        }
    }

}

