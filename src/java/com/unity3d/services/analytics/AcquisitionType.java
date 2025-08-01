/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.analytics;

public final class AcquisitionType
extends Enum<AcquisitionType> {
    private static final /* synthetic */ AcquisitionType[] $VALUES;
    public static final /* enum */ AcquisitionType PREMIUM;
    public static final /* enum */ AcquisitionType SOFT;

    static {
        AcquisitionType acquisitionType;
        AcquisitionType acquisitionType2;
        SOFT = acquisitionType2 = new AcquisitionType();
        PREMIUM = acquisitionType = new AcquisitionType();
        $VALUES = new AcquisitionType[]{acquisitionType2, acquisitionType};
    }

    public static AcquisitionType valueOf(String string) {
        return (AcquisitionType)Enum.valueOf(AcquisitionType.class, (String)string);
    }

    public static AcquisitionType[] values() {
        return (AcquisitionType[])$VALUES.clone();
    }

    public String toString() {
        int n2 = 1.$SwitchMap$com$unity3d$services$analytics$AcquisitionType[this.ordinal()];
        if (n2 != 1) {
            if (n2 != 2) {
                return "";
            }
            return "premium";
        }
        return "soft";
    }

}

