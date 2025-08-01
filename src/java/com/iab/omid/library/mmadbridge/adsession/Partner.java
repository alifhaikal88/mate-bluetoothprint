/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.mmadbridge.adsession;

import com.iab.omid.library.mmadbridge.utils.g;

public class Partner {
    private final String name;
    private final String version;

    private Partner(String string, String string2) {
        this.name = string;
        this.version = string2;
    }

    public static Partner createPartner(String string, String string2) {
        g.a(string, "Name is null or empty");
        g.a(string2, "Version is null or empty");
        return new Partner(string, string2);
    }

    public String getName() {
        return this.name;
    }

    public String getVersion() {
        return this.version;
    }
}

