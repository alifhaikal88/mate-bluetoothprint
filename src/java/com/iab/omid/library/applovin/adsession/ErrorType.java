/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.applovin.adsession;

public final class ErrorType
extends Enum<ErrorType> {
    private static final /* synthetic */ ErrorType[] $VALUES;
    public static final /* enum */ ErrorType GENERIC;
    public static final /* enum */ ErrorType VIDEO;
    private final String errorType;

    static {
        ErrorType errorType;
        ErrorType errorType2;
        GENERIC = errorType = new ErrorType("generic");
        VIDEO = errorType2 = new ErrorType("video");
        $VALUES = new ErrorType[]{errorType, errorType2};
    }

    private ErrorType(String string3) {
        this.errorType = string3;
    }

    public static ErrorType valueOf(String string2) {
        return (ErrorType)Enum.valueOf(ErrorType.class, (String)string2);
    }

    public static ErrorType[] values() {
        return (ErrorType[])$VALUES.clone();
    }

    public String toString() {
        return this.errorType;
    }
}

