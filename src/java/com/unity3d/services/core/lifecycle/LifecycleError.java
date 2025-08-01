/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.lifecycle;

public final class LifecycleError
extends Enum<LifecycleError> {
    private static final /* synthetic */ LifecycleError[] $VALUES;
    public static final /* enum */ LifecycleError APPLICATION_NULL;
    public static final /* enum */ LifecycleError JSON_ERROR;
    public static final /* enum */ LifecycleError LISTENER_NOT_NULL;

    static {
        LifecycleError lifecycleError;
        LifecycleError lifecycleError2;
        LifecycleError lifecycleError3;
        APPLICATION_NULL = lifecycleError3 = new LifecycleError();
        LISTENER_NOT_NULL = lifecycleError2 = new LifecycleError();
        JSON_ERROR = lifecycleError = new LifecycleError();
        $VALUES = new LifecycleError[]{lifecycleError3, lifecycleError2, lifecycleError};
    }

    public static LifecycleError valueOf(String string) {
        return (LifecycleError)Enum.valueOf(LifecycleError.class, (String)string);
    }

    public static LifecycleError[] values() {
        return (LifecycleError[])$VALUES.clone();
    }
}

