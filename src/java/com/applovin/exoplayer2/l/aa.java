/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.util.Collections
 *  java.util.Comparator
 *  java.util.PriorityQueue
 */
package com.applovin.exoplayer2.l;

import com.applovin.exoplayer2.l.ai;
import java.util.Collections;
import java.util.Comparator;
import java.util.PriorityQueue;

public final class aa {
    private final Object a = new Object();
    private final PriorityQueue<Integer> b = new PriorityQueue(10, Collections.reverseOrder());
    private int c = Integer.MIN_VALUE;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(int n2) {
        Object object;
        Object object2 = object = this.a;
        synchronized (object2) {
            this.b.add((Object)n2);
            this.c = Math.max((int)this.c, (int)n2);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(int n2) {
        Object object;
        Object object2 = object = this.a;
        synchronized (object2) {
            this.b.remove((Object)n2);
            int n3 = this.b.isEmpty() ? Integer.MIN_VALUE : ai.a((Integer)this.b.peek());
            this.c = n3;
            this.a.notifyAll();
            return;
        }
    }
}

