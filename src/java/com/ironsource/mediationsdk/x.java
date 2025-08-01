/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.ref.WeakReference
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk;

import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.a;
import com.ironsource.mediationsdk.adunit.adapter.listener.InterstitialAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.sdk.InterstitialSmashListener;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

public final class x
extends a<InterstitialAdListener>
implements InterstitialSmashListener {
    public x(AbstractAdapter abstractAdapter, NetworkSettings networkSettings) {
        super(abstractAdapter, networkSettings, IronSource.AD_UNIT.INTERSTITIAL);
    }

    @Override
    protected final IronSource.AD_UNIT a() {
        return IronSource.AD_UNIT.INTERSTITIAL;
    }

    @Override
    protected final void a(JSONObject jSONObject) {
        this.a.showInterstitial(jSONObject, this);
    }

    @Override
    protected final void a(JSONObject jSONObject, JSONObject jSONObject2, AdData adData) {
        Integer n2 = adData.getInt("instanceType");
        if (n2 != null && n2 == 1) {
            this.a.loadInterstitial(jSONObject, jSONObject2, this);
            return;
        }
        this.a.loadInterstitialForBidding(jSONObject, jSONObject2, adData.getServerData(), this);
    }

    @Override
    protected final boolean b(JSONObject jSONObject) {
        return this.a.isInterstitialReady(jSONObject);
    }

    @Override
    public final void onInterstitialAdClicked() {
        IronLog.ADAPTER_CALLBACK.verbose(this.b());
        if (this.b.get() != null) {
            ((InterstitialAdListener)this.b.get()).onAdClicked();
        }
    }

    @Override
    public final void onInterstitialAdClosed() {
        IronLog.ADAPTER_CALLBACK.verbose(this.b());
        if (this.b.get() != null) {
            ((InterstitialAdListener)this.b.get()).onAdClosed();
        }
    }

    @Override
    public final void onInterstitialAdLoadFailed(IronSourceError ironSourceError) {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder("error = ");
        stringBuilder.append((Object)ironSourceError);
        ironLog.verbose(this.a(stringBuilder.toString()));
        if (this.b.get() != null) {
            boolean bl = ironSourceError.getErrorCode() == 1158;
            AdapterErrorType adapterErrorType = bl ? AdapterErrorType.ADAPTER_ERROR_TYPE_NO_FILL : AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL;
            ((InterstitialAdListener)this.b.get()).onAdLoadFailed(adapterErrorType, ironSourceError.getErrorCode(), ironSourceError.getErrorMessage());
        }
    }

    @Override
    public final void onInterstitialAdOpened() {
        IronLog.ADAPTER_CALLBACK.verbose(this.b());
        if (this.b.get() != null) {
            ((InterstitialAdListener)this.b.get()).onAdOpened();
        }
    }

    @Override
    public final void onInterstitialAdReady() {
        IronLog.ADAPTER_CALLBACK.verbose(this.b());
        if (this.b.get() != null) {
            ((InterstitialAdListener)this.b.get()).onAdLoadSuccess();
        }
    }

    @Override
    public final void onInterstitialAdShowFailed(IronSourceError ironSourceError) {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder("error = ");
        stringBuilder.append((Object)ironSourceError);
        ironLog.verbose(this.a(stringBuilder.toString()));
        if (this.b.get() != null) {
            ((InterstitialAdListener)this.b.get()).onAdShowFailed(ironSourceError.getErrorCode(), ironSourceError.getErrorMessage());
        }
    }

    @Override
    public final void onInterstitialAdShowSucceeded() {
        IronLog.ADAPTER_CALLBACK.verbose(this.b());
        if (this.b.get() != null) {
            ((InterstitialAdListener)this.b.get()).onAdShowSuccess();
        }
    }

    @Override
    public final void onInterstitialAdVisible() {
    }

    @Override
    public final void onInterstitialInitFailed(IronSourceError ironSourceError) {
    }

    @Override
    public final void onInterstitialInitSuccess() {
    }
}

