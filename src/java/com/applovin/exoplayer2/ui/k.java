/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.applovin.exoplayer2.ui;

public interface k {
    public void a(a var1);

    public void a(long[] var1, boolean[] var2, int var3);

    public long getPreferredUpdateDelay();

    public void setBufferedPosition(long var1);

    public void setDuration(long var1);

    public void setEnabled(boolean var1);

    public void setPosition(long var1);

    public static interface a {
        public void a(k var1, long var2);

        public void a(k var1, long var2, boolean var4);

        public void b(k var1, long var2);
    }

}

