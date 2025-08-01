/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.IUnityAdsLoadListener
 *  com.unity3d.ads.UnityAds
 *  com.unity3d.ads.UnityAds$UnityAdsLoadError
 *  com.unity3d.ads.UnityAdsLoadOptions
 *  com.unity3d.services.ads.operation.OperationState
 *  com.unity3d.services.ads.operation.load.LoadOperationState$
 *  com.unity3d.services.ads.operation.load.LoadOperationState$$ExternalSyntheticLambda0
 *  com.unity3d.services.ads.operation.load.LoadOperationState$$ExternalSyntheticLambda1
 *  com.unity3d.services.core.configuration.Configuration
 *  com.unity3d.services.core.misc.Utilities
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.unity3d.services.ads.operation.load;

import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.services.ads.operation.OperationState;
import com.unity3d.services.ads.operation.load.LoadBannerOperationState;
import com.unity3d.services.ads.operation.load.LoadOperationState$;
import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.misc.Utilities;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class LoadOperationState
extends OperationState {
    public IUnityAdsLoadListener listener;
    public UnityAdsLoadOptions loadOptions;

    public LoadOperationState(String string, IUnityAdsLoadListener iUnityAdsLoadListener, UnityAdsLoadOptions unityAdsLoadOptions, Configuration configuration) {
        super(string, configuration);
        this.listener = iUnityAdsLoadListener;
        this.loadOptions = unityAdsLoadOptions;
    }

    public boolean isBanner() {
        return this instanceof LoadBannerOperationState;
    }

    public /* synthetic */ void lambda$onUnityAdsAdLoaded$1$com-unity3d-services-ads-operation-load-LoadOperationState() {
        this.listener.onUnityAdsAdLoaded(this.placementId);
    }

    public /* synthetic */ void lambda$onUnityAdsFailedToLoad$0$com-unity3d-services-ads-operation-load-LoadOperationState(UnityAds.UnityAdsLoadError unityAdsLoadError, String string) {
        this.listener.onUnityAdsFailedToLoad(this.placementId, unityAdsLoadError, string);
    }

    public void onUnityAdsAdLoaded() {
        if (this.listener != null) {
            Utilities.wrapCustomerListener((Runnable)new $ExternalSyntheticLambda0(this));
        }
    }

    public void onUnityAdsFailedToLoad(UnityAds.UnityAdsLoadError unityAdsLoadError, String string) {
        if (this.listener != null) {
            Utilities.wrapCustomerListener((Runnable)new $ExternalSyntheticLambda1(this, unityAdsLoadError, string));
        }
    }
}

