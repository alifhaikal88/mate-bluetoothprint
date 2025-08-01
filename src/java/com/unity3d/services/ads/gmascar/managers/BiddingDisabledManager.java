/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.IUnityAdsTokenListener
 *  com.unity3d.services.ads.gmascar.managers.BiddingBaseManager
 *  java.lang.String
 */
package com.unity3d.services.ads.gmascar.managers;

import com.unity3d.ads.IUnityAdsTokenListener;
import com.unity3d.services.ads.gmascar.managers.BiddingBaseManager;

public class BiddingDisabledManager
extends BiddingBaseManager {
    public BiddingDisabledManager(IUnityAdsTokenListener iUnityAdsTokenListener) {
        super(false, iUnityAdsTokenListener);
    }

    public String getTokenIdentifier() {
        return null;
    }

    public void start() {
    }
}

