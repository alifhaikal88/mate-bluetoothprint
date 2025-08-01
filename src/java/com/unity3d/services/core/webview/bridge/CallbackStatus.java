/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.webview.bridge;

public final class CallbackStatus
extends Enum<CallbackStatus> {
    private static final /* synthetic */ CallbackStatus[] $VALUES;
    public static final /* enum */ CallbackStatus ERROR;
    public static final /* enum */ CallbackStatus OK;

    static {
        CallbackStatus callbackStatus;
        CallbackStatus callbackStatus2;
        OK = callbackStatus2 = new CallbackStatus();
        ERROR = callbackStatus = new CallbackStatus();
        $VALUES = new CallbackStatus[]{callbackStatus2, callbackStatus};
    }

    public static CallbackStatus valueOf(String string) {
        return (CallbackStatus)Enum.valueOf(CallbackStatus.class, (String)string);
    }

    public static CallbackStatus[] values() {
        return (CallbackStatus[])$VALUES.clone();
    }
}

