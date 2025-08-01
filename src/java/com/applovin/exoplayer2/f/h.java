/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.media.MediaCodec
 *  android.media.MediaCodec$CodecException
 *  com.applovin.exoplayer2.c.f
 *  com.applovin.exoplayer2.l.ai
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.applovin.exoplayer2.f;

import android.media.MediaCodec;
import com.applovin.exoplayer2.c.f;
import com.applovin.exoplayer2.f.i;
import com.applovin.exoplayer2.l.ai;

public class h
extends f {
    public final i a;
    public final String b;

    public h(Throwable throwable, i i2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Decoder failed: ");
        String string2 = i2 == null ? null : i2.a;
        stringBuilder.append(string2);
        super(stringBuilder.toString(), throwable);
        this.a = i2;
        int n2 = ai.a;
        String string3 = null;
        if (n2 >= 21) {
            string3 = h.a(throwable);
        }
        this.b = string3;
    }

    private static String a(Throwable throwable) {
        if (throwable instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException)throwable).getDiagnosticInfo();
        }
        return null;
    }
}

