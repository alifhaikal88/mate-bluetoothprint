/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.ViewGroup
 *  androidx.lifecycle.Lifecycle
 *  com.applovin.adview.AppLovinInterstitialAd
 *  com.applovin.adview.AppLovinInterstitialAdDialog
 *  com.applovin.impl.sdk.AppLovinAdServiceImpl
 *  com.applovin.impl.sdk.b.c
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.e.y
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.AppLovinAdClickListener
 *  com.applovin.sdk.AppLovinAdDisplayListener
 *  com.applovin.sdk.AppLovinAdRewardListener
 *  com.applovin.sdk.AppLovinAdService
 *  com.applovin.sdk.AppLovinAdType
 *  com.applovin.sdk.AppLovinSdk
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.ref.SoftReference
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.Set
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.impl.sdk.b;

import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.applovin.adview.AppLovinInterstitialAd;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.ad.f;
import com.applovin.impl.sdk.ad.h;
import com.applovin.impl.sdk.b.a;
import com.applovin.impl.sdk.b.c;
import com.applovin.impl.sdk.d.g;
import com.applovin.impl.sdk.e.ad;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinAdService;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.SoftReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

public class a {
    public final Map<String, Object> a = Collections.synchronizedMap((Map)new HashMap());
    protected final o b;
    protected final AppLovinAdServiceImpl c;
    private AppLovinAd d;
    private String e;
    private SoftReference<AppLovinAdLoadListener> f;
    private final Object g = new Object();
    private volatile String h;
    private volatile boolean i = false;

    public a(String string, AppLovinSdk appLovinSdk) {
        this.b = appLovinSdk.a();
        this.c = (AppLovinAdServiceImpl)appLovinSdk.getAdService();
        this.e = string;
    }

    private String a(AppLovinAd appLovinAd, AppLovinAd appLovinAd2) {
        if (appLovinAd == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to retrieve the loaded ad: ");
            stringBuilder.append((Object)appLovinAd2);
            y.j("IncentivizedAdController", stringBuilder.toString());
            return "Unable to retrieve the loaded ad";
        }
        if (appLovinAd2.getType() != AppLovinAdType.INCENTIVIZED && appLovinAd2.getType() != AppLovinAdType.AUTO_INCENTIVIZED) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Attempting to display ad with invalid ad type: ");
            stringBuilder.append((Object)appLovinAd2.getType());
            y.j("IncentivizedAdController", stringBuilder.toString());
            return "Attempting to display ad with invalid ad type";
        }
        return null;
    }

    private void a(AppLovinAdImpl appLovinAdImpl, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        AppLovinAd appLovinAd = w.a(appLovinAdImpl, this.b);
        String string = this.a(appLovinAd, appLovinAdImpl);
        if (StringUtils.isValidString(string)) {
            this.a(appLovinAdImpl, string, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener);
            return;
        }
        AppLovinInterstitialAdDialog appLovinInterstitialAdDialog = AppLovinInterstitialAd.create((AppLovinSdk)this.b.aA(), (Context)context);
        for (String string2 : this.a.keySet()) {
            appLovinInterstitialAdDialog.setExtraInfo(string2, this.a.get((Object)string2));
        }
        h h2 = new h(appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener){
            private final AppLovinAdDisplayListener b;
            private final AppLovinAdClickListener c;
            private final AppLovinAdVideoPlaybackListener d;
            private final AppLovinAdRewardListener e;
            {
                this.b = appLovinAdDisplayListener;
                this.c = appLovinAdClickListener;
                this.d = appLovinAdVideoPlaybackListener;
                this.e = appLovinAdRewardListener;
            }

            private void a(e e2) {
                String string = a.this.d();
                if (!StringUtils.isValidString(string) || !a.this.i) {
                    String string2;
                    int n2;
                    a.this.b.F();
                    if (y.a()) {
                        y y2 = a.this.b.F();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Invalid reward state - result: ");
                        stringBuilder.append(string);
                        stringBuilder.append(" and wasFullyEngaged: ");
                        stringBuilder.append(a.this.i);
                        y2.e("IncentivizedAdController", stringBuilder.toString());
                    }
                    a.this.b.F();
                    if (y.a()) {
                        a.this.b.F().b("IncentivizedAdController", "Cancelling any incoming reward requests for this ad");
                    }
                    e2.aM();
                    if (a.this.i) {
                        a.this.b.F();
                        if (y.a()) {
                            a.this.b.F().e("IncentivizedAdController", "User close the ad after fully watching but reward validation task did not return on time");
                        }
                        n2 = -500;
                        string2 = "network_timeout";
                    } else {
                        a.this.b.F();
                        if (y.a()) {
                            a.this.b.F().e("IncentivizedAdController", "User close the ad prematurely");
                        }
                        n2 = -600;
                        string2 = "user_closed_video";
                    }
                    e2.a(c.a((String)string2));
                    a.this.b.F();
                    if (y.a()) {
                        a.this.b.F().b("IncentivizedAdController", "Notifying listener of reward validation failure");
                    }
                    com.applovin.impl.sdk.utils.o.a(this.e, (AppLovinAd)e2, n2);
                }
                a.this.a(e2);
                a.this.b.F();
                if (y.a()) {
                    a.this.b.F().b("IncentivizedAdController", "Notifying listener of rewarded ad dismissal");
                }
                com.applovin.impl.sdk.utils.o.b(this.b, e2);
                if (!e2.al().getAndSet(true)) {
                    a.this.b.F();
                    if (y.a()) {
                        a.this.b.F().b("IncentivizedAdController", "Scheduling report rewarded ad...");
                    }
                    com.applovin.impl.sdk.e.y y3 = new com.applovin.impl.sdk.e.y(e2, a.this.b);
                    a.this.b.G().a((d)y3, r.b.j);
                }
            }

            public void adClicked(AppLovinAd appLovinAd) {
                com.applovin.impl.sdk.utils.o.a(this.c, appLovinAd);
            }

            public void adDisplayed(AppLovinAd appLovinAd) {
                com.applovin.impl.sdk.utils.o.a(this.b, appLovinAd);
            }

            public void adHidden(AppLovinAd appLovinAd) {
                if (appLovinAd instanceof f) {
                    appLovinAd = ((f)appLovinAd).a();
                }
                if (appLovinAd instanceof e) {
                    this.a((e)appLovinAd);
                    return;
                }
                a.this.b.F();
                if (y.a()) {
                    y y2 = a.this.b.F();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Something is terribly wrong. Received `adHidden` callback for invalid ad of type: ");
                    stringBuilder.append((Object)appLovinAd);
                    y2.e("IncentivizedAdController", stringBuilder.toString());
                }
            }

            @Override
            public void onAdDisplayFailed(String string) {
                com.applovin.impl.sdk.utils.o.a(this.b, string);
            }

            public void userOverQuota(AppLovinAd appLovinAd, Map<String, String> map) {
                a.this.a("quota_exceeded");
                com.applovin.impl.sdk.utils.o.b(this.e, appLovinAd, map);
            }

            public void userRewardRejected(AppLovinAd appLovinAd, Map<String, String> map) {
                a.this.a("rejected");
                com.applovin.impl.sdk.utils.o.c(this.e, appLovinAd, map);
            }

            public void userRewardVerified(AppLovinAd appLovinAd, Map<String, String> map) {
                a.this.a("accepted");
                com.applovin.impl.sdk.utils.o.a(this.e, appLovinAd, map);
            }

            public void validationRequestFailed(AppLovinAd appLovinAd, int n2) {
                a.this.a("network_timeout");
                com.applovin.impl.sdk.utils.o.a(this.e, appLovinAd, n2);
            }

            @Override
            public void videoPlaybackBegan(AppLovinAd appLovinAd) {
                com.applovin.impl.sdk.utils.o.a(this.d, appLovinAd);
            }

            @Override
            public void videoPlaybackEnded(AppLovinAd appLovinAd, double d2, boolean bl) {
                com.applovin.impl.sdk.utils.o.a(this.d, appLovinAd, d2, bl);
                a.this.i = bl;
            }
        };
        appLovinInterstitialAdDialog.setAdDisplayListener((AppLovinAdDisplayListener)h2);
        appLovinInterstitialAdDialog.setAdVideoPlaybackListener((AppLovinAdVideoPlaybackListener)((Object)h2));
        appLovinInterstitialAdDialog.setAdClickListener((AppLovinAdClickListener)h2);
        appLovinInterstitialAdDialog.showAndRender(appLovinAd);
        this.a((e)appLovinAd, (AppLovinAdRewardListener)h2);
    }

    private void a(AppLovinAdImpl appLovinAdImpl, ViewGroup viewGroup, Lifecycle lifecycle, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        AppLovinAd appLovinAd = w.a(appLovinAdImpl, this.b);
        String string = this.a(appLovinAd, appLovinAdImpl);
        if (StringUtils.isValidString(string)) {
            this.a(appLovinAdImpl, string, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener);
            return;
        }
        AppLovinInterstitialAdDialog appLovinInterstitialAdDialog = AppLovinInterstitialAd.create((AppLovinSdk)this.b.aA(), (Context)context);
        for (String string2 : this.a.keySet()) {
            appLovinInterstitialAdDialog.setExtraInfo(string2, this.a.get((Object)string2));
        }
        h h2 = new /* invalid duplicate definition of identical inner class */;
        appLovinInterstitialAdDialog.setAdDisplayListener((AppLovinAdDisplayListener)h2);
        appLovinInterstitialAdDialog.setAdVideoPlaybackListener((AppLovinAdVideoPlaybackListener)((Object)h2));
        appLovinInterstitialAdDialog.setAdClickListener((AppLovinAdClickListener)h2);
        appLovinInterstitialAdDialog.showAndRender(appLovinAd, viewGroup, lifecycle);
        this.a((e)appLovinAd, (AppLovinAdRewardListener)h2);
    }

    private void a(e e2, AppLovinAdRewardListener appLovinAdRewardListener) {
        ad ad2 = new ad(e2, appLovinAdRewardListener, this.b);
        this.b.G().a((d)ad2, r.b.j);
    }

    private void a(AppLovinAd appLovinAd) {
        AppLovinAd appLovinAd2 = this.d;
        if (appLovinAd2 != null) {
            if (appLovinAd2 instanceof f) {
                if (appLovinAd == ((f)appLovinAd2).a()) {
                    this.d = null;
                    return;
                }
            } else if (appLovinAd == appLovinAd2) {
                this.d = null;
            }
        }
    }

    private void a(AppLovinAd appLovinAd, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        AppLovinAdImpl appLovinAdImpl = appLovinAd != null ? (AppLovinAdImpl)appLovinAd : (AppLovinAdImpl)this.d;
        AppLovinAdImpl appLovinAdImpl2 = appLovinAdImpl;
        if (appLovinAdImpl2 != null) {
            this.a(appLovinAdImpl2, context, appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener);
            return;
        }
        y.j("IncentivizedAdController", "Skipping incentivized video playback: user attempted to play an incentivized video before one was preloaded.");
        this.c();
    }

    private void a(AppLovinAd appLovinAd, String string, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener) {
        this.b.J().a(com.applovin.impl.sdk.d.f.l);
        com.applovin.impl.sdk.utils.o.a(appLovinAdVideoPlaybackListener, appLovinAd, 0.0, false);
        if (appLovinAdDisplayListener instanceof h) {
            com.applovin.impl.sdk.utils.o.a(appLovinAdDisplayListener, string);
            return;
        }
        com.applovin.impl.sdk.utils.o.b(appLovinAdDisplayListener, appLovinAd);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(String string) {
        Object object;
        Object object2 = object = this.g;
        synchronized (object2) {
            this.h = string;
            return;
        }
    }

    private void b(AppLovinAd appLovinAd, ViewGroup viewGroup, Lifecycle lifecycle, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        AppLovinAdImpl appLovinAdImpl = appLovinAd != null ? (AppLovinAdImpl)appLovinAd : (AppLovinAdImpl)this.d;
        if (appLovinAdImpl != null) {
            this.a(appLovinAdImpl, viewGroup, lifecycle, context, appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener);
            return;
        }
        y.j("IncentivizedAdController", "Skipping incentivized video playback: user attempted to play an incentivized video before one was preloaded.");
        this.c();
    }

    private void b(AppLovinAdLoadListener appLovinAdLoadListener) {
        this.c.loadNextIncentivizedAd(this.e, appLovinAdLoadListener);
    }

    private void c() {
        AppLovinAdLoadListener appLovinAdLoadListener;
        SoftReference<AppLovinAdLoadListener> softReference = this.f;
        if (softReference != null && (appLovinAdLoadListener = (AppLovinAdLoadListener)softReference.get()) != null) {
            appLovinAdLoadListener.failedToReceiveAd(-300);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String d() {
        Object object;
        Object object2 = object = this.g;
        synchronized (object2) {
            return this.h;
        }
    }

    private AppLovinAdRewardListener e() {
        return new AppLovinAdRewardListener(this){
            final /* synthetic */ a a;
            {
                this.a = a2;
            }

            public void userOverQuota(AppLovinAd appLovinAd, Map<String, String> map) {
                this.a.b.F();
                if (y.a()) {
                    y y2 = this.a.b.F();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("User over quota: ");
                    stringBuilder.append(map);
                    y2.e("IncentivizedAdController", stringBuilder.toString());
                }
            }

            public void userRewardRejected(AppLovinAd appLovinAd, Map<String, String> map) {
                this.a.b.F();
                if (y.a()) {
                    y y2 = this.a.b.F();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Reward rejected: ");
                    stringBuilder.append(map);
                    y2.e("IncentivizedAdController", stringBuilder.toString());
                }
            }

            public void userRewardVerified(AppLovinAd appLovinAd, Map<String, String> map) {
                this.a.b.F();
                if (y.a()) {
                    y y2 = this.a.b.F();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Reward validated: ");
                    stringBuilder.append(map);
                    y2.b("IncentivizedAdController", stringBuilder.toString());
                }
            }

            public void validationRequestFailed(AppLovinAd appLovinAd, int n2) {
                this.a.b.F();
                if (y.a()) {
                    y y2 = this.a.b.F();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Reward validation failed: ");
                    stringBuilder.append(n2);
                    y2.e("IncentivizedAdController", stringBuilder.toString());
                }
            }
        };
    }

    public void a(AppLovinAd appLovinAd, Context context, String string, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        if (appLovinAdRewardListener == null) {
            appLovinAdRewardListener = this.e();
        }
        this.a(appLovinAd, context, appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener);
    }

    public void a(AppLovinAd appLovinAd, ViewGroup viewGroup, Lifecycle lifecycle, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        AppLovinAdRewardListener appLovinAdRewardListener2 = appLovinAdRewardListener == null ? this.e() : appLovinAdRewardListener;
        this.b(appLovinAd, viewGroup, lifecycle, context, appLovinAdRewardListener2, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener);
    }

    public void a(AppLovinAdLoadListener appLovinAdLoadListener) {
        this.b.F();
        if (y.a()) {
            this.b.F().b("IncentivizedAdController", "User requested preload of incentivized ad...");
        }
        this.f = new SoftReference((Object)appLovinAdLoadListener);
        if (this.a()) {
            y.j("IncentivizedAdController", "Attempted to call preloadAndNotify: while an ad was already loaded or currently being played. Do not call preloadAndNotify: again until the last ad has been closed (adHidden).");
            if (appLovinAdLoadListener != null) {
                appLovinAdLoadListener.adReceived(this.d);
            }
            return;
        }
        this.b(new AppLovinAdLoadListener(appLovinAdLoadListener){
            private final AppLovinAdLoadListener b;
            {
                this.b = appLovinAdLoadListener;
            }

            @Override
            public void adReceived(final AppLovinAd appLovinAd) {
                a.this.d = appLovinAd;
                if (this.b != null) {
                    AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                        public void run() {
                            try {
                                a.this.b.adReceived(appLovinAd);
                                return;
                            }
                            catch (Throwable throwable) {
                                y.c("AppLovinIncentivizedInterstitial", "Unable to notify ad listener about a newly loaded ad", throwable);
                                a.this.b.ag().a("IncentivizedAdController", "adLoaded", throwable);
                                return;
                            }
                        }
                    });
                }
            }

            @Override
            public void failedToReceiveAd(final int n2) {
                if (this.b != null) {
                    AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                        public void run() {
                            try {
                                a.this.b.failedToReceiveAd(n2);
                                return;
                            }
                            catch (Throwable throwable) {
                                y.c("AppLovinIncentivizedInterstitial", "Unable to notify listener about ad load failure", throwable);
                                a.this.b.ag().a("IncentivizedAdController", "adLoadFailed", throwable);
                                return;
                            }
                        }
                    });
                }
            }

        });
    }

    public void a(String string, Object object) {
        this.a.put((Object)string, object);
    }

    public boolean a() {
        return this.d != null;
    }

    public String b() {
        return this.e;
    }

}

