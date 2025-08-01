/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.os.Bundle
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.SystemClock
 *  android.view.View
 *  android.view.ViewGroup
 *  androidx.lifecycle.Lifecycle
 *  com.applovin.impl.mediation.MediationServiceImpl
 *  com.applovin.impl.mediation.MediationServiceImpl$a
 *  com.applovin.impl.mediation.a.a
 *  com.applovin.impl.mediation.a.c
 *  com.applovin.impl.mediation.a.f
 *  com.applovin.impl.mediation.a.h
 *  com.applovin.impl.mediation.e
 *  com.applovin.impl.mediation.f
 *  com.applovin.impl.mediation.h
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.e.ac
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.o
 *  com.applovin.mediation.MaxAd
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.MaxAdListener
 *  com.applovin.mediation.MaxError
 *  com.applovin.mediation.adapter.MaxAdapter
 *  com.applovin.mediation.adapter.MaxAdapter$InitializationStatus
 *  com.applovin.mediation.adapter.MaxAdapter$OnCompletionListener
 *  com.applovin.mediation.adapter.MaxAppOpenAdapter
 *  com.applovin.mediation.adapter.MaxInterstitialAdViewAdapter
 *  com.applovin.mediation.adapter.MaxInterstitialAdapter
 *  com.applovin.mediation.adapter.MaxRewardedAdViewAdapter
 *  com.applovin.mediation.adapter.MaxRewardedAdapter
 *  com.applovin.mediation.adapter.MaxRewardedInterstitialAdapter
 *  com.applovin.mediation.adapter.listeners.MaxAdapterListener
 *  com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
 *  com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
 *  com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
 *  com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
 *  com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
 *  com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener
 *  com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
 *  com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters
 *  com.applovin.mediation.hybridAds.d
 *  com.applovin.mediation.nativeAds.MaxNativeAd
 *  com.applovin.mediation.nativeAds.MaxNativeAdView
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.impl.mediation;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.f;
import com.applovin.impl.mediation.h;
import com.applovin.impl.sdk.e.ac;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.l;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.adapter.MaxAdViewAdapter;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.MaxAppOpenAdapter;
import com.applovin.mediation.adapter.MaxInterstitialAdViewAdapter;
import com.applovin.mediation.adapter.MaxInterstitialAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdViewAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdapter;
import com.applovin.mediation.adapter.MaxRewardedInterstitialAdapter;
import com.applovin.mediation.adapter.MaxSignalProvider;
import com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import com.applovin.mediation.adapters.MediationAdapterBase;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.concurrent.atomic.AtomicBoolean;

public class g {
    private final Handler a = new Handler(Looper.getMainLooper());
    private final o b;
    private final y c;
    private final String d;
    private final com.applovin.impl.mediation.a.f e;
    private final String f;
    private MaxAdapter g;
    private String h;
    private com.applovin.impl.mediation.a.a i;
    private View j;
    private MaxNativeAd k;
    private MaxNativeAdView l;
    private final a m = new a();
    private MaxAdapterResponseParameters n;
    private final AtomicBoolean o = new AtomicBoolean(true);
    private final AtomicBoolean p = new AtomicBoolean(false);
    private final AtomicBoolean q = new AtomicBoolean(false);
    private final boolean r;

    g(com.applovin.impl.mediation.a.f f2, MaxAdapter maxAdapter, boolean bl, o o2) {
        if (f2 != null) {
            if (maxAdapter != null) {
                if (o2 != null) {
                    this.d = f2.ac();
                    this.g = maxAdapter;
                    this.b = o2;
                    this.c = o2.F();
                    this.e = f2;
                    this.f = maxAdapter.getClass().getSimpleName();
                    this.r = bl;
                    return;
                }
                throw new IllegalArgumentException("No sdk specified");
            }
            throw new IllegalArgumentException("No adapter specified");
        }
        throw new IllegalArgumentException("No adapter name specified");
    }

    private void a(final Runnable runnable, com.applovin.impl.mediation.a.a a2) {
        this.a("show_ad", a2.getFormat(), new Runnable(){

            public void run() {
                try {
                    runnable.run();
                    return;
                }
                catch (Throwable throwable) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Failed to start displaying ad for ");
                    stringBuilder.append(g.this.d);
                    stringBuilder.append(" due to: ");
                    stringBuilder.append((Object)throwable);
                    String string2 = stringBuilder.toString();
                    y.j("MediationAdapterWrapper", string2);
                    MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-1, string2);
                    g.this.m.a("show_ad", maxErrorImpl, null);
                    s s2 = g.this.b.ag();
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("show_ad:");
                    stringBuilder2.append(g.this.e.ab());
                    s2.a("MediationAdapterWrapper", stringBuilder2.toString(), throwable);
                    g.this.a("show_ad");
                    g.this.b.ak().a(g.this.e.ab(), "show_ad", g.this.i);
                    return;
                }
            }
        });
    }

    private void a(String string2) {
        if (y.a()) {
            y y2 = this.c;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Marking ");
            stringBuilder.append(this.f);
            stringBuilder.append(" as disabled due to: ");
            stringBuilder.append(string2);
            y2.c("MediationAdapterWrapper", stringBuilder.toString());
        }
        this.o.set(false);
    }

    private void a(String string2, c c2) {
        if (c2.c.compareAndSet(false, true) && c2.b != null) {
            c2.b.onSignalCollected(string2);
        }
    }

    private void a(final String string2, MaxAdFormat maxAdFormat, final Runnable runnable) {
        Runnable runnable2 = new Runnable(){

            public void run() {
                block4 : {
                    try {
                        g.this.c;
                        if (y.a()) {
                            y y2 = g.this.c;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append(g.this.f);
                            stringBuilder.append(": running ");
                            stringBuilder.append(string2);
                            stringBuilder.append("...");
                            y2.b("MediationAdapterWrapper", stringBuilder.toString());
                        }
                        runnable.run();
                        g.this.c;
                        if (y.a()) {
                            y y3 = g.this.c;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append(g.this.f);
                            stringBuilder.append(": finished ");
                            stringBuilder.append(string2);
                            stringBuilder.append("");
                            y3.b("MediationAdapterWrapper", stringBuilder.toString());
                            return;
                        }
                    }
                    catch (Throwable throwable) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Failed operation ");
                        stringBuilder.append(string2);
                        stringBuilder.append(" for ");
                        stringBuilder.append(g.this.d);
                        y.c("MediationAdapterWrapper", stringBuilder.toString(), throwable);
                        g g2 = g.this;
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("fail_");
                        stringBuilder2.append(string2);
                        g2.a(stringBuilder2.toString());
                        if (string2.equals((Object)"destroy")) break block4;
                        g.this.b.ak().a(g.this.e.ab(), string2, g.this.i);
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append("outer:");
                        stringBuilder3.append(string2);
                        stringBuilder3.append(":");
                        stringBuilder3.append(g.this.e.ab());
                        String string22 = stringBuilder3.toString();
                        g.this.b.ag().a("MediationAdapterWrapper", string22, throwable);
                    }
                }
            }
        };
        if (this.a(string2, maxAdFormat)) {
            this.a.post(runnable2);
            return;
        }
        runnable2.run();
    }

    private void a(String string2, Runnable runnable) {
        this.a(string2, null, runnable);
    }

    private boolean a(String string2, MaxAdFormat maxAdFormat) {
        Boolean bl;
        MaxAdapter maxAdapter = this.g;
        if (maxAdapter == null) {
            return this.e.aj();
        }
        if ("initialize".equals((Object)string2)) {
            Boolean bl2 = maxAdapter.shouldInitializeOnUiThread();
            if (bl2 != null) {
                return bl2;
            }
        } else if ("collect_signal".equals((Object)string2)) {
            Boolean bl3 = maxAdapter.shouldCollectSignalsOnUiThread();
            if (bl3 != null) {
                return bl3;
            }
        } else if ("load_ad".equals((Object)string2) && maxAdFormat != null) {
            Boolean bl4 = maxAdapter.shouldLoadAdsOnUiThread(maxAdFormat);
            if (bl4 != null) {
                return bl4;
            }
        } else if ("show_ad".equals((Object)string2) && maxAdFormat != null && (bl = maxAdapter.shouldShowAdsOnUiThread(maxAdFormat)) != null) {
            return bl;
        }
        return this.e.aj();
    }

    private void b(String string2, c c2) {
        if (c2.c.compareAndSet(false, true) && c2.b != null) {
            c2.b.onSignalCollectionFailed(string2);
        }
    }

    private boolean b(com.applovin.impl.mediation.a.a a2, Activity activity) {
        if (a2 != null) {
            if (a2.m() == null) {
                y.j("MediationAdapterWrapper", "Adapter has been garbage collected");
                MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-1, "Adapter has been garbage collected");
                this.m.a("ad_show", maxErrorImpl, null);
                return false;
            }
            if (a2.m() == this) {
                if (activity == null && MaxAdFormat.APP_OPEN != a2.getFormat()) {
                    throw new IllegalArgumentException("No activity specified");
                }
                if (!this.o.get()) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Mediation adapter '");
                    stringBuilder.append(this.f);
                    stringBuilder.append("' is disabled. Showing ads with this adapter is disabled.");
                    String string2 = stringBuilder.toString();
                    y.j("MediationAdapterWrapper", string2);
                    MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-1, string2);
                    this.m.a("ad_show", maxErrorImpl, null);
                    return false;
                }
                if (this.g()) {
                    return true;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Mediation adapter '");
                stringBuilder.append(this.f);
                stringBuilder.append("' does not have an ad loaded. Please load an ad first");
                throw new IllegalStateException(stringBuilder.toString());
            }
            throw new IllegalArgumentException("Mediated ad belongs to a different adapter");
        }
        throw new IllegalArgumentException("No mediated ad specified");
    }

    public View a() {
        return this.j;
    }

    public void a(final com.applovin.impl.mediation.a.a a2, final Activity activity) {
        block2 : {
            block8 : {
                Object object;
                block4 : {
                    block7 : {
                        block6 : {
                            block5 : {
                                block3 : {
                                    if (!this.b(a2, activity)) break block2;
                                    if (!a2.u()) break block3;
                                    object = new Runnable(){

                                        public void run() {
                                            g.this.b.an().a((com.applovin.impl.mediation.a.c)a2, activity, (MaxAdapterListener)g.this.m);
                                        }
                                    };
                                    break block4;
                                }
                                if (a2.getFormat() != MaxAdFormat.INTERSTITIAL) break block5;
                                object = new Runnable(){

                                    public void run() {
                                        ((MaxInterstitialAdapter)g.this.g).showInterstitialAd(g.this.n, activity, (MaxInterstitialAdapterListener)g.this.m);
                                    }
                                };
                                break block4;
                            }
                            if (a2.getFormat() != MaxAdFormat.APP_OPEN) break block6;
                            object = new Runnable(){

                                public void run() {
                                    ((MaxAppOpenAdapter)g.this.g).showAppOpenAd(g.this.n, activity, (MaxAppOpenAdapterListener)g.this.m);
                                }
                            };
                            break block4;
                        }
                        if (a2.getFormat() != MaxAdFormat.REWARDED) break block7;
                        object = new Runnable(){

                            public void run() {
                                ((MaxRewardedAdapter)g.this.g).showRewardedAd(g.this.n, activity, (MaxRewardedAdapterListener)g.this.m);
                            }
                        };
                        break block4;
                    }
                    if (a2.getFormat() != MaxAdFormat.REWARDED_INTERSTITIAL) break block8;
                    object = new Runnable(){

                        public void run() {
                            ((MaxRewardedInterstitialAdapter)g.this.g).showRewardedInterstitialAd(g.this.n, activity, (MaxRewardedInterstitialAdapterListener)g.this.m);
                        }
                    };
                }
                this.a((Runnable)object, a2);
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to show ");
            stringBuilder.append((Object)a2);
            stringBuilder.append(": ");
            stringBuilder.append((Object)a2.getFormat());
            stringBuilder.append(" is not a supported ad format");
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public void a(com.applovin.impl.mediation.a.a a2, final ViewGroup viewGroup, final Lifecycle lifecycle, final Activity activity) {
        block2 : {
            block5 : {
                Object object;
                block4 : {
                    block3 : {
                        if (!this.b(a2, activity)) break block2;
                        if (a2.getFormat() != MaxAdFormat.INTERSTITIAL) break block3;
                        object = new Runnable(){

                            public void run() {
                                ((MaxInterstitialAdViewAdapter)g.this.g).showInterstitialAd(g.this.n, viewGroup, lifecycle, activity, (MaxInterstitialAdapterListener)g.this.m);
                            }
                        };
                        break block4;
                    }
                    if (a2.getFormat() != MaxAdFormat.REWARDED) break block5;
                    object = new Runnable(){

                        public void run() {
                            ((MaxRewardedAdViewAdapter)g.this.g).showRewardedAd(g.this.n, viewGroup, lifecycle, activity, (MaxRewardedAdapterListener)g.this.m);
                        }
                    };
                }
                this.a((Runnable)object, a2);
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to show ");
            stringBuilder.append((Object)a2);
            stringBuilder.append(": ");
            stringBuilder.append((Object)a2.getFormat());
            stringBuilder.append(" is not a supported ad format");
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    void a(final MaxAdapterInitializationParameters maxAdapterInitializationParameters, final Activity activity, final Runnable runnable) {
        this.a("initialize", new Runnable(){

            public void run() {
                long l2 = SystemClock.elapsedRealtime();
                g.this.c;
                if (y.a()) {
                    y y2 = g.this.c;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Initializing ");
                    stringBuilder.append(g.this.f);
                    stringBuilder.append(" on thread: ");
                    stringBuilder.append((Object)Thread.currentThread());
                    stringBuilder.append(" with 'run_on_ui_thread' value: ");
                    stringBuilder.append(g.this.e.aj());
                    y2.b("MediationAdapterWrapper", stringBuilder.toString());
                }
                b b2 = new b(g.this.b, g.this.e, l2, runnable);
                g.this.g.initialize(maxAdapterInitializationParameters, activity, (MaxAdapter.OnCompletionListener)b2);
            }
        });
    }

    void a(final MaxAdapterSignalCollectionParameters maxAdapterSignalCollectionParameters, final com.applovin.impl.mediation.a.h h2, final Activity activity, MaxSignalCollectionListener maxSignalCollectionListener) {
        if (maxSignalCollectionListener != null) {
            if (!this.o.get()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Mediation adapter '");
                stringBuilder.append(this.f);
                stringBuilder.append("' is disabled. Signal collection ads with this adapter is disabled.");
                y.j("MediationAdapterWrapper", stringBuilder.toString());
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("The adapter (");
                stringBuilder2.append(this.f);
                stringBuilder2.append(") is disabled");
                maxSignalCollectionListener.onSignalCollectionFailed(stringBuilder2.toString());
                return;
            }
            final c c2 = new c(h2, maxSignalCollectionListener);
            MaxAdapter maxAdapter = this.g;
            if (maxAdapter instanceof MaxSignalProvider) {
                final MaxSignalProvider maxSignalProvider = (MaxSignalProvider)maxAdapter;
                Runnable runnable = new Runnable(){

                    public void run() {
                        try {
                            maxSignalProvider.collectSignal(maxAdapterSignalCollectionParameters, activity, new MaxSignalCollectionListener(){

                                public void onSignalCollected(String string2) {
                                    g.this.a(string2, c2);
                                }

                                public void onSignalCollectionFailed(String string2) {
                                    g.this.b(string2, c2);
                                }
                            });
                        }
                        catch (Throwable throwable) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Failed signal collection for ");
                            stringBuilder.append(g.this.d);
                            stringBuilder.append(" due to: ");
                            stringBuilder.append((Object)throwable);
                            String string2 = stringBuilder.toString();
                            y.j("MediationAdapterWrapper", string2);
                            g.this.b(string2, c2);
                            s s2 = g.this.b.ag();
                            StringBuilder stringBuilder2 = new StringBuilder();
                            stringBuilder2.append("collect_signal:");
                            stringBuilder2.append(g.this.e.ab());
                            s2.a("MediationAdapterWrapper", stringBuilder2.toString(), throwable);
                            g.this.a("collect_signal");
                            g.this.b.ak().a(g.this.e.ab(), "collect_signal", g.this.i);
                        }
                        if (!c2.c.get()) {
                            if (h2.an() == 0L) {
                                g.this.c;
                                if (y.a()) {
                                    y y2 = g.this.c;
                                    StringBuilder stringBuilder = new StringBuilder();
                                    stringBuilder.append("Failing signal collection ");
                                    stringBuilder.append((Object)h2);
                                    stringBuilder.append(" since it has 0 timeout");
                                    y2.b("MediationAdapterWrapper", stringBuilder.toString());
                                }
                                g g2 = g.this;
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("The adapter (");
                                stringBuilder.append(g.this.f);
                                stringBuilder.append(") has 0 timeout");
                                g2.b(stringBuilder.toString(), c2);
                                return;
                            }
                            if (h2.an() > 0L) {
                                g.this.c;
                                if (y.a()) {
                                    y y3 = g.this.c;
                                    StringBuilder stringBuilder = new StringBuilder();
                                    stringBuilder.append("Setting timeout ");
                                    stringBuilder.append(h2.an());
                                    stringBuilder.append("ms. for ");
                                    stringBuilder.append((Object)h2);
                                    y3.b("MediationAdapterWrapper", stringBuilder.toString());
                                }
                                long l2 = h2.an();
                                g.this.b.G().a((com.applovin.impl.sdk.e.d)new e(c2), r.b.l, l2);
                                return;
                            }
                            g.this.c;
                            if (y.a()) {
                                y y4 = g.this.c;
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("Negative timeout set for ");
                                stringBuilder.append((Object)h2);
                                stringBuilder.append(", not scheduling a timeout");
                                y4.b("MediationAdapterWrapper", stringBuilder.toString());
                            }
                        }
                    }

                };
                this.a("collect_signal", runnable);
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("The adapter (");
            stringBuilder.append(this.f);
            stringBuilder.append(") does not support signal collection");
            this.b(stringBuilder.toString(), c2);
            return;
        }
        throw new IllegalArgumentException("No callback specified");
    }

    public void a(MaxNativeAdView maxNativeAdView) {
        this.l = maxNativeAdView;
    }

    void a(String string2, com.applovin.impl.mediation.a.a a2) {
        this.h = string2;
        this.i = a2;
    }

    public void a(String string2, final MaxAdapterResponseParameters maxAdapterResponseParameters, com.applovin.impl.mediation.a.a a2, final Activity activity, MediationServiceImpl.a a3) {
        block4 : {
            block11 : {
                Object object;
                MaxAdFormat maxAdFormat;
                block6 : {
                    block10 : {
                        block9 : {
                            block8 : {
                                block7 : {
                                    block5 : {
                                        if (a2 == null) break block4;
                                        if (!this.o.get()) {
                                            StringBuilder stringBuilder = new StringBuilder();
                                            stringBuilder.append("Mediation adapter '");
                                            stringBuilder.append(this.f);
                                            stringBuilder.append("' was disabled due to earlier failures. Loading ads with this adapter is disabled.");
                                            String string3 = stringBuilder.toString();
                                            y.j("MediationAdapterWrapper", string3);
                                            a3.onAdLoadFailed(string2, (MaxError)new MaxErrorImpl(-1, string3));
                                            return;
                                        }
                                        this.n = maxAdapterResponseParameters;
                                        this.m.a(a3);
                                        maxAdFormat = a2.u() ? a2.t() : a2.getFormat();
                                        if (maxAdFormat != MaxAdFormat.INTERSTITIAL) break block5;
                                        object = new Runnable(){

                                            public void run() {
                                                ((MaxInterstitialAdapter)g.this.g).loadInterstitialAd(maxAdapterResponseParameters, activity, (MaxInterstitialAdapterListener)g.this.m);
                                            }
                                        };
                                        break block6;
                                    }
                                    if (maxAdFormat != MaxAdFormat.APP_OPEN) break block7;
                                    object = new Runnable(){

                                        public void run() {
                                            ((MaxAppOpenAdapter)g.this.g).loadAppOpenAd(maxAdapterResponseParameters, activity, (MaxAppOpenAdapterListener)g.this.m);
                                        }
                                    };
                                    break block6;
                                }
                                if (maxAdFormat != MaxAdFormat.REWARDED) break block8;
                                object = new Runnable(){

                                    public void run() {
                                        ((MaxRewardedAdapter)g.this.g).loadRewardedAd(maxAdapterResponseParameters, activity, (MaxRewardedAdapterListener)g.this.m);
                                    }
                                };
                                break block6;
                            }
                            if (maxAdFormat != MaxAdFormat.REWARDED_INTERSTITIAL) break block9;
                            object = new Runnable(){

                                public void run() {
                                    ((MaxRewardedInterstitialAdapter)g.this.g).loadRewardedInterstitialAd(maxAdapterResponseParameters, activity, (MaxRewardedInterstitialAdapterListener)g.this.m);
                                }
                            };
                            break block6;
                        }
                        if (maxAdFormat != MaxAdFormat.NATIVE) break block10;
                        object = new Runnable(){

                            public void run() {
                                ((MediationAdapterBase)g.this.g).loadNativeAd(maxAdapterResponseParameters, activity, g.this.m);
                            }
                        };
                        break block6;
                    }
                    if (!maxAdFormat.isAdViewAd()) break block11;
                    object = new Runnable(){

                        public void run() {
                            ((MaxAdViewAdapter)g.this.g).loadAdViewAd(maxAdapterResponseParameters, maxAdFormat, activity, g.this.m);
                        }
                    };
                }
                this.a("load_ad", maxAdFormat, new Runnable((Runnable)object, a2){
                    final /* synthetic */ Runnable a;
                    final /* synthetic */ com.applovin.impl.mediation.a.a b;
                    {
                        this.a = runnable;
                        this.b = a2;
                    }

                    public void run() {
                        try {
                            this.a.run();
                        }
                        catch (Throwable throwable) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Failed to start loading ad for ");
                            stringBuilder.append(g.this.d);
                            stringBuilder.append(" due to: ");
                            stringBuilder.append((Object)throwable);
                            String string2 = stringBuilder.toString();
                            y.j("MediationAdapterWrapper", string2);
                            MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-1, string2);
                            g.this.m.a("load_ad", maxErrorImpl);
                            s s2 = g.this.b.ag();
                            StringBuilder stringBuilder2 = new StringBuilder();
                            stringBuilder2.append("load_ad:");
                            stringBuilder2.append(g.this.e.ab());
                            s2.a("MediationAdapterWrapper", stringBuilder2.toString(), throwable);
                            g.this.a("load_ad");
                            g.this.b.ak().a(g.this.e.ab(), "load_ad", g.this.i);
                        }
                        if (!g.this.p.get()) {
                            long l2 = g.this.e.an();
                            if (l2 > 0L) {
                                g.this.c;
                                if (y.a()) {
                                    y y2 = g.this.c;
                                    StringBuilder stringBuilder = new StringBuilder();
                                    stringBuilder.append("Setting timeout ");
                                    stringBuilder.append(l2);
                                    stringBuilder.append("ms. for ");
                                    stringBuilder.append((Object)this.b);
                                    y2.b("MediationAdapterWrapper", stringBuilder.toString());
                                }
                                g.this.b.G().a((com.applovin.impl.sdk.e.d)new d(), r.b.l, l2);
                                return;
                            }
                            g.this.c;
                            if (y.a()) {
                                y y3 = g.this.c;
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("Negative timeout set for ");
                                stringBuilder.append((Object)this.b);
                                stringBuilder.append(", not scheduling a timeout");
                                y3.b("MediationAdapterWrapper", stringBuilder.toString());
                            }
                        }
                    }
                });
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to load ");
            stringBuilder.append((Object)a2);
            stringBuilder.append(": ");
            stringBuilder.append((Object)a2.getFormat());
            stringBuilder.append(" (");
            stringBuilder.append((Object)a2.t());
            stringBuilder.append(") is not a supported ad format");
            throw new IllegalStateException(stringBuilder.toString());
        }
        throw new IllegalArgumentException("No mediated ad specified");
    }

    public MaxNativeAd b() {
        return this.k;
    }

    public MaxNativeAdView c() {
        return this.l;
    }

    public String d() {
        return this.d;
    }

    public MediationServiceImpl.a e() {
        return this.m.b;
    }

    public boolean f() {
        return this.o.get();
    }

    public boolean g() {
        return this.p.get() && this.q.get();
    }

    public String h() {
        MaxAdapter maxAdapter = this.g;
        if (maxAdapter != null) {
            try {
                String string2 = maxAdapter.getSdkVersion();
                return string2;
            }
            catch (Throwable throwable) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to get adapter's SDK version for ");
                stringBuilder.append(this.d);
                y.c("MediationAdapterWrapper", stringBuilder.toString(), throwable);
                s s2 = this.b.ag();
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("sdk_version:");
                stringBuilder2.append(this.e.ab());
                s2.a("MediationAdapterWrapper", stringBuilder2.toString(), throwable);
                this.a("sdk_version");
                this.b.ak().a(this.e.ab(), "sdk_version", this.i);
            }
        }
        return null;
    }

    public String i() {
        MaxAdapter maxAdapter = this.g;
        if (maxAdapter != null) {
            try {
                String string2 = maxAdapter.getAdapterVersion();
                return string2;
            }
            catch (Throwable throwable) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to get adapter version for ");
                stringBuilder.append(this.d);
                y.c("MediationAdapterWrapper", stringBuilder.toString(), throwable);
                s s2 = this.b.ag();
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("adapter_version:");
                stringBuilder2.append(this.e.ab());
                s2.a("MediationAdapterWrapper", stringBuilder2.toString(), throwable);
                this.a("adapter_version");
                this.b.ak().a(this.e.ab(), "adapter_version", this.i);
            }
        }
        return null;
    }

    void j() {
        if (this.r) {
            return;
        }
        this.a("destroy", new Runnable(){

            public void run() {
                g.this.a("destroy");
                g.this.g.onDestroy();
                g.this.g = null;
                g.this.j = null;
                g.this.k = null;
                g.this.l = null;
            }
        });
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MediationAdapterWrapper{adapterTag='");
        stringBuilder.append(this.f);
        stringBuilder.append("'");
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    private class a
    implements MaxAdViewAdapterListener,
    MaxAppOpenAdapterListener,
    MaxInterstitialAdapterListener,
    MaxNativeAdAdapterListener,
    MaxRewardedAdapterListener,
    MaxRewardedInterstitialAdapterListener {
        private MediationServiceImpl.a b;

        private a() {
        }

        private void a(MediationServiceImpl.a a2) {
            if (a2 != null) {
                this.b = a2;
                return;
            }
            throw new IllegalArgumentException("No listener specified");
        }

        private void a(String string2, final Bundle bundle) {
            if (g.this.i.F().get()) {
                g.this.c;
                if (y.a()) {
                    y y2 = g.this.c;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(g.this.f);
                    stringBuilder.append(": blocking ad loaded callback for ");
                    stringBuilder.append((Object)g.this.i);
                    stringBuilder.append(" since onAdHidden() has been called");
                    y2.e("MediationAdapterWrapper", stringBuilder.toString());
                }
                g.this.b.X().b(g.this.i, string2);
                return;
            }
            g.this.q.set(true);
            this.a(string2, (MaxAdListener)this.b, new Runnable(){

                public void run() {
                    if (g.this.p.compareAndSet(false, true)) {
                        a.this.b.a((MaxAd)g.this.i, bundle);
                    }
                }
            });
        }

        private void a(final String string2, final MaxAdListener maxAdListener, final Runnable runnable) {
            g.this.a.post(new Runnable(){

                public void run() {
                    try {
                        runnable.run();
                        return;
                    }
                    catch (Throwable throwable) {
                        MaxAdListener maxAdListener2 = maxAdListener;
                        String string22 = maxAdListener2 != null ? maxAdListener2.getClass().getName() : null;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Failed to forward call (");
                        stringBuilder.append(string2);
                        stringBuilder.append(") to ");
                        stringBuilder.append(string22);
                        y.c("MediationAdapterWrapper", stringBuilder.toString(), throwable);
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(string2);
                        stringBuilder2.append(":");
                        stringBuilder2.append(g.this.e.ab());
                        String string3 = stringBuilder2.toString();
                        g.this.b.ag().a("MediationAdapterWrapper", string3, throwable);
                        return;
                    }
                }
            });
        }

        private void a(String string2, final MaxError maxError) {
            if (g.this.i.F().get()) {
                g.this.c;
                if (y.a()) {
                    y y2 = g.this.c;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(g.this.f);
                    stringBuilder.append(": blocking ad load failed callback for ");
                    stringBuilder.append((Object)g.this.i);
                    stringBuilder.append(" since onAdHidden() has been called");
                    y2.e("MediationAdapterWrapper", stringBuilder.toString());
                }
                g.this.b.X().b(g.this.i, string2);
                return;
            }
            this.a(string2, (MaxAdListener)this.b, new Runnable(){

                public void run() {
                    if (g.this.p.compareAndSet(false, true)) {
                        a.this.b.onAdLoadFailed(g.this.h, maxError);
                    }
                }
            });
        }

        private void a(String string2, final MaxError maxError, final Bundle bundle) {
            if (g.this.i.F().get()) {
                g.this.c;
                if (y.a()) {
                    y y2 = g.this.c;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(g.this.f);
                    stringBuilder.append(": blocking ad display failed callback for ");
                    stringBuilder.append((Object)g.this.i);
                    stringBuilder.append(" since onAdHidden() has been called");
                    y2.e("MediationAdapterWrapper", stringBuilder.toString());
                }
                g.this.b.X().b(g.this.i, string2);
                return;
            }
            this.a(string2, (MaxAdListener)this.b, new Runnable(){

                public void run() {
                    a.this.b.a((MaxAd)g.this.i, maxError, bundle);
                }
            });
        }

        private void b(String string2, final Bundle bundle) {
            if (g.this.i.F().get()) {
                g.this.c;
                if (y.a()) {
                    y y2 = g.this.c;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(g.this.f);
                    stringBuilder.append(": blocking ad displayed callback for ");
                    stringBuilder.append((Object)g.this.i);
                    stringBuilder.append(" since onAdHidden() has been called");
                    y2.e("MediationAdapterWrapper", stringBuilder.toString());
                }
                g.this.b.X().b(g.this.i, string2);
                return;
            }
            if (g.this.i.E().compareAndSet(false, true)) {
                this.a(string2, (MaxAdListener)this.b, new Runnable(){

                    public void run() {
                        a.this.b.b((MaxAd)g.this.i, bundle);
                    }
                });
            }
        }

        private void c(String string2, final Bundle bundle) {
            if (g.this.i.F().compareAndSet(false, true)) {
                this.a(string2, (MaxAdListener)this.b, new Runnable(){

                    public void run() {
                        a.this.b.c((MaxAd)g.this.i, bundle);
                    }
                });
            }
        }

        @Override
        public void onAdViewAdClicked() {
            this.onAdViewAdClicked(null);
        }

        @Override
        public void onAdViewAdClicked(final Bundle bundle) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": adview ad clicked with extra info: ");
                stringBuilder.append((Object)bundle);
                y2.c("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.a("onAdViewAdClicked", (MaxAdListener)this.b, new Runnable(){

                public void run() {
                    a.this.b.d((MaxAd)g.this.i, bundle);
                }
            });
        }

        @Override
        public void onAdViewAdCollapsed() {
            this.onAdViewAdCollapsed(null);
        }

        @Override
        public void onAdViewAdCollapsed(Bundle bundle) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": adview ad collapsed");
                y2.c("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.a("onAdViewAdCollapsed", (MaxAdListener)this.b, new Runnable(){

                public void run() {
                    a.this.b.onAdCollapsed((MaxAd)g.this.i);
                }
            });
        }

        @Override
        public void onAdViewAdDisplayFailed(MaxAdapterError maxAdapterError) {
            this.onAdViewAdDisplayFailed(maxAdapterError, null);
        }

        @Override
        public void onAdViewAdDisplayFailed(MaxAdapterError maxAdapterError, Bundle bundle) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": adview ad failed to display with error: ");
                stringBuilder.append((Object)maxAdapterError);
                y2.d("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.a("onAdViewAdDisplayFailed", maxAdapterError, bundle);
        }

        @Override
        public void onAdViewAdDisplayed() {
            this.onAdViewAdDisplayed(null);
        }

        @Override
        public void onAdViewAdDisplayed(Bundle bundle) {
            if (g.this.i.u()) {
                return;
            }
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": adview ad displayed with extra info: ");
                stringBuilder.append((Object)bundle);
                y2.c("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.b("onAdViewAdDisplayed", bundle);
        }

        @Override
        public void onAdViewAdExpanded() {
            this.onAdViewAdExpanded(null);
        }

        @Override
        public void onAdViewAdExpanded(final Bundle bundle) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": adview ad expanded");
                y2.c("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.a("onAdViewAdExpanded", (MaxAdListener)this.b, new Runnable(){

                public void run() {
                    a.this.b.e((MaxAd)g.this.i, bundle);
                }
            });
        }

        @Override
        public void onAdViewAdHidden() {
            this.onAdViewAdHidden(null);
        }

        @Override
        public void onAdViewAdHidden(Bundle bundle) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": adview ad hidden with extra info: ");
                stringBuilder.append((Object)bundle);
                y2.c("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.c("onAdViewAdHidden", bundle);
        }

        @Override
        public void onAdViewAdLoadFailed(MaxAdapterError maxAdapterError) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": adview ad ad failed to load with error: ");
                stringBuilder.append((Object)maxAdapterError);
                y2.d("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.a("onAdViewAdLoadFailed", maxAdapterError);
        }

        @Override
        public void onAdViewAdLoaded(View view) {
            this.onAdViewAdLoaded(view, null);
        }

        @Override
        public void onAdViewAdLoaded(View view, Bundle bundle) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": adview ad loaded with extra info: ");
                stringBuilder.append((Object)bundle);
                y2.c("MediationAdapterWrapper", stringBuilder.toString());
            }
            g.this.j = view;
            this.a("onAdViewAdLoaded", bundle);
        }

        public void onAppOpenAdClicked() {
            this.onAppOpenAdClicked(null);
        }

        public void onAppOpenAdClicked(final Bundle bundle) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": app open ad clicked with extra info: ");
                stringBuilder.append((Object)bundle);
                y2.c("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.a("onAppOpenAdClicked", (MaxAdListener)this.b, new Runnable(){

                public void run() {
                    a.this.b.d((MaxAd)g.this.i, bundle);
                }
            });
        }

        public void onAppOpenAdDisplayFailed(MaxAdapterError maxAdapterError) {
            this.onAppOpenAdDisplayFailed(maxAdapterError, null);
        }

        public void onAppOpenAdDisplayFailed(MaxAdapterError maxAdapterError, Bundle bundle) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": app open ad display failed with error: ");
                stringBuilder.append((Object)maxAdapterError);
                y2.d("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.a("onAppOpenAdDisplayFailed", maxAdapterError, bundle);
        }

        public void onAppOpenAdDisplayed() {
            this.onAppOpenAdDisplayed(null);
        }

        public void onAppOpenAdDisplayed(Bundle bundle) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": app open ad displayed with extra info: ");
                stringBuilder.append((Object)bundle);
                y2.c("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.b("onAppOpenAdDisplayed", bundle);
        }

        public void onAppOpenAdHidden() {
            this.onAppOpenAdHidden(null);
        }

        public void onAppOpenAdHidden(Bundle bundle) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": app open ad hidden with extra info: ");
                stringBuilder.append((Object)bundle);
                y2.c("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.c("onAppOpenAdHidden", bundle);
        }

        public void onAppOpenAdLoadFailed(MaxAdapterError maxAdapterError) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": app open ad failed to load with error: ");
                stringBuilder.append((Object)maxAdapterError);
                y2.d("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.a("onAppOpenAdLoadFailed", maxAdapterError);
        }

        public void onAppOpenAdLoaded() {
            this.onAppOpenAdLoaded(null);
        }

        public void onAppOpenAdLoaded(Bundle bundle) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": app open ad loaded with extra info: ");
                stringBuilder.append((Object)bundle);
                y2.c("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.a("onAppOpenAdLoaded", bundle);
        }

        public void onInterstitialAdClicked() {
            this.onInterstitialAdClicked(null);
        }

        public void onInterstitialAdClicked(final Bundle bundle) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": interstitial ad clicked with extra info: ");
                stringBuilder.append((Object)bundle);
                y2.c("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.a("onInterstitialAdClicked", (MaxAdListener)this.b, new Runnable(){

                public void run() {
                    a.this.b.d((MaxAd)g.this.i, bundle);
                }
            });
        }

        public void onInterstitialAdDisplayFailed(MaxAdapterError maxAdapterError) {
            this.onInterstitialAdDisplayFailed(maxAdapterError, null);
        }

        public void onInterstitialAdDisplayFailed(MaxAdapterError maxAdapterError, Bundle bundle) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": interstitial ad failed to display with error ");
                stringBuilder.append((Object)maxAdapterError);
                y2.d("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.a("onInterstitialAdDisplayFailed", maxAdapterError, bundle);
        }

        public void onInterstitialAdDisplayed() {
            this.onInterstitialAdDisplayed(null);
        }

        public void onInterstitialAdDisplayed(Bundle bundle) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": interstitial ad displayed with extra info: ");
                stringBuilder.append((Object)bundle);
                y2.c("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.b("onInterstitialAdDisplayed", bundle);
        }

        public void onInterstitialAdHidden() {
            this.onInterstitialAdHidden(null);
        }

        public void onInterstitialAdHidden(Bundle bundle) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": interstitial ad hidden with extra info ");
                stringBuilder.append((Object)bundle);
                y2.c("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.c("onInterstitialAdHidden", bundle);
        }

        public void onInterstitialAdLoadFailed(MaxAdapterError maxAdapterError) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": interstitial ad failed to load with error ");
                stringBuilder.append((Object)maxAdapterError);
                y2.d("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.a("onInterstitialAdLoadFailed", maxAdapterError);
        }

        public void onInterstitialAdLoaded() {
            this.onInterstitialAdLoaded(null);
        }

        public void onInterstitialAdLoaded(Bundle bundle) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": interstitial ad loaded with extra info: ");
                stringBuilder.append((Object)bundle);
                y2.c("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.a("onInterstitialAdLoaded", bundle);
        }

        public void onNativeAdClicked() {
            this.onNativeAdClicked(null);
        }

        public void onNativeAdClicked(final Bundle bundle) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": native ad clicked");
                y2.c("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.a("onNativeAdClicked", (MaxAdListener)this.b, new Runnable(){

                public void run() {
                    a.this.b.d((MaxAd)g.this.i, bundle);
                }
            });
        }

        public void onNativeAdDisplayed(Bundle bundle) {
            if (g.this.i.u()) {
                return;
            }
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": native ad displayed with extra info: ");
                stringBuilder.append((Object)bundle);
                y2.c("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.b("onNativeAdDisplayed", bundle);
        }

        public void onNativeAdLoadFailed(MaxAdapterError maxAdapterError) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": native ad ad failed to load with error: ");
                stringBuilder.append((Object)maxAdapterError);
                y2.d("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.a("onNativeAdLoadFailed", maxAdapterError);
        }

        public void onNativeAdLoaded(MaxNativeAd maxNativeAd, Bundle bundle) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": native ad loaded with extra info: ");
                stringBuilder.append((Object)bundle);
                y2.c("MediationAdapterWrapper", stringBuilder.toString());
            }
            g.this.k = maxNativeAd;
            this.a("onNativeAdLoaded", bundle);
        }

        public void onRewardedAdClicked() {
            this.onRewardedAdClicked(null);
        }

        public void onRewardedAdClicked(final Bundle bundle) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": rewarded ad clicked with extra info: ");
                stringBuilder.append((Object)bundle);
                y2.c("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.a("onRewardedAdClicked", (MaxAdListener)this.b, new Runnable(){

                public void run() {
                    a.this.b.d((MaxAd)g.this.i, bundle);
                }
            });
        }

        public void onRewardedAdDisplayFailed(MaxAdapterError maxAdapterError) {
            this.onRewardedAdDisplayFailed(maxAdapterError, null);
        }

        public void onRewardedAdDisplayFailed(MaxAdapterError maxAdapterError, Bundle bundle) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": rewarded ad display failed with error: ");
                stringBuilder.append((Object)maxAdapterError);
                y2.d("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.a("onRewardedAdDisplayFailed", maxAdapterError, bundle);
        }

        public void onRewardedAdDisplayed() {
            this.onRewardedAdDisplayed(null);
        }

        public void onRewardedAdDisplayed(Bundle bundle) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": rewarded ad displayed with extra info: ");
                stringBuilder.append((Object)bundle);
                y2.c("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.b("onRewardedAdDisplayed", bundle);
        }

        public void onRewardedAdHidden() {
            this.onRewardedAdHidden(null);
        }

        public void onRewardedAdHidden(Bundle bundle) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": rewarded ad hidden with extra info: ");
                stringBuilder.append((Object)bundle);
                y2.c("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.c("onRewardedAdHidden", bundle);
        }

        public void onRewardedAdLoadFailed(MaxAdapterError maxAdapterError) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": rewarded ad failed to load with error: ");
                stringBuilder.append((Object)maxAdapterError);
                y2.d("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.a("onRewardedAdLoadFailed", maxAdapterError);
        }

        public void onRewardedAdLoaded() {
            this.onRewardedAdLoaded(null);
        }

        public void onRewardedAdLoaded(Bundle bundle) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": rewarded ad loaded with extra info: ");
                stringBuilder.append((Object)bundle);
                y2.c("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.a("onRewardedAdLoaded", bundle);
        }

        public void onRewardedAdVideoCompleted() {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": rewarded video completed");
                y2.c("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.a("onRewardedAdVideoCompleted", (MaxAdListener)this.b, new Runnable(){

                public void run() {
                    a.this.b.onRewardedVideoCompleted((MaxAd)g.this.i);
                }
            });
        }

        public void onRewardedAdVideoStarted() {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": rewarded video started");
                y2.c("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.a("onRewardedAdVideoStarted", (MaxAdListener)this.b, new Runnable(){

                public void run() {
                    a.this.b.onRewardedVideoStarted((MaxAd)g.this.i);
                }
            });
        }

        public void onRewardedInterstitialAdClicked() {
            this.onRewardedInterstitialAdClicked(null);
        }

        public void onRewardedInterstitialAdClicked(final Bundle bundle) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": rewarded interstitial ad clicked with extra info: ");
                stringBuilder.append((Object)bundle);
                y2.c("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.a("onRewardedInterstitialAdClicked", (MaxAdListener)this.b, new Runnable(){

                public void run() {
                    a.this.b.d((MaxAd)g.this.i, bundle);
                }
            });
        }

        public void onRewardedInterstitialAdDisplayFailed(MaxAdapterError maxAdapterError) {
            this.onRewardedInterstitialAdDisplayFailed(maxAdapterError, null);
        }

        public void onRewardedInterstitialAdDisplayFailed(MaxAdapterError maxAdapterError, Bundle bundle) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": rewarded interstitial ad display failed with error: ");
                stringBuilder.append((Object)maxAdapterError);
                y2.d("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.a("onRewardedInterstitialAdDisplayFailed", maxAdapterError, bundle);
        }

        public void onRewardedInterstitialAdDisplayed() {
            this.onRewardedInterstitialAdDisplayed(null);
        }

        public void onRewardedInterstitialAdDisplayed(Bundle bundle) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": rewarded interstitial ad displayed with extra info: ");
                stringBuilder.append((Object)bundle);
                y2.c("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.b("onRewardedInterstitialAdDisplayed", bundle);
        }

        public void onRewardedInterstitialAdHidden() {
            this.onRewardedInterstitialAdHidden(null);
        }

        public void onRewardedInterstitialAdHidden(Bundle bundle) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": rewarded interstitial ad hidden with extra info: ");
                stringBuilder.append((Object)bundle);
                y2.c("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.c("onRewardedInterstitialAdHidden", bundle);
        }

        public void onRewardedInterstitialAdLoadFailed(MaxAdapterError maxAdapterError) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": rewarded ad failed to load with error: ");
                stringBuilder.append((Object)maxAdapterError);
                y2.d("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.a("onRewardedInterstitialAdLoadFailed", maxAdapterError);
        }

        public void onRewardedInterstitialAdLoaded() {
            this.onRewardedInterstitialAdLoaded(null);
        }

        public void onRewardedInterstitialAdLoaded(Bundle bundle) {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": rewarded interstitial ad loaded with extra info: ");
                stringBuilder.append((Object)bundle);
                y2.c("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.a("onRewardedInterstitialAdLoaded", bundle);
        }

        public void onRewardedInterstitialAdVideoCompleted() {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": rewarded interstitial completed");
                y2.c("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.a("onRewardedInterstitialAdVideoCompleted", (MaxAdListener)this.b, new Runnable(){

                public void run() {
                    a.this.b.onRewardedVideoCompleted((MaxAd)g.this.i);
                }
            });
        }

        public void onRewardedInterstitialAdVideoStarted() {
            g.this.c;
            if (y.a()) {
                y y2 = g.this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(g.this.f);
                stringBuilder.append(": rewarded interstitial started");
                y2.c("MediationAdapterWrapper", stringBuilder.toString());
            }
            this.a("onRewardedInterstitialAdVideoStarted", (MaxAdListener)this.b, new Runnable(){

                public void run() {
                    a.this.b.onRewardedVideoStarted((MaxAd)g.this.i);
                }
            });
        }

        public void onUserRewarded(MaxReward maxReward) {
            this.onUserRewarded(maxReward, null);
        }

        public void onUserRewarded(final MaxReward maxReward, final Bundle bundle) {
            if (!(g.this.i instanceof com.applovin.impl.mediation.a.c)) {
                return;
            }
            final com.applovin.impl.mediation.a.c c2 = (com.applovin.impl.mediation.a.c)g.this.i;
            if (c2.T().compareAndSet(false, true)) {
                g.this.c;
                if (y.a()) {
                    y y2 = g.this.c;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(g.this.f);
                    stringBuilder.append(": user was rewarded: ");
                    stringBuilder.append((Object)maxReward);
                    y2.c("MediationAdapterWrapper", stringBuilder.toString());
                }
                this.a("onUserRewarded", (MaxAdListener)this.b, new Runnable(){

                    public void run() {
                        a.this.b.a((MaxAd)c2, maxReward, bundle);
                    }
                });
            }
        }

    }

    private static class b
    implements MaxAdapter.OnCompletionListener {
        private final o a;
        private final com.applovin.impl.mediation.a.f b;
        private final long c;
        private final Runnable d;

        public b(o o2, com.applovin.impl.mediation.a.f f2, long l2, Runnable runnable) {
            this.a = o2;
            this.b = f2;
            this.c = l2;
            this.d = runnable;
        }

        public void onCompletion(final MaxAdapter.InitializationStatus initializationStatus, final String string2) {
            long l2 = this.b.ao();
            Runnable runnable = new Runnable(){

                public void run() {
                    long l2 = SystemClock.elapsedRealtime() - b.this.c;
                    b.this.a.al().a(b.this.b, l2, initializationStatus, string2);
                    if (b.this.d != null) {
                        b.this.d.run();
                    }
                }
            };
            if (((Boolean)this.a.a(com.applovin.impl.sdk.c.b.gI)).booleanValue()) {
                this.a.G().a((com.applovin.impl.sdk.e.d)new ac(this.a, "MaxAdapterInitializationCompletionHandler", runnable), r.b.c, Math.max((long)l2, (long)0L));
                return;
            }
            AppLovinSdkUtils.runOnUiThreadDelayed((Runnable)runnable, (long)l2);
        }

    }

    private static class c {
        private final com.applovin.impl.mediation.a.h a;
        private final MaxSignalCollectionListener b;
        private final AtomicBoolean c = new AtomicBoolean();

        c(com.applovin.impl.mediation.a.h h2, MaxSignalCollectionListener maxSignalCollectionListener) {
            this.a = h2;
            this.b = maxSignalCollectionListener;
        }
    }

    private class d
    extends com.applovin.impl.sdk.e.d {
        private d() {
            super("TaskTimeoutMediatedAd", g.this.b);
        }

        private void a(com.applovin.impl.mediation.a.a a2) {
            if (a2 != null) {
                this.f.ao().a(a2);
            }
        }

        public void run() {
            if (!g.this.p.get()) {
                if (g.this.i.s()) {
                    if (y.a()) {
                        y y2 = this.h;
                        String string2 = this.g;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(g.this.f);
                        stringBuilder.append(" is timing out, considering JS Tag ad loaded: ");
                        stringBuilder.append((Object)g.this.i);
                        y2.b(string2, stringBuilder.toString());
                    }
                    this.a(g.this.i);
                    return;
                }
                if (y.a()) {
                    y y3 = this.h;
                    String string3 = this.g;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(g.this.f);
                    stringBuilder.append(" is timing out ");
                    stringBuilder.append((Object)g.this.i);
                    stringBuilder.append("...");
                    y3.e(string3, stringBuilder.toString());
                }
                this.a(g.this.i);
                MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-5101, "Adapter timed out");
                g.this.m.a(this.g, maxErrorImpl);
            }
        }
    }

    private class e
    extends com.applovin.impl.sdk.e.d {
        private final c b;

        private e(c c2) {
            super("TaskTimeoutSignalCollection", g.this.b);
            this.b = c2;
        }

        public void run() {
            if (!this.b.c.get()) {
                if (y.a()) {
                    y y2 = this.h;
                    String string2 = this.g;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(g.this.f);
                    stringBuilder.append(" is timing out ");
                    stringBuilder.append((Object)this.b.a);
                    stringBuilder.append("...");
                    y2.e(string2, stringBuilder.toString());
                }
                g g2 = g.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("The adapter (");
                stringBuilder.append(g.this.f);
                stringBuilder.append(") timed out");
                g2.b(stringBuilder.toString(), this.b);
            }
        }
    }

}

