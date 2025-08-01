/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.inmobi.adsession;

public final class AdSessionContextType
extends Enum<AdSessionContextType> {
    private static final /* synthetic */ AdSessionContextType[] $VALUES;
    public static final /* enum */ AdSessionContextType HTML;
    public static final /* enum */ AdSessionContextType JAVASCRIPT;
    public static final /* enum */ AdSessionContextType NATIVE;
    private final String typeString;

    static {
        AdSessionContextType adSessionContextType;
        AdSessionContextType adSessionContextType2;
        AdSessionContextType adSessionContextType3;
        HTML = adSessionContextType2 = new AdSessionContextType("html");
        NATIVE = adSessionContextType3 = new AdSessionContextType("native");
        JAVASCRIPT = adSessionContextType = new AdSessionContextType("javascript");
        $VALUES = new AdSessionContextType[]{adSessionContextType2, adSessionContextType3, adSessionContextType};
    }

    private AdSessionContextType(String string3) {
        this.typeString = string3;
    }

    public static AdSessionContextType valueOf(String string2) {
        return (AdSessionContextType)Enum.valueOf(AdSessionContextType.class, (String)string2);
    }

    public static AdSessionContextType[] values() {
        return (AdSessionContextType[])$VALUES.clone();
    }

    public String toString() {
        return this.typeString;
    }
}

