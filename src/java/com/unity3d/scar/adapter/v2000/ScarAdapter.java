/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.widget.RelativeLayout
 *  com.google.android.gms.ads.query.QueryInfo
 *  com.unity3d.scar.adapter.common.IScarAdapter
 *  com.unity3d.scar.adapter.common.IScarBannerAdListenerWrapper
 *  com.unity3d.scar.adapter.common.IScarInterstitialAdListenerWrapper
 *  com.unity3d.scar.adapter.common.IScarRewardedAdListenerWrapper
 *  com.unity3d.scar.adapter.common.ScarAdapterBase
 *  com.unity3d.scar.adapter.common.WebViewAdsError
 *  com.unity3d.scar.adapter.common.signals.ISignalsCollector
 *  com.unity3d.scar.adapter.v2000.scarads.ScarRewardedAd
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.Map
 */
package com.unity3d.scar.adapter.v2000;

import android.content.Context;
import android.widget.RelativeLayout;
import com.google.android.gms.ads.query.QueryInfo;
import com.unity3d.scar.adapter.common.IAdsErrorHandler;
import com.unity3d.scar.adapter.common.IScarAdapter;
import com.unity3d.scar.adapter.common.IScarBannerAdListenerWrapper;
import com.unity3d.scar.adapter.common.IScarInterstitialAdListenerWrapper;
import com.unity3d.scar.adapter.common.IScarRewardedAdListenerWrapper;
import com.unity3d.scar.adapter.common.ScarAdapterBase;
import com.unity3d.scar.adapter.common.Utils;
import com.unity3d.scar.adapter.common.WebViewAdsError;
import com.unity3d.scar.adapter.common.scarads.IScarLoadListener;
import com.unity3d.scar.adapter.common.scarads.ScarAdMetadata;
import com.unity3d.scar.adapter.common.signals.ISignalsCollector;
import com.unity3d.scar.adapter.common.signals.SignalsStorage;
import com.unity3d.scar.adapter.v2000.scarads.ScarBannerAd;
import com.unity3d.scar.adapter.v2000.scarads.ScarInterstitialAd;
import com.unity3d.scar.adapter.v2000.scarads.ScarRewardedAd;
import com.unity3d.scar.adapter.v2000.signals.SignalsCollector;
import java.util.Map;

public class ScarAdapter
extends ScarAdapterBase
implements IScarAdapter {
    private SignalsStorage<QueryInfo> _signalsStorage;

    public ScarAdapter(IAdsErrorHandler<WebViewAdsError> iAdsErrorHandler) {
        super(iAdsErrorHandler);
        SignalsStorage<QueryInfo> signalsStorage = new SignalsStorage<QueryInfo>();
        this._signalsStorage = signalsStorage;
        this._signalCollector = new SignalsCollector(signalsStorage);
    }

    public void loadBannerAd(Context context, RelativeLayout relativeLayout, ScarAdMetadata scarAdMetadata, int n2, int n3, IScarBannerAdListenerWrapper iScarBannerAdListenerWrapper) {
        final ScarBannerAd scarBannerAd = new ScarBannerAd(context, this._signalsStorage.getQueryInfo(scarAdMetadata.getPlacementId()), relativeLayout, scarAdMetadata, n2, n3, this._adsErrorHandler, iScarBannerAdListenerWrapper);
        Utils.runOnUiThread(new Runnable(){

            public void run() {
                scarBannerAd.loadAd(null);
            }
        });
    }

    public void loadInterstitialAd(Context context, final ScarAdMetadata scarAdMetadata, IScarInterstitialAdListenerWrapper iScarInterstitialAdListenerWrapper) {
        final ScarInterstitialAd scarInterstitialAd = new ScarInterstitialAd(context, this._signalsStorage.getQueryInfo(scarAdMetadata.getPlacementId()), scarAdMetadata, this._adsErrorHandler, iScarInterstitialAdListenerWrapper);
        Utils.runOnUiThread(new Runnable(){

            public void run() {
                scarInterstitialAd.loadAd(new IScarLoadListener(){

                    @Override
                    public void onAdLoaded() {
                        ScarAdapter.this._loadedAds.put((Object)scarAdMetadata.getPlacementId(), (Object)scarInterstitialAd);
                    }
                });
            }

        });
    }

    public void loadRewardedAd(Context context, final ScarAdMetadata scarAdMetadata, IScarRewardedAdListenerWrapper iScarRewardedAdListenerWrapper) {
        final ScarRewardedAd scarRewardedAd = new ScarRewardedAd(context, this._signalsStorage.getQueryInfo(scarAdMetadata.getPlacementId()), scarAdMetadata, this._adsErrorHandler, iScarRewardedAdListenerWrapper);
        Utils.runOnUiThread(new Runnable(){

            public void run() {
                scarRewardedAd.loadAd(new IScarLoadListener(){

                    @Override
                    public void onAdLoaded() {
                        ScarAdapter.this._loadedAds.put((Object)scarAdMetadata.getPlacementId(), (Object)scarRewardedAd);
                    }
                });
            }

        });
    }

}

