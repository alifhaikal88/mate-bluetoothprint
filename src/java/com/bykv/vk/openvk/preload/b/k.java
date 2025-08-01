/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.Throwable
 */
package com.bykv.vk.openvk.preload.b;

import com.bykv.vk.openvk.preload.b.b;
import com.bykv.vk.openvk.preload.b.d;
import com.bykv.vk.openvk.preload.b.i;

public abstract class k<IN, OUT>
extends d<IN, OUT> {
    protected IN g;

    @Override
    private Object a(b<OUT> b2, Throwable throwable) throws Throwable {
        while (this.a(throwable)) {
            try {
                Object object = b2.a(this.a());
                return object;
            }
            catch (i.a a2) {
                throwable = a2.getCause();
                return throwable;
            }
            finally {
            }
        }
        throw throwable;
    }

    protected OUT a() {
        return (OUT)this.g;
    }

    @Override
    public final Object a(b<OUT> b2, IN IN) throws Throwable {
        this.g = IN;
        try {
            Object object = b2.a(this.a());
            return object;
        }
        catch (Throwable throwable) {
            return this.a(b2, (IN)throwable);
        }
        catch (i.a a2) {
            return this.a(b2, (IN)a2.getCause());
        }
    }

    protected abstract boolean a(Throwable var1);
}

