/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.IUnityAdsInitializationListener
 *  com.unity3d.ads.UnityAds
 *  com.unity3d.ads.UnityAds$UnityAdsInitializationError
 *  com.unity3d.services.core.properties.SdkProperties
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.unity3d.services.core.properties;

import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.services.core.properties.SdkProperties;

public final class SdkProperties$$ExternalSyntheticLambda1
implements Runnable {
    public final /* synthetic */ IUnityAdsInitializationListener f$0;
    public final /* synthetic */ UnityAds.UnityAdsInitializationError f$1;
    public final /* synthetic */ String f$2;

    public /* synthetic */ SdkProperties$$ExternalSyntheticLambda1(IUnityAdsInitializationListener iUnityAdsInitializationListener, UnityAds.UnityAdsInitializationError unityAdsInitializationError, String string) {
        this.f$0 = iUnityAdsInitializationListener;
        this.f$1 = unityAdsInitializationError;
        this.f$2 = string;
    }

    public final void run() {
        SdkProperties.lambda$notifyInitializationFailed$0((IUnityAdsInitializationListener)this.f$0, (UnityAds.UnityAdsInitializationError)this.f$1, (String)this.f$2);
    }
}

