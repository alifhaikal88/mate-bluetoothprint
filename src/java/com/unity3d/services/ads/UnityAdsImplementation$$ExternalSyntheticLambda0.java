/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.IUnityAdsTokenListener
 *  java.lang.Object
 *  java.lang.Runnable
 */
package com.unity3d.services.ads;

import com.unity3d.ads.IUnityAdsTokenListener;
import com.unity3d.services.ads.UnityAdsImplementation;

public final class UnityAdsImplementation$$ExternalSyntheticLambda0
implements Runnable {
    public final /* synthetic */ IUnityAdsTokenListener f$0;

    public /* synthetic */ UnityAdsImplementation$$ExternalSyntheticLambda0(IUnityAdsTokenListener iUnityAdsTokenListener) {
        this.f$0 = iUnityAdsTokenListener;
    }

    public final void run() {
        UnityAdsImplementation.lambda$getToken$0(this.f$0);
    }
}

