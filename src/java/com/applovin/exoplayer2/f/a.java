/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.media.MediaCodec
 *  android.media.MediaCodec$BufferInfo
 *  android.media.MediaCodec$OnFrameRenderedListener
 *  android.media.MediaCrypto
 *  android.media.MediaFormat
 *  android.os.Bundle
 *  android.os.Handler
 *  android.os.HandlerThread
 *  android.view.Surface
 *  com.applovin.exoplayer2.c.c
 *  com.applovin.exoplayer2.common.base.Supplier
 *  com.applovin.exoplayer2.f.a$
 *  com.applovin.exoplayer2.f.a$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.f.a$$ExternalSyntheticLambda1
 *  com.applovin.exoplayer2.f.a$a$
 *  com.applovin.exoplayer2.f.a$a$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.f.a$a$$ExternalSyntheticLambda1
 *  com.applovin.exoplayer2.f.g
 *  com.applovin.exoplayer2.f.g$a
 *  com.applovin.exoplayer2.f.g$b
 *  com.applovin.exoplayer2.f.g$c
 *  com.applovin.exoplayer2.l.ah
 *  java.io.IOException
 *  java.lang.Exception
 *  java.lang.IllegalStateException
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.nio.ByteBuffer
 *  java.util.Objects
 */
package com.applovin.exoplayer2.f;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.applovin.exoplayer2.common.base.Supplier;
import com.applovin.exoplayer2.f.a$;
import com.applovin.exoplayer2.f.a$a$;
import com.applovin.exoplayer2.f.b;
import com.applovin.exoplayer2.f.c;
import com.applovin.exoplayer2.f.g;
import com.applovin.exoplayer2.f.i;
import com.applovin.exoplayer2.l.ah;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Objects;

final class a
implements g {
    private final MediaCodec a;
    private final c b;
    private final b c;
    private final boolean d;
    private boolean e;
    private int f;
    private Surface g;

    public static /* synthetic */ void $r8$lambda$rU0OUu9vUa9KRXYDsIwlT6qd6_w(a a2, g.c c2, MediaCodec mediaCodec, long l2, long l3) {
        a2.a(c2, mediaCodec, l2, l3);
    }

    private a(MediaCodec mediaCodec, HandlerThread handlerThread, HandlerThread handlerThread2, boolean bl, boolean bl2) {
        this.a = mediaCodec;
        this.b = new c(handlerThread);
        this.c = new b(mediaCodec, handlerThread2, bl);
        this.d = bl2;
        this.f = 0;
    }

    private static String a(int n2, String string2) {
        StringBuilder stringBuilder = new StringBuilder(string2);
        if (n2 == 1) {
            stringBuilder.append("Audio");
        } else if (n2 == 2) {
            stringBuilder.append("Video");
        } else {
            stringBuilder.append("Unknown(");
            stringBuilder.append(n2);
            stringBuilder.append(")");
        }
        return stringBuilder.toString();
    }

    private void a(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int n2, boolean bl) {
        this.b.a(this.a);
        ah.a((String)"configureCodec");
        this.a.configure(mediaFormat, surface, mediaCrypto, n2);
        ah.a();
        if (bl) {
            this.g = this.a.createInputSurface();
        }
        this.c.a();
        ah.a((String)"startCodec");
        this.a.start();
        ah.a();
        this.f = 1;
    }

    private /* synthetic */ void a(g.c c2, MediaCodec mediaCodec, long l2, long l3) {
        c2.a((g)this, l2, l3);
    }

    private static String f(int n2) {
        return a.a(n2, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    private void f() {
        if (this.d) {
            try {
                this.c.d();
                return;
            }
            catch (InterruptedException interruptedException) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException((Throwable)interruptedException);
            }
        }
    }

    private static String g(int n2) {
        return a.a(n2, "ExoPlayer:MediaCodecQueueingThread:");
    }

    public int a(MediaCodec.BufferInfo bufferInfo) {
        return this.b.a(bufferInfo);
    }

    public ByteBuffer a(int n2) {
        return this.a.getInputBuffer(n2);
    }

    public void a(int n2, int n3, int n4, long l2, int n5) {
        this.c.a(n2, n3, n4, l2, n5);
    }

    public void a(int n2, int n3, com.applovin.exoplayer2.c.c c2, long l2, int n4) {
        this.c.a(n2, n3, c2, l2, n4);
    }

    public void a(int n2, long l2) {
        this.a.releaseOutputBuffer(n2, l2);
    }

    public void a(int n2, boolean bl) {
        this.a.releaseOutputBuffer(n2, bl);
    }

    public void a(Bundle bundle) {
        this.f();
        this.a.setParameters(bundle);
    }

    public void a(Surface surface) {
        this.f();
        this.a.setOutputSurface(surface);
    }

    public void a(g.c c2, Handler handler) {
        this.f();
        this.a.setOnFrameRenderedListener((MediaCodec.OnFrameRenderedListener)new $ExternalSyntheticLambda0(this, c2), handler);
    }

    public boolean a() {
        return false;
    }

    public int b() {
        return this.b.b();
    }

    public ByteBuffer b(int n2) {
        return this.a.getOutputBuffer(n2);
    }

    public MediaFormat c() {
        return this.b.c();
    }

    public void c(int n2) {
        this.f();
        this.a.setVideoScalingMode(n2);
    }

    public void d() {
        this.c.b();
        this.a.flush();
        c c2 = this.b;
        MediaCodec mediaCodec = this.a;
        Objects.requireNonNull((Object)mediaCodec);
        c2.a((Runnable)new $ExternalSyntheticLambda1(mediaCodec));
    }

    public void e() {
        try {
            if (this.f == 1) {
                this.c.c();
                this.b.a();
            }
            this.f = 2;
            return;
        }
        finally {
            Surface surface = this.g;
            if (surface != null) {
                surface.release();
            }
            if (!this.e) {
                this.a.release();
                this.e = true;
            }
        }
    }

    /*
     * Illegal identifiers - consider using --renameillegalidents true
     */
    public static final class a
    implements g.b {
        private final Supplier<HandlerThread> b;
        private final Supplier<HandlerThread> c;
        private final boolean d;
        private final boolean e;

        public static /* synthetic */ HandlerThread $r8$lambda$dGPBPjahbK1G93A1gof-QLseEqw(int n2) {
            return a.a(n2);
        }

        public static /* synthetic */ HandlerThread $r8$lambda$vOrgphpB1peI2HM0dG2P2zZObgw(int n2) {
            return a.b(n2);
        }

        public a(int n2, boolean bl, boolean bl2) {
            this((Supplier<HandlerThread>)new a$$ExternalSyntheticLambda1(n2), (Supplier<HandlerThread>)new a$$ExternalSyntheticLambda0(n2), bl, bl2);
        }

        a(Supplier<HandlerThread> supplier, Supplier<HandlerThread> supplier2, boolean bl, boolean bl2) {
            this.b = supplier;
            this.c = supplier2;
            this.d = bl;
            this.e = bl2;
        }

        private static /* synthetic */ HandlerThread a(int n2) {
            return new HandlerThread(a.g(n2));
        }

        private static /* synthetic */ HandlerThread b(int n2) {
            return new HandlerThread(a.f(n2));
        }

        /*
         * Loose catch block
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Lifted jumps to return sites
         */
        public a a(g.a a2) throws IOException {
            MediaCodec mediaCodec;
            a a3;
            void var5_14;
            block7 : {
                String string2 = a2.a.a;
                a3 = null;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("createCodec:");
                stringBuilder.append(string2);
                ah.a((String)stringBuilder.toString());
                mediaCodec = MediaCodec.createByCodecName((String)string2);
                HandlerThread handlerThread = (HandlerThread)this.b.get();
                HandlerThread handlerThread2 = (HandlerThread)this.c.get();
                boolean bl = this.d;
                boolean bl2 = this.e;
                a a4 = new a(mediaCodec, handlerThread, handlerThread2, bl, bl2);
                try {
                    ah.a();
                    a4.a(a2.b, a2.d, a2.e, a2.f, a2.g);
                    return a4;
                }
                catch (Exception exception) {
                    a3 = a4;
                }
                break block7;
                catch (Exception exception) {
                    a3 = null;
                }
                break block7;
                catch (Exception exception) {
                    mediaCodec = null;
                }
            }
            if (a3 == null) {
                if (mediaCodec == null) throw var5_14;
                mediaCodec.release();
                throw var5_14;
            }
            a3.e();
            throw var5_14;
        }

        public /* synthetic */ g b(g.a a2) throws IOException {
            return this.a(a2);
        }
    }

}

