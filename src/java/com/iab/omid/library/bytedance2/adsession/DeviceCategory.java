/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.bytedance2.adsession;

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
        CTV = deviceCategory3 = new DeviceCategory("ctv");
        MOBILE = deviceCategory2 = new DeviceCategory("mobile");
        OTHER = deviceCategory = new DeviceCategory("other");
        $VALUES = new DeviceCategory[]{deviceCategory3, deviceCategory2, deviceCategory};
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

