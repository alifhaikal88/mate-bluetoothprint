/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.device;

public final class DeviceError
extends Enum<DeviceError> {
    private static final /* synthetic */ DeviceError[] $VALUES;
    public static final /* enum */ DeviceError APPLICATION_CONTEXT_NULL;
    public static final /* enum */ DeviceError APPLICATION_INFO_NOT_AVAILABLE;
    public static final /* enum */ DeviceError AUDIOMANAGER_NULL;
    public static final /* enum */ DeviceError COULDNT_GET_ADB_STATUS;
    public static final /* enum */ DeviceError COULDNT_GET_DIGEST;
    public static final /* enum */ DeviceError COULDNT_GET_FINGERPRINT;
    public static final /* enum */ DeviceError COULDNT_GET_GL_VERSION;
    public static final /* enum */ DeviceError COULDNT_GET_STORAGE_LOCATION;
    public static final /* enum */ DeviceError INVALID_STORAGETYPE;
    public static final /* enum */ DeviceError JSON_ERROR;

    static {
        DeviceError deviceError;
        DeviceError deviceError2;
        DeviceError deviceError3;
        DeviceError deviceError4;
        DeviceError deviceError5;
        DeviceError deviceError6;
        DeviceError deviceError7;
        DeviceError deviceError8;
        DeviceError deviceError9;
        DeviceError deviceError10;
        APPLICATION_CONTEXT_NULL = deviceError3 = new DeviceError();
        APPLICATION_INFO_NOT_AVAILABLE = deviceError5 = new DeviceError();
        AUDIOMANAGER_NULL = deviceError2 = new DeviceError();
        INVALID_STORAGETYPE = deviceError8 = new DeviceError();
        COULDNT_GET_STORAGE_LOCATION = deviceError7 = new DeviceError();
        COULDNT_GET_GL_VERSION = deviceError10 = new DeviceError();
        JSON_ERROR = deviceError4 = new DeviceError();
        COULDNT_GET_DIGEST = deviceError6 = new DeviceError();
        COULDNT_GET_FINGERPRINT = deviceError9 = new DeviceError();
        COULDNT_GET_ADB_STATUS = deviceError = new DeviceError();
        $VALUES = new DeviceError[]{deviceError3, deviceError5, deviceError2, deviceError8, deviceError7, deviceError10, deviceError4, deviceError6, deviceError9, deviceError};
    }

    public static DeviceError valueOf(String string) {
        return (DeviceError)Enum.valueOf(DeviceError.class, (String)string);
    }

    public static DeviceError[] values() {
        return (DeviceError[])$VALUES.clone();
    }
}

