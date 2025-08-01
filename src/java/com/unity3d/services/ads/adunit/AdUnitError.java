/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.ads.adunit;

public final class AdUnitError
extends Enum<AdUnitError> {
    private static final /* synthetic */ AdUnitError[] $VALUES;
    public static final /* enum */ AdUnitError ACTIVITY_ID;
    public static final /* enum */ AdUnitError ADUNIT_NULL;
    public static final /* enum */ AdUnitError API_LEVEL_ERROR;
    public static final /* enum */ AdUnitError CORRUPTED_KEYEVENTLIST;
    public static final /* enum */ AdUnitError CORRUPTED_VIEWLIST;
    public static final /* enum */ AdUnitError DISPLAY_CUTOUT_INVOKE_FAILED;
    public static final /* enum */ AdUnitError DISPLAY_CUTOUT_JSON_ERROR;
    public static final /* enum */ AdUnitError DISPLAY_CUTOUT_METHOD_NOT_AVAILABLE;
    public static final /* enum */ AdUnitError GENERIC;
    public static final /* enum */ AdUnitError LAYOUT_NULL;
    public static final /* enum */ AdUnitError MAX_MOTION_EVENT_COUNT_REACHED;
    public static final /* enum */ AdUnitError NO_DISPLAY_CUTOUT_AVAILABLE;
    public static final /* enum */ AdUnitError ORIENTATION;
    public static final /* enum */ AdUnitError SCREENVISIBILITY;
    public static final /* enum */ AdUnitError SYSTEM_UI_VISIBILITY;
    public static final /* enum */ AdUnitError UNKNOWN_VIEW;

    static {
        AdUnitError adUnitError;
        AdUnitError adUnitError2;
        AdUnitError adUnitError3;
        AdUnitError adUnitError4;
        AdUnitError adUnitError5;
        AdUnitError adUnitError6;
        AdUnitError adUnitError7;
        AdUnitError adUnitError8;
        AdUnitError adUnitError9;
        AdUnitError adUnitError10;
        AdUnitError adUnitError11;
        AdUnitError adUnitError12;
        AdUnitError adUnitError13;
        AdUnitError adUnitError14;
        AdUnitError adUnitError15;
        AdUnitError adUnitError16;
        ADUNIT_NULL = adUnitError13 = new AdUnitError();
        ACTIVITY_ID = adUnitError6 = new AdUnitError();
        GENERIC = adUnitError12 = new AdUnitError();
        ORIENTATION = adUnitError = new AdUnitError();
        SCREENVISIBILITY = adUnitError8 = new AdUnitError();
        CORRUPTED_VIEWLIST = adUnitError16 = new AdUnitError();
        CORRUPTED_KEYEVENTLIST = adUnitError3 = new AdUnitError();
        SYSTEM_UI_VISIBILITY = adUnitError5 = new AdUnitError();
        UNKNOWN_VIEW = adUnitError14 = new AdUnitError();
        LAYOUT_NULL = adUnitError10 = new AdUnitError();
        MAX_MOTION_EVENT_COUNT_REACHED = adUnitError7 = new AdUnitError();
        API_LEVEL_ERROR = adUnitError4 = new AdUnitError();
        NO_DISPLAY_CUTOUT_AVAILABLE = adUnitError2 = new AdUnitError();
        DISPLAY_CUTOUT_METHOD_NOT_AVAILABLE = adUnitError11 = new AdUnitError();
        DISPLAY_CUTOUT_JSON_ERROR = adUnitError15 = new AdUnitError();
        DISPLAY_CUTOUT_INVOKE_FAILED = adUnitError9 = new AdUnitError();
        $VALUES = new AdUnitError[]{adUnitError13, adUnitError6, adUnitError12, adUnitError, adUnitError8, adUnitError16, adUnitError3, adUnitError5, adUnitError14, adUnitError10, adUnitError7, adUnitError4, adUnitError2, adUnitError11, adUnitError15, adUnitError9};
    }

    public static AdUnitError valueOf(String string2) {
        return (AdUnitError)Enum.valueOf(AdUnitError.class, (String)string2);
    }

    public static AdUnitError[] values() {
        return (AdUnitError[])$VALUES.clone();
    }
}

