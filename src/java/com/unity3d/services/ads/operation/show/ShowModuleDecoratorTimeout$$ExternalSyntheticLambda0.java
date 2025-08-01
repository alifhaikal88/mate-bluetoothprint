/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.UnityAds
 *  com.unity3d.ads.UnityAds$UnityAdsShowError
 *  com.unity3d.services.ads.operation.show.ShowModuleDecoratorTimeout
 *  com.unity3d.services.ads.operation.show.ShowOperationState
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.unity3d.services.ads.operation.show;

import com.unity3d.ads.UnityAds;
import com.unity3d.services.ads.operation.show.ShowModuleDecoratorTimeout;
import com.unity3d.services.ads.operation.show.ShowOperationState;

public final class ShowModuleDecoratorTimeout$$ExternalSyntheticLambda0
implements Runnable {
    public final /* synthetic */ ShowOperationState f$0;
    public final /* synthetic */ UnityAds.UnityAdsShowError f$1;
    public final /* synthetic */ String f$2;

    public /* synthetic */ ShowModuleDecoratorTimeout$$ExternalSyntheticLambda0(ShowOperationState showOperationState, UnityAds.UnityAdsShowError unityAdsShowError, String string) {
        this.f$0 = showOperationState;
        this.f$1 = unityAdsShowError;
        this.f$2 = string;
    }

    public final void run() {
        ShowModuleDecoratorTimeout.lambda$onOperationTimeout$0((ShowOperationState)this.f$0, (UnityAds.UnityAdsShowError)this.f$1, (String)this.f$2);
    }
}

