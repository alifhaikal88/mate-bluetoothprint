/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.media.NotProvisionedException
 *  android.net.Uri
 *  android.os.Handler
 *  android.os.HandlerThread
 *  android.os.Looper
 *  android.os.Message
 *  android.os.SystemClock
 *  android.util.Pair
 *  com.applovin.exoplayer2.c.b
 *  com.applovin.exoplayer2.d.b$
 *  com.applovin.exoplayer2.d.b$$ExternalSyntheticLambda1
 *  com.applovin.exoplayer2.d.b$$ExternalSyntheticLambda2
 *  com.applovin.exoplayer2.d.j
 *  com.applovin.exoplayer2.d.m
 *  com.applovin.exoplayer2.d.m$a
 *  com.applovin.exoplayer2.d.m$d
 *  com.applovin.exoplayer2.d.q
 *  com.applovin.exoplayer2.d.r
 *  com.applovin.exoplayer2.d.s
 *  com.applovin.exoplayer2.d.u
 *  com.applovin.exoplayer2.h
 *  com.applovin.exoplayer2.k.v
 *  com.applovin.exoplayer2.k.v$a
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.q
 *  java.io.IOException
 *  java.lang.Exception
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Arrays
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 *  java.util.UUID
 */
package com.applovin.exoplayer2.d;

import android.media.NotProvisionedException;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.applovin.exoplayer2.d.b$;
import com.applovin.exoplayer2.d.b$$ExternalSyntheticLambda3;
import com.applovin.exoplayer2.d.b$$ExternalSyntheticLambda4;
import com.applovin.exoplayer2.d.e;
import com.applovin.exoplayer2.d.f;
import com.applovin.exoplayer2.d.g;
import com.applovin.exoplayer2.d.j;
import com.applovin.exoplayer2.d.m;
import com.applovin.exoplayer2.d.q;
import com.applovin.exoplayer2.d.r;
import com.applovin.exoplayer2.d.s;
import com.applovin.exoplayer2.d.u;
import com.applovin.exoplayer2.h;
import com.applovin.exoplayer2.k.l;
import com.applovin.exoplayer2.k.v;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.i;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

class b
implements com.applovin.exoplayer2.d.f {
    public final List<e.a> a;
    final r b;
    final UUID c;
    final e d;
    private final m e;
    private final a f;
    private final b g;
    private final int h;
    private final boolean i;
    private final boolean j;
    private final HashMap<String, String> k;
    private final i<g.a> l;
    private final v m;
    private int n;
    private int o;
    private HandlerThread p;
    private c q;
    private com.applovin.exoplayer2.c.b r;
    private f.a s;
    private byte[] t;
    private byte[] u;
    private m.a v;
    private m.d w;

    public static /* synthetic */ void $r8$lambda$OTVijU56djHp7PrSKx_RmBZW3mE(int n2, g.a a2) {
        a2.a(n2);
    }

    public static /* synthetic */ void $r8$lambda$efX_cU5neddDRrdtQupcPuqBzb8(Exception exception, g.a a2) {
        a2.a(exception);
    }

    public b(UUID uUID, m m2, a a2, b b2, List<e.a> list, int n2, boolean bl, boolean bl2, byte[] arrby, HashMap<String, String> hashMap, r r2, Looper looper, v v2) {
        if (n2 == 1 || n2 == 3) {
            com.applovin.exoplayer2.l.a.b(arrby);
        }
        this.c = uUID;
        this.f = a2;
        this.g = b2;
        this.e = m2;
        this.h = n2;
        this.i = bl;
        this.j = bl2;
        if (arrby != null) {
            this.u = arrby;
            this.a = null;
        } else {
            this.a = Collections.unmodifiableList(com.applovin.exoplayer2.l.a.b(list));
        }
        this.k = hashMap;
        this.b = r2;
        this.l = new i();
        this.m = v2;
        this.n = 2;
        this.d = new e(looper);
    }

    private void a(com.applovin.exoplayer2.l.h<g.a> h2) {
        Iterator iterator = this.l.a().iterator();
        while (iterator.hasNext()) {
            h2.accept((g.a)iterator.next());
        }
    }

    private void a(Exception exception, int n2) {
        this.s = new f.a(exception, j.a((Exception)exception, (int)n2));
        com.applovin.exoplayer2.l.q.c((String)"DefaultDrmSession", (String)"DRM session error", (Throwable)exception);
        this.a((com.applovin.exoplayer2.l.h<g.a>)new $ExternalSyntheticLambda1(exception));
        if (this.n != 4) {
            this.n = 1;
        }
    }

    private void a(Object object, Object object2) {
        if (object == this.w) {
            if (this.n != 2 && !this.m()) {
                return;
            }
            this.w = null;
            if (object2 instanceof Exception) {
                this.f.a((Exception)((Object)object2), false);
                return;
            }
            try {
                this.e.b((byte[])object2);
            }
            catch (Exception exception) {
                this.f.a(exception, true);
            }
            this.f.a();
            return;
        }
    }

    private void a(boolean bl) {
        if (this.j) {
            return;
        }
        byte[] arrby = (byte[])ai.a((Object)this.t);
        int n2 = this.h;
        if (n2 != 0 && n2 != 1) {
            if (n2 != 2) {
                if (n2 != 3) {
                    return;
                }
                com.applovin.exoplayer2.l.a.b(this.u);
                com.applovin.exoplayer2.l.a.b(this.t);
                this.a(this.u, 3, bl);
                return;
            }
            if (this.u == null || this.j()) {
                this.a(arrby, 2, bl);
                return;
            }
        } else {
            if (this.u == null) {
                this.a(arrby, 1, bl);
                return;
            }
            if (this.n == 4 || this.j()) {
                long l2 = this.k();
                if (this.h == 0 && l2 <= 60L) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Offline license has expired or will expire soon. Remaining seconds: ");
                    stringBuilder.append(l2);
                    com.applovin.exoplayer2.l.q.a((String)"DefaultDrmSession", (String)stringBuilder.toString());
                    this.a(arrby, 2, bl);
                    return;
                }
                if (l2 <= 0L) {
                    this.a((Exception)new q(), 2);
                    return;
                }
                this.n = 4;
                this.a(b$$ExternalSyntheticLambda3.INSTANCE);
            }
        }
    }

    private void a(byte[] arrby, int n2, boolean bl) {
        try {
            this.v = this.e.a(arrby, this.a, n2, this.k);
            ((c)((Object)ai.a((Object)((Object)this.q)))).a(1, (Object)com.applovin.exoplayer2.l.a.b(this.v), bl);
            return;
        }
        catch (Exception exception) {
            this.b(exception, true);
            return;
        }
    }

    private void b(Exception exception, boolean bl) {
        if (exception instanceof NotProvisionedException) {
            this.f.a(this);
            return;
        }
        int n2 = bl ? 1 : 2;
        this.a(exception, n2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object object, Object object2) {
        if (object == this.v) {
            if (!this.m()) {
                return;
            }
            this.v = null;
            if (object2 instanceof Exception) {
                this.b((Exception)((Object)object2), false);
                return;
            }
            try {
                byte[] arrby = (byte[])object2;
                if (this.h == 3) {
                    this.e.a((byte[])ai.a((Object)this.u), arrby);
                    this.a(b$$ExternalSyntheticLambda4.INSTANCE);
                    return;
                }
                byte[] arrby2 = this.e.a(this.t, arrby);
                int n2 = this.h;
                if ((n2 == 2 || n2 == 0 && this.u != null) && arrby2 != null && arrby2.length != 0) {
                    this.u = arrby2;
                }
                this.n = 4;
                this.a((com.applovin.exoplayer2.l.h<g.a>)$ExternalSyntheticLambda2.INSTANCE);
                return;
            }
            catch (Exception exception) {
                this.b(exception, true);
            }
        }
    }

    /*
     * Exception decompiling
     */
    private boolean i() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl44 : ICONST_0 : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    private boolean j() {
        try {
            this.e.b(this.t, this.u);
            return true;
        }
        catch (Exception exception) {
            this.a(exception, 1);
            return false;
        }
    }

    private long k() {
        if (!h.d.equals((Object)this.c)) {
            return Long.MAX_VALUE;
        }
        Pair pair = com.applovin.exoplayer2.l.a.b(u.a((com.applovin.exoplayer2.d.f)this));
        return Math.min((long)((Long)pair.first), (long)((Long)pair.second));
    }

    private void l() {
        if (this.h == 0 && this.n == 4) {
            ai.a((Object)this.t);
            this.a(false);
        }
    }

    private boolean m() {
        int n2 = this.n;
        return n2 == 3 || n2 == 4;
        {
        }
    }

    public void a() {
        this.w = this.e.b();
        ((c)((Object)ai.a((Object)((Object)this.q)))).a(0, (Object)com.applovin.exoplayer2.l.a.b(this.w), true);
    }

    public void a(int n2) {
        if (n2 != 2) {
            return;
        }
        this.l();
    }

    @Override
    public void a(g.a a2) {
        int n2;
        boolean bl = this.o >= 0;
        com.applovin.exoplayer2.l.a.b(bl);
        if (a2 != null) {
            this.l.a(a2);
        }
        this.o = n2 = 1 + this.o;
        if (n2 == 1) {
            HandlerThread handlerThread;
            int n3 = this.n;
            boolean bl2 = false;
            if (n3 == 2) {
                bl2 = true;
            }
            com.applovin.exoplayer2.l.a.b(bl2);
            this.p = handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            handlerThread.start();
            this.q = new c(this.p.getLooper());
            if (this.i()) {
                this.a(true);
            }
        } else if (a2 != null && this.m() && this.l.c(a2) == 1) {
            a2.a(this.n);
        }
        this.g.a(this, this.o);
    }

    public void a(Exception exception, boolean bl) {
        int n2 = bl ? 1 : 3;
        this.a(exception, n2);
    }

    @Override
    public boolean a(String string) {
        return this.e.a(com.applovin.exoplayer2.l.a.a(this.t), string);
    }

    public boolean a(byte[] arrby) {
        return Arrays.equals((byte[])this.t, (byte[])arrby);
    }

    public void b() {
        if (this.i()) {
            this.a(true);
        }
    }

    @Override
    public void b(g.a a2) {
        int n2;
        boolean bl = this.o > 0;
        com.applovin.exoplayer2.l.a.b(bl);
        this.o = n2 = this.o - 1;
        if (n2 == 0) {
            this.n = 0;
            ((e)((Object)ai.a((Object)((Object)this.d)))).removeCallbacksAndMessages(null);
            ((c)((Object)ai.a((Object)((Object)this.q)))).a();
            this.q = null;
            ((HandlerThread)ai.a((Object)this.p)).quit();
            this.p = null;
            this.r = null;
            this.s = null;
            this.v = null;
            this.w = null;
            byte[] arrby = this.t;
            if (arrby != null) {
                this.e.a(arrby);
                this.t = null;
            }
        }
        if (a2 != null) {
            this.l.b(a2);
            if (this.l.c(a2) == 0) {
                a2.d();
            }
        }
        this.g.b(this, this.o);
    }

    @Override
    public final int c() {
        return this.n;
    }

    @Override
    public boolean d() {
        return this.i;
    }

    @Override
    public final f.a e() {
        if (this.n == 1) {
            return this.s;
        }
        return null;
    }

    @Override
    public final UUID f() {
        return this.c;
    }

    @Override
    public final com.applovin.exoplayer2.c.b g() {
        return this.r;
    }

    @Override
    public Map<String, String> h() {
        byte[] arrby = this.t;
        if (arrby == null) {
            return null;
        }
        return this.e.c(arrby);
    }

    public static interface a {
        public void a();

        public void a(b var1);

        public void a(Exception var1, boolean var2);
    }

    public static interface b {
        public void a(b var1, int var2);

        public void b(b var1, int var2);
    }

    private class c
    extends Handler {
        private boolean b;

        public c(Looper looper) {
            super(looper);
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        private boolean a(Message message, s s2) {
            d d2 = (d)message.obj;
            if (!d2.b) {
                return false;
            }
            d2.e = 1 + d2.e;
            if (d2.e > b.this.m.a(3)) {
                return false;
            }
            com.applovin.exoplayer2.h.j j2 = new com.applovin.exoplayer2.h.j(d2.a, s2.a, s2.b, (Map<String, List<String>>)s2.c, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - d2.c, s2.d);
            com.applovin.exoplayer2.h.m m2 = new com.applovin.exoplayer2.h.m(3);
            IOException iOException = s2.getCause() instanceof IOException ? (IOException)s2.getCause() : new f(s2.getCause());
            long l2 = b.this.m.a(new v.a(j2, m2, iOException, d2.e));
            if (l2 == -9223372036854775807L) {
                return false;
            }
            c c2 = this;
            synchronized (c2) {
                if (!this.b) {
                    this.sendMessageDelayed(Message.obtain((Message)message), l2);
                    return true;
                }
                return false;
            }
        }

        public void a() {
            c c2 = this;
            synchronized (c2) {
                this.removeCallbacksAndMessages(null);
                this.b = true;
                return;
            }
        }

        void a(int n2, Object object, boolean bl) {
            d d2 = new d(com.applovin.exoplayer2.h.j.a(), bl, SystemClock.elapsedRealtime(), object);
            this.obtainMessage(n2, (Object)d2).sendToTarget();
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public void handleMessage(Message message) {
            d d2;
            byte[] arrby;
            block9 : {
                d2 = (d)message.obj;
                try {
                    int n2 = message.what;
                    if (n2 != 0) {
                        if (n2 != 1) {
                            throw new RuntimeException();
                        }
                        arrby = b.this.b.a(b.this.c, (m.a)d2.d);
                    } else {
                        arrby = b.this.b.a(b.this.c, (m.d)d2.d);
                    }
                }
                catch (Exception exception) {
                    com.applovin.exoplayer2.l.q.b((String)"DefaultDrmSession", (String)"Key/provisioning request produced an unexpected exception. Not retrying.", (Throwable)exception);
                }
                catch (s s2) {
                    if (!this.a(message, s2)) break block9;
                    return;
                }
            }
            b.this.m.a(d2.a);
            c c2 = this;
            synchronized (c2) {
                if (!this.b) {
                    b.this.d.obtainMessage(message.what, (Object)Pair.create((Object)d2.d, (Object)arrby)).sendToTarget();
                }
                return;
            }
        }
    }

    private static final class d {
        public final long a;
        public final boolean b;
        public final long c;
        public final Object d;
        public int e;

        public d(long l2, boolean bl, long l3, Object object) {
            this.a = l2;
            this.b = bl;
            this.c = l3;
            this.d = object;
        }
    }

    private class e
    extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        public void handleMessage(Message message) {
            Pair pair = (Pair)message.obj;
            Object object = pair.first;
            Object object2 = pair.second;
            int n2 = message.what;
            if (n2 != 0) {
                if (n2 != 1) {
                    return;
                }
                b.this.b(object, object2);
                return;
            }
            b.this.a(object, object2);
        }
    }

    public static final class f
    extends IOException {
        public f(Throwable throwable) {
            super(throwable);
        }
    }

}

