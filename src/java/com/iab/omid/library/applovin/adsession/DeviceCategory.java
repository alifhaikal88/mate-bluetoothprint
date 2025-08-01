/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.applovin.adsession;

public final class DeviceCategory
extends Enum<DeviceCategory> {
    private static final /* synthetic */ DeviceCategory[] $VALUES;
    public static final /* enum */ DeviceCategory CTV;
    public static final /* enum */ DeviceCategory MOBILE;
    public static final /* enum */ DeviceCategory OTHER;
    private final String deviceCategory;

    static {
        DeviceCategory deviceCategory;
        DeviceCategory deviceCategory2;
        DeviceCategory deviceCategory3;
        CTV = deviceCategory2 = new DeviceCategory("ctv");
        MOBILE = deviceCategory3 = new DeviceCategory("mobile");
        OTHER = deviceCategory = new DeviceCategory("other");
        $VALUES = new DeviceCategory[]{deviceCategory2, deviceCategory3, deviceCategory};
    }

    private DeviceCategory(String string2) {
        this.deviceCategory = string2;
    }

    public static DeviceCategory valueOf(String string) {
        return (DeviceCategory)Enum.valueOf(DeviceCategory.class, (String)string);
    }

    public static DeviceCategory[] values() {
        return (DeviceCategory[])$VALUES.clone();
    }

    public String toString() {
        return this.deviceCategory;
    }
}

