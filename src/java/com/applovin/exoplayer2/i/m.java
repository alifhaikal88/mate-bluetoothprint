/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Handler$Callback
 *  android.os.Looper
 *  android.os.Message
 *  com.applovin.exoplayer2.as
 *  com.applovin.exoplayer2.as$-CC
 *  com.applovin.exoplayer2.c.g
 *  com.applovin.exoplayer2.e
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.q
 *  com.applovin.exoplayer2.l.u
 *  com.applovin.exoplayer2.v
 *  com.applovin.exoplayer2.w
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Collections
 *  java.util.List
 */
package com.applovin.exoplayer2.i;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.applovin.exoplayer2.as;
import com.applovin.exoplayer2.e;
import com.applovin.exoplayer2.i.a;
import com.applovin.exoplayer2.i.g;
import com.applovin.exoplayer2.i.h;
import com.applovin.exoplayer2.i.i;
import com.applovin.exoplayer2.i.j;
import com.applovin.exoplayer2.i.k;
import com.applovin.exoplayer2.i.l;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.u;
import com.applovin.exoplayer2.v;
import com.applovin.exoplayer2.w;
import java.util.Collections;
import java.util.List;

public final class m
extends e
implements Handler.Callback {
    private final Handler a;
    private final l b;
    private final i c;
    private final w d;
    private boolean e;
    private boolean f;
    private boolean g;
    private int h;
    private v i;
    private g j;
    private j k;
    private k l;
    private k m;
    private int n;
    private long o;

    public m(l l2, Looper looper) {
        this(l2, looper, i.a);
    }

    public m(l l2, Looper looper, i i2) {
        super(3);
        this.b = com.applovin.exoplayer2.l.a.b(l2);
        Handler handler = looper == null ? null : ai.a((Looper)looper, (Handler.Callback)this);
        this.a = handler;
        this.c = i2;
        this.d = new w();
        this.o = -9223372036854775807L;
    }

    private void B() {
        k k2;
        this.k = null;
        this.n = -1;
        k k3 = this.l;
        if (k3 != null) {
            k3.f();
            this.l = null;
        }
        if ((k2 = this.m) != null) {
            k2.f();
            this.m = null;
        }
    }

    private void C() {
        this.B();
        com.applovin.exoplayer2.l.a.b(this.j).d();
        this.j = null;
        this.h = 0;
    }

    private void D() {
        this.g = true;
        this.j = this.c.b(com.applovin.exoplayer2.l.a.b(this.i));
    }

    private void E() {
        this.C();
        this.D();
    }

    private long F() {
        if (this.n == -1) {
            return Long.MAX_VALUE;
        }
        com.applovin.exoplayer2.l.a.b(this.l);
        if (this.n >= this.l.f_()) {
            return Long.MAX_VALUE;
        }
        return this.l.a(this.n);
    }

    private void G() {
        this.a((List<a>)Collections.emptyList());
    }

    private void a(h h2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Subtitle decoding failed. streamFormat=");
        stringBuilder.append((Object)this.i);
        q.c((String)"TextRenderer", (String)stringBuilder.toString(), (Throwable)h2);
        this.G();
        this.E();
    }

    private void a(List<a> list) {
        Handler handler = this.a;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
            return;
        }
        this.b(list);
    }

    private void b(List<a> list) {
        this.b.a(list);
    }

    public boolean A() {
        return this.f;
    }

    public int a(v v2) {
        if (this.c.a(v2)) {
            int n2 = v2.E == 0 ? 4 : 2;
            return as.-CC.b((int)n2);
        }
        if (u.c((String)v2.l)) {
            return as.-CC.b((int)1);
        }
        return as.-CC.b((int)0);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(long l2, long l3) {
        k k2;
        boolean bl;
        long l4;
        if (this.j() && (l4 = this.o) != -9223372036854775807L && l2 >= l4) {
            this.B();
            this.f = true;
        }
        if (this.f) {
            return;
        }
        if (this.m == null) {
            com.applovin.exoplayer2.l.a.b(this.j).a(l2);
            try {
                this.m = (k)com.applovin.exoplayer2.l.a.b(this.j).b();
            }
            catch (h h2) {
                this.a(h2);
                return;
            }
        }
        if (this.d_() != 2) {
            return;
        }
        if (this.l != null) {
            long l5 = this.F();
            bl = false;
            while (l5 <= l2) {
                this.n = 1 + this.n;
                l5 = this.F();
                bl = true;
            }
        } else {
            bl = false;
        }
        if ((k2 = this.m) != null) {
            if (k2.c()) {
                if (!bl && this.F() == Long.MAX_VALUE) {
                    if (this.h == 2) {
                        this.E();
                    } else {
                        this.B();
                        this.f = true;
                    }
                }
            } else if (k2.a <= l2) {
                k k3 = this.l;
                if (k3 != null) {
                    k3.f();
                }
                this.n = k2.a(l2);
                this.l = k2;
                this.m = null;
                bl = true;
            }
        }
        if (bl) {
            com.applovin.exoplayer2.l.a.b(this.l);
            this.a(this.l.b(l2));
        }
        if (this.h == 2) {
            return;
        }
        try {
            while (!this.e) {
                j j2 = this.k;
                if (j2 == null) {
                    j2 = (j)((Object)com.applovin.exoplayer2.l.a.b(this.j).a());
                    if (j2 == null) {
                        return;
                    }
                    this.k = j2;
                }
                if (this.h == 1) {
                    j2.a_(4);
                    com.applovin.exoplayer2.l.a.b(this.j).a((Object)j2);
                    this.k = null;
                    this.h = 2;
                    return;
                }
                int n2 = this.a(this.d, (com.applovin.exoplayer2.c.g)j2, 0);
                if (n2 == -4) {
                    if (j2.c()) {
                        this.e = true;
                        this.g = false;
                    } else {
                        v v2 = this.d.b;
                        if (v2 == null) {
                            return;
                        }
                        j2.f = v2.p;
                        j2.h();
                        boolean bl2 = this.g;
                        boolean bl3 = !j2.d();
                        this.g = bl2 & bl3;
                    }
                    if (this.g) continue;
                    com.applovin.exoplayer2.l.a.b(this.j).a((Object)j2);
                    this.k = null;
                    continue;
                }
                if (n2 != -3) continue;
                return;
            }
            return;
        }
        catch (h h3) {
            this.a(h3);
        }
    }

    protected void a(long l2, boolean bl) {
        this.G();
        this.e = false;
        this.f = false;
        this.o = -9223372036854775807L;
        if (this.h != 0) {
            this.E();
            return;
        }
        this.B();
        com.applovin.exoplayer2.l.a.b(this.j).c();
    }

    protected void a(v[] arrv, long l2, long l3) {
        this.i = arrv[0];
        if (this.j != null) {
            this.h = 1;
            return;
        }
        this.D();
    }

    public void c(long l2) {
        com.applovin.exoplayer2.l.a.b(this.j());
        this.o = l2;
    }

    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            this.b((List<a>)((List)message.obj));
            return true;
        }
        throw new IllegalStateException();
    }

    protected void r() {
        this.i = null;
        this.o = -9223372036854775807L;
        this.G();
        this.C();
    }

    public String y() {
        return "TextRenderer";
    }

    public boolean z() {
        return true;
    }
}

