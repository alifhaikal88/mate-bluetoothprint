/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.ads.gmascar.managers.BiddingBaseManager
 *  java.lang.Object
 *  java.lang.Runnable
 */
package com.unity3d.services.ads.gmascar.managers;

import com.unity3d.services.ads.gmascar.managers.BiddingBaseManager;
import com.unity3d.services.ads.gmascar.models.BiddingSignals;

public final class BiddingBaseManager$$ExternalSyntheticLambda1
implements Runnable {
    public final /* synthetic */ BiddingBaseManager f$0;
    public final /* synthetic */ BiddingSignals f$1;

    public /* synthetic */ BiddingBaseManager$$ExternalSyntheticLambda1(BiddingBaseManager biddingBaseManager, BiddingSignals biddingSignals) {
        this.f$0 = biddingBaseManager;
        this.f$1 = biddingSignals;
    }

    public final void run() {
        this.f$0.lambda$uploadSignals$2$com-unity3d-services-ads-gmascar-managers-BiddingBaseManager(this.f$1);
    }
}

