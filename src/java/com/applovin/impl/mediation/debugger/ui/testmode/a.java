/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.os.Bundle
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.Button
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.TextView
 *  com.amazon.device.ads.AdError
 *  com.amazon.device.ads.AdRegistration
 *  com.amazon.device.ads.DTBAdResponse
 *  com.applovin.impl.mediation.debugger.a.b
 *  com.applovin.impl.mediation.debugger.b.c.b
 *  com.applovin.impl.mediation.debugger.ui.testmode.AdControlButton
 *  com.applovin.impl.mediation.debugger.ui.testmode.AdControlButton$a
 *  com.applovin.impl.mediation.debugger.ui.testmode.AdControlButton$b
 *  com.applovin.impl.mediation.debugger.ui.testmode.c
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.mediation.MaxAd
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.MaxAdListener
 *  com.applovin.mediation.MaxAdRevenueListener
 *  com.applovin.mediation.MaxAdViewAdListener
 *  com.applovin.mediation.MaxError
 *  com.applovin.mediation.MaxRewardedAdListener
 *  com.applovin.mediation.ads.MaxAdView
 *  com.applovin.mediation.ads.MaxAppOpenAd
 *  com.applovin.mediation.ads.MaxInterstitialAd
 *  com.applovin.mediation.ads.MaxRewardedAd
 *  com.applovin.mediation.nativeAds.MaxNativeAdListener
 *  com.applovin.mediation.nativeAds.MaxNativeAdLoader
 *  com.applovin.mediation.nativeAds.MaxNativeAdView
 *  com.applovin.sdk.AppLovinSdk
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.applovin.sdk.AppLovinSdkUtils$Size
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$id
 *  com.applovin.sdk.R$layout
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 */
package com.applovin.impl.mediation.debugger.ui.testmode;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.amazon.device.ads.AdError;
import com.amazon.device.ads.AdRegistration;
import com.amazon.device.ads.DTBAdResponse;
import com.applovin.impl.mediation.debugger.a.a;
import com.applovin.impl.mediation.debugger.a.b;
import com.applovin.impl.mediation.debugger.ui.testmode.AdControlButton;
import com.applovin.impl.mediation.debugger.ui.testmode.c;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.mediation.ads.MaxAppOpenAd;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.applovin.mediation.ads.MaxRewardedInterstitialAd;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class a
extends com.applovin.impl.mediation.debugger.ui.a
implements a.a,
AdControlButton.a,
MaxAdRevenueListener,
MaxAdViewAdListener,
MaxRewardedAdListener {
    private com.applovin.impl.mediation.debugger.b.c.b a;
    private o b;
    private MaxAdView c;
    private MaxAdView d;
    private MaxInterstitialAd e;
    private MaxAppOpenAd f;
    private MaxRewardedInterstitialAd g;
    private MaxRewardedAd h;
    private MaxAd i;
    private MaxNativeAdLoader j;
    private String k;
    private String l;
    private AdControlButton m;
    private AdControlButton n;
    private AdControlButton o;
    private AdControlButton p;
    private AdControlButton q;
    private AdControlButton r;
    private AdControlButton s;
    private Button t;
    private Button u;
    private FrameLayout v;
    private FrameLayout w;
    private Map<MaxAdFormat, com.applovin.impl.mediation.debugger.a.a> x;

    private AdControlButton a(String string2) {
        if (!string2.equals((Object)"test_mode_banner") && !string2.equals((Object)"test_mode_leader")) {
            if (string2.equals((Object)"test_mode_mrec")) {
                return this.n;
            }
            if (string2.equals((Object)"test_mode_interstitial")) {
                return this.o;
            }
            if (string2.equals((Object)"test_mode_app_open")) {
                return this.p;
            }
            if (string2.equals((Object)"test_mode_rewarded_interstitial")) {
                return this.q;
            }
            if (string2.equals((Object)this.l)) {
                return this.r;
            }
            if (string2.equals((Object)"test_mode_native")) {
                return this.s;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid test mode ad unit identifier provided ");
            stringBuilder.append(string2);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        return this.m;
    }

    private void a() {
        MaxAdFormat maxAdFormat;
        String string2;
        boolean bl = AppLovinSdkUtils.isTablet((Context)this);
        FrameLayout frameLayout = (FrameLayout)this.findViewById(R.id.banner_ad_view_container);
        if (bl) {
            maxAdFormat = MaxAdFormat.LEADER;
            ((TextView)this.findViewById(R.id.banner_label)).setText((CharSequence)"Leader");
            string2 = "test_mode_leader";
        } else {
            maxAdFormat = MaxAdFormat.BANNER;
            string2 = "test_mode_banner";
        }
        if (this.a.p().contains((Object)maxAdFormat)) {
            MaxAdView maxAdView;
            AdControlButton adControlButton;
            this.c = maxAdView = new MaxAdView(string2, maxAdFormat, this.b.aA(), (Context)this);
            maxAdView.setExtraParameter("adaptive_banner", "false");
            this.c.setListener((MaxAdViewAdListener)this);
            int n2 = AppLovinSdkUtils.dpToPx((Context)this, (int)maxAdFormat.getSize().getWidth());
            int n3 = AppLovinSdkUtils.dpToPx((Context)this, (int)maxAdFormat.getSize().getHeight());
            frameLayout.addView((View)this.c, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(n2, n3));
            this.m = adControlButton = (AdControlButton)this.findViewById(R.id.banner_control_button);
            adControlButton.setOnClickListener((AdControlButton.a)this);
            this.m.setFormat(maxAdFormat);
            return;
        }
        this.findViewById(R.id.banner_control_view).setVisibility(8);
        frameLayout.setVisibility(8);
    }

    private void a(MaxAdFormat maxAdFormat) {
        this.b.as().a(this.getTestModeNetwork(maxAdFormat));
        if (MaxAdFormat.BANNER != maxAdFormat && MaxAdFormat.LEADER != maxAdFormat) {
            if (MaxAdFormat.MREC == maxAdFormat) {
                this.d.loadAd();
                return;
            }
            if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
                this.e.loadAd();
                return;
            }
            if (MaxAdFormat.APP_OPEN == maxAdFormat) {
                this.f.loadAd();
                return;
            }
            if (MaxAdFormat.REWARDED_INTERSTITIAL == maxAdFormat) {
                this.g.loadAd();
                return;
            }
            if (MaxAdFormat.REWARDED == maxAdFormat) {
                this.h.loadAd();
                return;
            }
            if (MaxAdFormat.NATIVE == maxAdFormat) {
                this.j.loadAd();
                return;
            }
        } else {
            this.c.loadAd();
        }
    }

    private void b() {
        this.v = (FrameLayout)this.findViewById(R.id.mrec_ad_view_container);
        if (this.a.p().contains((Object)MaxAdFormat.MREC)) {
            AdControlButton adControlButton;
            MaxAdView maxAdView;
            this.d = maxAdView = new MaxAdView("test_mode_mrec", MaxAdFormat.MREC, this.b.aA(), (Context)this);
            maxAdView.setListener((MaxAdViewAdListener)this);
            this.v.addView((View)this.d, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
            this.n = adControlButton = (AdControlButton)this.findViewById(R.id.mrec_control_button);
            adControlButton.setOnClickListener((AdControlButton.a)this);
            this.n.setFormat(MaxAdFormat.MREC);
            return;
        }
        this.findViewById(R.id.mrec_control_view).setVisibility(8);
        this.v.setVisibility(8);
    }

    private void b(MaxAdFormat maxAdFormat) {
        if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
            this.e.showAd();
            return;
        }
        if (MaxAdFormat.APP_OPEN == maxAdFormat) {
            this.f.showAd();
            return;
        }
        if (MaxAdFormat.REWARDED_INTERSTITIAL == maxAdFormat) {
            this.g.showAd();
            return;
        }
        if (MaxAdFormat.REWARDED == maxAdFormat) {
            this.h.showAd();
        }
    }

    private void c() {
        if (this.a.p().contains((Object)MaxAdFormat.INTERSTITIAL)) {
            AdControlButton adControlButton;
            MaxInterstitialAd maxInterstitialAd;
            this.e = maxInterstitialAd = new MaxInterstitialAd("test_mode_interstitial", this.b.aA(), (Activity)this);
            maxInterstitialAd.setListener((MaxAdListener)this);
            this.o = adControlButton = (AdControlButton)this.findViewById(R.id.interstitial_control_button);
            adControlButton.setOnClickListener((AdControlButton.a)this);
            this.o.setFormat(MaxAdFormat.INTERSTITIAL);
            return;
        }
        this.findViewById(R.id.interstitial_control_view).setVisibility(8);
    }

    private void d() {
        if (this.a.p().contains((Object)MaxAdFormat.REWARDED)) {
            AdControlButton adControlButton;
            MaxRewardedAd maxRewardedAd;
            String string2;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("test_mode_rewarded_");
            stringBuilder.append(this.a.h());
            this.l = string2 = stringBuilder.toString();
            this.h = maxRewardedAd = MaxRewardedAd.getInstance((String)string2, (AppLovinSdk)this.b.aA(), (Activity)this);
            maxRewardedAd.setListener((MaxRewardedAdListener)this);
            this.r = adControlButton = (AdControlButton)this.findViewById(R.id.rewarded_control_button);
            adControlButton.setOnClickListener((AdControlButton.a)this);
            this.r.setFormat(MaxAdFormat.REWARDED);
            return;
        }
        this.findViewById(R.id.rewarded_control_view).setVisibility(8);
    }

    private void e() {
        this.w = (FrameLayout)this.findViewById(R.id.native_ad_view_container);
        if (this.a.q()) {
            AdControlButton adControlButton;
            MaxNativeAdLoader maxNativeAdLoader;
            this.j = maxNativeAdLoader = new MaxNativeAdLoader("test_mode_native", this.b.aA(), (Context)this);
            maxNativeAdLoader.setNativeAdListener(new MaxNativeAdListener(){

                public void onNativeAdClicked(MaxAd maxAd) {
                    a.this.onAdClicked(maxAd);
                }

                public void onNativeAdLoadFailed(String string2, MaxError maxError) {
                    a.this.onAdLoadFailed(string2, maxError);
                }

                public void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
                    if (a.this.i != null) {
                        a.this.j.destroy(a.this.i);
                    }
                    a.this.i = maxAd;
                    a.this.w.removeAllViews();
                    a.this.w.addView((View)maxNativeAdView);
                    a.this.onAdLoaded(maxAd);
                }
            });
            this.j.setRevenueListener((MaxAdRevenueListener)this);
            this.s = adControlButton = (AdControlButton)this.findViewById(R.id.native_control_button);
            adControlButton.setOnClickListener((AdControlButton.a)this);
            this.s.setFormat(MaxAdFormat.NATIVE);
            return;
        }
        this.findViewById(R.id.native_control_view).setVisibility(8);
        this.w.setVisibility(8);
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.applovin", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    protected o getSdk() {
        return this.b;
    }

    public String getTestModeNetwork(MaxAdFormat maxAdFormat) {
        if (this.a.v() != null && this.a.v().containsKey((Object)maxAdFormat)) {
            return (String)this.a.v().get((Object)maxAdFormat);
        }
        return this.a.h();
    }

    public void initialize(com.applovin.impl.mediation.debugger.b.c.b b2) {
        this.a = b2;
        this.b = b2.y();
    }

    public void onAdClicked(MaxAd maxAd) {
        w.a((String)"onAdClicked", (MaxAd)maxAd, (Context)this);
    }

    public void onAdCollapsed(MaxAd maxAd) {
        w.a((String)"onAdCollapsed", (MaxAd)maxAd, (Context)this);
    }

    public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
        this.a(maxAd.getAdUnitId()).setControlState(AdControlButton.b.a);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MAX Error\nCode: ");
        stringBuilder.append(maxError.getCode());
        stringBuilder.append("\nMessage: ");
        stringBuilder.append(maxError.getMessage());
        stringBuilder.append("\n\n");
        stringBuilder.append(maxAd.getNetworkName());
        stringBuilder.append(" Display Error\nCode: ");
        stringBuilder.append(maxError.getMediatedNetworkErrorCode());
        stringBuilder.append("\nMessage: ");
        stringBuilder.append(maxError.getMediatedNetworkErrorMessage());
        String string2 = stringBuilder.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Failed to display ");
        stringBuilder2.append(maxAd.getFormat().getDisplayName());
        w.a((String)stringBuilder2.toString(), (String)string2, (Context)this);
    }

    public void onAdDisplayed(MaxAd maxAd) {
        w.a((String)"onAdDisplayed", (MaxAd)maxAd, (Context)this);
    }

    public void onAdExpanded(MaxAd maxAd) {
        w.a((String)"onAdExpanded", (MaxAd)maxAd, (Context)this);
    }

    public void onAdHidden(MaxAd maxAd) {
        w.a((String)"onAdHidden", (MaxAd)maxAd, (Context)this);
    }

    @Override
    public void onAdLoadFailed(AdError adError, MaxAdFormat maxAdFormat) {
        if (MaxAdFormat.BANNER != maxAdFormat && MaxAdFormat.LEADER != maxAdFormat) {
            if (MaxAdFormat.MREC == maxAdFormat) {
                this.d.setLocalExtraParameter("amazon_ad_error", (Object)adError);
            } else if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
                this.e.setLocalExtraParameter("amazon_ad_error", (Object)adError);
            } else if (MaxAdFormat.APP_OPEN == maxAdFormat) {
                this.f.setLocalExtraParameter("amazon_ad_error", (Object)adError);
            } else if (MaxAdFormat.REWARDED_INTERSTITIAL == maxAdFormat) {
                this.g.setLocalExtraParameter("amazon_ad_error", (Object)adError);
            } else if (MaxAdFormat.REWARDED == maxAdFormat) {
                this.h.setLocalExtraParameter("amazon_ad_error", (Object)adError);
            } else if (MaxAdFormat.NATIVE == maxAdFormat) {
                this.j.setLocalExtraParameter("amazon_ad_error", (Object)adError);
            }
        } else {
            this.c.setLocalExtraParameter("amazon_ad_error", (Object)adError);
        }
        this.a(maxAdFormat);
    }

    public void onAdLoadFailed(String string2, MaxError maxError) {
        AdControlButton adControlButton = this.a(string2);
        adControlButton.setControlState(AdControlButton.b.a);
        w.a((MaxError)maxError, (String)adControlButton.getFormat().getLabel(), (Context)this);
    }

    public void onAdLoaded(MaxAd maxAd) {
        AdControlButton adControlButton = this.a(maxAd.getAdUnitId());
        if (!maxAd.getFormat().isAdViewAd() && !maxAd.getFormat().equals((Object)MaxAdFormat.NATIVE)) {
            adControlButton.setControlState(AdControlButton.b.c);
            return;
        }
        adControlButton.setControlState(AdControlButton.b.a);
    }

    @Override
    public void onAdResponseLoaded(DTBAdResponse dTBAdResponse, MaxAdFormat maxAdFormat) {
        if (MaxAdFormat.BANNER != maxAdFormat && MaxAdFormat.LEADER != maxAdFormat) {
            if (MaxAdFormat.MREC == maxAdFormat) {
                this.d.setLocalExtraParameter("amazon_ad_response", (Object)dTBAdResponse);
            } else if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
                this.e.setLocalExtraParameter("amazon_ad_response", (Object)dTBAdResponse);
            } else if (MaxAdFormat.APP_OPEN == maxAdFormat) {
                this.f.setLocalExtraParameter("amazon_ad_response", (Object)dTBAdResponse);
            } else if (MaxAdFormat.REWARDED_INTERSTITIAL == maxAdFormat) {
                this.g.setLocalExtraParameter("amazon_ad_response", (Object)dTBAdResponse);
            } else if (MaxAdFormat.REWARDED == maxAdFormat) {
                this.h.setLocalExtraParameter("amazon_ad_response", (Object)dTBAdResponse);
            } else if (MaxAdFormat.NATIVE == maxAdFormat) {
                this.j.setLocalExtraParameter("amazon_ad_response", (Object)dTBAdResponse);
            }
        } else {
            this.c.setLocalExtraParameter("amazon_ad_response", (Object)dTBAdResponse);
        }
        this.a(maxAdFormat);
    }

    public void onAdRevenuePaid(MaxAd maxAd) {
        w.a((String)"onAdRevenuePaid", (MaxAd)maxAd, (Context)this);
    }

    public void onClick(AdControlButton adControlButton) {
        MaxAdFormat maxAdFormat = adControlButton.getFormat();
        if (AdControlButton.b.a == adControlButton.getControlState()) {
            adControlButton.setControlState(AdControlButton.b.b);
            Map<MaxAdFormat, com.applovin.impl.mediation.debugger.a.a> map = this.x;
            if (map != null && map.get((Object)maxAdFormat) != null) {
                ((com.applovin.impl.mediation.debugger.a.a)this.x.get((Object)maxAdFormat)).a();
                return;
            }
            this.a(maxAdFormat);
            return;
        }
        if (AdControlButton.b.c == adControlButton.getControlState()) {
            adControlButton.setControlState(AdControlButton.b.a);
            this.b(maxAdFormat);
        }
    }

    @Override
    protected void onCreate(Bundle bundle) {
        Logger.d((String)"AppLovin|SafeDK: Execution> Lcom/applovin/impl/mediation/debugger/ui/testmode/a;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_a_onCreate_e5368f296f3e226ea4a1f5c5fd2e1503(bundle);
    }

    @Override
    protected void onDestroy() {
        MaxInterstitialAd maxInterstitialAd;
        MaxAd maxAd;
        MaxNativeAdLoader maxNativeAdLoader;
        MaxAdView maxAdView;
        MaxRewardedAd maxRewardedAd;
        super.onDestroy();
        this.b.as().a(this.k);
        MaxAdView maxAdView2 = this.c;
        if (maxAdView2 != null) {
            maxAdView2.destroy();
        }
        if ((maxAdView = this.d) != null) {
            maxAdView.destroy();
        }
        if ((maxInterstitialAd = this.e) != null) {
            maxInterstitialAd.destroy();
        }
        if ((maxRewardedAd = this.h) != null) {
            maxRewardedAd.destroy();
        }
        if ((maxNativeAdLoader = this.j) != null && (maxAd = this.i) != null) {
            maxNativeAdLoader.destroy(maxAd);
        }
    }

    public void onRewardedVideoCompleted(MaxAd maxAd) {
        w.a((String)"onRewardedVideoCompleted", (MaxAd)maxAd, (Context)this);
    }

    public void onRewardedVideoStarted(MaxAd maxAd) {
        w.a((String)"onRewardedVideoStarted", (MaxAd)maxAd, (Context)this);
    }

    public void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
        w.a((String)"onUserRewarded", (MaxAd)maxAd, (Context)this);
    }

    protected void safedk_a_onCreate_e5368f296f3e226ea4a1f5c5fd2e1503(Bundle bundle) {
        super.onCreate(bundle);
        if (this.a == null) {
            y.j("MaxDebuggerMultiAdActivity", "Failed to initialize activity with a network model.");
            return;
        }
        this.setContentView(R.layout.mediation_debugger_multi_ad_activity);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.a.i());
        stringBuilder.append(" Test Ads");
        this.setTitle((CharSequence)stringBuilder.toString());
        this.k = this.b.as().c();
        this.a();
        this.b();
        this.c();
        this.d();
        this.e();
        this.findViewById(R.id.rewarded_interstitial_control_view).setVisibility(8);
        this.findViewById(R.id.app_open_ad_control_view).setVisibility(8);
        this.t = (Button)this.findViewById(R.id.show_mrec_button);
        this.u = (Button)this.findViewById(R.id.show_native_button);
        if (this.a.q() && this.a.p().contains((Object)MaxAdFormat.MREC)) {
            this.w.setVisibility(8);
            this.t.setBackgroundColor(-1);
            this.u.setBackgroundColor(-3355444);
            this.t.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    a.this.v.setVisibility(0);
                    a.this.w.setVisibility(8);
                    a.this.t.setBackgroundColor(-1);
                    a.this.u.setBackgroundColor(-3355444);
                }
            });
            this.u.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    a.this.w.setVisibility(0);
                    a.this.v.setVisibility(8);
                    a.this.u.setBackgroundColor(-1);
                    a.this.t.setBackgroundColor(-3355444);
                }
            });
        } else {
            this.t.setVisibility(8);
            this.u.setVisibility(8);
        }
        if (StringUtils.isValidString(this.a.B()) && this.a.C() != null && this.a.C().size() > 0) {
            AdRegistration.getInstance((String)this.a.B(), (Context)this);
            AdRegistration.enableTesting((boolean)true);
            AdRegistration.enableLogging((boolean)true);
            HashMap hashMap = new HashMap(this.a.C().size());
            for (MaxAdFormat maxAdFormat : this.a.C().keySet()) {
                hashMap.put((Object)maxAdFormat, (Object)new com.applovin.impl.mediation.debugger.a.a((b)this.a.C().get((Object)maxAdFormat), maxAdFormat, (a.a)this));
            }
            this.x = hashMap;
        }
        try {
            this.setRequestedOrientation(7);
            return;
        }
        catch (Throwable throwable) {
            y.c("AppLovinSdk", "Failed to set portrait orientation", throwable);
            return;
        }
    }

}

