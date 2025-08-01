/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.sdk;

public final class AppLovinAdContentRating
extends Enum<AppLovinAdContentRating> {
    public static final /* enum */ AppLovinAdContentRating ALL_AUDIENCES;
    public static final /* enum */ AppLovinAdContentRating EVERYONE_OVER_TWELVE;
    public static final /* enum */ AppLovinAdContentRating MATURE_AUDIENCES;
    public static final /* enum */ AppLovinAdContentRating NONE;
    private static final /* synthetic */ AppLovinAdContentRating[] a;

    static {
        AppLovinAdContentRating appLovinAdContentRating;
        AppLovinAdContentRating appLovinAdContentRating2;
        AppLovinAdContentRating appLovinAdContentRating3;
        AppLovinAdContentRating appLovinAdContentRating4;
        NONE = appLovinAdContentRating2 = new AppLovinAdContentRating();
        ALL_AUDIENCES = appLovinAdContentRating3 = new AppLovinAdContentRating();
        EVERYONE_OVER_TWELVE = appLovinAdContentRating = new AppLovinAdContentRating();
        MATURE_AUDIENCES = appLovinAdContentRating4 = new AppLovinAdContentRating();
        a = new AppLovinAdContentRating[]{appLovinAdContentRating2, appLovinAdContentRating3, appLovinAdContentRating, appLovinAdContentRating4};
    }

    public static AppLovinAdContentRating valueOf(String string2) {
        return (AppLovinAdContentRating)Enum.valueOf(AppLovinAdContentRating.class, (String)string2);
    }

    public static AppLovinAdContentRating[] values() {
        return (AppLovinAdContentRating[])a.clone();
    }
}

