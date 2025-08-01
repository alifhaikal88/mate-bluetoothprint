/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.webkit.JavascriptInterface
 *  com.ironsource.mediationsdk.IronSource
 *  com.ironsource.mediationsdk.IronSource$AD_UNIT
 *  com.ironsource.mediationsdk.testSuite.a
 *  com.ironsource.mediationsdk.testSuite.c
 *  com.ironsource.mediationsdk.testSuite.c.a
 *  com.ironsource.mediationsdk.testSuite.c.b
 *  com.ironsource.mediationsdk.testSuite.d
 *  com.ironsource.mediationsdk.testSuite.d.a
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.ref.WeakReference
 *  java.util.List
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.ironsource.mediationsdk.testSuite.e;

import android.app.Activity;
import android.webkit.JavascriptInterface;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.testSuite.c;
import com.ironsource.mediationsdk.testSuite.c.b;
import com.ironsource.mediationsdk.testSuite.d;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\b\u0010\u0010\u001a\u00020\rH\u0007J\b\u0010\u0011\u001a\u00020\rH\u0007J\b\u0010\u0012\u001a\u00020\rH\u0007J\b\u0010\u0013\u001a\u00020\rH\u0007J8\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007J \u0010\u001e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0007J \u0010\u001f\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0007J(\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020#2\u000e\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010%H\u0002J\b\u0010&\u001a\u00020\rH\u0007J\b\u0010'\u001a\u00020\rH\u0007J\b\u0010(\u001a\u00020\rH\u0007R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006)"}, d2={"Lcom/ironsource/mediationsdk/testSuite/webView/TestSuiteJavaScriptBridge;", "", "adsManager", "Lcom/ironsource/mediationsdk/testSuite/TestSuiteAdsManager;", "uiLifeCycleListener", "Lcom/ironsource/mediationsdk/testSuite/listeners/ITestSuiteUILifeCycleListener;", "javaScriptEvaluator", "Lcom/ironsource/mediationsdk/testSuite/listeners/TestSuiteJavaScriptEvaluatorListener;", "(Lcom/ironsource/mediationsdk/testSuite/TestSuiteAdsManager;Lcom/ironsource/mediationsdk/testSuite/listeners/ITestSuiteUILifeCycleListener;Lcom/ironsource/mediationsdk/testSuite/listeners/TestSuiteJavaScriptEvaluatorListener;)V", "mAdsManager", "mJavaScriptEvaluator", "mUILifeCycleListener", "addBannerAdToScreen", "", "marginPercentageFromTop", "", "closeTestSuite", "destroyBannerAd", "isInterstitialReady", "isRewardedVideoReady", "loadBannerAd", "adNetwork", "", "isBidding", "", "isTest", "description", "width", "", "height", "loadInterstitialAd", "loadRewardedVideoAd", "onAdCallbackReceived", "callbackName", "adUnit", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "args", "", "onDataLoaded", "showInterstitialAd", "showRewardedVideoAd", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class a {
    private final com.ironsource.mediationsdk.testSuite.a a;
    private final b b;
    private final com.ironsource.mediationsdk.testSuite.c.a c;

    public a(com.ironsource.mediationsdk.testSuite.a a2, com.ironsource.mediationsdk.testSuite.c.a a3, b b2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"adsManager");
        Intrinsics.checkNotNullParameter((Object)a3, (String)"uiLifeCycleListener");
        Intrinsics.checkNotNullParameter((Object)b2, (String)"javaScriptEvaluator");
        this.a = a2;
        this.b = b2;
        this.c = a3;
    }

    private final void a(String string2, IronSource.AD_UNIT aD_UNIT, List<? extends Object> list) {
        this.b.a(string2, aD_UNIT, list);
    }

    @JavascriptInterface
    public final void addBannerAdToScreen(double d2) {
        this.a.a(d2);
    }

    @JavascriptInterface
    public final void closeTestSuite() {
        this.destroyBannerAd();
        this.c.onClosed();
    }

    @JavascriptInterface
    public final void destroyBannerAd() {
        this.a.a();
    }

    @JavascriptInterface
    public final void isInterstitialReady() {
        boolean bl = d.g();
        IronSource.AD_UNIT aD_UNIT = IronSource.AD_UNIT.INTERSTITIAL;
        Object[] arrobject = new Object[]{bl};
        this.a("isInterstitialReady", aD_UNIT, (List<? extends Object>)com.ironsource.mediationsdk.testSuite.d.a.a((Object[])arrobject));
    }

    @JavascriptInterface
    public final void isRewardedVideoReady() {
        boolean bl = d.i();
        IronSource.AD_UNIT aD_UNIT = IronSource.AD_UNIT.REWARDED_VIDEO;
        Object[] arrobject = new Object[]{bl};
        this.a("isRewardedVideoReady", aD_UNIT, (List<? extends Object>)com.ironsource.mediationsdk.testSuite.d.a.a((Object[])arrobject));
    }

    @JavascriptInterface
    public final void loadBannerAd(String string2, boolean bl, boolean bl2, String string3, int n2, int n3) {
        Intrinsics.checkNotNullParameter((Object)string2, (String)"adNetwork");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"description");
        c c2 = new c(string2, bl, Boolean.valueOf((boolean)bl2));
        this.a.a(c2, string3, n2, n3);
    }

    @JavascriptInterface
    public final void loadInterstitialAd(String string2, boolean bl, boolean bl2) {
        Intrinsics.checkNotNullParameter((Object)string2, (String)"adNetwork");
        c c2 = new c(string2, bl, Boolean.valueOf((boolean)bl2));
        Intrinsics.checkNotNullParameter((Object)c2, (String)"loadAdConfig");
        d.a((IronSource.AD_UNIT)IronSource.AD_UNIT.INTERSTITIAL, (c)c2);
        d.f();
    }

    @JavascriptInterface
    public final void loadRewardedVideoAd(String string2, boolean bl, boolean bl2) {
        Intrinsics.checkNotNullParameter((Object)string2, (String)"adNetwork");
        c c2 = new c(string2, bl, Boolean.valueOf((boolean)bl2));
        Intrinsics.checkNotNullParameter((Object)c2, (String)"loadAdConfig");
        d.a((IronSource.AD_UNIT)IronSource.AD_UNIT.REWARDED_VIDEO, (c)c2);
        d.h();
    }

    @JavascriptInterface
    public final void onDataLoaded() {
        this.c.onUIReady();
    }

    @JavascriptInterface
    public final void showInterstitialAd() {
        com.ironsource.mediationsdk.testSuite.a a2 = this.a;
        d.a((Activity)((Activity)a2.a.get()));
    }

    @JavascriptInterface
    public final void showRewardedVideoAd() {
        com.ironsource.mediationsdk.testSuite.a a2 = this.a;
        d.b((Activity)((Activity)a2.a.get()));
    }
}

