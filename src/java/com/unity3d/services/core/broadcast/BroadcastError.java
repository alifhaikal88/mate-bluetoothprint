/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.broadcast;

public final class BroadcastError
extends Enum<BroadcastError> {
    private static final /* synthetic */ BroadcastError[] $VALUES;
    public static final /* enum */ BroadcastError JSON_ERROR;

    static {
        BroadcastError broadcastError;
        JSON_ERROR = broadcastError = new BroadcastError();
        $VALUES = new BroadcastError[]{broadcastError};
    }

    public static BroadcastError valueOf(String string) {
        return (BroadcastError)Enum.valueOf(BroadcastError.class, (String)string);
    }

    public static BroadcastError[] values() {
        return (BroadcastError[])$VALUES.clone();
    }
}

