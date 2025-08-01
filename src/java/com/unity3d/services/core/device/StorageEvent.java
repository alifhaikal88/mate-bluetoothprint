/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.device;

public final class StorageEvent
extends Enum<StorageEvent> {
    private static final /* synthetic */ StorageEvent[] $VALUES;
    public static final /* enum */ StorageEvent CLEAR;
    public static final /* enum */ StorageEvent DELETE;
    public static final /* enum */ StorageEvent INIT;
    public static final /* enum */ StorageEvent READ;
    public static final /* enum */ StorageEvent SET;
    public static final /* enum */ StorageEvent WRITE;

    static {
        StorageEvent storageEvent;
        StorageEvent storageEvent2;
        StorageEvent storageEvent3;
        StorageEvent storageEvent4;
        StorageEvent storageEvent5;
        StorageEvent storageEvent6;
        SET = storageEvent2 = new StorageEvent();
        DELETE = storageEvent6 = new StorageEvent();
        CLEAR = storageEvent3 = new StorageEvent();
        WRITE = storageEvent4 = new StorageEvent();
        READ = storageEvent5 = new StorageEvent();
        INIT = storageEvent = new StorageEvent();
        $VALUES = new StorageEvent[]{storageEvent2, storageEvent6, storageEvent3, storageEvent4, storageEvent5, storageEvent};
    }

    public static StorageEvent valueOf(String string) {
        return (StorageEvent)Enum.valueOf(StorageEvent.class, (String)string);
    }

    public static StorageEvent[] values() {
        return (StorageEvent[])$VALUES.clone();
    }
}

