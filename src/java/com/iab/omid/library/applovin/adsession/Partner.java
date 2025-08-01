/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.iab.omid.library.applovin.utils.g
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.applovin.adsession;

import com.iab.omid.library.applovin.utils.g;

public class Partner {
    private final String name;
    private final String version;

    private Partner(String string, String string2) {
        this.name = string;
        this.version = string2;
    }

    public static Partner createPartner(String string, String string2) {
        g.a((String)string, (String)"Name is null or empty");
        g.a((String)string2, (String)"Version is null or empty");
        return new Partner(string, string2);
    }

    public String getName() {
        return this.name;
    }

    public String getVersion() {
        return this.version;
    }
}

