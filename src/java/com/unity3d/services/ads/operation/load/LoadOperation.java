/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.IUnityAdsLoadListener
 *  com.unity3d.ads.UnityAds
 *  com.unity3d.ads.UnityAds$UnityAdsLoadError
 *  com.unity3d.services.ads.operation.AdOperation
 *  com.unity3d.services.ads.operation.load.ILoadOperation
 *  com.unity3d.services.core.misc.Utilities
 *  com.unity3d.services.core.webview.bridge.invocation.IWebViewBridgeInvocation
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.unity3d.services.ads.operation.load;

import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.services.ads.operation.AdOperation;
import com.unity3d.services.ads.operation.load.ILoadOperation;
import com.unity3d.services.ads.operation.load.LoadOperationState;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.webview.bridge.invocation.IWebViewBridgeInvocation;

public class LoadOperation
extends AdOperation
implements ILoadOperation {
    private LoadOperationState _loadOperationState;

    public LoadOperation(LoadOperationState loadOperationState, IWebViewBridgeInvocation iWebViewBridgeInvocation) {
        super(iWebViewBridgeInvocation, "load");
        this._loadOperationState = loadOperationState;
    }

    public String getId() {
        return this._loadOperationState.id;
    }

    public LoadOperationState getLoadOperationState() {
        return this._loadOperationState;
    }

    public void onUnityAdsAdLoaded(String string) {
        LoadOperationState loadOperationState = this._loadOperationState;
        if (loadOperationState != null && loadOperationState.listener != null) {
            if (string == null) {
                return;
            }
            Utilities.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    if (LoadOperation.this._loadOperationState != null) {
                        LoadOperation.this._loadOperationState.onUnityAdsAdLoaded();
                    }
                }
            });
        }
    }

    public void onUnityAdsFailedToLoad(String string, final UnityAds.UnityAdsLoadError unityAdsLoadError, final String string2) {
        LoadOperationState loadOperationState = this._loadOperationState;
        if (loadOperationState != null && loadOperationState.listener != null) {
            if (string == null) {
                return;
            }
            Utilities.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    if (LoadOperation.this._loadOperationState != null) {
                        LoadOperation.this._loadOperationState.onUnityAdsFailedToLoad(unityAdsLoadError, string2);
                    }
                }
            });
        }
    }

}

