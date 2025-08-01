/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.media.MediaCodec
 *  android.media.MediaCodec$CryptoInfo
 *  android.media.MediaCodec$CryptoInfo$Pattern
 *  android.os.Handler
 *  android.os.HandlerThread
 *  android.os.Looper
 *  android.os.Message
 *  com.applovin.exoplayer2.c.c
 *  com.applovin.exoplayer2.common.base.Ascii
 *  com.applovin.exoplayer2.l.a
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.g
 *  java.lang.CharSequence
 *  java.lang.IllegalStateException
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.ArrayDeque
 *  java.util.Arrays
 *  java.util.concurrent.atomic.AtomicReference
 */
package com.applovin.exoplayer2.f;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.applovin.exoplayer2.c.c;
import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.g;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

class b {
    private static final ArrayDeque<a> a = new ArrayDeque();
    private static final Object b = new Object();
    private final MediaCodec c;
    private final HandlerThread d;
    private Handler e;
    private final AtomicReference<RuntimeException> f;
    private final g g;
    private final boolean h;
    private boolean i;

    public b(MediaCodec mediaCodec, HandlerThread handlerThread, boolean bl) {
        this(mediaCodec, handlerThread, bl, new g());
    }

    b(MediaCodec mediaCodec, HandlerThread handlerThread, boolean bl, g g2) {
        this.c = mediaCodec;
        this.d = handlerThread;
        this.g = g2;
        this.f = new AtomicReference();
        boolean bl2 = bl || b.i();
        this.h = bl2;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private void a(int var1_1, int var2_2, MediaCodec.CryptoInfo var3_3, long var4_4, int var6_5) {
        try {
            if (!this.h) ** GOTO lbl-1000
            var10_7 = var8_6 = b.b;
            // MONITORENTER : var10_7
        }
        catch (RuntimeException var7_8) {
            this.a(var7_8);
            return;
        }
        this.c.queueSecureInputBuffer(var1_1, var2_2, var3_3, var4_4, var6_5);
        // MONITOREXIT : var10_7
        return;
lbl-1000: // 1 sources:
        {
            this.c.queueSecureInputBuffer(var1_1, var2_2, var3_3, var4_4, var6_5);
            return;
        }
    }

    private void a(Message message) {
        a a2;
        int n2 = message.what;
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 2) {
                    this.a((RuntimeException)((Object)new IllegalStateException(String.valueOf((int)message.what))));
                } else {
                    this.g.a();
                }
                a2 = null;
            } else {
                a2 = (a)message.obj;
                this.a(a2.a, a2.b, a2.d, a2.e, a2.f);
            }
        } else {
            a2 = (a)message.obj;
            this.b(a2.a, a2.b, a2.c, a2.e, a2.f);
        }
        if (a2 != null) {
            b.a(a2);
        }
    }

    private static void a(c c2, MediaCodec.CryptoInfo cryptoInfo) {
        cryptoInfo.numSubSamples = c2.f;
        cryptoInfo.numBytesOfClearData = b.a(c2.d, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = b.a(c2.e, cryptoInfo.numBytesOfEncryptedData);
        cryptoInfo.key = (byte[])com.applovin.exoplayer2.l.a.b((Object)b.a(c2.b, cryptoInfo.key));
        cryptoInfo.iv = (byte[])com.applovin.exoplayer2.l.a.b((Object)b.a(c2.a, cryptoInfo.iv));
        cryptoInfo.mode = c2.c;
        if (ai.a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(c2.g, c2.h));
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void a(a a2) {
        ArrayDeque<a> arrayDeque;
        ArrayDeque<a> arrayDeque2 = arrayDeque = a;
        synchronized (arrayDeque2) {
            arrayDeque.add((Object)a2);
            return;
        }
    }

    private static byte[] a(byte[] arrby, byte[] arrby2) {
        if (arrby == null) {
            return arrby2;
        }
        if (arrby2 != null && arrby2.length >= arrby.length) {
            System.arraycopy((Object)arrby, (int)0, (Object)arrby2, (int)0, (int)arrby.length);
            return arrby2;
        }
        return Arrays.copyOf((byte[])arrby, (int)arrby.length);
    }

    private static int[] a(int[] arrn, int[] arrn2) {
        if (arrn == null) {
            return arrn2;
        }
        if (arrn2 != null && arrn2.length >= arrn.length) {
            System.arraycopy((Object)arrn, (int)0, (Object)arrn2, (int)0, (int)arrn.length);
            return arrn2;
        }
        return Arrays.copyOf((int[])arrn, (int)arrn.length);
    }

    private void b(int n2, int n3, int n4, long l2, int n5) {
        try {
            this.c.queueInputBuffer(n2, n3, n4, l2, n5);
            return;
        }
        catch (RuntimeException runtimeException) {
            this.a(runtimeException);
            return;
        }
    }

    private void e() {
        RuntimeException runtimeException = (RuntimeException)((Object)this.f.getAndSet(null));
        if (runtimeException == null) {
            return;
        }
        throw runtimeException;
    }

    private void f() throws InterruptedException {
        ((Handler)ai.a((Object)this.e)).removeCallbacksAndMessages(null);
        this.g();
        this.e();
    }

    private void g() throws InterruptedException {
        this.g.b();
        ((Handler)ai.a((Object)this.e)).obtainMessage(2).sendToTarget();
        this.g.c();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static a h() {
        ArrayDeque<a> arrayDeque;
        ArrayDeque<a> arrayDeque2 = arrayDeque = a;
        synchronized (arrayDeque2) {
            if (!arrayDeque.isEmpty()) return (a)arrayDeque.removeFirst();
            return new a();
        }
    }

    private static boolean i() {
        String string2 = Ascii.toLowerCase((String)ai.c);
        return string2.contains((CharSequence)"samsung") || string2.contains((CharSequence)"motorola");
        {
        }
    }

    public void a() {
        if (!this.i) {
            this.d.start();
            this.e = new Handler(this.d.getLooper()){

                public void handleMessage(Message message) {
                    b.this.a(message);
                }
            };
            this.i = true;
        }
    }

    public void a(int n2, int n3, int n4, long l2, int n5) {
        this.e();
        a a2 = b.h();
        a2.a(n2, n3, n4, l2, n5);
        ((Handler)ai.a((Object)this.e)).obtainMessage(0, (Object)a2).sendToTarget();
    }

    public void a(int n2, int n3, c c2, long l2, int n4) {
        this.e();
        a a2 = b.h();
        a2.a(n2, n3, 0, l2, n4);
        b.a(c2, a2.d);
        ((Handler)ai.a((Object)this.e)).obtainMessage(1, (Object)a2).sendToTarget();
    }

    void a(RuntimeException runtimeException) {
        this.f.set((Object)runtimeException);
    }

    public void b() {
        if (this.i) {
            try {
                this.f();
                return;
            }
            catch (InterruptedException interruptedException) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException((Throwable)interruptedException);
            }
        }
    }

    public void c() {
        if (this.i) {
            this.b();
            this.d.quit();
        }
        this.i = false;
    }

    public void d() throws InterruptedException {
        this.g();
    }

    private static class a {
        public int a;
        public int b;
        public int c;
        public final MediaCodec.CryptoInfo d = new MediaCodec.CryptoInfo();
        public long e;
        public int f;

        a() {
        }

        public void a(int n2, int n3, int n4, long l2, int n5) {
            this.a = n2;
            this.b = n3;
            this.c = n4;
            this.e = l2;
            this.f = n5;
        }
    }

}

