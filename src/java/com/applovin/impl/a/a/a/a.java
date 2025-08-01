/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.mediation.MaxAdFormat
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.impl.a.a.a;

import com.applovin.impl.sdk.ad.d;
import com.applovin.impl.sdk.ad.e;
import com.applovin.mediation.MaxAdFormat;

public class a {
    private final long a;
    private final Object b;
    private String c;
    private String d;

    public a(Object object, long l2) {
        this.b = object;
        this.a = l2;
        if (object instanceof e) {
            e e2 = (e)object;
            String string = e2.getAdZone().b() != null ? e2.getAdZone().b().getLabel() : null;
            this.c = string;
            this.d = "AppLovin";
            return;
        }
        if (object instanceof com.applovin.impl.mediation.a.a) {
            com.applovin.impl.mediation.a.a a2 = (com.applovin.impl.mediation.a.a)object;
            this.c = a2.getFormat().getLabel();
            this.d = a2.getNetworkName();
        }
    }

    public String a() {
        String string = this.c;
        if (string != null) {
            return string;
        }
        return "Unknown";
    }

    public String b() {
        String string = this.d;
        if (string != null) {
            return string;
        }
        return "Unknown";
    }

    public Object c() {
        return this.b;
    }

    public long d() {
        return this.a;
    }
}

