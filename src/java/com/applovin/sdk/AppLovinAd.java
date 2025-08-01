/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.sdk.AppLovinAdType
 *  java.lang.Deprecated
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.sdk;

import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;

public interface AppLovinAd {
    @Deprecated
    public long getAdIdNumber();

    @Deprecated
    public String getAdValue(String var1);

    @Deprecated
    public String getAdValue(String var1, String var2);

    public AppLovinAdSize getSize();

    public AppLovinAdType getType();

    public String getZoneId();

    @Deprecated
    public boolean isVideoAd();
}

