/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.request.metrics;

public final class AdOperationError
extends Enum<AdOperationError> {
    private static final /* synthetic */ AdOperationError[] $VALUES;
    public static final /* enum */ AdOperationError already_showing;
    public static final /* enum */ AdOperationError callback_error;
    public static final /* enum */ AdOperationError callback_timeout;
    public static final /* enum */ AdOperationError init_failed;
    public static final /* enum */ AdOperationError internal;
    public static final /* enum */ AdOperationError invalid;
    public static final /* enum */ AdOperationError no_connection;
    public static final /* enum */ AdOperationError no_fill;
    public static final /* enum */ AdOperationError not_ready;
    public static final /* enum */ AdOperationError player;
    public static final /* enum */ AdOperationError timeout;

    static {
        AdOperationError adOperationError;
        AdOperationError adOperationError2;
        AdOperationError adOperationError3;
        AdOperationError adOperationError4;
        AdOperationError adOperationError5;
        AdOperationError adOperationError6;
        AdOperationError adOperationError7;
        AdOperationError adOperationError8;
        AdOperationError adOperationError9;
        AdOperationError adOperationError10;
        AdOperationError adOperationError11;
        init_failed = adOperationError8 = new AdOperationError();
        internal = adOperationError7 = new AdOperationError();
        invalid = adOperationError11 = new AdOperationError();
        no_fill = adOperationError2 = new AdOperationError();
        timeout = adOperationError4 = new AdOperationError();
        not_ready = adOperationError9 = new AdOperationError();
        player = adOperationError6 = new AdOperationError();
        no_connection = adOperationError = new AdOperationError();
        already_showing = adOperationError5 = new AdOperationError();
        callback_error = adOperationError10 = new AdOperationError();
        callback_timeout = adOperationError3 = new AdOperationError();
        $VALUES = new AdOperationError[]{adOperationError8, adOperationError7, adOperationError11, adOperationError2, adOperationError4, adOperationError9, adOperationError6, adOperationError, adOperationError5, adOperationError10, adOperationError3};
    }

    public static AdOperationError valueOf(String string) {
        return (AdOperationError)Enum.valueOf(AdOperationError.class, (String)string);
    }

    public static AdOperationError[] values() {
        return (AdOperationError[])$VALUES.clone();
    }
}

