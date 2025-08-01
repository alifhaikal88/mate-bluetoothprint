/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 */
package com.unity3d.services.ads.measurements;

import kotlin.Metadata;

@Metadata(d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\u000b"}, d2={"Lcom/unity3d/services/ads/measurements/MeasurementsErrors;", "", "(Ljava/lang/String;I)V", "ERROR_AD_SERVICES_DISABLED", "ERROR_EXTENSION_BELOW_4", "ERROR_API_BELOW_33", "ERROR_MANAGER_NULL", "ERROR_EXCEPTION", "ERROR_AD_UNIT_NULL", "ERROR_LAYOUT_NULL", "ERROR_LAST_INPUT_EVENT_NULL", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class MeasurementsErrors
extends Enum<MeasurementsErrors> {
    private static final /* synthetic */ MeasurementsErrors[] $VALUES;
    public static final /* enum */ MeasurementsErrors ERROR_AD_SERVICES_DISABLED = new MeasurementsErrors();
    public static final /* enum */ MeasurementsErrors ERROR_AD_UNIT_NULL;
    public static final /* enum */ MeasurementsErrors ERROR_API_BELOW_33;
    public static final /* enum */ MeasurementsErrors ERROR_EXCEPTION;
    public static final /* enum */ MeasurementsErrors ERROR_EXTENSION_BELOW_4;
    public static final /* enum */ MeasurementsErrors ERROR_LAST_INPUT_EVENT_NULL;
    public static final /* enum */ MeasurementsErrors ERROR_LAYOUT_NULL;
    public static final /* enum */ MeasurementsErrors ERROR_MANAGER_NULL;

    static {
        ERROR_EXTENSION_BELOW_4 = new MeasurementsErrors();
        ERROR_API_BELOW_33 = new MeasurementsErrors();
        ERROR_MANAGER_NULL = new MeasurementsErrors();
        ERROR_EXCEPTION = new MeasurementsErrors();
        ERROR_AD_UNIT_NULL = new MeasurementsErrors();
        ERROR_LAYOUT_NULL = new MeasurementsErrors();
        ERROR_LAST_INPUT_EVENT_NULL = new MeasurementsErrors();
        $VALUES = arrmeasurementsErrors = new MeasurementsErrors[]{MeasurementsErrors.ERROR_AD_SERVICES_DISABLED, MeasurementsErrors.ERROR_EXTENSION_BELOW_4, MeasurementsErrors.ERROR_API_BELOW_33, MeasurementsErrors.ERROR_MANAGER_NULL, MeasurementsErrors.ERROR_EXCEPTION, MeasurementsErrors.ERROR_AD_UNIT_NULL, MeasurementsErrors.ERROR_LAYOUT_NULL, MeasurementsErrors.ERROR_LAST_INPUT_EVENT_NULL};
    }

    public static MeasurementsErrors valueOf(String string) {
        return (MeasurementsErrors)Enum.valueOf(MeasurementsErrors.class, (String)string);
    }

    public static MeasurementsErrors[] values() {
        return (MeasurementsErrors[])$VALUES.clone();
    }
}

