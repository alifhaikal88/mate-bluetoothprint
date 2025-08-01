/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.IndexOutOfBoundsException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Arrays
 */
package com.mbridge.msdk.playercommon.exoplayer2.util;

import java.util.Arrays;

public final class LongArray {
    private static final int DEFAULT_INITIAL_CAPACITY = 32;
    private int size;
    private long[] values;

    public LongArray() {
        this(32);
    }

    public LongArray(int n2) {
        this.values = new long[n2];
    }

    public final void add(long l2) {
        int n2 = this.size;
        long[] arrl = this.values;
        if (n2 == arrl.length) {
            this.values = Arrays.copyOf((long[])arrl, (int)(n2 * 2));
        }
        long[] arrl2 = this.values;
        int n3 = this.size;
        this.size = n3 + 1;
        arrl2[n3] = l2;
    }

    public final long get(int n2) {
        if (n2 >= 0 && n2 < this.size) {
            return this.values[n2];
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid index ");
        stringBuilder.append(n2);
        stringBuilder.append(", size is ");
        stringBuilder.append(this.size);
        throw new IndexOutOfBoundsException(stringBuilder.toString());
    }

    public final int size() {
        return this.size;
    }

    public final long[] toArray() {
        return Arrays.copyOf((long[])this.values, (int)this.size);
    }
}

