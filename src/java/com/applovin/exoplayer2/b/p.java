/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.l.ai
 *  java.lang.Double
 *  java.lang.Float
 *  java.lang.IllegalStateException
 *  java.nio.Buffer
 *  java.nio.ByteBuffer
 */
package com.applovin.exoplayer2.b;

import com.applovin.exoplayer2.b.f;
import com.applovin.exoplayer2.b.l;
import com.applovin.exoplayer2.l.ai;
import java.nio.Buffer;
import java.nio.ByteBuffer;

final class p
extends l {
    private static final int d = Float.floatToIntBits((float)Float.NaN);

    p() {
    }

    private static void a(int n2, ByteBuffer byteBuffer) {
        double d2 = n2;
        Double.isNaN((double)d2);
        int n3 = Float.floatToIntBits((float)((float)(d2 * 4.656612875245797E-10)));
        if (n3 == d) {
            n3 = Float.floatToIntBits((float)0.0f);
        }
        byteBuffer.putInt(n3);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void a(ByteBuffer byteBuffer) {
        int n2;
        ByteBuffer byteBuffer2;
        int n3 = byteBuffer.limit();
        int n4 = n3 - n2;
        int n5 = this.b.d;
        if (n5 != 536870912) {
            if (n5 != 805306368) throw new IllegalStateException();
            byteBuffer2 = this.a(n4);
            for (n2 = byteBuffer.position(); n2 < n3; n2 += 4) {
                p.a(255 & byteBuffer.get(n2) | (255 & byteBuffer.get(n2 + 1)) << 8 | (255 & byteBuffer.get(n2 + 2)) << 16 | (255 & byteBuffer.get(n2 + 3)) << 24, byteBuffer2);
            }
        } else {
            byteBuffer2 = this.a(4 * (n4 / 3));
            while (n2 < n3) {
                p.a((255 & byteBuffer.get(n2)) << 8 | (255 & byteBuffer.get(n2 + 1)) << 16 | (255 & byteBuffer.get(n2 + 2)) << 24, byteBuffer2);
                n2 += 3;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBuffer2.flip();
    }

    @Override
    public f.a b(f.a a2) throws f.b {
        int n2 = a2.d;
        if (ai.e((int)n2)) {
            if (n2 != 4) {
                return new f.a(a2.b, a2.c, 4);
            }
            return f.a.a;
        }
        throw new f.b(a2);
    }
}

