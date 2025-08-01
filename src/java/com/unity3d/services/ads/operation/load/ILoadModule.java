/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.UnityAds
 *  com.unity3d.ads.UnityAds$UnityAdsLoadError
 *  com.unity3d.services.ads.operation.IAdModule
 *  com.unity3d.services.ads.operation.load.ILoadOperation
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.ads.operation.load;

import com.unity3d.ads.UnityAds;
import com.unity3d.services.ads.operation.IAdModule;
import com.unity3d.services.ads.operation.load.ILoadOperation;
import com.unity3d.services.ads.operation.load.LoadOperationState;

public interface ILoadModule
extends IAdModule<ILoadOperation, LoadOperationState> {
    public void onUnityAdsAdLoaded(String var1);

    public void onUnityAdsFailedToLoad(String var1, UnityAds.UnityAdsLoadError var2, String var3);
}

