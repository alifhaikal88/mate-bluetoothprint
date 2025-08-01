/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.IUnityAdsLoadListener
 *  com.unity3d.ads.UnityAdsLoadOptions
 *  com.unity3d.scar.adapter.common.scarads.ScarAdMetadata
 *  com.unity3d.services.banners.UnityBannerSize
 *  com.unity3d.services.core.configuration.Configuration
 *  java.lang.String
 */
package com.unity3d.services.ads.operation.load;

import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.scar.adapter.common.scarads.ScarAdMetadata;
import com.unity3d.services.ads.operation.load.LoadOperationState;
import com.unity3d.services.banners.UnityBannerSize;
import com.unity3d.services.core.configuration.Configuration;

public class LoadBannerOperationState
extends LoadOperationState {
    private ScarAdMetadata _scarAdMetadata;
    private UnityBannerSize _size;

    public LoadBannerOperationState(String string, String string2, UnityBannerSize unityBannerSize, IUnityAdsLoadListener iUnityAdsLoadListener, UnityAdsLoadOptions unityAdsLoadOptions, Configuration configuration) {
        super(string, iUnityAdsLoadListener, unityAdsLoadOptions, configuration);
        this.id = string2;
        this._size = unityBannerSize;
    }

    public ScarAdMetadata getScarAdMetadata() {
        return this._scarAdMetadata;
    }

    public UnityBannerSize getSize() {
        return this._size;
    }

    public boolean isScarAd() {
        return this._scarAdMetadata != null;
    }

    public void setScarAdMetadata(ScarAdMetadata scarAdMetadata) {
        this._scarAdMetadata = scarAdMetadata;
    }

    public void setSize(UnityBannerSize unityBannerSize) {
        this._size = unityBannerSize;
    }
}

