/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.request;

public final class ResolveHostError
extends Enum<ResolveHostError> {
    private static final /* synthetic */ ResolveHostError[] $VALUES;
    public static final /* enum */ ResolveHostError INVALID_HOST;
    public static final /* enum */ ResolveHostError TIMEOUT;
    public static final /* enum */ ResolveHostError UNEXPECTED_EXCEPTION;
    public static final /* enum */ ResolveHostError UNKNOWN_HOST;

    static {
        ResolveHostError resolveHostError;
        ResolveHostError resolveHostError2;
        ResolveHostError resolveHostError3;
        ResolveHostError resolveHostError4;
        INVALID_HOST = resolveHostError = new ResolveHostError();
        UNKNOWN_HOST = resolveHostError2 = new ResolveHostError();
        UNEXPECTED_EXCEPTION = resolveHostError4 = new ResolveHostError();
        TIMEOUT = resolveHostError3 = new ResolveHostError();
        $VALUES = new ResolveHostError[]{resolveHostError, resolveHostError2, resolveHostError4, resolveHostError3};
    }

    public static ResolveHostError valueOf(String string) {
        return (ResolveHostError)Enum.valueOf(ResolveHostError.class, (String)string);
    }

    public static ResolveHostError[] values() {
        return (ResolveHostError[])$VALUES.clone();
    }
}

