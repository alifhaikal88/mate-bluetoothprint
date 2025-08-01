/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Exception
 *  java.lang.Throwable
 */
package com.applovin.exoplayer2.d;

public final class t
extends Exception {
    public final int a;

    public t(int n2) {
        this.a = n2;
    }

    public t(int n2, Exception exception) {
        super((Throwable)exception);
        this.a = n2;
    }
}

