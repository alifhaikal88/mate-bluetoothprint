/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.os.Bundle
 *  com.applovin.impl.mediation.a.c
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.a
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.impl.mediation;

import android.app.Activity;
import android.os.Bundle;
import com.applovin.impl.mediation.a.c;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.y;

public class a
extends com.applovin.impl.sdk.utils.a {
    private final com.applovin.impl.sdk.a a;
    private final y b;
    private a c;
    private c d;
    private int e;
    private boolean f;

    a(o o2) {
        this.b = o2.F();
        this.a = o2.E();
    }

    public void a() {
        if (y.a()) {
            this.b.b("AdActivityObserver", "Cancelling...");
        }
        this.a.b(this);
        this.c = null;
        this.d = null;
        this.e = 0;
        this.f = false;
    }

    public void a(c c2, a a2) {
        if (y.a()) {
            y y2 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Starting for ad ");
            stringBuilder.append(c2.getAdUnitId());
            stringBuilder.append("...");
            y2.b("AdActivityObserver", stringBuilder.toString());
        }
        this.a();
        this.c = a2;
        this.d = c2;
        this.a.a(this);
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (!this.f) {
            this.f = true;
        }
        this.e = 1 + this.e;
        if (y.a()) {
            y y2 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Created Activity: ");
            stringBuilder.append((Object)activity);
            stringBuilder.append(", counter is ");
            stringBuilder.append(this.e);
            y2.b("AdActivityObserver", stringBuilder.toString());
        }
    }

    public void onActivityDestroyed(Activity activity) {
        if (!this.f) {
            return;
        }
        this.e = -1 + this.e;
        if (y.a()) {
            y y2 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Destroyed Activity: ");
            stringBuilder.append((Object)activity);
            stringBuilder.append(", counter is ");
            stringBuilder.append(this.e);
            y2.b("AdActivityObserver", stringBuilder.toString());
        }
        if (this.e <= 0) {
            if (y.a()) {
                this.b.b("AdActivityObserver", "Last ad Activity destroyed");
            }
            if (this.c != null) {
                if (y.a()) {
                    this.b.b("AdActivityObserver", "Invoking callback...");
                }
                this.c.a(this.d);
            }
            this.a();
        }
    }

    public static interface a {
        public void a(c var1);
    }

}

