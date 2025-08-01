/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  com.google.android.gms.ads.AdRequest
 *  com.google.android.gms.ads.interstitial.InterstitialAd
 *  com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback
 *  com.safedk.android.internal.special.SpecialsBridge
 *  com.unity3d.scar.adapter.common.GMAAdsError
 *  com.unity3d.scar.adapter.common.IScarInterstitialAdListenerWrapper
 *  com.unity3d.scar.adapter.common.scarads.IScarFullScreenAd
 *  com.unity3d.scar.adapter.v2100.scarads.ScarInterstitialAdListener
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.scar.adapter.v2100.scarads;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.safedk.android.internal.special.SpecialsBridge;
import com.unity3d.scar.adapter.common.GMAAdsError;
import com.unity3d.scar.adapter.common.IAdsErrorHandler;
import com.unity3d.scar.adapter.common.IScarInterstitialAdListenerWrapper;
import com.unity3d.scar.adapter.common.scarads.IScarFullScreenAd;
import com.unity3d.scar.adapter.common.scarads.IScarLoadListener;
import com.unity3d.scar.adapter.common.scarads.ScarAdMetadata;
import com.unity3d.scar.adapter.v2100.requests.AdRequestFactory;
import com.unity3d.scar.adapter.v2100.scarads.ScarAdBase;
import com.unity3d.scar.adapter.v2100.scarads.ScarAdListener;
import com.unity3d.scar.adapter.v2100.scarads.ScarInterstitialAdListener;

public class ScarInterstitialAd
extends ScarAdBase<InterstitialAd>
implements IScarFullScreenAd {
    public ScarInterstitialAd(Context context, AdRequestFactory adRequestFactory, ScarAdMetadata scarAdMetadata, IAdsErrorHandler iAdsErrorHandler, IScarInterstitialAdListenerWrapper iScarInterstitialAdListenerWrapper) {
        super(context, scarAdMetadata, adRequestFactory, iAdsErrorHandler);
        this._scarAdListener = new ScarInterstitialAdListener(iScarInterstitialAdListenerWrapper, this);
    }

    @Override
    protected void loadAdInternal(AdRequest adRequest, IScarLoadListener iScarLoadListener) {
        InterstitialAd.load((Context)this._context, (String)this._scarAdMetadata.getAdUnitId(), (AdRequest)adRequest, (InterstitialAdLoadCallback)((ScarInterstitialAdListener)this._scarAdListener).getAdLoadListener());
    }

    public void show(Activity activity) {
        if (this._adObj != null) {
            SpecialsBridge.interstitialAdShow((InterstitialAd)((InterstitialAd)this._adObj), (Activity)activity);
            return;
        }
        this._adsErrorHandler.handleError(GMAAdsError.AdNotLoadedError((ScarAdMetadata)this._scarAdMetadata));
    }
}

