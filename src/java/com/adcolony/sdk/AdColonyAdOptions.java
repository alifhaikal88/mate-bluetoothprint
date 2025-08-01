/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Deprecated
 *  java.lang.Object
 *  java.lang.String
 */
package com.adcolony.sdk;

import com.adcolony.sdk.AdColonyUserMetadata;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.z0;

public class AdColonyAdOptions {
    boolean a;
    boolean b;
    AdColonyUserMetadata c;
    f1 d = c0.b();

    public AdColonyAdOptions enableConfirmationDialog(boolean bl) {
        this.a = bl;
        c0.b(this.d, "confirmation_enabled", true);
        return this;
    }

    public AdColonyAdOptions enableResultsDialog(boolean bl) {
        this.b = bl;
        c0.b(this.d, "results_enabled", true);
        return this;
    }

    public Object getOption(String string) {
        return c0.g(this.d, string);
    }

    @Deprecated
    public AdColonyUserMetadata getUserMetadata() {
        return this.c;
    }

    public AdColonyAdOptions setOption(String string, double d2) {
        if (z0.e(string)) {
            c0.a(this.d, string, d2);
        }
        return this;
    }

    public AdColonyAdOptions setOption(String string, String string2) {
        if (string != null) {
            c0.a(this.d, string, string2);
        }
        return this;
    }

    public AdColonyAdOptions setOption(String string, boolean bl) {
        if (z0.e(string)) {
            c0.b(this.d, string, bl);
        }
        return this;
    }

    @Deprecated
    public AdColonyAdOptions setUserMetadata(AdColonyUserMetadata adColonyUserMetadata) {
        this.c = adColonyUserMetadata;
        c0.a(this.d, "user_metadata", adColonyUserMetadata.b);
        return this;
    }
}

