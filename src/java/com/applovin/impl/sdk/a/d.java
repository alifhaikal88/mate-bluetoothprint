/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.impl.sdk.a;

import android.view.View;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;

public class d {
    private final View a;
    private final FriendlyObstructionPurpose b;
    private final String c;

    public d(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String string) {
        this.a = view;
        this.b = friendlyObstructionPurpose;
        this.c = string;
    }

    public View a() {
        return this.a;
    }

    public FriendlyObstructionPurpose b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            d d2 = (d)object;
            View view = this.a;
            if (view != null ? !view.equals((Object)d2.a) : d2.a != null) {
                return false;
            }
            if (this.b != d2.b) {
                return false;
            }
            String string = this.c;
            String string2 = d2.c;
            if (string != null) {
                return string.equals((Object)string2);
            }
            return string2 == null;
        }
        return false;
    }

    public int hashCode() {
        View view = this.a;
        int n2 = view != null ? view.hashCode() : 0;
        int n3 = n2 * 31;
        FriendlyObstructionPurpose friendlyObstructionPurpose = this.b;
        int n4 = friendlyObstructionPurpose != null ? friendlyObstructionPurpose.hashCode() : 0;
        int n5 = 31 * (n3 + n4);
        String string = this.c;
        int n6 = 0;
        if (string != null) {
            n6 = string.hashCode();
        }
        return n5 + n6;
    }
}

