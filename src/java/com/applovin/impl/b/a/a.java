/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.net.Uri
 *  com.applovin.impl.sdk.c.d
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.AppLovinSdkConfiguration
 *  com.applovin.sdk.AppLovinSdkConfiguration$ConsentDialogState
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.util.List
 */
package com.applovin.impl.b.a;

import android.content.Context;
import android.net.Uri;
import com.applovin.impl.b.a.b;
import com.applovin.impl.b.a.d;
import com.applovin.impl.b.a.j;
import com.applovin.impl.sdk.o;
import com.applovin.sdk.AppLovinSdkConfiguration;
import java.util.List;

public class a {
    public static List<d> a(o o2) {
        if (!o2.aa().b()) {
            return null;
        }
        boolean bl = o2.C();
        Boolean bl2 = (Boolean)o2.b(com.applovin.impl.sdk.c.d.r, (Object)false);
        if (bl) {
            if (bl2.booleanValue()) {
                return a.c(o2);
            }
            return null;
        }
        return a.c(o2);
    }

    public static List<d> a(o o2, boolean bl) {
        if (!o2.aa().b()) {
            return null;
        }
        Boolean bl2 = com.applovin.impl.b.a.a().a(o.au());
        if (bl2 != null && bl2.booleanValue()) {
            return null;
        }
        if (bl) {
            return j.c(o2);
        }
        boolean bl3 = o2.C();
        Boolean bl4 = (Boolean)o2.b(com.applovin.impl.sdk.c.d.r, (Object)false);
        Boolean bl5 = (Boolean)o2.b(com.applovin.impl.sdk.c.d.q, (Object)false);
        if (bl3) {
            if (!bl5.booleanValue() && !bl4.booleanValue()) {
                if (!o2.D() && o2.aD().getConsentDialogState() == AppLovinSdkConfiguration.ConsentDialogState.APPLIES) {
                    return j.c(o2);
                }
                return null;
            }
            return a.b(o2);
        }
        return a.b(o2);
    }

    private static List<d> b(o o2) {
        boolean bl = AppLovinSdkConfiguration.ConsentDialogState.APPLIES == o2.aD().getConsentDialogState();
        if (bl) {
            return j.c(o2);
        }
        if (o2.aa().e() != null) {
            return j.b(o2);
        }
        return j.a(o2);
    }

    private static List<d> c(o o2) {
        if (o2.aa().e() != null) {
            return j.b(o2);
        }
        return j.a(o2);
    }
}

