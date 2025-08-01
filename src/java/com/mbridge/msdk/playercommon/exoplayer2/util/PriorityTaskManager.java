/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.IOException
 *  java.lang.Integer
 *  java.lang.InterruptedException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Collections
 *  java.util.Comparator
 *  java.util.PriorityQueue
 */
package com.mbridge.msdk.playercommon.exoplayer2.util;

import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.PriorityQueue;

public final class PriorityTaskManager {
    private int highestPriority = Integer.MIN_VALUE;
    private final Object lock = new Object();
    private final PriorityQueue<Integer> queue = new PriorityQueue(10, Collections.reverseOrder());

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void add(int n2) {
        Object object;
        Object object2 = object = this.lock;
        synchronized (object2) {
            this.queue.add((Object)n2);
            this.highestPriority = Math.max((int)this.highestPriority, (int)n2);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void proceed(int n2) throws InterruptedException {
        Object object;
        Object object2 = object = this.lock;
        synchronized (object2) {
            while (this.highestPriority != n2) {
                this.lock.wait();
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean proceedNonBlocking(int n2) {
        Object object;
        Object object2 = object = this.lock;
        synchronized (object2) {
            if (this.highestPriority != n2) return false;
            return true;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void proceedOrThrow(int n2) throws PriorityTooLowException {
        Object object;
        Object object2 = object = this.lock;
        synchronized (object2) {
            if (this.highestPriority == n2) {
                return;
            }
            throw new PriorityTooLowException(n2, this.highestPriority);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void remove(int n2) {
        Object object;
        Object object2 = object = this.lock;
        synchronized (object2) {
            this.queue.remove((Object)n2);
            int n3 = this.queue.isEmpty() ? Integer.MIN_VALUE : (Integer)this.queue.peek();
            this.highestPriority = n3;
            this.lock.notifyAll();
            return;
        }
    }

    public static class PriorityTooLowException
    extends IOException {
        public PriorityTooLowException(int n2, int n3) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Priority too low [priority=");
            stringBuilder.append(n2);
            stringBuilder.append(", highest=");
            stringBuilder.append(n3);
            stringBuilder.append("]");
            super(stringBuilder.toString());
        }
    }

}

