/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  android.view.ViewGroup
 *  android.widget.Button
 *  android.widget.ImageView
 *  android.widget.TextView
 *  com.applovin.mediation.nativeAds.MaxNativeAdView
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.List
 */
package com.applovin.mediation.adapters;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAd;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.adapters.AppLovinMediationAdapter;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import java.util.ArrayList;
import java.util.List;

public class AppLovinAdapterNativeAd
extends MaxNativeAd {
    private final AppLovinMediationAdapter parentAdapter;

    public AppLovinAdapterNativeAd(AppLovinMediationAdapter appLovinMediationAdapter, MaxNativeAd.Builder builder) {
        super(builder);
        this.parentAdapter = appLovinMediationAdapter;
    }

    @Override
    public boolean prepareForInteraction(List<View> list, ViewGroup viewGroup) {
        AppLovinNativeAdImpl appLovinNativeAdImpl = (AppLovinNativeAdImpl)this.parentAdapter.loadedNativeAd;
        if (appLovinNativeAdImpl == null) {
            this.parentAdapter.e("Failed to register native ad views: native ad is null");
            return false;
        }
        AppLovinMediationAdapter appLovinMediationAdapter = this.parentAdapter;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Preparing views for interaction: ");
        stringBuilder.append(list);
        stringBuilder.append(" with container: ");
        stringBuilder.append((Object)viewGroup);
        appLovinMediationAdapter.d(stringBuilder.toString());
        appLovinNativeAdImpl.registerViewsForInteraction(list, viewGroup);
        return true;
    }

    @Override
    public void prepareViewForInteraction(MaxNativeAdView maxNativeAdView) {
        AppLovinNativeAdImpl appLovinNativeAdImpl = (AppLovinNativeAdImpl)this.parentAdapter.loadedNativeAd;
        if (appLovinNativeAdImpl == null) {
            this.parentAdapter.e("Failed to register native ad view for interaction. Native ad is null");
            return;
        }
        AppLovinMediationAdapter appLovinMediationAdapter = this.parentAdapter;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Preparing view for interaction: ");
        stringBuilder.append((Object)maxNativeAdView);
        appLovinMediationAdapter.d(stringBuilder.toString());
        ArrayList arrayList = new ArrayList(5);
        if (StringUtils.isValidString(this.getTitle()) && maxNativeAdView.getTitleTextView() != null) {
            AppLovinMediationAdapter appLovinMediationAdapter2 = this.parentAdapter;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Adding title TextView: ");
            stringBuilder2.append((Object)maxNativeAdView.getTitleTextView());
            appLovinMediationAdapter2.d(stringBuilder2.toString());
            arrayList.add((Object)maxNativeAdView.getTitleTextView());
        }
        if (StringUtils.isValidString(this.getAdvertiser()) && maxNativeAdView.getAdvertiserTextView() != null) {
            AppLovinMediationAdapter appLovinMediationAdapter3 = this.parentAdapter;
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("Adding advertiser TextView: ");
            stringBuilder3.append((Object)maxNativeAdView.getAdvertiserTextView());
            appLovinMediationAdapter3.d(stringBuilder3.toString());
            arrayList.add((Object)maxNativeAdView.getAdvertiserTextView());
        }
        if (StringUtils.isValidString(this.getBody()) && maxNativeAdView.getBodyTextView() != null) {
            AppLovinMediationAdapter appLovinMediationAdapter4 = this.parentAdapter;
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("Adding body TextView: ");
            stringBuilder4.append((Object)maxNativeAdView.getBodyTextView());
            appLovinMediationAdapter4.d(stringBuilder4.toString());
            arrayList.add((Object)maxNativeAdView.getBodyTextView());
        }
        if (StringUtils.isValidString(this.getCallToAction()) && maxNativeAdView.getCallToActionButton() != null) {
            AppLovinMediationAdapter appLovinMediationAdapter5 = this.parentAdapter;
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append("Adding CTA button: ");
            stringBuilder5.append((Object)maxNativeAdView.getCallToActionButton());
            appLovinMediationAdapter5.d(stringBuilder5.toString());
            AppLovinMediationAdapter appLovinMediationAdapter6 = this.parentAdapter;
            StringBuilder stringBuilder6 = new StringBuilder();
            stringBuilder6.append("CTA button is clickable: ");
            stringBuilder6.append(maxNativeAdView.getCallToActionButton().isClickable());
            appLovinMediationAdapter6.d(stringBuilder6.toString());
            AppLovinMediationAdapter appLovinMediationAdapter7 = this.parentAdapter;
            StringBuilder stringBuilder7 = new StringBuilder();
            stringBuilder7.append("CTA button is enabled: ");
            stringBuilder7.append(maxNativeAdView.getCallToActionButton().isEnabled());
            appLovinMediationAdapter7.d(stringBuilder7.toString());
            AppLovinMediationAdapter appLovinMediationAdapter8 = this.parentAdapter;
            StringBuilder stringBuilder8 = new StringBuilder();
            stringBuilder8.append("CTA button has onClickListeners: ");
            stringBuilder8.append(maxNativeAdView.getCallToActionButton().hasOnClickListeners());
            appLovinMediationAdapter8.d(stringBuilder8.toString());
            arrayList.add((Object)maxNativeAdView.getCallToActionButton());
        }
        if (this.getIcon() != null && maxNativeAdView.getIconImageView() != null) {
            AppLovinMediationAdapter appLovinMediationAdapter9 = this.parentAdapter;
            StringBuilder stringBuilder9 = new StringBuilder();
            stringBuilder9.append("Adding icon image view: ");
            stringBuilder9.append((Object)maxNativeAdView.getIconImageView());
            appLovinMediationAdapter9.d(stringBuilder9.toString());
            arrayList.add((Object)maxNativeAdView.getIconImageView());
        }
        appLovinNativeAdImpl.registerViewsForInteraction((List<View>)arrayList, (ViewGroup)maxNativeAdView);
    }
}

