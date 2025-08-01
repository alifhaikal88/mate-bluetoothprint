/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.Surface
 *  java.lang.Object
 *  java.lang.System
 *  java.lang.Throwable
 */
package com.applovin.exoplayer2.m;

import android.view.Surface;
import com.applovin.exoplayer2.f.h;
import com.applovin.exoplayer2.f.i;

public class g
extends h {
    public final int c;
    public final boolean d;

    public g(Throwable throwable, i i2, Surface surface) {
        super(throwable, i2);
        this.c = System.identityHashCode((Object)surface);
        boolean bl = surface == null || surface.isValid();
        this.d = bl;
    }
}

