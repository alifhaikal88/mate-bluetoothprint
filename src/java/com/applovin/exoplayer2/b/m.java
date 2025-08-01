/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.nio.Buffer
 *  java.nio.ByteBuffer
 */
package com.applovin.exoplayer2.b;

import com.applovin.exoplayer2.b.f;
import com.applovin.exoplayer2.b.l;
import com.applovin.exoplayer2.l.a;
import java.nio.Buffer;
import java.nio.ByteBuffer;

final class m
extends l {
    private int[] d;
    private int[] e;

    m() {
    }

    @Override
    public void a(ByteBuffer byteBuffer) {
        int n2;
        int[] arrn = a.b(this.e);
        int n3 = byteBuffer.limit();
        ByteBuffer byteBuffer2 = this.a((n3 - n2) / this.b.e * this.c.e);
        for (n2 = byteBuffer.position(); n2 < n3; n2 += this.b.e) {
            int n4 = arrn.length;
            for (int i2 = 0; i2 < n4; ++i2) {
                byteBuffer2.putShort(byteBuffer.getShort(n2 + 2 * arrn[i2]));
            }
        }
        byteBuffer.position(n3);
        byteBuffer2.flip();
    }

    public void a(int[] arrn) {
        this.d = arrn;
    }

    @Override
    public f.a b(f.a a2) throws f.b {
        f.b b2;
        int[] arrn = this.d;
        if (arrn == null) {
            return f.a.a;
        }
        if (a2.d == 2) {
            boolean bl = a2.c != arrn.length;
            for (int i2 = 0; i2 < arrn.length; ++i2) {
                int n2 = arrn[i2];
                if (n2 < a2.c) {
                    boolean bl2 = n2 != i2;
                    bl |= bl2;
                    continue;
                }
                throw new f.b(a2);
            }
            if (bl) {
                return new f.a(a2.b, arrn.length, 2);
            }
            return f.a.a;
        }
        b2 = new f.b(a2);
        throw b2;
    }

    @Override
    protected void i() {
        this.e = this.d;
    }

    @Override
    protected void j() {
        this.e = null;
        this.d = null;
    }
}

