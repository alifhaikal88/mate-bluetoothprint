/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.ironsource.mediationsdk.adunit.adapter.utility;

public final class AdapterErrorType
extends Enum<AdapterErrorType> {
    private static final /* synthetic */ AdapterErrorType[] $VALUES;
    public static final /* enum */ AdapterErrorType ADAPTER_ERROR_TYPE_AD_EXPIRED;
    public static final /* enum */ AdapterErrorType ADAPTER_ERROR_TYPE_INTERNAL;
    public static final /* enum */ AdapterErrorType ADAPTER_ERROR_TYPE_NO_FILL;

    static {
        AdapterErrorType adapterErrorType;
        AdapterErrorType adapterErrorType2;
        AdapterErrorType adapterErrorType3;
        ADAPTER_ERROR_TYPE_NO_FILL = adapterErrorType2 = new AdapterErrorType();
        ADAPTER_ERROR_TYPE_AD_EXPIRED = adapterErrorType3 = new AdapterErrorType();
        ADAPTER_ERROR_TYPE_INTERNAL = adapterErrorType = new AdapterErrorType();
        $VALUES = new AdapterErrorType[]{adapterErrorType2, adapterErrorType3, adapterErrorType};
    }

    public static AdapterErrorType valueOf(String string) {
        return (AdapterErrorType)Enum.valueOf(AdapterErrorType.class, (String)string);
    }

    public static AdapterErrorType[] values() {
        return (AdapterErrorType[])$VALUES.clone();
    }
}

