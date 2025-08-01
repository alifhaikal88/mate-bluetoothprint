/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.Serializable
 *  java.lang.Long
 *  java.lang.String
 *  java.util.concurrent.atomic.AtomicLong
 */
package com.splunk.mint.network;

import com.splunk.mint.network.Metric;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLong;

public class Counter
extends Metric<Long> {
    private AtomicLong count = new AtomicLong();

    public Counter(String string2) {
        super(string2);
    }

    public void dec() {
        this.count.decrementAndGet();
    }

    public void dec(long l) {
        this.count.getAndAdd(-l);
    }

    @Override
    public Long getValue() {
        return this.count.get();
    }

    public void inc() {
        this.count.incrementAndGet();
    }

    public void inc(long l) {
        this.count.addAndGet(l);
    }
}

