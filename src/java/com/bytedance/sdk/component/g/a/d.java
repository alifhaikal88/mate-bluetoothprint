/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.util.concurrent.BlockingQueue
 *  java.util.concurrent.LinkedBlockingQueue
 */
package com.bytedance.sdk.component.g.a;

import com.bytedance.sdk.component.g.a.c;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class d<T extends c> {
    private int a;
    private BlockingQueue<T> b = new LinkedBlockingQueue();

    private d(int n2) {
        this.a = n2;
    }

    public static d a(int n2) {
        return new d<T>(n2);
    }

    public T a() {
        return (T)((c)this.b.poll());
    }

    public boolean a(T t2) {
        if (t2 == null) {
            return false;
        }
        t2.a();
        if (this.b.size() >= this.a) {
            return false;
        }
        return this.b.offer(t2);
    }
}

