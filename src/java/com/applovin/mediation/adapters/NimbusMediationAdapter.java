/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.os.Bundle
 *  android.text.TextUtils
 *  android.view.View
 *  com.applovin.adview.AppLovinAdView
 *  com.applovin.adview.AppLovinAdViewDisplayErrorCode
 *  com.applovin.adview.AppLovinAdViewEventListener
 *  com.applovin.impl.mediation.b.a.a
 *  com.applovin.impl.sdk.o
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.adapter.MaxAdapter
 *  com.applovin.mediation.adapter.MaxAdapter$InitializationStatus
 *  com.applovin.mediation.adapter.MaxAdapter$OnCompletionListener
 *  com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
 *  com.applovin.sdk.AppLovinAdClickListener
 *  com.applovin.sdk.AppLovinAdDisplayListener
 *  com.applovin.sdk.AppLovinSdk
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.safedk.android.internal.special.SpecialsBridge
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.applovin.mediation.adapters;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewDisplayErrorCode;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.impl.mediation.b.a.a;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdViewAdapter;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapters.MediationAdapterBase;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.safedk.android.internal.special.SpecialsBridge;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

public class NimbusMediationAdapter
extends MediationAdapterBase
implements MaxAdViewAdapter {
    private static final String ADAPTER_VERSION = "1.0.0.0";
    private static final AtomicBoolean initialized = new AtomicBoolean();
    private static a nimbusApiService;
    private static MaxAdapter.InitializationStatus status;
    private AppLovinAdView loadedAdView;

    public NimbusMediationAdapter(AppLovinSdk appLovinSdk) {
        super(appLovinSdk);
    }

    protected static Bundle getExtraInfo(AppLovinAd appLovinAd) {
        Bundle bundle = new Bundle(1);
        bundle.putBundle("ad_values", ((AppLovinAdImpl)appLovinAd).getMAXAdValues());
        return bundle;
    }

    protected static MaxAdapterError toMaxError(int n2) {
        MaxAdapterError maxAdapterError = n2 == -1009 ? MaxAdapterError.NO_CONNECTION : (n2 == 204 ? MaxAdapterError.NO_FILL : (n2 >= 500 ? MaxAdapterError.SERVER_ERROR : MaxAdapterError.UNSPECIFIED));
        return new MaxAdapterError(maxAdapterError.getCode(), maxAdapterError.getErrorMessage(), n2, "");
    }

    public String getAdapterVersion() {
        return ADAPTER_VERSION;
    }

    public String getSdkVersion() {
        return "2.0.0";
    }

    public void initialize(MaxAdapterInitializationParameters maxAdapterInitializationParameters, Activity activity, MaxAdapter.OnCompletionListener onCompletionListener) {
        if (initialized.compareAndSet(false, true)) {
            String string;
            String string2;
            a a2;
            String string3;
            try {
                JSONObject jSONObject = new JSONObject(maxAdapterInitializationParameters.getServerParameters().getString("app_id", ""));
                string = JsonUtils.getString(jSONObject, "api_key", null);
                string2 = JsonUtils.getString(jSONObject, "pub_id", null);
                string3 = JsonUtils.getString(jSONObject, "base_url", null);
            }
            catch (JSONException jSONException) {
                MaxAdapter.InitializationStatus initializationStatus;
                status = initializationStatus = MaxAdapter.InitializationStatus.INITIALIZED_FAILURE;
                onCompletionListener.onCompletion(initializationStatus, "Failed to serialize app id json string.");
                return;
            }
            if (TextUtils.isEmpty((CharSequence)string)) {
                MaxAdapter.InitializationStatus initializationStatus;
                status = initializationStatus = MaxAdapter.InitializationStatus.INITIALIZED_FAILURE;
                onCompletionListener.onCompletion(initializationStatus, "API Key cannot be null.");
                return;
            }
            status = MaxAdapter.InitializationStatus.INITIALIZING;
            nimbusApiService = a2 = new a(string, string2, string3, this.getWrappingSdk().a());
            a2.a(maxAdapterInitializationParameters);
            this.log("Nimbus API successfully initialized");
            status = MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS;
            return;
        }
        onCompletionListener.onCompletion(status, null);
    }

    @Override
    public void loadAdViewAd(MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, Activity activity, MaxAdViewAdapterListener maxAdViewAdapterListener) {
        if (nimbusApiService == null) {
            this.log("Nimbus Service is not initialized");
            maxAdViewAdapterListener.onAdViewAdLoadFailed(MaxAdapterError.NOT_INITIALIZED);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading mediated ");
        stringBuilder.append(maxAdFormat.getLabel());
        stringBuilder.append(" ad: ");
        stringBuilder.append(maxAdapterResponseParameters.getThirdPartyAdPlacementId());
        stringBuilder.append("...");
        this.log(stringBuilder.toString());
        nimbusApiService.a(maxAdapterResponseParameters, maxAdFormat, (AppLovinAdLoadListener)new NimbusAdapterAdViewListener(this, maxAdFormat, maxAdViewAdapterListener));
    }

    public void onDestroy() {
        AppLovinAdView appLovinAdView = this.loadedAdView;
        if (appLovinAdView != null) {
            appLovinAdView.destroy();
            this.loadedAdView = null;
        }
    }

    public class NimbusAdapterAdViewListener
    implements AppLovinAdViewEventListener,
    AppLovinAdClickListener,
    AppLovinAdDisplayListener,
    AppLovinAdLoadListener {
        private final MaxAdFormat adFormat;
        private final MaxAdViewAdapterListener listener;
        private final NimbusMediationAdapter parentAdapter;

        public NimbusAdapterAdViewListener(NimbusMediationAdapter nimbusMediationAdapter2, MaxAdFormat maxAdFormat, MaxAdViewAdapterListener maxAdViewAdapterListener) {
            this.parentAdapter = nimbusMediationAdapter2;
            this.adFormat = maxAdFormat;
            this.listener = maxAdViewAdapterListener;
        }

        public void adClicked(AppLovinAd appLovinAd) {
            NimbusMediationAdapter nimbusMediationAdapter = this.parentAdapter;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad clicked");
            nimbusMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdClicked(NimbusMediationAdapter.getExtraInfo(appLovinAd));
        }

        public void adClosedFullscreen(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
            NimbusMediationAdapter nimbusMediationAdapter = this.parentAdapter;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad collapsed");
            nimbusMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdCollapsed();
        }

        public void adDisplayed(AppLovinAd appLovinAd) {
            NimbusMediationAdapter nimbusMediationAdapter = this.parentAdapter;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad shown");
            nimbusMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdDisplayed();
        }

        public void adFailedToDisplay(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView, AppLovinAdViewDisplayErrorCode appLovinAdViewDisplayErrorCode) {
            NimbusMediationAdapter nimbusMediationAdapter = this.parentAdapter;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" failed to display with error code: ");
            stringBuilder.append((Object)appLovinAdViewDisplayErrorCode);
            nimbusMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdDisplayFailed(MaxAdapterError.UNSPECIFIED);
        }

        public void adHidden(AppLovinAd appLovinAd) {
            NimbusMediationAdapter nimbusMediationAdapter = this.parentAdapter;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad hidden");
            nimbusMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdHidden(NimbusMediationAdapter.getExtraInfo(appLovinAd));
        }

        public void adLeftApplication(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
            NimbusMediationAdapter nimbusMediationAdapter = this.parentAdapter;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad left application");
            nimbusMediationAdapter.log(stringBuilder.toString());
        }

        public void adOpenedFullscreen(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
            NimbusMediationAdapter nimbusMediationAdapter = this.parentAdapter;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad expanded");
            nimbusMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdExpanded();
        }

        @Override
        public void adReceived(final AppLovinAd appLovinAd) {
            NimbusMediationAdapter nimbusMediationAdapter = this.parentAdapter;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad loaded");
            nimbusMediationAdapter.log(stringBuilder.toString());
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    NimbusAdapterAdViewListener.this.parentAdapter.loadedAdView = new AppLovinAdView(NimbusAdapterAdViewListener.this.parentAdapter.getWrappingSdk(), appLovinAd.getSize(), NimbusAdapterAdViewListener.this.parentAdapter.getApplicationContext());
                    NimbusAdapterAdViewListener.this.parentAdapter.loadedAdView.setAdDisplayListener((AppLovinAdDisplayListener)NimbusAdapterAdViewListener.this);
                    NimbusAdapterAdViewListener.this.parentAdapter.loadedAdView.setAdClickListener((AppLovinAdClickListener)NimbusAdapterAdViewListener.this);
                    NimbusAdapterAdViewListener.this.parentAdapter.loadedAdView.setAdViewEventListener((AppLovinAdViewEventListener)NimbusAdapterAdViewListener.this);
                    NimbusAdapterAdViewListener.this.listener.onAdViewAdLoaded((View)NimbusAdapterAdViewListener.this.parentAdapter.loadedAdView);
                    SpecialsBridge.appLovinAdViewRenderAd((AppLovinAdView)NimbusAdapterAdViewListener.this.parentAdapter.loadedAdView, (AppLovinAd)appLovinAd);
                }
            });
        }

        @Override
        public void failedToReceiveAd(int n2) {
            MaxAdapterError maxAdapterError = NimbusMediationAdapter.toMaxError(n2);
            NimbusMediationAdapter nimbusMediationAdapter = this.parentAdapter;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad failed to load with error code: ");
            stringBuilder.append((Object)maxAdapterError);
            nimbusMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdLoadFailed(maxAdapterError);
        }

    }

}

