/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.net.Uri
 *  android.os.Bundle
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.ViewGroup
 *  android.widget.Button
 *  android.widget.ImageView
 *  android.widget.TextView
 *  com.applovin.impl.sdk.AppLovinError
 *  com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
 *  com.applovin.impl.sdk.nativeAd.AppLovinNativeAdEventListener
 *  com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener
 *  com.applovin.impl.sdk.nativeAd.AppLovinOptionsView
 *  com.applovin.impl.sdk.o
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.adapter.MaxAdapter
 *  com.applovin.mediation.adapter.MaxAdapter$InitializationStatus
 *  com.applovin.mediation.adapter.MaxAdapter$OnCompletionListener
 *  com.applovin.mediation.adapter.MaxNativeAdAdapter
 *  com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
 *  com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
 *  com.applovin.mediation.nativeAds.MaxNativeAdView
 *  com.applovin.sdk.AppLovinSdk
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.applovin.mediation.adapters;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.applovin.impl.mediation.b.b.a;
import com.applovin.impl.mediation.b.b.b;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.nativeAd.AppLovinMediaView;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAd;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdEventListener;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import com.applovin.impl.sdk.nativeAd.AppLovinOptionsView;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.MaxNativeAdAdapter;
import com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapters.MediationAdapterBase;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinSdk;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

public class TaboolaMediationAdapter
extends MediationAdapterBase
implements MaxNativeAdAdapter {
    private static final String ADAPTER_VERSION = "2.0.0";
    private static final AtomicBoolean initialized = new AtomicBoolean();
    private static MaxAdapter.InitializationStatus status;
    private static a taboolaApiService;
    private AppLovinNativeAd loadedNativeAd;

    public TaboolaMediationAdapter(AppLovinSdk appLovinSdk) {
        super(appLovinSdk);
    }

    protected static Bundle getExtraInfo(AppLovinAd appLovinAd) {
        Bundle bundle = new Bundle(1);
        bundle.putBundle("ad_values", ((AppLovinAdImpl)appLovinAd).getMAXAdValues());
        return bundle;
    }

    protected static MaxAdapterError toMaxError(AppLovinError appLovinError) {
        MaxAdapterError maxAdapterError = appLovinError.getCode() == -1009 ? MaxAdapterError.NO_CONNECTION : (appLovinError.getCode() == 204 ? MaxAdapterError.NO_FILL : (appLovinError.getCode() >= 500 ? MaxAdapterError.SERVER_ERROR : MaxAdapterError.UNSPECIFIED));
        return new MaxAdapterError(maxAdapterError.getCode(), maxAdapterError.getErrorMessage(), appLovinError.getCode(), appLovinError.getMessage());
    }

    public String getAdapterVersion() {
        return ADAPTER_VERSION;
    }

    public String getSdkVersion() {
        return "2.0";
    }

    public void initialize(MaxAdapterInitializationParameters maxAdapterInitializationParameters, Activity activity, final MaxAdapter.OnCompletionListener onCompletionListener) {
        if (initialized.compareAndSet(false, true)) {
            String string;
            String string2;
            MaxAdapter.InitializationStatus initializationStatus;
            String string3;
            try {
                JSONObject jSONObject = new JSONObject(maxAdapterInitializationParameters.getServerParameters().getString("app_id", ""));
                string = JsonUtils.getString(jSONObject, "pub_id", null);
                string2 = JsonUtils.getString(jSONObject, "api_key", null);
                string3 = JsonUtils.getString(jSONObject, "base_url", null);
            }
            catch (JSONException jSONException) {
                MaxAdapter.InitializationStatus initializationStatus2;
                status = initializationStatus2 = MaxAdapter.InitializationStatus.INITIALIZED_FAILURE;
                onCompletionListener.onCompletion(initializationStatus2, "Failed to serialize app id json string.");
                return;
            }
            if (!TextUtils.isEmpty((CharSequence)string2) && !TextUtils.isEmpty((CharSequence)string)) {
                a a2;
                status = MaxAdapter.InitializationStatus.INITIALIZING;
                taboolaApiService = a2 = new a(string2, string, string3, this.getWrappingSdk().a());
                a2.a(maxAdapterInitializationParameters, new b(){

                    @Override
                    public void onInitialized(boolean bl, String string) {
                        if (bl) {
                            TaboolaMediationAdapter.this.log("Taboola API successfully initialized");
                            status = MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS;
                        } else {
                            TaboolaMediationAdapter.this.log("Taboola API failed to initialized");
                            status = MaxAdapter.InitializationStatus.INITIALIZED_FAILURE;
                        }
                        onCompletionListener.onCompletion(status, string);
                    }
                });
                return;
            }
            status = initializationStatus = MaxAdapter.InitializationStatus.INITIALIZED_FAILURE;
            onCompletionListener.onCompletion(initializationStatus, "API Key or Publisher ID cannot be null.");
            return;
        }
        onCompletionListener.onCompletion(status, null);
    }

    @Override
    public void loadNativeAd(final MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, final MaxNativeAdAdapterListener maxNativeAdAdapterListener) {
        if (taboolaApiService == null) {
            this.log("Taboola Service is not initialized");
            maxNativeAdAdapterListener.onNativeAdLoadFailed(MaxAdapterError.NOT_INITIALIZED);
            return;
        }
        final String string = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading native ad: ");
        stringBuilder.append(string);
        stringBuilder.append("...");
        this.d(stringBuilder.toString());
        taboolaApiService.a(maxAdapterResponseParameters, new AppLovinNativeAdLoadListener(){

            public void onNativeAdLoadFailed(AppLovinError appLovinError) {
                TaboolaMediationAdapter taboolaMediationAdapter = TaboolaMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Native ad: ");
                stringBuilder.append(string);
                stringBuilder.append(" failed to load with error: ");
                stringBuilder.append(appLovinError.getMessage());
                taboolaMediationAdapter.d(stringBuilder.toString());
                maxNativeAdAdapterListener.onNativeAdLoadFailed(TaboolaMediationAdapter.toMaxError(appLovinError));
            }

            public void onNativeAdLoaded(AppLovinNativeAd appLovinNativeAd) {
                TaboolaMediationAdapter taboolaMediationAdapter = TaboolaMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Native ad loaded: ");
                stringBuilder.append(string);
                taboolaMediationAdapter.d(stringBuilder.toString());
                if (StringUtils.isValidString(BundleUtils.getString("template", "", maxAdapterResponseParameters.getServerParameters())) && TextUtils.isEmpty((CharSequence)appLovinNativeAd.getTitle())) {
                    TaboolaMediationAdapter taboolaMediationAdapter2 = TaboolaMediationAdapter.this;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Native ad does not have required assets: ");
                    stringBuilder2.append(string);
                    taboolaMediationAdapter2.e(stringBuilder2.toString());
                    maxNativeAdAdapterListener.onNativeAdLoadFailed(MaxAdapterError.MISSING_REQUIRED_NATIVE_AD_ASSETS);
                    return;
                }
                AppLovinNativeAdImpl appLovinNativeAdImpl = (AppLovinNativeAdImpl)appLovinNativeAd;
                appLovinNativeAdImpl.setEventListener(new AppLovinNativeAdEventListener(){

                    public void onNativeAdClicked(AppLovinNativeAd appLovinNativeAd) {
                        TaboolaMediationAdapter taboolaMediationAdapter = TaboolaMediationAdapter.this;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Native ad clicked: ");
                        stringBuilder.append(string);
                        taboolaMediationAdapter.d(stringBuilder.toString());
                        maxNativeAdAdapterListener.onNativeAdClicked();
                    }
                });
                TaboolaMediationAdapter.this.loadedNativeAd = appLovinNativeAd;
                MaxAppLovinNativeAd maxAppLovinNativeAd = new MaxAppLovinNativeAd(new MaxNativeAd.Builder().setAdFormat(MaxAdFormat.NATIVE).setTitle(appLovinNativeAd.getTitle()).setAdvertiser(appLovinNativeAd.getAdvertiser()).setBody(appLovinNativeAd.getBody()).setCallToAction(appLovinNativeAd.getCallToAction()).setIcon(new MaxNativeAd.MaxNativeAdImage(appLovinNativeAd.getIconUri())).setOptionsView((View)appLovinNativeAd.getOptionsView()).setMediaView((View)appLovinNativeAd.getMediaView()).setMainImage(new MaxNativeAd.MaxNativeAdImage(appLovinNativeAdImpl.getMainImageUri())).setMediaContentAspectRatio(appLovinNativeAd.getMediaView().getAspectRatio()));
                maxNativeAdAdapterListener.onNativeAdLoaded((MaxNativeAd)maxAppLovinNativeAd, null);
            }

        });
    }

    public void onDestroy() {
        AppLovinNativeAd appLovinNativeAd = this.loadedNativeAd;
        if (appLovinNativeAd instanceof AppLovinNativeAdImpl) {
            ((AppLovinNativeAdImpl)appLovinNativeAd).destroy();
            this.loadedNativeAd = null;
        }
    }

    private class MaxAppLovinNativeAd
    extends MaxNativeAd {
        public MaxAppLovinNativeAd(MaxNativeAd.Builder builder) {
            super(builder);
        }

        @Override
        public void prepareViewForInteraction(MaxNativeAdView maxNativeAdView) {
            AppLovinNativeAdImpl appLovinNativeAdImpl = (AppLovinNativeAdImpl)TaboolaMediationAdapter.this.loadedNativeAd;
            if (appLovinNativeAdImpl == null) {
                TaboolaMediationAdapter.this.e("Failed to register native ad view for interaction. Native ad is null");
                return;
            }
            TaboolaMediationAdapter taboolaMediationAdapter = TaboolaMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Preparing view for interaction: ");
            stringBuilder.append((Object)maxNativeAdView);
            taboolaMediationAdapter.d(stringBuilder.toString());
            ArrayList arrayList = new ArrayList(4);
            if (StringUtils.isValidString(this.getTitle()) && maxNativeAdView.getTitleTextView() != null) {
                TaboolaMediationAdapter taboolaMediationAdapter2 = TaboolaMediationAdapter.this;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Adding title TextView: ");
                stringBuilder2.append((Object)maxNativeAdView.getTitleTextView());
                taboolaMediationAdapter2.d(stringBuilder2.toString());
                arrayList.add((Object)maxNativeAdView.getTitleTextView());
            }
            if (StringUtils.isValidString(this.getBody()) && maxNativeAdView.getBodyTextView() != null) {
                TaboolaMediationAdapter taboolaMediationAdapter3 = TaboolaMediationAdapter.this;
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("Adding body TextView: ");
                stringBuilder3.append((Object)maxNativeAdView.getBodyTextView());
                taboolaMediationAdapter3.d(stringBuilder3.toString());
                arrayList.add((Object)maxNativeAdView.getBodyTextView());
            }
            if (StringUtils.isValidString(this.getCallToAction()) && maxNativeAdView.getCallToActionButton() != null) {
                TaboolaMediationAdapter taboolaMediationAdapter4 = TaboolaMediationAdapter.this;
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append("Adding CTA button: ");
                stringBuilder4.append((Object)maxNativeAdView.getCallToActionButton());
                taboolaMediationAdapter4.d(stringBuilder4.toString());
                TaboolaMediationAdapter taboolaMediationAdapter5 = TaboolaMediationAdapter.this;
                StringBuilder stringBuilder5 = new StringBuilder();
                stringBuilder5.append("CTA button is clickable: ");
                stringBuilder5.append(maxNativeAdView.getCallToActionButton().isClickable());
                taboolaMediationAdapter5.d(stringBuilder5.toString());
                TaboolaMediationAdapter taboolaMediationAdapter6 = TaboolaMediationAdapter.this;
                StringBuilder stringBuilder6 = new StringBuilder();
                stringBuilder6.append("CTA button is enabled: ");
                stringBuilder6.append(maxNativeAdView.getCallToActionButton().isEnabled());
                taboolaMediationAdapter6.d(stringBuilder6.toString());
                TaboolaMediationAdapter taboolaMediationAdapter7 = TaboolaMediationAdapter.this;
                StringBuilder stringBuilder7 = new StringBuilder();
                stringBuilder7.append("CTA button has onClickListeners: ");
                stringBuilder7.append(maxNativeAdView.getCallToActionButton().hasOnClickListeners());
                taboolaMediationAdapter7.d(stringBuilder7.toString());
                arrayList.add((Object)maxNativeAdView.getCallToActionButton());
            }
            if (this.getIcon() != null && maxNativeAdView.getIconImageView() != null) {
                TaboolaMediationAdapter taboolaMediationAdapter8 = TaboolaMediationAdapter.this;
                StringBuilder stringBuilder8 = new StringBuilder();
                stringBuilder8.append("Adding icon image view: ");
                stringBuilder8.append((Object)maxNativeAdView.getIconImageView());
                taboolaMediationAdapter8.d(stringBuilder8.toString());
                arrayList.add((Object)maxNativeAdView.getIconImageView());
            }
            appLovinNativeAdImpl.registerViewsForInteraction((List<View>)arrayList, (ViewGroup)maxNativeAdView);
        }
    }

}

