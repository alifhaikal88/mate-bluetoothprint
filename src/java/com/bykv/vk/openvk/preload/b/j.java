/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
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

public abstract class j<IN, OUT>
extends l<IN, OUT> {
    private String h;

    @Override
    public final Object a(b<OUT> b2, IN IN) throws Throwable {
        IllegalArgumentException illegalArgumentException;
        new m<OUT>(b2);
        this.h = this.a(IN);
        l.a a2 = (l.a)this.g.get((Object)this.h);
        while (a2 != null) {
            Object object;
            block5 : {
                List<h> list = a2.a;
                object = c.a(list, ((i)b2).a, this).a(IN);
                if (j.a(list)) break block5;
                return object;
            }
            try {
                Object object2 = b2.a(object);
                return object2;
            }
            catch (Throwable throwable) {
                new m<OUT>(b2);
                this.h = this.a(IN, throwable, this.h);
                a2 = (l.a)this.g.get((Object)this.h);
            }
            catch (i.a a3) {
                Throwable throwable = a3.getCause();
                new m<OUT>(b2);
                this.h = this.a(IN, throwable, this.h);
                a2 = (l.a)this.g.get((Object)this.h);
            }
        }
        StringBuilder stringBuilder = new StringBuilder("can not found branch\uff0cbranch name is\uff1a");
        stringBuilder.append(this.h);
        illegalArgumentException = new IllegalArgumentException(stringBuilder.toString());
        throw illegalArgumentException;
    }

    protected abstract String a(IN var1);

    protected abstract String a(IN var1, Throwable var2, String var3);
}

