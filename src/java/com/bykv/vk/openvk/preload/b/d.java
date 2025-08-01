/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.concurrent.atomic.AtomicLong
 */
package com.bykv.vk.openvk.preload.b;

import com.bykv.vk.openvk.preload.b.b;
import com.bykv.vk.openvk.preload.b.b.a;
import com.bykv.vk.openvk.preload.b.m;
import java.util.concurrent.atomic.AtomicLong;

public abstract class d<IN, OUT> {
    private static AtomicLong g = new AtomicLong();
    d a;
    IN b;
    public OUT c;
    a d;
    b e;
    public long f;

    public abstract Object a(b<OUT> var1, IN var2) throws Throwable;

    final void a(b b2, d d2, IN IN, a a2, Object[] arrobject) {
        block4 : {
            block3 : {
                long l2;
                block2 : {
                    this.e = new m<IN>(b2);
                    this.a = d2;
                    this.b = IN;
                    this.d = a2;
                    if (d2 == null) break block2;
                    this.f = d2.f;
                    break block3;
                }
                this.f = l2 = g.getAndIncrement();
                if (l2 < 0L) break block4;
            }
            this.a(arrobject);
            return;
        }
        throw new RuntimeException("Pipeline ID use up!");
    }

    protected /* varargs */ void a(Object ... arrobject) {
    }

    protected final void b(Throwable throwable) {
        a a2 = this.d;
        if (a2 == null) {
            return;
        }
        a2.c(this.e, this, throwable);
    }
}

