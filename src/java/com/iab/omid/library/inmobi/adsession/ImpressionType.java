/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.inmobi.adsession;

public final class ImpressionType
extends Enum<ImpressionType> {
    private static final /* synthetic */ ImpressionType[] $VALUES;
    public static final /* enum */ ImpressionType AUDIBLE;
    public static final /* enum */ ImpressionType BEGIN_TO_RENDER;
    public static final /* enum */ ImpressionType DEFINED_BY_JAVASCRIPT;
    public static final /* enum */ ImpressionType LOADED;
    public static final /* enum */ ImpressionType ONE_PIXEL;
    public static final /* enum */ ImpressionType OTHER;
    public static final /* enum */ ImpressionType UNSPECIFIED;
    public static final /* enum */ ImpressionType VIEWABLE;
    private final String impressionType;

    static {
        ImpressionType impressionType;
        ImpressionType impressionType2;
        ImpressionType impressionType3;
        ImpressionType impressionType4;
        ImpressionType impressionType5;
        ImpressionType impressionType6;
        ImpressionType impressionType7;
        ImpressionType impressionType8;
        DEFINED_BY_JAVASCRIPT = impressionType8 = new ImpressionType("definedByJavaScript");
        UNSPECIFIED = impressionType5 = new ImpressionType("unspecified");
        LOADED = impressionType2 = new ImpressionType("loaded");
        BEGIN_TO_RENDER = impressionType7 = new ImpressionType("beginToRender");
        ONE_PIXEL = impressionType4 = new ImpressionType("onePixel");
        VIEWABLE = impressionType6 = new ImpressionType("viewable");
        AUDIBLE = impressionType = new ImpressionType("audible");
        OTHER = impressionType3 = new ImpressionType("other");
        $VALUES = new ImpressionType[]{impressionType8, impressionType5, impressionType2, impressionType7, impressionType4, impressionType6, impressionType, impressionType3};
    }

    private ImpressionType(String string2) {
        this.impressionType = string2;
    }

    public static ImpressionType valueOf(String string) {
        return (ImpressionType)Enum.valueOf(ImpressionType.class, (String)string);
    }

    public static ImpressionType[] values() {
        return (ImpressionType[])$VALUES.clone();
    }

    public String toString() {
        return this.impressionType;
    }
}

