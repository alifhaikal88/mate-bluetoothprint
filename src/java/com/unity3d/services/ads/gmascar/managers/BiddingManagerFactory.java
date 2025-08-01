/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.ads.gmascar.managers.BiddingBaseManager
 *  com.unity3d.services.ads.gmascar.managers.BiddingEagerManager
 *  com.unity3d.services.ads.gmascar.managers.ScarBiddingManagerType
 *  com.unity3d.services.core.configuration.IExperiments
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.ads.gmascar.managers;

import com.unity3d.ads.IUnityAdsTokenListener;
import com.unity3d.services.ads.gmascar.GMA;
import com.unity3d.services.ads.gmascar.managers.BiddingBaseManager;
import com.unity3d.services.ads.gmascar.managers.BiddingDisabledManager;
import com.unity3d.services.ads.gmascar.managers.BiddingEagerManager;
import com.unity3d.services.ads.gmascar.managers.ScarBiddingManagerType;
import com.unity3d.services.core.configuration.IExperiments;

public class BiddingManagerFactory {
    private static BiddingManagerFactory instance;

    private BiddingManagerFactory() {
    }

    private BiddingBaseManager getExperiment(IUnityAdsTokenListener iUnityAdsTokenListener, IExperiments iExperiments) {
        if (iExperiments != null && iExperiments.getScarBiddingManager() != null) {
            ScarBiddingManagerType scarBiddingManagerType = ScarBiddingManagerType.fromName((String)iExperiments.getScarBiddingManager());
            if (1.$SwitchMap$com$unity3d$services$ads$gmascar$managers$ScarBiddingManagerType[scarBiddingManagerType.ordinal()] != 1) {
                return new BiddingDisabledManager(iUnityAdsTokenListener);
            }
            return new BiddingEagerManager(iExperiments.isScarBannerHbEnabled(), iUnityAdsTokenListener);
        }
        return new BiddingDisabledManager(iUnityAdsTokenListener);
    }

    public static BiddingManagerFactory getInstance() {
        if (instance == null) {
            instance = new BiddingManagerFactory();
        }
        return instance;
    }

    public BiddingBaseManager createManager(IUnityAdsTokenListener iUnityAdsTokenListener, IExperiments iExperiments) {
        if (GMA.getInstance().hasSCARBiddingSupport()) {
            return this.getExperiment(iUnityAdsTokenListener, iExperiments);
        }
        return new BiddingDisabledManager(iUnityAdsTokenListener);
    }

}

