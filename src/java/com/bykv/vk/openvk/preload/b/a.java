/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.List
 *  java.util.Map
 */
package com.bykv.vk.openvk.preload.b;

import com.bykv.vk.openvk.preload.b.b;
import com.bykv.vk.openvk.preload.b.c;
import com.bykv.vk.openvk.preload.b.e;
import com.bykv.vk.openvk.preload.b.h;
import com.bykv.vk.openvk.preload.b.i;
import com.bykv.vk.openvk.preload.b.l;
import com.bykv.vk.openvk.preload.b.m;
import java.util.List;
import java.util.Map;

public abstract class a<IN, OUT>
extends l<IN, OUT> {
    @Override
    public final Object a(b<OUT> b2, IN IN) throws Throwable {
        new m<OUT>(b2);
        String string2 = this.a(IN);
        l.a a2 = (l.a)this.g.get((Object)string2);
        if (a2 != null) {
            List<h> list = a2.a;
            Object object = c.a(list, ((i)b2).a, this).a(IN);
            if (!a.a(list)) {
                return object;
            }
            return b2.a(object);
        }
        throw new IllegalArgumentException("can not found branch, branch name is\uff1a".concat(String.valueOf((Object)string2)));
    }

    protected abstract String a(IN var1);
}

