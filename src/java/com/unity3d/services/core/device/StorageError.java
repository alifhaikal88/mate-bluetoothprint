/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.device;

public final class StorageError
extends Enum<StorageError> {
    private static final /* synthetic */ StorageError[] $VALUES;
    public static final /* enum */ StorageError COULDNT_CLEAR_STORAGE;
    public static final /* enum */ StorageError COULDNT_DELETE_VALUE;
    public static final /* enum */ StorageError COULDNT_GET_STORAGE;
    public static final /* enum */ StorageError COULDNT_GET_VALUE;
    public static final /* enum */ StorageError COULDNT_SET_VALUE;
    public static final /* enum */ StorageError COULDNT_WRITE_STORAGE_TO_CACHE;

    static {
        StorageError storageError;
        StorageError storageError2;
        StorageError storageError3;
        StorageError storageError4;
        StorageError storageError5;
        StorageError storageError6;
        COULDNT_SET_VALUE = storageError5 = new StorageError();
        COULDNT_GET_VALUE = storageError6 = new StorageError();
        COULDNT_WRITE_STORAGE_TO_CACHE = storageError = new StorageError();
        COULDNT_CLEAR_STORAGE = storageError4 = new StorageError();
        COULDNT_GET_STORAGE = storageError3 = new StorageError();
        COULDNT_DELETE_VALUE = storageError2 = new StorageError();
        $VALUES = new StorageError[]{storageError5, storageError6, storageError, storageError4, storageError3, storageError2};
    }

    public static StorageError valueOf(String string) {
        return (StorageError)Enum.valueOf(StorageError.class, (String)string);
    }

    public static StorageError[] values() {
        return (StorageError[])$VALUES.clone();
    }
}

