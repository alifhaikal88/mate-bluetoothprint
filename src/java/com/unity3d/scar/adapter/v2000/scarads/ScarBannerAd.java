/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  android.widget.RelativeLayout
 *  com.google.android.gms.ads.AdListener
 *  com.google.android.gms.ads.AdRequest
 *  com.google.android.gms.ads.AdSize
 *  com.google.android.gms.ads.AdView
 *  com.google.android.gms.ads.query.QueryInfo
 *  com.unity3d.scar.adapter.common.IScarBannerAdListenerWrapper
 *  com.unity3d.scar.adapter.v2000.scarads.ScarAdBase
 *  com.unity3d.scar.adapter.v2000.scarads.ScarAdListener
 *  java.lang.String
 */
package com.unity3d.scar.adapter.v2000.scarads;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.query.QueryInfo;
import com.unity3d.scar.adapter.common.IAdsErrorHandler;
import com.unity3d.scar.adapter.common.IScarBannerAdListenerWrapper;
import com.unity3d.scar.adapter.common.scarads.IScarLoadListener;
import com.unity3d.scar.adapter.common.scarads.ScarAdMetadata;
import com.unity3d.scar.adapter.v2000.scarads.ScarAdBase;
import com.unity3d.scar.adapter.v2000.scarads.ScarAdListener;
import com.unity3d.scar.adapter.v2000.scarads.ScarBannerAdListener;

public class ScarBannerAd
extends ScarAdBase<AdView> {
    private AdView _adView;
    private RelativeLayout _bannerView;
    private int _height;
    private int _width;

    public ScarBannerAd(Context context, QueryInfo queryInfo, RelativeLayout relativeLayout, ScarAdMetadata scarAdMetadata, int n2, int n3, IAdsErrorHandler iAdsErrorHandler, IScarBannerAdListenerWrapper iScarBannerAdListenerWrapper) {
        super(context, scarAdMetadata, queryInfo, iAdsErrorHandler);
        this._bannerView = relativeLayout;
        this._width = n2;
        this._height = n3;
        this._adView = new AdView(this._context);
        this._scarAdListener = new ScarBannerAdListener(iScarBannerAdListenerWrapper, this);
    }

    protected void loadAdInternal(AdRequest adRequest, IScarLoadListener iScarLoadListener) {
        AdView adView;
        RelativeLayout relativeLayout = this._bannerView;
        if (relativeLayout != null && (adView = this._adView) != null) {
            relativeLayout.addView((View)adView);
            this._adView.setAdSize(new AdSize(this._width, this._height));
            this._adView.setAdUnitId(this._scarAdMetadata.getAdUnitId());
            this._adView.setAdListener(((ScarBannerAdListener)this._scarAdListener).getAdListener());
            this._adView.loadAd(adRequest);
        }
    }

    public void removeAdView() {
        AdView adView;
        RelativeLayout relativeLayout = this._bannerView;
        if (relativeLayout != null && (adView = this._adView) != null) {
            relativeLayout.removeView((View)adView);
        }
    }
}

