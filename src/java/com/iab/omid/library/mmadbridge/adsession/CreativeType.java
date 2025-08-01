/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.mmadbridge.adsession;

public final class CreativeType
extends Enum<CreativeType> {
    private static final /* synthetic */ CreativeType[] $VALUES;
    public static final /* enum */ CreativeType AUDIO;
    public static final /* enum */ CreativeType DEFINED_BY_JAVASCRIPT;
    public static final /* enum */ CreativeType HTML_DISPLAY;
    public static final /* enum */ CreativeType NATIVE_DISPLAY;
    public static final /* enum */ CreativeType VIDEO;
    private final String creativeType;

    static {
        CreativeType creativeType;
        CreativeType creativeType2;
        CreativeType creativeType3;
        CreativeType creativeType4;
        CreativeType creativeType5;
        DEFINED_BY_JAVASCRIPT = creativeType2 = new CreativeType("definedByJavaScript");
        HTML_DISPLAY = creativeType = new CreativeType("htmlDisplay");
        NATIVE_DISPLAY = creativeType5 = new CreativeType("nativeDisplay");
        VIDEO = creativeType4 = new CreativeType("video");
        AUDIO = creativeType3 = new CreativeType("audio");
        $VALUES = new CreativeType[]{creativeType2, creativeType, creativeType5, creativeType4, creativeType3};
    }

    private CreativeType(String string3) {
        this.creativeType = string3;
    }

    public static CreativeType valueOf(String string2) {
        return (CreativeType)Enum.valueOf(CreativeType.class, (String)string2);
    }

    public static CreativeType[] values() {
        return (CreativeType[])$VALUES.clone();
    }

    public String toString() {
        return this.creativeType;
    }
}

