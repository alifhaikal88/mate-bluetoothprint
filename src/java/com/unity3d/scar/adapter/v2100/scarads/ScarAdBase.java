/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.google.android.gms.ads.AdRequest
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.scar.adapter.v2100.scarads;

import android.content.Context;
import com.google.android.gms.ads.AdRequest;
import com.unity3d.scar.adapter.common.IAdsErrorHandler;
import com.unity3d.scar.adapter.common.scarads.IScarAd;
import com.unity3d.scar.adapter.common.scarads.IScarLoadListener;
import com.unity3d.scar.adapter.common.scarads.ScarAdMetadata;
import com.unity3d.scar.adapter.v2100.requests.AdRequestFactory;
import com.unity3d.scar.adapter.v2100.scarads.ScarAdListener;

public abstract class ScarAdBase<T>
implements IScarAd {
    protected T _adObj;
    protected AdRequestFactory _adRequestFactory;
    protected IAdsErrorHandler _adsErrorHandler;
    protected Context _context;
    protected ScarAdListener _scarAdListener;
    protected ScarAdMetadata _scarAdMetadata;

    public ScarAdBase(Context context, ScarAdMetadata scarAdMetadata, AdRequestFactory adRequestFactory, IAdsErrorHandler iAdsErrorHandler) {
        this._context = context;
        this._scarAdMetadata = scarAdMetadata;
        this._adRequestFactory = adRequestFactory;
        this._adsErrorHandler = iAdsErrorHandler;
    }

    @Override
    public void loadAd(IScarLoadListener iScarLoadListener) {
        AdRequest adRequest = this._adRequestFactory.buildAdRequestWithAdString(this._scarAdMetadata.getAdString());
        if (iScarLoadListener != null) {
            this._scarAdListener.setLoadListener(iScarLoadListener);
        }
        this.loadAdInternal(adRequest, iScarLoadListener);
    }

    protected abstract void loadAdInternal(AdRequest var1, IScarLoadListener var2);

    public void setGmaAd(T t2) {
        this._adObj = t2;
    }
}

