/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.ThreadLocal
 */
package com.applovin.exoplayer2.l;

import com.applovin.exoplayer2.l.a;

public final class ag {
    private long a;
    private long b;
    private long c;
    private final ThreadLocal<Long> d = new ThreadLocal();

    public ag(long l2) {
        this.a(l2);
    }

    public static long d(long l2) {
        return l2 * 1000000L / 90000L;
    }

    public static long e(long l2) {
        return l2 * 90000L / 1000000L;
    }

    public long a() {
        ag ag2 = this;
        synchronized (ag2) {
            long l2;
            block3 : {
                l2 = this.a;
                if (l2 != Long.MAX_VALUE && l2 != 9223372036854775806L) break block3;
                l2 = -9223372036854775807L;
            }
            return l2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(long l2) {
        ag ag2 = this;
        synchronized (ag2) {
            this.a = l2;
            long l3 = l2 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
            this.b = l3;
            this.c = -9223372036854775807L;
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public long b() {
        ag ag2 = this;
        synchronized (ag2) {
            long l2 = this.c;
            if (l2 == -9223372036854775807L) return this.a();
            return l2 + this.b;
        }
    }

    public long b(long l2) {
        ag ag2 = this;
        synchronized (ag2) {
            block7 : {
                if (l2 == -9223372036854775807L) {
                    return -9223372036854775807L;
                }
                long l3 = this.c;
                if (l3 == -9223372036854775807L) break block7;
                long l4 = ag.e(l3);
                long l5 = (0x100000000L + l4) / 0x200000000L;
                long l6 = l2 + 0x200000000L * (l5 - 1L);
                l2 += l5 * 0x200000000L;
                if (Math.abs((long)(l6 - l4)) >= Math.abs((long)(l2 - l4))) break block7;
                l2 = l6;
            }
            long l7 = this.c(ag.d(l2));
            return l7;
        }
    }

    public long c() {
        ag ag2 = this;
        synchronized (ag2) {
            long l2 = this.b;
            return l2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public long c(long l2) {
        ag ag2 = this;
        synchronized (ag2) {
            if (l2 == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            if (this.b == -9223372036854775807L) {
                long l3 = this.a;
                if (l3 == 9223372036854775806L) {
                    l3 = a.b((Long)this.d.get());
                }
                this.b = l3 - l2;
                this.notifyAll();
            }
            this.c = l2;
            long l4 = this.b;
            return l2 + l4;
        }
    }
}

