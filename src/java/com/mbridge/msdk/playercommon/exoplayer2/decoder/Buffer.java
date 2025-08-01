/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.mbridge.msdk.playercommon.exoplayer2.decoder;

public abstract class Buffer {
    private int flags;

    public final void addFlag(int n2) {
        this.flags = n2 | this.flags;
    }

    public void clear() {
        this.flags = 0;
    }

    public final void clearFlag(int n2) {
        this.flags &= ~n2;
    }

    protected final boolean getFlag(int n2) {
        return (n2 & this.flags) == n2;
    }

    public final boolean isDecodeOnly() {
        return this.getFlag(Integer.MIN_VALUE);
    }

    public final boolean isEndOfStream() {
        return this.getFlag(4);
    }

    public final boolean isKeyFrame() {
        return this.getFlag(1);
    }

    public final void setFlags(int n2) {
        this.flags = n2;
    }
}

