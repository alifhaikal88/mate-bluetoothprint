/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.media.MediaCodec
 *  android.media.MediaCodec$BufferInfo
 *  android.media.MediaCodec$CryptoInfo
 *  android.media.MediaCodec$OnFrameRenderedListener
 *  android.media.MediaCrypto
 *  android.media.MediaFormat
 *  android.os.Bundle
 *  android.os.Handler
 *  android.view.Surface
 *  com.applovin.exoplayer2.c.c
 *  com.applovin.exoplayer2.f.g
 *  com.applovin.exoplayer2.f.g$a
 *  com.applovin.exoplayer2.f.g$b
 *  com.applovin.exoplayer2.f.g$c
 *  com.applovin.exoplayer2.f.m$
 *  com.applovin.exoplayer2.f.m$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.l.a
 *  com.applovin.exoplayer2.l.ah
 *  com.applovin.exoplayer2.l.ai
 *  java.io.IOException
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.nio.ByteBuffer
 */
package com.applovin.exoplayer2.f;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import com.applovin.exoplayer2.c.c;
import com.applovin.exoplayer2.f.g;
import com.applovin.exoplayer2.f.i;
import com.applovin.exoplayer2.f.m$;
import com.applovin.exoplayer2.l.ah;
import com.applovin.exoplayer2.l.ai;
import java.io.IOException;
import java.nio.ByteBuffer;

public class m
implements g {
    private final MediaCodec a;
    private final Surface b;
    private ByteBuffer[] c;
    private ByteBuffer[] d;

    public static /* synthetic */ void $r8$lambda$2Bbdhs5TT8JsBqNyiDKWiy821TU(m m2, g.c c2, MediaCodec mediaCodec, long l2, long l3) {
        m2.a(c2, mediaCodec, l2, l3);
    }

    private m(MediaCodec mediaCodec, Surface surface) {
        this.a = mediaCodec;
        this.b = surface;
        if (ai.a < 21) {
            this.c = mediaCodec.getInputBuffers();
            this.d = mediaCodec.getOutputBuffers();
        }
    }

    private /* synthetic */ void a(g.c c2, MediaCodec mediaCodec, long l2, long l3) {
        c2.a((g)this, l2, l3);
    }

    public int a(MediaCodec.BufferInfo bufferInfo) {
        int n2;
        do {
            if ((n2 = this.a.dequeueOutputBuffer(bufferInfo, 0L)) != -3 || ai.a >= 21) continue;
            this.d = this.a.getOutputBuffers();
        } while (n2 == -3);
        return n2;
    }

    public ByteBuffer a(int n2) {
        if (ai.a >= 21) {
            return this.a.getInputBuffer(n2);
        }
        return ((ByteBuffer[])ai.a((Object)this.c))[n2];
    }

    public void a(int n2, int n3, int n4, long l2, int n5) {
        this.a.queueInputBuffer(n2, n3, n4, l2, n5);
    }

    public void a(int n2, int n3, c c2, long l2, int n4) {
        this.a.queueSecureInputBuffer(n2, n3, c2.a(), l2, n4);
    }

    public void a(int n2, long l2) {
        this.a.releaseOutputBuffer(n2, l2);
    }

    public void a(int n2, boolean bl) {
        this.a.releaseOutputBuffer(n2, bl);
    }

    public void a(Bundle bundle) {
        this.a.setParameters(bundle);
    }

    public void a(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    public void a(g.c c2, Handler handler) {
        this.a.setOnFrameRenderedListener((MediaCodec.OnFrameRenderedListener)new $ExternalSyntheticLambda0(this, c2), handler);
    }

    public boolean a() {
        return false;
    }

    public int b() {
        return this.a.dequeueInputBuffer(0L);
    }

    public ByteBuffer b(int n2) {
        if (ai.a >= 21) {
            return this.a.getOutputBuffer(n2);
        }
        return ((ByteBuffer[])ai.a((Object)this.d))[n2];
    }

    public MediaFormat c() {
        return this.a.getOutputFormat();
    }

    public void c(int n2) {
        this.a.setVideoScalingMode(n2);
    }

    public void d() {
        this.a.flush();
    }

    public void e() {
        this.c = null;
        this.d = null;
        Surface surface = this.b;
        if (surface != null) {
            surface.release();
        }
        this.a.release();
    }

    private static final class a {
        public static Surface a(MediaCodec mediaCodec) {
            return mediaCodec.createInputSurface();
        }
    }

    public static class b
    implements g.b {
        protected MediaCodec a(g.a a2) throws IOException {
            com.applovin.exoplayer2.l.a.b((Object)a2.a);
            String string2 = a2.a.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("createCodec:");
            stringBuilder.append(string2);
            ah.a((String)stringBuilder.toString());
            MediaCodec mediaCodec = MediaCodec.createByCodecName((String)string2);
            ah.a();
            return mediaCodec;
        }

        /*
         * Loose catch block
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Lifted jumps to return sites
         */
        public g b(g.a a2) throws IOException {
            void var3_10;
            MediaCodec mediaCodec;
            Surface surface;
            block12 : {
                void var6_8;
                Surface surface2;
                block11 : {
                    surface = null;
                    mediaCodec = this.a(a2);
                    ah.a((String)"configureCodec");
                    mediaCodec.configure(a2.b, a2.d, a2.e, a2.f);
                    ah.a();
                    if (a2.g) {
                        if (ai.a < 18) throw new IllegalStateException("Encoding from a surface is only supported on API 18 and up.");
                        surface2 = a.a(mediaCodec);
                        break block11;
                    }
                    surface2 = null;
                }
                try {
                    ah.a((String)"startCodec");
                    mediaCodec.start();
                    ah.a();
                    return new m(mediaCodec, surface2);
                }
                catch (RuntimeException runtimeException) {
                }
                catch (IOException iOException) {
                    // empty catch block
                }
                void var7_9 = var6_8;
                surface = surface2;
                var3_10 = var7_9;
                break block12;
                catch (RuntimeException runtimeException) {
                    surface = null;
                }
                catch (IOException iOException) {
                    surface = null;
                }
                break block12;
                catch (RuntimeException runtimeException) {
                }
                catch (IOException iOException) {
                    // empty catch block
                }
                mediaCodec = null;
            }
            if (surface != null) {
                surface.release();
            }
            if (mediaCodec == null) throw var3_10;
            mediaCodec.release();
            throw var3_10;
        }
    }

}

