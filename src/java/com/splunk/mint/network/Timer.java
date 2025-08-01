/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.Serializable
 *  java.lang.Long
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 */
package com.splunk.mint.network;

import com.splunk.mint.network.Metric;
import java.io.Serializable;

public class Timer
extends Metric<Long> {
    private Long end;
    private Long start;

    public Timer(String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append("-timer");
        super(stringBuilder.toString());
        this.start = null;
        this.end = 0L;
    }

    public void done() {
        this.end = System.currentTimeMillis();
    }

    public long getStartValue() {
        Long l = this.start;
        if (l == null) {
            return 0L;
        }
        return l;
    }

    public long getStopValue() {
        return this.end;
    }

    @Override
    public Long getValue() {
        if (this.start == null) {
            return null;
        }
        Long l = this.end;
        if (l != null) {
            return l - this.start;
        }
        return System.currentTimeMillis() - this.start;
    }

    public void start() {
        if (this.start == null) {
            this.start = System.currentTimeMillis();
        }
    }
}

