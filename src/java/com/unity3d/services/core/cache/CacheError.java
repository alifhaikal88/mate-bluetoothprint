/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.cache;

public final class CacheError
extends Enum<CacheError> {
    private static final /* synthetic */ CacheError[] $VALUES;
    public static final /* enum */ CacheError CACHE_DIRECTORY_DOESNT_EXIST;
    public static final /* enum */ CacheError CACHE_DIRECTORY_EXISTS;
    public static final /* enum */ CacheError CACHE_DIRECTORY_NULL;
    public static final /* enum */ CacheError CACHE_DIRECTORY_TYPE_NULL;
    public static final /* enum */ CacheError FILE_ALREADY_CACHING;
    public static final /* enum */ CacheError FILE_IO_ERROR;
    public static final /* enum */ CacheError FILE_NOT_FOUND;
    public static final /* enum */ CacheError FILE_STATE_WRONG;
    public static final /* enum */ CacheError ILLEGAL_STATE;
    public static final /* enum */ CacheError INVALID_ARGUMENT;
    public static final /* enum */ CacheError JSON_ERROR;
    public static final /* enum */ CacheError MALFORMED_URL;
    public static final /* enum */ CacheError NETWORK_ERROR;
    public static final /* enum */ CacheError NOT_CACHING;
    public static final /* enum */ CacheError NO_INTERNET;
    public static final /* enum */ CacheError UNKNOWN_ERROR;
    public static final /* enum */ CacheError UNSUPPORTED_ENCODING;

    static {
        CacheError cacheError;
        CacheError cacheError2;
        CacheError cacheError3;
        CacheError cacheError4;
        CacheError cacheError5;
        CacheError cacheError6;
        CacheError cacheError7;
        CacheError cacheError8;
        CacheError cacheError9;
        CacheError cacheError10;
        CacheError cacheError11;
        CacheError cacheError12;
        CacheError cacheError13;
        CacheError cacheError14;
        CacheError cacheError15;
        CacheError cacheError16;
        CacheError cacheError17;
        FILE_IO_ERROR = cacheError15 = new CacheError();
        FILE_NOT_FOUND = cacheError16 = new CacheError();
        FILE_ALREADY_CACHING = cacheError8 = new CacheError();
        NOT_CACHING = cacheError5 = new CacheError();
        JSON_ERROR = cacheError10 = new CacheError();
        NO_INTERNET = cacheError4 = new CacheError();
        MALFORMED_URL = cacheError7 = new CacheError();
        NETWORK_ERROR = cacheError11 = new CacheError();
        ILLEGAL_STATE = cacheError = new CacheError();
        INVALID_ARGUMENT = cacheError9 = new CacheError();
        UNSUPPORTED_ENCODING = cacheError17 = new CacheError();
        FILE_STATE_WRONG = cacheError13 = new CacheError();
        CACHE_DIRECTORY_NULL = cacheError3 = new CacheError();
        CACHE_DIRECTORY_TYPE_NULL = cacheError6 = new CacheError();
        CACHE_DIRECTORY_EXISTS = cacheError12 = new CacheError();
        CACHE_DIRECTORY_DOESNT_EXIST = cacheError14 = new CacheError();
        UNKNOWN_ERROR = cacheError2 = new CacheError();
        $VALUES = new CacheError[]{cacheError15, cacheError16, cacheError8, cacheError5, cacheError10, cacheError4, cacheError7, cacheError11, cacheError, cacheError9, cacheError17, cacheError13, cacheError3, cacheError6, cacheError12, cacheError14, cacheError2};
    }

    public static CacheError valueOf(String string2) {
        return (CacheError)Enum.valueOf(CacheError.class, (String)string2);
    }

    public static CacheError[] values() {
        return (CacheError[])$VALUES.clone();
    }
}

