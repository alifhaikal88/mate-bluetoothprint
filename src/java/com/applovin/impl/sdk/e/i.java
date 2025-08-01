/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.o
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.impl.sdk.e;

import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.p;
import com.applovin.impl.sdk.utils.d;

public class i
extends d {
    private a a;

    public i(o o2, a a2) {
        super("TaskCollectAdvertisingId", o2, true);
        this.a = a2;
    }

    public void run() {
        d.a a2 = this.f.K().l();
        this.a.a(a2);
    }

    public static interface a {
        public void a(d.a var1);
    }

}

