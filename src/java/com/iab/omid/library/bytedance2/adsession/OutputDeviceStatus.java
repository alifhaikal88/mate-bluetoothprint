/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.bytedance2.adsession;

public final class OutputDeviceStatus
extends Enum<OutputDeviceStatus> {
    private static final /* synthetic */ OutputDeviceStatus[] $VALUES;
    public static final /* enum */ OutputDeviceStatus NOT_DETECTED;
    public static final /* enum */ OutputDeviceStatus UNKNOWN;

    static {
        OutputDeviceStatus outputDeviceStatus;
        OutputDeviceStatus outputDeviceStatus2;
        NOT_DETECTED = outputDeviceStatus = new OutputDeviceStatus();
        UNKNOWN = outputDeviceStatus2 = new OutputDeviceStatus();
        $VALUES = new OutputDeviceStatus[]{outputDeviceStatus, outputDeviceStatus2};
    }

    public static OutputDeviceStatus valueOf(String string2) {
        return (OutputDeviceStatus)Enum.valueOf(OutputDeviceStatus.class, (String)string2);
    }

    public static OutputDeviceStatus[] values() {
        return (OutputDeviceStatus[])$VALUES.clone();
    }
}

