/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.media.MediaCodec
 *  android.media.MediaCodec$BufferInfo
 *  android.media.MediaCrypto
 *  android.media.MediaFormat
 *  android.os.Bundle
 *  android.os.Handler
 *  android.view.Surface
 *  com.applovin.exoplayer2.c.c
 *  java.io.IOException
 *  java.lang.Object
 *  java.nio.ByteBuffer
 */
package com.applovin.exoplayer2.f;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import com.applovin.exoplayer2.f.i;
import com.applovin.exoplayer2.f.m;
import com.applovin.exoplayer2.v;
import java.io.IOException;
import java.nio.ByteBuffer;

public interface g {
    public int a(MediaCodec.BufferInfo var1);

    public ByteBuffer a(int var1);

    public void a(int var1, int var2, int var3, long var4, int var6);

    public void a(int var1, int var2, com.applovin.exoplayer2.c.c var3, long var4, int var6);

    public void a(int var1, long var2);

    public void a(int var1, boolean var2);

    public void a(Bundle var1);

    public void a(Surface var1);

    public void a(c var1, Handler var2);

    public boolean a();

    public int b();

    public ByteBuffer b(int var1);

    public MediaFormat c();

    public void c(int var1);

    public void d();

    public void e();

    public static final class a {
        public final i a;
        public final MediaFormat b;
        public final v c;
        public final Surface d;
        public final MediaCrypto e;
        public final int f;
        public final boolean g;

        private a(i i2, MediaFormat mediaFormat, v v2, Surface surface, MediaCrypto mediaCrypto, int n2, boolean bl) {
            this.a = i2;
            this.b = mediaFormat;
            this.c = v2;
            this.d = surface;
            this.e = mediaCrypto;
            this.f = n2;
            this.g = bl;
        }

        public static a a(i i2, MediaFormat mediaFormat, v v2, MediaCrypto mediaCrypto) {
            a a2 = new a(i2, mediaFormat, v2, null, mediaCrypto, 0, false);
            return a2;
        }

        public static a a(i i2, MediaFormat mediaFormat, v v2, Surface surface, MediaCrypto mediaCrypto) {
            a a2 = new a(i2, mediaFormat, v2, surface, mediaCrypto, 0, false);
            return a2;
        }
    }

    public static interface b {
        public static final b a = new m.b();

        public g b(a var1) throws IOException;
    }

    public static interface c {
        public void a(g var1, long var2, long var4);
    }

}

