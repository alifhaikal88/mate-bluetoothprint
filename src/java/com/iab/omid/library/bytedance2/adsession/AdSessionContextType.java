/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.bytedance2.adsession;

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
        HTML = adSessionContextType = new AdSessionContextType("html");
        NATIVE = adSessionContextType2 = new AdSessionContextType("native");
        JAVASCRIPT = adSessionContextType3 = new AdSessionContextType("javascript");
        $VALUES = new AdSessionContextType[]{adSessionContextType, adSessionContextType2, adSessionContextType3};
    }

    private AdSessionContextType(String string2) {
        this.typeString = string2;
    }

    public static AdSessionContextType valueOf(String string) {
        return (AdSessionContextType)Enum.valueOf(AdSessionContextType.class, (String)string);
    }

    public static AdSessionContextType[] values() {
        return (AdSessionContextType[])$VALUES.clone();
    }

    public String toString() {
        return this.typeString;
    }
}

