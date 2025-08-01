/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.o
 *  com.applovin.mediation.MaxAd
 *  com.applovin.mediation.MaxAdListener
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.Object
 *  java.lang.Runnable
 */
package com.applovin.impl.mediation;

import com.applovin.impl.mediation.a;
import com.applovin.impl.mediation.c;
import com.applovin.impl.sdk.o;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;
import com.applovin.sdk.AppLovinSdkUtils;

public class b
implements a.a,
c.a {
    private final a a;
    private final c b;
    private final MaxAdListener c;

    public b(o o2, MaxAdListener maxAdListener) {
        this.c = maxAdListener;
        this.a = new a(o2);
        this.b = new c(o2, this);
    }

    @Override
    public void a(final com.applovin.impl.mediation.a.c c2) {
        long l2 = c2.K();
        AppLovinSdkUtils.runOnUiThreadDelayed((Runnable)new Runnable(){

            public void run() {
                b.this.c.onAdHidden((MaxAd)c2);
            }
        }, (long)l2);
    }

    public void a(MaxAd maxAd) {
        this.b.a();
        this.a.a();
    }

    public void b(com.applovin.impl.mediation.a.c c2) {
        long l2 = c2.I();
        if (l2 >= 0L) {
            this.b.a(c2, l2);
        }
        if (c2.J()) {
            this.a.a(c2, this);
        }
    }

    @Override
    public void c(com.applovin.impl.mediation.a.c c2) {
        this.c.onAdHidden((MaxAd)c2);
    }

}

