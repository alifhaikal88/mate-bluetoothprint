/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.cache;

public final class CacheDirectoryType
extends Enum<CacheDirectoryType> {
    private static final /* synthetic */ CacheDirectoryType[] $VALUES;
    public static final /* enum */ CacheDirectoryType EXTERNAL;
    public static final /* enum */ CacheDirectoryType INTERNAL;

    static {
        CacheDirectoryType cacheDirectoryType;
        CacheDirectoryType cacheDirectoryType2;
        EXTERNAL = cacheDirectoryType2 = new CacheDirectoryType();
        INTERNAL = cacheDirectoryType = new CacheDirectoryType();
        $VALUES = new CacheDirectoryType[]{cacheDirectoryType2, cacheDirectoryType};
    }

    public static CacheDirectoryType valueOf(String string) {
        return (CacheDirectoryType)Enum.valueOf(CacheDirectoryType.class, (String)string);
    }

    public static CacheDirectoryType[] values() {
        return (CacheDirectoryType[])$VALUES.clone();
    }
}

