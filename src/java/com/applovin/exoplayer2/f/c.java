/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.media.MediaCodec
 *  android.media.MediaCodec$BufferInfo
 *  android.media.MediaCodec$Callback
 *  android.media.MediaCodec$CodecException
 *  android.media.MediaFormat
 *  android.os.Handler
 *  android.os.HandlerThread
 *  android.os.Looper
 *  com.applovin.exoplayer2.f.c$
 *  com.applovin.exoplayer2.f.c$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.l.a
 *  com.applovin.exoplayer2.l.ai
 *  java.lang.Exception
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.Throwable
 *  java.util.ArrayDeque
 */
package com.applovin.exoplayer2.f;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.applovin.exoplayer2.f.c$;
import com.applovin.exoplayer2.f.f;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.ai;
import java.util.ArrayDeque;

final class c
extends MediaCodec.Callback {
    private final Object a = new Object();
    private final HandlerThread b;
    private Handler c;
    private final f d;
    private final f e;
    private final ArrayDeque<MediaCodec.BufferInfo> f;
    private final ArrayDeque<MediaFormat> g;
    private MediaFormat h;
    private MediaFormat i;
    private MediaCodec.CodecException j;
    private long k;
    private boolean l;
    private IllegalStateException m;

    public static /* synthetic */ void $r8$lambda$oore02LfapAs4ccm67HZsDI_GMY(c c2, Runnable runnable) {
        c2.d(runnable);
    }

    c(HandlerThread handlerThread) {
        this.b = handlerThread;
        this.d = new f();
        this.e = new f();
        this.f = new ArrayDeque();
        this.g = new ArrayDeque();
    }

    private void a(MediaFormat mediaFormat) {
        this.e.a(-2);
        this.g.add((Object)mediaFormat);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(IllegalStateException illegalStateException) {
        Object object;
        Object object2 = object = this.a;
        synchronized (object2) {
            this.m = illegalStateException;
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Runnable runnable) {
        Object object;
        Object object2 = object = this.a;
        synchronized (object2) {
            this.c(runnable);
            return;
        }
    }

    private void c(Runnable runnable) {
        long l2;
        if (this.l) {
            return;
        }
        this.k = l2 = this.k - 1L;
        if (l2 > 0L) {
            return;
        }
        if (l2 < 0L) {
            this.a(new IllegalStateException());
            return;
        }
        this.d();
        try {
            runnable.run();
            return;
        }
        catch (Exception exception) {
            this.a(new IllegalStateException((Throwable)exception));
            return;
        }
        catch (IllegalStateException illegalStateException) {
            this.a(illegalStateException);
            return;
        }
    }

    private void d() {
        if (!this.g.isEmpty()) {
            this.i = (MediaFormat)this.g.getLast();
        }
        this.d.c();
        this.e.c();
        this.f.clear();
        this.g.clear();
        this.j = null;
    }

    private /* synthetic */ void d(Runnable runnable) {
        this.b(runnable);
    }

    private boolean e() {
        return this.k > 0L || this.l;
        {
        }
    }

    private void f() {
        this.g();
        this.h();
    }

    private void g() {
        IllegalStateException illegalStateException = this.m;
        if (illegalStateException == null) {
            return;
        }
        this.m = null;
        throw illegalStateException;
    }

    private void h() {
        MediaCodec.CodecException codecException = this.j;
        if (codecException == null) {
            return;
        }
        this.j = null;
        throw codecException;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int a(MediaCodec.BufferInfo bufferInfo) {
        Object object;
        Object object2 = object = this.a;
        synchronized (object2) {
            if (this.e()) {
                return -1;
            }
            this.f();
            if (this.e.b()) {
                return -1;
            }
            int n2 = this.e.a();
            if (n2 >= 0) {
                a.a((Object)this.h);
                MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo)this.f.remove();
                bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
            } else if (n2 == -2) {
                this.h = (MediaFormat)this.g.remove();
            }
            return n2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a() {
        Object object;
        Object object2 = object = this.a;
        synchronized (object2) {
            this.l = true;
            this.b.quit();
            this.d();
            return;
        }
    }

    public void a(MediaCodec mediaCodec) {
        boolean bl = this.c == null;
        a.b((boolean)bl);
        this.b.start();
        Handler handler = new Handler(this.b.getLooper());
        mediaCodec.setCallback((MediaCodec.Callback)this, handler);
        this.c = handler;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Runnable runnable) {
        Object object;
        Object object2 = object = this.a;
        synchronized (object2) {
            this.k = 1L + this.k;
            ((Handler)ai.a((Object)this.c)).post((Runnable)new $ExternalSyntheticLambda0(this, runnable));
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int b() {
        Object object;
        Object object2 = object = this.a;
        synchronized (object2) {
            boolean bl = this.e();
            int n2 = -1;
            if (bl) {
                return n2;
            }
            this.f();
            if (!this.d.b()) return this.d.a();
            return n2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public MediaFormat c() {
        Object object;
        Object object2 = object = this.a;
        synchronized (object2) {
            MediaFormat mediaFormat = this.h;
            if (mediaFormat != null) {
                return mediaFormat;
            }
            throw new IllegalStateException();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        Object object;
        Object object2 = object = this.a;
        synchronized (object2) {
            this.j = codecException;
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onInputBufferAvailable(MediaCodec mediaCodec, int n2) {
        Object object;
        Object object2 = object = this.a;
        synchronized (object2) {
            this.d.a(n2);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int n2, MediaCodec.BufferInfo bufferInfo) {
        Object object;
        Object object2 = object = this.a;
        synchronized (object2) {
            MediaFormat mediaFormat = this.i;
            if (mediaFormat != null) {
                this.a(mediaFormat);
                this.i = null;
            }
            this.e.a(n2);
            this.f.add((Object)bufferInfo);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        Object object;
        Object object2 = object = this.a;
        synchronized (object2) {
            this.a(mediaFormat);
            this.i = null;
            return;
        }
    }
}

