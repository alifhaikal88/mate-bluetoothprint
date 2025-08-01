/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.DialogInterface
 *  android.content.DialogInterface$OnDismissListener
 *  android.content.DialogInterface$OnShowListener
 *  android.content.Intent
 *  android.graphics.Paint
 *  android.graphics.Typeface
 *  android.graphics.drawable.Drawable
 *  android.graphics.drawable.LayerDrawable
 *  android.graphics.drawable.ShapeDrawable
 *  android.graphics.drawable.shapes.RectShape
 *  android.graphics.drawable.shapes.Shape
 *  android.os.Bundle
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.ViewGroup
 *  android.widget.ListAdapter
 *  android.widget.ListView
 *  android.widget.TextView
 *  com.amazon.device.ads.AdError
 *  com.amazon.device.ads.DTBAdResponse
 *  com.applovin.impl.mediation.debugger.b
 *  com.applovin.impl.mediation.debugger.b.a.a
 *  com.applovin.impl.mediation.debugger.b.a.b
 *  com.applovin.impl.mediation.debugger.b.a.c
 *  com.applovin.impl.mediation.debugger.b.a.e
 *  com.applovin.impl.mediation.debugger.b.c.b
 *  com.applovin.impl.mediation.debugger.ui.testmode.AdControlButton
 *  com.applovin.impl.mediation.debugger.ui.testmode.AdControlButton$a
 *  com.applovin.impl.mediation.debugger.ui.testmode.AdControlButton$b
 *  com.applovin.impl.mediation.debugger.ui.testmode.c
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.b
 *  com.applovin.impl.sdk.utils.b$a
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.mediation.MaxAd
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.MaxAdListener
 *  com.applovin.mediation.MaxAdRevenueListener
 *  com.applovin.mediation.MaxAdViewAdListener
 *  com.applovin.mediation.MaxDebuggerAdUnitDetailActivity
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
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 */
package com.applovin.impl.mediation.debugger.ui.a;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.graphics.drawable.shapes.Shape;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.amazon.device.ads.AdError;
import com.amazon.device.ads.DTBAdResponse;
import com.applovin.impl.mediation.debugger.a.a;
import com.applovin.impl.mediation.debugger.ui.a.a$$ExternalSyntheticLambda0;
import com.applovin.impl.mediation.debugger.ui.a.a$$ExternalSyntheticLambda1;
import com.applovin.impl.mediation.debugger.ui.a.a$$ExternalSyntheticLambda2;
import com.applovin.impl.mediation.debugger.ui.a.a$$ExternalSyntheticLambda3;
import com.applovin.impl.mediation.debugger.ui.a.b;
import com.applovin.impl.mediation.debugger.ui.a.e;
import com.applovin.impl.mediation.debugger.ui.d.c;
import com.applovin.impl.mediation.debugger.ui.d.d;
import com.applovin.impl.mediation.debugger.ui.testmode.AdControlButton;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.b;
import com.applovin.impl.sdk.utils.w;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxDebuggerAdUnitDetailActivity;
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
import java.util.List;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class a
extends com.applovin.impl.mediation.debugger.ui.a
implements a.a,
AdControlButton.a,
MaxAdRevenueListener,
MaxAdViewAdListener,
MaxRewardedAdListener {
    private o a;
    private com.applovin.impl.mediation.debugger.b.a.a b;
    private com.applovin.impl.mediation.debugger.b.a.e c;
    private b d;
    private MaxAdView e;
    private MaxInterstitialAd f;
    private MaxAppOpenAd g;
    private MaxRewardedInterstitialAd h;
    private MaxRewardedAd i;
    private MaxNativeAdView j;
    private MaxNativeAdLoader k;
    private MaxAd l;
    private e m;
    private String n;
    private ListView o;
    private View p;
    private AdControlButton q;
    private TextView r;
    private com.applovin.impl.mediation.debugger.a.a s;

    public static /* synthetic */ void $r8$lambda$Mg3CWqrukHCc6IVEY6sBx0yyDg4(a a2, ViewGroup viewGroup, DialogInterface dialogInterface) {
        a2.a(viewGroup, dialogInterface);
    }

    public static /* synthetic */ void $r8$lambda$d_EjkP5H9wKfmY6B9c-OWmO5m10(a a2, o o2, com.applovin.impl.mediation.debugger.b.a.a a3, com.applovin.impl.mediation.debugger.b.a.b b2, com.applovin.impl.mediation.debugger.ui.d.a a4, c c2) {
        a2.a(o2, a3, b2, a4, c2);
    }

    public static /* synthetic */ void $r8$lambda$ewcnD0vG421ze4R9QYvRh40JwF4(c c2, com.applovin.impl.mediation.debugger.b.a.a a2, com.applovin.impl.mediation.debugger.b.a.b b2, o o2, MaxDebuggerAdUnitDetailActivity maxDebuggerAdUnitDetailActivity) {
        maxDebuggerAdUnitDetailActivity.initialize(a2, b2, ((b.b)((Object)c2)).i_(), o2);
    }

    public static /* synthetic */ void $r8$lambda$wUS-FpM04sUKdPzYX8UAQvyq-GE(a a2, DialogInterface dialogInterface) {
        a2.a(dialogInterface);
    }

    private void a() {
        String string2 = this.b.a();
        if (this.b.d().isAdViewAd()) {
            MaxAdView maxAdView;
            this.e = maxAdView = new MaxAdView(string2, this.b.d(), this.a.aA(), (Context)this);
            maxAdView.setExtraParameter("adaptive_banner", "false");
            this.e.setListener((MaxAdViewAdListener)this);
            return;
        }
        if (MaxAdFormat.INTERSTITIAL == this.b.d()) {
            MaxInterstitialAd maxInterstitialAd;
            this.f = maxInterstitialAd = new MaxInterstitialAd(string2, this.a.aA(), (Activity)this);
            maxInterstitialAd.setListener((MaxAdListener)this);
            return;
        }
        if (MaxAdFormat.APP_OPEN == this.b.d()) {
            MaxAppOpenAd maxAppOpenAd;
            this.g = maxAppOpenAd = new MaxAppOpenAd(string2, this.a.aA());
            maxAppOpenAd.setListener((MaxAdListener)this);
            return;
        }
        if (MaxAdFormat.REWARDED_INTERSTITIAL == this.b.d()) {
            MaxRewardedInterstitialAd maxRewardedInterstitialAd;
            this.h = maxRewardedInterstitialAd = new MaxRewardedInterstitialAd(string2, this.a.aA(), this);
            maxRewardedInterstitialAd.setListener(this);
            return;
        }
        if (MaxAdFormat.REWARDED == this.b.d()) {
            MaxRewardedAd maxRewardedAd;
            this.i = maxRewardedAd = MaxRewardedAd.getInstance((String)string2, (AppLovinSdk)this.a.aA(), (Activity)this);
            maxRewardedAd.setListener((MaxRewardedAdListener)this);
            return;
        }
        if (MaxAdFormat.NATIVE == this.b.d()) {
            MaxNativeAdLoader maxNativeAdLoader;
            this.k = maxNativeAdLoader = new MaxNativeAdLoader(string2, this.a.aA(), (Context)this);
            maxNativeAdLoader.setNativeAdListener(new MaxNativeAdListener(){

                public void onNativeAdClicked(MaxAd maxAd) {
                    a.this.onAdClicked(maxAd);
                }

                public void onNativeAdLoadFailed(String string2, MaxError maxError) {
                    a.this.onAdLoadFailed(string2, maxError);
                }

                public void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
                    if (a.this.l != null) {
                        a.this.k.destroy(a.this.l);
                    }
                    a.this.l = maxAd;
                    if (maxNativeAdView != null) {
                        a.this.j = maxNativeAdView;
                    } else {
                        a a2 = a.this;
                        a.this.a;
                        a2.j = new MaxNativeAdView("medium_template_1", o.au());
                        a.this.k.render(a.this.j, maxAd);
                    }
                    a.this.onAdLoaded(maxAd);
                }
            });
            this.k.setRevenueListener((MaxAdRevenueListener)this);
        }
    }

    private /* synthetic */ void a(DialogInterface dialogInterface) {
        this.e.startAutoRefresh();
    }

    private /* synthetic */ void a(ViewGroup viewGroup, DialogInterface dialogInterface) {
        if (viewGroup instanceof MaxAdView) {
            ((MaxAdView)viewGroup).stopAutoRefresh();
        }
        this.m = null;
    }

    private void a(ViewGroup viewGroup, AppLovinSdkUtils.Size size, DialogInterface.OnShowListener onShowListener) {
        e e2;
        if (this.m != null) {
            return;
        }
        this.m = e2 = new e(viewGroup, size, this);
        e2.setOnShowListener(onShowListener);
        this.m.setOnDismissListener((DialogInterface.OnDismissListener)new a$$ExternalSyntheticLambda0(this, viewGroup));
        this.m.show();
    }

    private /* synthetic */ void a(o o2, com.applovin.impl.mediation.debugger.b.a.a a2, com.applovin.impl.mediation.debugger.b.a.b b2, com.applovin.impl.mediation.debugger.ui.d.a a3, c c2) {
        if (c2 instanceof b.b) {
            com.applovin.impl.sdk.utils.b.a((Context)this, MaxDebuggerAdUnitDetailActivity.class, (com.applovin.impl.sdk.a)o2.E(), (b.a)new a$$ExternalSyntheticLambda3(c2, a2, b2, o2));
        }
    }

    private void a(MaxAdFormat maxAdFormat) {
        if (this.c != null) {
            this.a.as().a(this.c.a().a());
        }
        if (maxAdFormat.isAdViewAd()) {
            this.e.setPlacement("[Mediation Debugger Live Ad]");
            this.e.loadAd();
            return;
        }
        if (MaxAdFormat.INTERSTITIAL == this.b.d()) {
            this.f.loadAd();
            return;
        }
        if (MaxAdFormat.APP_OPEN == this.b.d()) {
            this.g.loadAd();
            return;
        }
        if (MaxAdFormat.REWARDED_INTERSTITIAL == this.b.d()) {
            this.h.loadAd();
            return;
        }
        if (MaxAdFormat.REWARDED == this.b.d()) {
            this.i.loadAd();
            return;
        }
        if (MaxAdFormat.NATIVE == this.b.d()) {
            this.k.setPlacement("[Mediation Debugger Live Ad]");
            this.k.loadAd();
            return;
        }
        w.a((String)"Live ads currently unavailable for ad format", (Context)this);
    }

    private String b() {
        if (this.a.as().a()) {
            return "Not supported while Test Mode is enabled";
        }
        if (this.d.b() != this.b.e()) {
            return "This waterfall is not targeted for the current device";
        }
        return "Tap to load an ad";
    }

    private void b(MaxAdFormat maxAdFormat) {
        if (maxAdFormat.isAdViewAd()) {
            this.a((ViewGroup)this.e, maxAdFormat.getSize(), new a$$ExternalSyntheticLambda1(this));
            return;
        }
        if (MaxAdFormat.INTERSTITIAL == this.b.d()) {
            this.f.showAd("[Mediation Debugger Live Ad]");
            return;
        }
        if (MaxAdFormat.APP_OPEN == this.b.d()) {
            this.g.showAd("[Mediation Debugger Live Ad]");
            return;
        }
        if (MaxAdFormat.REWARDED_INTERSTITIAL == this.b.d()) {
            this.h.showAd("[Mediation Debugger Live Ad]");
            return;
        }
        if (MaxAdFormat.REWARDED == this.b.d()) {
            this.i.showAd("[Mediation Debugger Live Ad]");
            return;
        }
        if (MaxAdFormat.NATIVE == this.b.d()) {
            this.a((ViewGroup)this.j, MaxAdFormat.MREC.getSize(), null);
        }
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.applovin", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    protected o getSdk() {
        return this.a;
    }

    public void initialize(com.applovin.impl.mediation.debugger.b.a.a a2, com.applovin.impl.mediation.debugger.b.a.b b2, com.applovin.impl.mediation.debugger.b.a.e e2, o o2) {
        b b3;
        List list;
        this.a = o2;
        this.b = a2;
        this.c = e2;
        this.n = o2.as().c();
        this.d = b3 = new b(a2, b2, e2, (Context)this);
        b3.a(new a$$ExternalSyntheticLambda2(this, o2, a2, b2));
        this.a();
        if (a2.e().f() && (e2 == null || e2.a().c().A()) && (list = o2.ap().a(a2.a())) != null && !list.isEmpty()) {
            this.s = new com.applovin.impl.mediation.debugger.a.a(list, a2.d(), (a.a)this);
        }
    }

    public void onAdClicked(MaxAd maxAd) {
        w.a((String)"onAdClicked", (MaxAd)maxAd, (Context)this);
    }

    public void onAdCollapsed(MaxAd maxAd) {
        w.a((String)"onAdCollapsed", (MaxAd)maxAd, (Context)this);
    }

    public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
        this.q.setControlState(AdControlButton.b.a);
        this.r.setText((CharSequence)"");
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
        if (maxAdFormat.isAdViewAd()) {
            this.e.setLocalExtraParameter("amazon_ad_error", (Object)adError);
        } else if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
            this.f.setLocalExtraParameter("amazon_ad_error", (Object)adError);
        } else if (MaxAdFormat.APP_OPEN == maxAdFormat) {
            this.g.setLocalExtraParameter("amazon_ad_error", (Object)adError);
        } else if (MaxAdFormat.REWARDED_INTERSTITIAL == maxAdFormat) {
            this.h.setLocalExtraParameter("amazon_ad_error", (Object)adError);
        } else if (MaxAdFormat.REWARDED == maxAdFormat) {
            this.i.setLocalExtraParameter("amazon_ad_error", (Object)adError);
        } else if (MaxAdFormat.NATIVE == maxAdFormat) {
            this.k.setLocalExtraParameter("amazon_ad_error", (Object)adError);
        }
        this.a(maxAdFormat);
    }

    public void onAdLoadFailed(String string2, MaxError maxError) {
        this.q.setControlState(AdControlButton.b.a);
        this.r.setText((CharSequence)"");
        if (204 == maxError.getCode()) {
            w.a((String)"No Fill", (String)"No fills often happen in live environments. Please make sure to use the Mediation Debugger test mode before you go live.", (Context)this);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Failed to load with error code: ");
        stringBuilder.append(maxError.getCode());
        w.a((String)"", (String)stringBuilder.toString(), (Context)this);
    }

    public void onAdLoaded(MaxAd maxAd) {
        TextView textView = this.r;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(maxAd.getNetworkName());
        stringBuilder.append(" ad loaded");
        textView.setText((CharSequence)stringBuilder.toString());
        this.q.setControlState(AdControlButton.b.c);
        if (maxAd.getFormat().isAdViewAd()) {
            this.a((ViewGroup)this.e, maxAd.getFormat().getSize(), null);
            return;
        }
        if (MaxAdFormat.NATIVE == this.b.d()) {
            this.a((ViewGroup)this.j, MaxAdFormat.MREC.getSize(), null);
        }
    }

    @Override
    public void onAdResponseLoaded(DTBAdResponse dTBAdResponse, MaxAdFormat maxAdFormat) {
        if (maxAdFormat.isAdViewAd()) {
            this.e.setLocalExtraParameter("amazon_ad_response", (Object)dTBAdResponse);
        } else if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
            this.f.setLocalExtraParameter("amazon_ad_response", (Object)dTBAdResponse);
        } else if (MaxAdFormat.APP_OPEN == maxAdFormat) {
            this.g.setLocalExtraParameter("amazon_ad_response", (Object)dTBAdResponse);
        } else if (MaxAdFormat.REWARDED_INTERSTITIAL == maxAdFormat) {
            this.h.setLocalExtraParameter("amazon_ad_response", (Object)dTBAdResponse);
        } else if (MaxAdFormat.REWARDED == maxAdFormat) {
            this.i.setLocalExtraParameter("amazon_ad_response", (Object)dTBAdResponse);
        } else if (MaxAdFormat.NATIVE == maxAdFormat) {
            this.k.setLocalExtraParameter("amazon_ad_response", (Object)dTBAdResponse);
        }
        this.a(maxAdFormat);
    }

    public void onAdRevenuePaid(MaxAd maxAd) {
        w.a((String)"onAdRevenuePaid", (MaxAd)maxAd, (Context)this);
    }

    public void onClick(AdControlButton adControlButton) {
        if (this.a.as().a()) {
            w.a((String)"Not Supported", (String)"Ad loads are not supported while Test Mode is enabled. Please restart the app.", (Context)this);
            return;
        }
        if (this.d.b() != this.b.e()) {
            w.a((String)"Not Supported", (String)"You cannot load an ad from this waterfall because it does not target the current device. To load an ad, please select the targeted waterfall.", (Context)this);
            return;
        }
        MaxAdFormat maxAdFormat = this.b.d();
        if (AdControlButton.b.a == adControlButton.getControlState()) {
            adControlButton.setControlState(AdControlButton.b.b);
            com.applovin.impl.mediation.debugger.a.a a2 = this.s;
            if (a2 != null) {
                a2.a();
                return;
            }
            this.a(maxAdFormat);
            return;
        }
        if (AdControlButton.b.c == adControlButton.getControlState()) {
            if (!maxAdFormat.isAdViewAd() && maxAdFormat != MaxAdFormat.NATIVE) {
                adControlButton.setControlState(AdControlButton.b.a);
            }
            this.b(maxAdFormat);
        }
    }

    @Override
    protected void onCreate(Bundle bundle) {
        Logger.d((String)"AppLovin|SafeDK: Execution> Lcom/applovin/impl/mediation/debugger/ui/a/a;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_a_onCreate_b50324d236e09944ba981970e051da9f(bundle);
    }

    @Override
    protected void onDestroy() {
        MaxAd maxAd;
        MaxAdView maxAdView;
        MaxRewardedAd maxRewardedAd;
        MaxNativeAdLoader maxNativeAdLoader;
        MaxAppOpenAd maxAppOpenAd;
        MaxRewardedInterstitialAd maxRewardedInterstitialAd;
        MaxInterstitialAd maxInterstitialAd;
        super.onDestroy();
        if (this.c != null) {
            this.a.as().a(this.n);
        }
        if ((maxAdView = this.e) != null) {
            maxAdView.destroy();
        }
        if ((maxInterstitialAd = this.f) != null) {
            maxInterstitialAd.destroy();
        }
        if ((maxAppOpenAd = this.g) != null) {
            maxAppOpenAd.destroy();
        }
        if ((maxRewardedInterstitialAd = this.h) != null) {
            maxRewardedInterstitialAd.destroy();
        }
        if ((maxRewardedAd = this.i) != null) {
            maxRewardedAd.destroy();
        }
        if ((maxNativeAdLoader = this.k) != null && (maxAd = this.l) != null) {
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

    protected void safedk_a_onCreate_b50324d236e09944ba981970e051da9f(Bundle bundle) {
        super.onCreate(bundle);
        this.setContentView(R.layout.mediation_debugger_ad_unit_detail_activity);
        this.setTitle((CharSequence)this.d.a());
        this.o = (ListView)this.findViewById(R.id.listView);
        this.p = this.findViewById(R.id.ad_presenter_view);
        this.q = (AdControlButton)this.findViewById(R.id.ad_control_button);
        this.r = (TextView)this.findViewById(R.id.status_textview);
        this.o.setAdapter((ListAdapter)this.d);
        this.r.setText((CharSequence)this.b());
        this.r.setTypeface(Typeface.DEFAULT_BOLD);
        this.q.setOnClickListener((AdControlButton.a)this);
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setPadding(0, 10, 0, 0);
        shapeDrawable.getPaint().setColor(-1);
        shapeDrawable.getPaint().setShadowLayer((float)10, 0.0f, (float)-10, 855638016);
        shapeDrawable.setShape((Shape)new RectShape());
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable});
        layerDrawable.setLayerInset(0, 0, 10, 0, 0);
        this.p.setBackground((Drawable)layerDrawable);
    }

}

