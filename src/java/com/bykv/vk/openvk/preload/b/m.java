/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.UnsupportedOperationException
 */
package com.bykv.vk.openvk.preload.b;

import com.bykv.vk.openvk.preload.b.b;
import com.bykv.vk.openvk.preload.b.d;

final class m<IN>
implements b<IN> {
    private b<IN> a;

    public m(b<IN> b2) {
        this.a = b2;
    }

    @Override
    public final <I> I a(Class<? extends d<I, ?>> class_) {
        return (I)this.a.a(class_);
    }

    @Override
    public final Object a(IN IN) throws Exception {
        throw new UnsupportedOperationException();
    }

    @Override
    public final <O> O b(Class<? extends d<?, O>> class_) {
        return this.a.b(class_);
    }
}

