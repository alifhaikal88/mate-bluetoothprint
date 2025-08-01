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
 *  com.applovin.exoplayer2.g.c
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.nio.ByteBuffer
 *  java.util.ArrayList
 *  java.util.List
 */
package com.applovin.exoplayer2.g;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.applovin.exoplayer2.as;
import com.applovin.exoplayer2.c.g;
import com.applovin.exoplayer2.e;
import com.applovin.exoplayer2.g.a;
import com.applovin.exoplayer2.g.b;
import com.applovin.exoplayer2.g.c;
import com.applovin.exoplayer2.g.d;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.v;
import com.applovin.exoplayer2.w;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

public final class f
extends e
implements Handler.Callback {
    private final c a;
    private final com.applovin.exoplayer2.g.e b;
    private final Handler c;
    private final d d;
    private b e;
    private boolean f;
    private boolean g;
    private long h;
    private long i;
    private a j;

    public f(com.applovin.exoplayer2.g.e e2, Looper looper) {
        this(e2, looper, c.a);
    }

    public f(com.applovin.exoplayer2.g.e e2, Looper looper, c c2) {
        super(5);
        this.b = com.applovin.exoplayer2.l.a.b(e2);
        Handler handler = looper == null ? null : ai.a(looper, this);
        this.c = handler;
        this.a = com.applovin.exoplayer2.l.a.b(c2);
        this.d = new d();
        this.i = -9223372036854775807L;
    }

    private void B() {
        if (!this.f && this.j == null) {
            this.d.a();
            w w2 = this.t();
            int n2 = this.a(w2, this.d, 0);
            if (n2 == -4) {
                if (this.d.c()) {
                    this.f = true;
                    return;
                }
                this.d.f = this.h;
                this.d.h();
                a a2 = ai.a(this.e).a(this.d);
                if (a2 != null) {
                    ArrayList arrayList = new ArrayList(a2.a());
                    this.a(a2, (List<a.a>)arrayList);
                    if (!arrayList.isEmpty()) {
                        this.j = new a((List<? extends a.a>)arrayList);
                        this.i = this.d.d;
                        return;
                    }
                }
            } else if (n2 == -5) {
                this.h = com.applovin.exoplayer2.l.a.b(w2.b).p;
            }
        }
    }

    private void a(a a2) {
        Handler handler = this.c;
        if (handler != null) {
            handler.obtainMessage(0, (Object)a2).sendToTarget();
            return;
        }
        this.b(a2);
    }

    private void a(a a2, List<a.a> list) {
        for (int i2 = 0; i2 < a2.a(); ++i2) {
            v v2 = a2.a(i2).a();
            if (v2 != null && this.a.a(v2)) {
                b b2 = this.a.b(v2);
                byte[] arrby = com.applovin.exoplayer2.l.a.b(a2.a(i2).b());
                this.d.a();
                this.d.f(arrby.length);
                ai.a(this.d.b).put(arrby);
                this.d.h();
                a a3 = b2.a(this.d);
                if (a3 == null) continue;
                this.a(a3, list);
                continue;
            }
            list.add((Object)a2.a(i2));
        }
    }

    private void b(a a2) {
        this.b.a(a2);
    }

    private boolean c(long l2) {
        boolean bl;
        a a2 = this.j;
        if (a2 != null && this.i <= l2) {
            this.a(a2);
            this.j = null;
            this.i = -9223372036854775807L;
            bl = true;
        } else {
            bl = false;
        }
        if (this.f && this.j == null) {
            this.g = true;
        }
        return bl;
    }

    public boolean A() {
        return this.g;
    }

    public int a(v v2) {
        if (this.a.a(v2)) {
            int n2 = v2.E == 0 ? 4 : 2;
            return as.-CC.b((int)n2);
        }
        return as.-CC.b((int)0);
    }

    public void a(long l2, long l3) {
        boolean bl = true;
        while (bl) {
            this.B();
            bl = this.c(l2);
        }
    }

    @Override
    protected void a(long l2, boolean bl) {
        this.j = null;
        this.i = -9223372036854775807L;
        this.f = false;
        this.g = false;
    }

    @Override
    protected void a(v[] arrv, long l2, long l3) {
        this.e = this.a.b(arrv[0]);
    }

    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            this.b((a)message.obj);
            return true;
        }
        throw new IllegalStateException();
    }

    @Override
    protected void r() {
        this.j = null;
        this.i = -9223372036854775807L;
        this.e = null;
    }

    public String y() {
        return "MetadataRenderer";
    }

    public boolean z() {
        return true;
    }
}

