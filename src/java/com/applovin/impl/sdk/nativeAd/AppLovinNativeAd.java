/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.view.View
 *  android.view.ViewGroup
 *  java.lang.Double
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package com.applovin.impl.sdk.nativeAd;

import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.applovin.impl.sdk.nativeAd.AppLovinMediaView;
import com.applovin.impl.sdk.nativeAd.AppLovinOptionsView;
import java.util.List;

public interface AppLovinNativeAd {
    public void destroy();

    public long getAdIdNumber();

    public String getAdvertiser();

    public String getBody();

    public String getCallToAction();

    public Uri getIconUri();

    public AppLovinMediaView getMediaView();

    public AppLovinOptionsView getOptionsView();

    public Double getStarRating();

    public String getTitle();

    public void registerViewsForInteraction(List<View> var1, ViewGroup var2);

    public void unregisterViewsForInteraction();
}

