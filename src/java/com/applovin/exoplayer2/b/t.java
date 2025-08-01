/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.l.ai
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

final class t
extends l {
    t() {
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void a(ByteBuffer byteBuffer) {
        int n2;
        int n3;
        int n4;
        block16 : {
            block14 : {
                block15 : {
                    int n5;
                    block17 : {
                        n3 = byteBuffer.position();
                        n4 = byteBuffer.limit();
                        n2 = n4 - n3;
                        n5 = this.b.d;
                        if (n5 == 3) break block14;
                        if (n5 == 4) break block15;
                        if (n5 == 268435456) break block16;
                        if (n5 != 536870912) break block17;
                        n2 /= 3;
                        break block14;
                    }
                    if (n5 != 805306368) {
                        throw new IllegalStateException();
                    }
                }
                n2 /= 2;
                break block16;
            }
            n2 *= 2;
        }
        ByteBuffer byteBuffer2 = this.a(n2);
        int n6 = this.b.d;
        if (n6 != 3) {
            if (n6 != 4) {
                if (n6 != 268435456) {
                    if (n6 != 536870912) {
                        if (n6 != 805306368) throw new IllegalStateException();
                        while (n3 < n4) {
                            byteBuffer2.put(byteBuffer.get(n3 + 2));
                            byteBuffer2.put(byteBuffer.get(n3 + 3));
                            n3 += 4;
                        }
                    } else {
                        while (n3 < n4) {
                            byteBuffer2.put(byteBuffer.get(n3 + 1));
                            byteBuffer2.put(byteBuffer.get(n3 + 2));
                            n3 += 3;
                        }
                    }
                } else {
                    while (n3 < n4) {
                        byteBuffer2.put(byteBuffer.get(n3 + 1));
                        byteBuffer2.put(byteBuffer.get(n3));
                        n3 += 2;
                    }
                }
            } else {
                while (n3 < n4) {
                    short s2 = (short)(32767.0f * ai.a((float)byteBuffer.getFloat(n3), (float)-1.0f, (float)1.0f));
                    byteBuffer2.put((byte)(s2 & 255));
                    byteBuffer2.put((byte)(255 & s2 >> 8));
                    n3 += 4;
                }
            }
        } else {
            while (n3 < n4) {
                byteBuffer2.put((byte)0);
                byteBuffer2.put((byte)(-128 + (255 & byteBuffer.get(n3))));
                ++n3;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBuffer2.flip();
    }

    @Override
    public f.a b(f.a a2) throws f.b {
        int n2 = a2.d;
        if (n2 != 3 && n2 != 2 && n2 != 268435456 && n2 != 536870912 && n2 != 805306368 && n2 != 4) {
            throw new f.b(a2);
        }
        if (n2 != 2) {
            return new f.a(a2.b, a2.c, 2);
        }
        return f.a.a;
    }
}

