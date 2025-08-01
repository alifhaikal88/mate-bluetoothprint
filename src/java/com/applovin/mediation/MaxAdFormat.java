/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Deprecated
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.mediation;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.applovin.impl.mediation.d.c;
import com.applovin.impl.sdk.w;
import com.applovin.sdk.AppLovinSdkUtils;

public class MaxAdFormat {
    public static final MaxAdFormat BANNER = new MaxAdFormat("BANNER", "Banner");
    public static final MaxAdFormat CROSS_PROMO;
    public static final MaxAdFormat INTERSTITIAL;
    public static final MaxAdFormat LEADER;
    public static final MaxAdFormat MREC;
    public static final MaxAdFormat NATIVE;
    public static final MaxAdFormat REWARDED;
    public static final MaxAdFormat REWARDED_INTERSTITIAL;
    private final String a;
    private final String b;

    static {
        MREC = new MaxAdFormat("MREC", "MREC");
        LEADER = new MaxAdFormat("LEADER", "Leader");
        INTERSTITIAL = new MaxAdFormat("INTER", "Interstitial");
        REWARDED = new MaxAdFormat("REWARDED", "Rewarded");
        REWARDED_INTERSTITIAL = new MaxAdFormat("REWARDED_INTER", "Rewarded Interstitial");
        NATIVE = new MaxAdFormat("NATIVE", "Native");
        CROSS_PROMO = new MaxAdFormat("XPROMO", "Cross Promo");
    }

    private MaxAdFormat(String string2, String string3) {
        this.a = string2;
        this.b = string3;
    }

    public static MaxAdFormat formatFromString(String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return null;
        }
        if (string2.equalsIgnoreCase("banner")) {
            return BANNER;
        }
        if (string2.equalsIgnoreCase("mrec")) {
            return MREC;
        }
        if (string2.equalsIgnoreCase("xpromo")) {
            return CROSS_PROMO;
        }
        if (string2.equalsIgnoreCase("native")) {
            return NATIVE;
        }
        if (!string2.equalsIgnoreCase("leaderboard") && !string2.equalsIgnoreCase("leader")) {
            if (!string2.equalsIgnoreCase("interstitial") && !string2.equalsIgnoreCase("inter")) {
                if (!string2.equalsIgnoreCase("rewarded") && !string2.equalsIgnoreCase("reward")) {
                    if (!string2.equalsIgnoreCase("rewarded_inter") && !string2.equalsIgnoreCase("rewarded_interstitial")) {
                        if (w.a()) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Unknown ad format: ");
                            stringBuilder.append(string2);
                            w.i("AppLovinSdk", stringBuilder.toString());
                        }
                        return null;
                    }
                    return REWARDED_INTERSTITIAL;
                }
                return REWARDED;
            }
            return INTERSTITIAL;
        }
        return LEADER;
    }

    public AppLovinSdkUtils.Size getAdaptiveSize(int n2, Context context) {
        if (this != BANNER && this != LEADER) {
            return this.getSize();
        }
        return c.a(n2, this, context);
    }

    public AppLovinSdkUtils.Size getAdaptiveSize(Activity activity) {
        return this.getAdaptiveSize(-1, (Context)activity);
    }

    @Deprecated
    public String getDisplayName() {
        return this.b;
    }

    public String getLabel() {
        return this.a;
    }

    public AppLovinSdkUtils.Size getSize() {
        if (this == BANNER) {
            return new AppLovinSdkUtils.Size(320, 50);
        }
        if (this == LEADER) {
            return new AppLovinSdkUtils.Size(728, 90);
        }
        if (this == MREC) {
            return new AppLovinSdkUtils.Size(300, 250);
        }
        if (this == CROSS_PROMO) {
            return new AppLovinSdkUtils.Size(-1, -1);
        }
        return new AppLovinSdkUtils.Size(0, 0);
    }

    public boolean isAdViewAd() {
        return this == BANNER || this == MREC || this == LEADER || this == CROSS_PROMO;
        {
        }
    }

    public boolean isFullscreenAd() {
        return this == INTERSTITIAL || this == REWARDED || this == REWARDED_INTERSTITIAL;
        {
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MaxAdFormat{label='");
        stringBuilder.append(this.a);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

