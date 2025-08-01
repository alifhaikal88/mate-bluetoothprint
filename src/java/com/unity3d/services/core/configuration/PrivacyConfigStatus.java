/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.configuration;

public final class PrivacyConfigStatus
extends Enum<PrivacyConfigStatus> {
    private static final /* synthetic */ PrivacyConfigStatus[] $VALUES;
    public static final /* enum */ PrivacyConfigStatus ALLOWED;
    public static final /* enum */ PrivacyConfigStatus DENIED;
    public static final /* enum */ PrivacyConfigStatus UNKNOWN;

    static {
        PrivacyConfigStatus privacyConfigStatus;
        PrivacyConfigStatus privacyConfigStatus2;
        PrivacyConfigStatus privacyConfigStatus3;
        UNKNOWN = privacyConfigStatus = new PrivacyConfigStatus();
        ALLOWED = privacyConfigStatus2 = new PrivacyConfigStatus();
        DENIED = privacyConfigStatus3 = new PrivacyConfigStatus();
        $VALUES = new PrivacyConfigStatus[]{privacyConfigStatus, privacyConfigStatus2, privacyConfigStatus3};
    }

    public static PrivacyConfigStatus valueOf(String string) {
        return (PrivacyConfigStatus)Enum.valueOf(PrivacyConfigStatus.class, (String)string);
    }

    public static PrivacyConfigStatus[] values() {
        return (PrivacyConfigStatus[])$VALUES.clone();
    }

    public String toLowerCase() {
        return this.name().toLowerCase();
    }
}

