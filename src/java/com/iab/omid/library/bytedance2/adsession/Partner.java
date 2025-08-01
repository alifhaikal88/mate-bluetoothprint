/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.bytedance2.adsession;

import com.iab.omid.library.bytedance2.utils.g;

public class Partner {
    private final String name;
    private final String version;

    private Partner(String string2, String string3) {
        this.name = string2;
        this.version = string3;
    }

    public static Partner createPartner(String string2, String string3) {
        g.a(string2, "Name is null or empty");
        g.a(string3, "Version is null or empty");
        return new Partner(string2, string3);
    }

    public String getName() {
        return this.name;
    }

    public String getVersion() {
        return this.version;
    }
}

