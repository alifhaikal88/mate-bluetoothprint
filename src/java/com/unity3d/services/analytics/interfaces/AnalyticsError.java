/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.analytics.interfaces;

public final class AnalyticsError
extends Enum<AnalyticsError> {
    private static final /* synthetic */ AnalyticsError[] $VALUES;
    public static final /* enum */ AnalyticsError API_NOT_FOUND;

    static {
        AnalyticsError analyticsError;
        API_NOT_FOUND = analyticsError = new AnalyticsError();
        $VALUES = new AnalyticsError[]{analyticsError};
    }

    public static AnalyticsError valueOf(String string) {
        return (AnalyticsError)Enum.valueOf(AnalyticsError.class, (String)string);
    }

    public static AnalyticsError[] values() {
        return (AnalyticsError[])$VALUES.clone();
    }
}

