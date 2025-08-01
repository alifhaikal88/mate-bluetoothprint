/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.applovin.impl.sdk.o
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.String
 *  java.util.concurrent.Callable
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.impl.sdk.e;

import android.content.Context;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.y;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class a
implements Callable<Boolean> {
    protected final o a;
    protected final String b;
    protected final y c;
    protected final AtomicBoolean d = new AtomicBoolean();
    private final Context e;

    public a(String string, o o2) {
        this.b = string;
        this.a = o2;
        this.c = o2.F();
        this.e = o.au();
    }

    public Context a() {
        return this.e;
    }

    public void a(boolean bl) {
        this.d.set(bl);
    }
}

