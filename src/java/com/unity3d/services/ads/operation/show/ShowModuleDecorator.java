/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.UnityAds
 *  com.unity3d.ads.UnityAds$UnityAdsShowCompletionState
 *  com.unity3d.ads.UnityAds$UnityAdsShowError
 *  com.unity3d.services.ads.operation.show.IShowModule
 *  com.unity3d.services.ads.operation.show.IShowOperation
 *  com.unity3d.services.ads.operation.show.ShowOperationState
 *  com.unity3d.services.core.request.metrics.SDKMetricsSender
 *  com.unity3d.services.core.webview.bridge.IWebViewBridgeInvoker
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.ads.operation.show;

import com.unity3d.ads.UnityAds;
import com.unity3d.services.ads.operation.show.IShowModule;
import com.unity3d.services.ads.operation.show.IShowOperation;
import com.unity3d.services.ads.operation.show.ShowOperationState;
import com.unity3d.services.core.request.metrics.SDKMetricsSender;
import com.unity3d.services.core.webview.bridge.IWebViewBridgeInvoker;
import com.unity3d.services.core.webview.bridge.IWebViewSharedObject;

public class ShowModuleDecorator
implements IShowModule {
    private final IShowModule _showModule;

    public ShowModuleDecorator(IShowModule iShowModule) {
        this._showModule = iShowModule;
    }

    public void executeAdOperation(IWebViewBridgeInvoker iWebViewBridgeInvoker, ShowOperationState showOperationState) {
        this._showModule.executeAdOperation(iWebViewBridgeInvoker, (Object)showOperationState);
    }

    public IShowOperation get(String string) {
        return (IShowOperation)this._showModule.get(string);
    }

    public SDKMetricsSender getMetricSender() {
        return this._showModule.getMetricSender();
    }

    public void onUnityAdsShowClick(String string) {
        this._showModule.onUnityAdsShowClick(string);
    }

    public void onUnityAdsShowComplete(String string, UnityAds.UnityAdsShowCompletionState unityAdsShowCompletionState) {
        this._showModule.onUnityAdsShowComplete(string, unityAdsShowCompletionState);
    }

    public void onUnityAdsShowConsent(String string) {
        this._showModule.onUnityAdsShowConsent(string);
    }

    public void onUnityAdsShowFailure(String string, UnityAds.UnityAdsShowError unityAdsShowError, String string2) {
        this._showModule.onUnityAdsShowFailure(string, unityAdsShowError, string2);
    }

    public void onUnityAdsShowStart(String string) {
        this._showModule.onUnityAdsShowStart(string);
    }

    public void remove(String string) {
        this._showModule.remove(string);
    }

    public void set(IShowOperation iShowOperation) {
        this._showModule.set((IWebViewSharedObject)iShowOperation);
    }
}

