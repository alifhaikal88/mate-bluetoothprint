/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.applovin.sdk.AppLovinSdk
 *  java.lang.Boolean
 *  java.lang.Object
 */
package com.applovin.sdk;

import android.content.Context;
import com.applovin.impl.b.a;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinSdk;

public class AppLovinPrivacySettings {
    public static boolean hasUserConsent(Context context) {
        y.f("AppLovinPrivacySettings", "hasUserConsent()");
        Boolean bl = a.b().a(context);
        if (bl != null) {
            return bl;
        }
        return false;
    }

    public static boolean isAgeRestrictedUser(Context context) {
        y.f("AppLovinPrivacySettings", "isAgeRestrictedUser()");
        Boolean bl = a.a().a(context);
        if (bl != null) {
            return bl;
        }
        return false;
    }

    public static boolean isAgeRestrictedUserSet(Context context) {
        y.f("AppLovinPrivacySettings", "isAgeRestrictedUserSet()");
        return a.a().a(context) != null;
    }

    public static boolean isDoNotSell(Context context) {
        y.f("AppLovinPrivacySettings", "isDoNotSell()");
        Boolean bl = a.c().a(context);
        if (bl != null) {
            return bl;
        }
        return false;
    }

    public static boolean isDoNotSellSet(Context context) {
        y.f("AppLovinPrivacySettings", "isDoNotSellSet()");
        return a.c().a(context) != null;
    }

    public static boolean isUserConsentSet(Context context) {
        y.f("AppLovinPrivacySettings", "isUserConsentSet()");
        return a.b().a(context) != null;
    }

    public static void setDoNotSell(boolean bl, Context context) {
        y.f("AppLovinPrivacySettings", "setDoNotSell()");
        if (a.c(bl, context)) {
            AppLovinSdk.reinitializeAll(null, null, (Boolean)bl);
        }
    }

    public static void setHasUserConsent(boolean bl, Context context) {
        y.f("AppLovinPrivacySettings", "setHasUserConsent()");
        if (a.b(bl, context)) {
            AppLovinSdk.reinitializeAll((Boolean)bl, null, null);
        }
    }

    public static void setIsAgeRestrictedUser(boolean bl, Context context) {
        y.f("AppLovinPrivacySettings", "setIsAgeRestrictedUser()");
        if (a.a(bl, context)) {
            AppLovinSdk.reinitializeAll(null, (Boolean)bl, null);
        }
    }
}

