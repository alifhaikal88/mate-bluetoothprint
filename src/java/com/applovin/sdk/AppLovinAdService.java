/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package com.applovin.sdk;

import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import java.util.List;

public interface AppLovinAdService {
    public String getBidToken();

    public void loadNextAd(AppLovinAdSize var1, AppLovinAdLoadListener var2);

    public void loadNextAdForAdToken(String var1, AppLovinAdLoadListener var2);

    public void loadNextAdForZoneId(String var1, AppLovinAdLoadListener var2);

    public void loadNextAdForZoneIds(List<String> var1, AppLovinAdLoadListener var2);
}

