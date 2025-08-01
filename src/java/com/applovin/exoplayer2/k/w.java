/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.Message
 *  android.os.SystemClock
 *  com.applovin.exoplayer2.l.ah
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.q
 *  java.io.IOException
 *  java.lang.Class
 *  java.lang.Error
 *  java.lang.Exception
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.OutOfMemoryError
 *  java.lang.Runnable
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.concurrent.ExecutorService
 */
package com.applovin.exoplayer2.k;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.applovin.exoplayer2.l.ah;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

public final class w {
    public static final b a = w.a(false, -9223372036854775807L);
    public static final b b = w.a(true, -9223372036854775807L);
    public static final b c = new b(2, -9223372036854775807L);
    public static final b d = new b(3, -9223372036854775807L);
    private final ExecutorService e;
    private c<? extends d> f;
    private IOException g;

    public w(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ExoPlayer:Loader:");
        stringBuilder.append(string);
        this.e = ai.a((String)stringBuilder.toString());
    }

    public static b a(boolean bl, long l2) {
        return new b((int)bl, l2);
    }

    public <T extends d> long a(T t2, a<T> a2, int n2) {
        Looper looper = com.applovin.exoplayer2.l.a.a(Looper.myLooper());
        this.g = null;
        long l2 = SystemClock.elapsedRealtime();
        c c2 = new c(this, looper, t2, a2, n2, l2);
        c2.a(0L);
        return l2;
    }

    public void a(int n2) throws IOException {
        IOException iOException = this.g;
        if (iOException == null) {
            c<? extends d> c2 = this.f;
            if (c2 != null) {
                if (n2 == Integer.MIN_VALUE) {
                    n2 = c2.a;
                }
                c2.a(n2);
            }
            return;
        }
        throw iOException;
    }

    public void a(e e2) {
        c<? extends d> c2 = this.f;
        if (c2 != null) {
            c2.a(true);
        }
        if (e2 != null) {
            this.e.execute((Runnable)new f(e2));
        }
        this.e.shutdown();
    }

    public boolean a() {
        return this.g != null;
    }

    public void b() {
        this.g = null;
    }

    public boolean c() {
        return this.f != null;
    }

    public void d() {
        com.applovin.exoplayer2.l.a.a(this.f).a(false);
    }

    public static interface a<T extends d> {
        public b a(T var1, long var2, long var4, IOException var6, int var7);

        public void a(T var1, long var2, long var4);

        public void a(T var1, long var2, long var4, boolean var6);
    }

    public static final class b {
        private final int a;
        private final long b;

        private b(int n2, long l2) {
            this.a = n2;
            this.b = l2;
        }

        public boolean a() {
            boolean bl = this.a;
            boolean bl2 = true;
            if (bl) {
                if (bl == bl2) {
                    return bl2;
                }
                bl2 = false;
            }
            return bl2;
        }
    }

    private final class c<T extends d>
    extends Handler
    implements Runnable {
        public final int a;
        final /* synthetic */ w b;
        private final T c;
        private final long d;
        private a<T> e;
        private IOException f;
        private int g;
        private Thread h;
        private boolean i;
        private volatile boolean j;

        /*
         * WARNING - Possible parameter corruption
         */
        public c(Looper looper, T t2, a<T> a2, int n2, long l3) {
            void var6_6;
            void var2_2;
            void var4_4;
            void var3_3;
            void var5_5;
            this.b = (w)l2;
            super((Looper)var2_2);
            this.c = var3_3;
            this.e = var4_4;
            this.a = var5_5;
            this.d = var6_6;
        }

        private void a() {
            this.f = null;
            this.b.e.execute((Runnable)com.applovin.exoplayer2.l.a.b(this.b.f));
        }

        private void b() {
            this.b.f = null;
        }

        private long c() {
            return Math.min((int)(1000 * (-1 + this.g)), (int)5000);
        }

        public void a(int n2) throws IOException {
            IOException iOException = this.f;
            if (iOException != null) {
                if (this.g <= n2) {
                    return;
                }
                throw iOException;
            }
        }

        public void a(long l2) {
            boolean bl = this.b.f == null;
            com.applovin.exoplayer2.l.a.b(bl);
            this.b.f = this;
            if (l2 > 0L) {
                this.sendEmptyMessageDelayed(0, l2);
                return;
            }
            this.a();
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public void a(boolean bl) {
            this.j = bl;
            this.f = null;
            if (this.hasMessages(0)) {
                this.i = true;
                this.removeMessages(0);
                if (!bl) {
                    this.sendEmptyMessage(1);
                }
            } else {
                c c2 = this;
                synchronized (c2) {
                    this.i = true;
                    this.c.a();
                    Thread thread = this.h;
                    if (thread != null) {
                        thread.interrupt();
                    }
                }
            }
            if (bl) {
                this.b();
                long l2 = SystemClock.elapsedRealtime();
                com.applovin.exoplayer2.l.a.b(this.e).a(this.c, l2, l2 - this.d, true);
                this.e = null;
            }
        }

        public void handleMessage(Message message) {
            if (this.j) {
                return;
            }
            if (message.what == 0) {
                this.a();
                return;
            }
            if (message.what != 3) {
                this.b();
                long l2 = SystemClock.elapsedRealtime();
                long l3 = l2 - this.d;
                a<T> a2 = com.applovin.exoplayer2.l.a.b(this.e);
                if (this.i) {
                    a2.a(this.c, l2, l3, false);
                    return;
                }
                int n2 = message.what;
                if (n2 != 1) {
                    IOException iOException;
                    int n3;
                    if (n2 != 2) {
                        return;
                    }
                    this.f = iOException = (IOException)((Object)message.obj);
                    this.g = n3 = 1 + this.g;
                    b b2 = a2.a(this.c, l2, l3, iOException, n3);
                    if (b2.a == 3) {
                        this.b.g = this.f;
                        return;
                    }
                    if (b2.a != 2) {
                        if (b2.a == 1) {
                            this.g = 1;
                        }
                        long l4 = b2.b != -9223372036854775807L ? b2.b : this.c();
                        this.a(l4);
                        return;
                    }
                } else {
                    try {
                        a2.a(this.c, l2, l3);
                        return;
                    }
                    catch (RuntimeException runtimeException) {
                        q.c((String)"LoadTask", (String)"Unexpected exception handling load completed", (Throwable)runtimeException);
                        this.b.g = new g(runtimeException);
                    }
                }
                return;
            }
            throw (Error)message.obj;
        }

        /*
         * Unable to fully structure code
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Converted monitor instructions to comments
         * Lifted jumps to return sites
         */
        public void run() {
            var14_1 = this;
            // MONITORENTER : var14_1
            var6_2 = this.i == false;
            this.h = Thread.currentThread();
            // MONITOREXIT : var14_1
            if (!var6_2) ** GOTO lbl21
            var10_3 = new StringBuilder();
            var10_3.append("load:");
            var10_3.append(this.c.getClass().getSimpleName());
            ah.a((String)var10_3.toString());
            this.c.b();
            {
                catch (Throwable var13_4) {
                    ah.a();
                    throw var13_4;
                }
            }
            ah.a();
lbl21: // 2 sources:
            var14_1 = this;
            // MONITORENTER : var14_1
            this.h = null;
            Thread.interrupted();
            // MONITOREXIT : var14_1
            try {
                if (this.j != false) return;
                this.sendEmptyMessage(1);
                return;
            }
            catch (Error var4_5) {
                if (this.j != false) throw var4_5;
                q.c((String)"LoadTask", (String)"Unexpected error loading stream", (Throwable)var4_5);
                this.obtainMessage(3, (Object)var4_5).sendToTarget();
                throw var4_5;
            }
            catch (OutOfMemoryError var3_6) {
                if (this.j != false) return;
                q.c((String)"LoadTask", (String)"OutOfMemory error loading stream", (Throwable)var3_6);
                this.obtainMessage(2, (Object)new g(var3_6)).sendToTarget();
                return;
            }
            catch (Exception var2_7) {
                if (this.j != false) return;
                q.c((String)"LoadTask", (String)"Unexpected exception loading stream", (Throwable)var2_7);
                this.obtainMessage(2, (Object)new g(var2_7)).sendToTarget();
                return;
            }
            catch (IOException var1_8) {
                if (this.j != false) return;
                this.obtainMessage(2, (Object)var1_8).sendToTarget();
            }
        }
    }

    public static interface d {
        public void a();

        public void b() throws IOException;
    }

    public static interface e {
        public void h();
    }

    private static final class f
    implements Runnable {
        private final e a;

        public f(e e2) {
            this.a = e2;
        }

        public void run() {
            this.a.h();
        }
    }

    public static final class g
    extends IOException {
        public g(Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unexpected ");
            stringBuilder.append(throwable.getClass().getSimpleName());
            stringBuilder.append(": ");
            stringBuilder.append(throwable.getMessage());
            super(stringBuilder.toString(), throwable);
        }
    }

}

