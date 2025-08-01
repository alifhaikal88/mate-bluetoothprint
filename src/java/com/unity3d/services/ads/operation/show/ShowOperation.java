/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.UnityAds
 *  com.unity3d.ads.UnityAds$UnityAdsShowCompletionState
 *  com.unity3d.ads.UnityAds$UnityAdsShowError
 *  com.unity3d.services.ads.operation.AdOperation
 *  com.unity3d.services.ads.operation.show.ShowOperationState
 *  com.unity3d.services.core.webview.bridge.invocation.IWebViewBridgeInvocation
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.unity3d.services.ads.operation.show;

import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.services.ads.operation.AdOperation;
import com.unity3d.services.ads.operation.show.IShowOperation;
import com.unity3d.services.ads.operation.show.ShowOperationState;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.webview.bridge.invocation.IWebViewBridgeInvocation;

public class ShowOperation
extends AdOperation
implements IShowOperation {
    private ShowOperationState showOperationState;

    public ShowOperation(ShowOperationState showOperationState, IWebViewBridgeInvocation iWebViewBridgeInvocation) {
        super(iWebViewBridgeInvocation, "show");
        this.showOperationState = showOperationState;
    }

    @Override
    public String getId() {
        return this.showOperationState.id;
    }

    @Override
    public ShowOperationState getShowOperationState() {
        return this.showOperationState;
    }

    @Override
    public void onUnityAdsShowClick(String string2) {
        if (this.showOperationState == null) {
            return;
        }
        Utilities.runOnUiThread(new Runnable(){

            public void run() {
                if (ShowOperation.this.showOperationState != null) {
                    ShowOperation.this.showOperationState.onUnityAdsShowClick();
                }
            }
        });
    }

    @Override
    public void onUnityAdsShowComplete(String string2, final UnityAds.UnityAdsShowCompletionState unityAdsShowCompletionState) {
        if (this.showOperationState == null) {
            return;
        }
        Utilities.runOnUiThread(new Runnable(){

            public void run() {
                if (ShowOperation.this.showOperationState != null) {
                    ShowOperation.this.showOperationState.onUnityAdsShowComplete(unityAdsShowCompletionState);
                }
            }
        });
    }

    @Override
    public void onUnityAdsShowFailure(String string2, final UnityAds.UnityAdsShowError unityAdsShowError, final String string3) {
        ShowOperationState showOperationState = this.showOperationState;
        if (showOperationState != null) {
            if (showOperationState.listener == null) {
                return;
            }
            Utilities.runOnUiThread(new Runnable(){

                public void run() {
                    if (ShowOperation.this.showOperationState != null) {
                        ShowOperation.this.showOperationState.onUnityAdsShowFailure(unityAdsShowError, string3);
                    }
                }
            });
        }
    }

    @Override
    public void onUnityAdsShowStart(final String string2) {
        if (this.showOperationState == null) {
            return;
        }
        Utilities.runOnUiThread(new Runnable(){

            public void run() {
                if (ShowOperation.this.showOperationState != null) {
                    ShowOperation.this.showOperationState.onUnityAdsShowStart(string2);
                }
            }
        });
    }

}

