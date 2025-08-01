/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 */
package com.unity3d.services.ads.gmascar.models;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

public class BiddingSignals {
    private final String bannerSignal;
    private final String interstitialSignal;
    private final String rvSignal;

    public BiddingSignals(String string, String string2) {
        this.rvSignal = string;
        this.interstitialSignal = string2;
        this.bannerSignal = "";
    }

    public BiddingSignals(String string, String string2, String string3) {
        this.rvSignal = string;
        this.interstitialSignal = string2;
        this.bannerSignal = string3;
    }

    public String getBannerSignal() {
        return this.bannerSignal;
    }

    public String getInterstitialSignal() {
        return this.interstitialSignal;
    }

    public Map<String, String> getMap() {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty((CharSequence)this.getRvSignal())) {
            hashMap.put((Object)"rv", (Object)this.getRvSignal());
        }
        if (!TextUtils.isEmpty((CharSequence)this.getInterstitialSignal())) {
            hashMap.put((Object)"in", (Object)this.getInterstitialSignal());
        }
        if (!TextUtils.isEmpty((CharSequence)this.getBannerSignal())) {
            hashMap.put((Object)"bn", (Object)this.getBannerSignal());
        }
        return hashMap;
    }

    public String getRvSignal() {
        return this.rvSignal;
    }

    public boolean isEmpty() {
        return TextUtils.isEmpty((CharSequence)this.getRvSignal()) && TextUtils.isEmpty((CharSequence)this.getInterstitialSignal()) && TextUtils.isEmpty((CharSequence)this.getBannerSignal());
    }
}

