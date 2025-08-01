/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.dycreator.wrapper;

public final class DyAdType
extends Enum<DyAdType> {
    public static final /* enum */ DyAdType BANNER;
    public static final /* enum */ DyAdType INTERSTITIAL;
    public static final /* enum */ DyAdType NATIVE;
    public static final /* enum */ DyAdType REWARD;
    public static final /* enum */ DyAdType SPLASH;
    private static final /* synthetic */ DyAdType[] a;

    static {
        DyAdType dyAdType;
        DyAdType dyAdType2;
        DyAdType dyAdType3;
        DyAdType dyAdType4;
        DyAdType dyAdType5;
        SPLASH = dyAdType4 = new DyAdType();
        BANNER = dyAdType3 = new DyAdType();
        INTERSTITIAL = dyAdType2 = new DyAdType();
        REWARD = dyAdType = new DyAdType();
        NATIVE = dyAdType5 = new DyAdType();
        a = new DyAdType[]{dyAdType4, dyAdType3, dyAdType2, dyAdType, dyAdType5};
    }

    public static DyAdType valueOf(String string) {
        return (DyAdType)Enum.valueOf(DyAdType.class, (String)string);
    }

    public static DyAdType[] values() {
        return (DyAdType[])a.clone();
    }
}

