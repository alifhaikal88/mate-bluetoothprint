/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Comparable
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.util.concurrent.Callable
 *  java.util.concurrent.FutureTask
 */
package com.bytedance.sdk.component.g;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

public class g<V>
extends FutureTask<V>
implements Comparable<g<V>> {
    private int a;
    private int b;

    public g(Runnable runnable, V v2, int n2, int n3) {
        super(runnable, v2);
        if (n2 == -1) {
            n2 = 5;
        }
        this.a = n2;
        this.b = n3;
    }

    public g(Callable<V> callable, int n2, int n3) {
        super(callable);
        if (n2 == -1) {
            n2 = 5;
        }
        this.a = n2;
        this.b = n3;
    }

    public int a() {
        return this.a;
    }

    public int a(g g2) {
        if (this.a() < g2.a()) {
            return 1;
        }
        if (this.a() > g2.a()) {
            return -1;
        }
        return 0;
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.a((g)((Object)object));
    }
}

