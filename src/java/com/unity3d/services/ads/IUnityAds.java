/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  com.unity3d.ads.IUnityAdsInitializationListener
 *  com.unity3d.ads.IUnityAdsLoadListener
 *  com.unity3d.ads.UnityAdsLoadOptions
 *  com.unity3d.ads.UnityAdsShowOptions
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.ads;

import android.app.Activity;
import android.content.Context;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.IUnityAdsTokenListener;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.UnityAdsShowOptions;

public interface IUnityAds {
    public boolean getDebugMode();

    public String getToken();

    public void getToken(IUnityAdsTokenListener var1);

    public String getVersion();

    public void initialize(Context var1, String var2, boolean var3, IUnityAdsInitializationListener var4);

    public boolean isInitialized();

    public boolean isSupported();

    public void load(String var1, UnityAdsLoadOptions var2, IUnityAdsLoadListener var3);

    public void setDebugMode(boolean var1);

    public void show(Activity var1, String var2, UnityAdsShowOptions var3, IUnityAdsShowListener var4);
}

