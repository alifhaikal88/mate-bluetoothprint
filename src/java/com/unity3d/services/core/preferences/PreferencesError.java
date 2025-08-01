/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.preferences;

public final class PreferencesError
extends Enum<PreferencesError> {
    private static final /* synthetic */ PreferencesError[] $VALUES;
    public static final /* enum */ PreferencesError COULDNT_GET_VALUE;

    static {
        PreferencesError preferencesError;
        COULDNT_GET_VALUE = preferencesError = new PreferencesError();
        $VALUES = new PreferencesError[]{preferencesError};
    }

    public static PreferencesError valueOf(String string) {
        return (PreferencesError)Enum.valueOf(PreferencesError.class, (String)string);
    }

    public static PreferencesError[] values() {
        return (PreferencesError[])$VALUES.clone();
    }
}

