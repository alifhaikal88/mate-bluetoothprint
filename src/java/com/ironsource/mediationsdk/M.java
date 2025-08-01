/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.ref.WeakReference
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk;

import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.a;
import com.ironsource.mediationsdk.adunit.adapter.listener.BannerAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.sdk.BannerSmashListener;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONObject;

public final class m
extends a<BannerAdListener>
implements BannerSmashListener {
    public m(AbstractAdapter abstractAdapter, NetworkSettings networkSettings) {
        super(abstractAdapter, networkSettings, IronSource.AD_UNIT.BANNER);
    }

    @Override
    protected final IronSource.AD_UNIT a() {
        return IronSource.AD_UNIT.BANNER;
    }

    @Override
    protected final void a(JSONObject jSONObject, JSONObject jSONObject2, AdData adData) {
        Integer n2 = adData.getInt("instanceType");
        IronSourceBannerLayout ironSourceBannerLayout = (IronSourceBannerLayout)((Object)adData.getAdUnitData().get((Object)"bannerLayout"));
        if (n2 != null && n2 == 1) {
            this.a.loadBanner(jSONObject, jSONObject2, ironSourceBannerLayout, this);
            return;
        }
        this.a.loadBannerForBidding(jSONObject, jSONObject2, adData.getServerData(), ironSourceBannerLayout, this);
    }

    @Override
    protected final void c(JSONObject jSONObject) {
        this.a.destroyBanner(jSONObject);
    }

    @Override
    public final void onBannerAdClicked() {
        IronLog.ADAPTER_CALLBACK.verbose(this.b());
        if (this.b.get() != null) {
            ((BannerAdListener)this.b.get()).onAdClicked();
        }
    }

    @Override
    public final void onBannerAdLeftApplication() {
        IronLog.ADAPTER_CALLBACK.verbose(this.b());
        if (this.b.get() != null) {
            ((BannerAdListener)this.b.get()).onAdLeftApplication();
        }
    }

    @Override
    public final void onBannerAdLoadFailed(IronSourceError ironSourceError) {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder("error = ");
        stringBuilder.append((Object)ironSourceError);
        ironLog.verbose(this.a(stringBuilder.toString()));
        if (this.b.get() != null) {
            boolean bl = ironSourceError.getErrorCode() == 606;
            AdapterErrorType adapterErrorType = bl ? AdapterErrorType.ADAPTER_ERROR_TYPE_NO_FILL : AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL;
            ((BannerAdListener)this.b.get()).onAdLoadFailed(adapterErrorType, ironSourceError.getErrorCode(), ironSourceError.getErrorMessage());
        }
    }

    @Override
    public final void onBannerAdLoaded(View view, FrameLayout.LayoutParams layoutParams) {
        IronLog.ADAPTER_CALLBACK.verbose(this.b());
        if (this.b.get() != null) {
            ((BannerAdListener)this.b.get()).onAdLoadSuccess(view, layoutParams);
        }
    }

    @Override
    public final void onBannerAdScreenDismissed() {
        IronLog.ADAPTER_CALLBACK.verbose(this.b());
        if (this.b.get() != null) {
            ((BannerAdListener)this.b.get()).onAdScreenDismissed();
        }
    }

    @Override
    public final void onBannerAdScreenPresented() {
        IronLog.ADAPTER_CALLBACK.verbose(this.b());
        if (this.b.get() != null) {
            ((BannerAdListener)this.b.get()).onAdScreenPresented();
        }
    }

    @Override
    public final void onBannerAdShown() {
        IronLog.ADAPTER_CALLBACK.verbose(this.b());
        if (this.b.get() != null) {
            ((BannerAdListener)this.b.get()).onAdOpened();
        }
    }

    @Override
    public final void onBannerInitFailed(IronSourceError ironSourceError) {
    }

    @Override
    public final void onBannerInitSuccess() {
    }
}

