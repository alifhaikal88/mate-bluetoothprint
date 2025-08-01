/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.store;

public final class StoreError
extends Enum<StoreError> {
    private static final /* synthetic */ StoreError[] $VALUES;
    public static final /* enum */ StoreError CLASS_NOT_FOUND;
    public static final /* enum */ StoreError ILLEGAL_ACCESS;
    public static final /* enum */ StoreError INVOCATION_TARGET;
    public static final /* enum */ StoreError JSON_ERROR;
    public static final /* enum */ StoreError NOT_INITIALIZED;
    public static final /* enum */ StoreError NO_SUCH_METHOD;
    public static final /* enum */ StoreError STORE_ERROR;
    public static final /* enum */ StoreError UNKNOWN_ERROR;

    static {
        StoreError storeError;
        StoreError storeError2;
        StoreError storeError3;
        StoreError storeError4;
        StoreError storeError5;
        StoreError storeError6;
        StoreError storeError7;
        StoreError storeError8;
        NOT_INITIALIZED = storeError2 = new StoreError();
        CLASS_NOT_FOUND = storeError5 = new StoreError();
        NO_SUCH_METHOD = storeError8 = new StoreError();
        INVOCATION_TARGET = storeError7 = new StoreError();
        ILLEGAL_ACCESS = storeError4 = new StoreError();
        JSON_ERROR = storeError = new StoreError();
        STORE_ERROR = storeError3 = new StoreError();
        UNKNOWN_ERROR = storeError6 = new StoreError();
        $VALUES = new StoreError[]{storeError2, storeError5, storeError8, storeError7, storeError4, storeError, storeError3, storeError6};
    }

    public static StoreError valueOf(String string2) {
        return (StoreError)Enum.valueOf(StoreError.class, (String)string2);
    }

    public static StoreError[] values() {
        return (StoreError[])$VALUES.clone();
    }
}

