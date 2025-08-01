/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.sdk;

public final class AppLovinGender
extends Enum<AppLovinGender> {
    public static final /* enum */ AppLovinGender FEMALE;
    public static final /* enum */ AppLovinGender MALE;
    public static final /* enum */ AppLovinGender OTHER;
    public static final /* enum */ AppLovinGender UNKNOWN;
    private static final /* synthetic */ AppLovinGender[] a;

    static {
        AppLovinGender appLovinGender;
        AppLovinGender appLovinGender2;
        AppLovinGender appLovinGender3;
        AppLovinGender appLovinGender4;
        UNKNOWN = appLovinGender3 = new AppLovinGender();
        FEMALE = appLovinGender4 = new AppLovinGender();
        MALE = appLovinGender2 = new AppLovinGender();
        OTHER = appLovinGender = new AppLovinGender();
        a = new AppLovinGender[]{appLovinGender3, appLovinGender4, appLovinGender2, appLovinGender};
    }

    public static AppLovinGender valueOf(String string2) {
        return (AppLovinGender)Enum.valueOf(AppLovinGender.class, (String)string2);
    }

    public static AppLovinGender[] values() {
        return (AppLovinGender[])a.clone();
    }
}

