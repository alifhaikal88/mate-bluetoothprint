/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.UnityAds
 *  com.unity3d.ads.UnityAds$UnityAdsShowCompletionState
 *  com.unity3d.ads.UnityAds$UnityAdsShowError
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.ads;

import com.unity3d.ads.UnityAds;

public interface IUnityAdsShowListener {
    public void onUnityAdsShowClick(String var1);

    public void onUnityAdsShowComplete(String var1, UnityAds.UnityAdsShowCompletionState var2);

    public void onUnityAdsShowFailure(String var1, UnityAds.UnityAdsShowError var2, String var3);

    public void onUnityAdsShowStart(String var1);
}

