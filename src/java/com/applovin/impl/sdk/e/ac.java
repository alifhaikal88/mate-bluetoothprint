/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.o
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.impl.sdk.e;

import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.o;

public class ac
extends d {
    private final Runnable a;

    public ac(o o2, String string, Runnable runnable) {
        this(o2, false, string, runnable);
    }

    public ac(o o2, boolean bl, String string, Runnable runnable) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TaskRunnable:");
        stringBuilder.append(string);
        super(stringBuilder.toString(), o2, bl);
        this.a = runnable;
    }

    public void run() {
        this.a.run();
    }
}

