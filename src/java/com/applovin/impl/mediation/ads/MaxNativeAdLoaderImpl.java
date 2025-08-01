/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewParent
 *  com.applovin.impl.sdk.f
 *  com.applovin.impl.sdk.f$a
 *  com.applovin.mediation.MaxAd
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.MaxAdRevenueListener
 *  com.applovin.mediation.MaxError
 *  com.applovin.mediation.nativeAds.MaxNativeAdListener
 *  com.applovin.mediation.nativeAds.MaxNativeAdView
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Locale
 *  java.util.Map
 *  java.util.Set
 *  java.util.UUID
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.impl.mediation.ads;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.mediation.ads.b;
import com.applovin.impl.mediation.d;
import com.applovin.impl.sdk.ad.g;
import com.applovin.impl.sdk.b;
import com.applovin.impl.sdk.e.ac;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.f;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.h;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

public class MaxNativeAdLoaderImpl
extends com.applovin.impl.mediation.ads.a
implements b.a,
f.a {
    public static final String KEY_EXTRA_PARAMETER_AD_REQUEST_TYPE = "ad_request_type";
    private final a a = new a();
    private String b;
    private String c;
    private d.a d = d.a.a;
    private final Object e = new Object();
    private MaxNativeAdListener f;
    private final Map<String, MaxNativeAdView> g = new HashMap();
    private final Set<com.applovin.impl.mediation.a.d> h = new HashSet();

    public MaxNativeAdLoaderImpl(String string2, o o2) {
        super(string2, MaxAdFormat.NATIVE, "MaxNativeAdLoader", o2);
        o2.aj().a((f.a)this);
        if (y.a()) {
            y y2 = this.logger;
            String string3 = this.tag;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Created new MaxNativeAdLoader (");
            stringBuilder.append((Object)this);
            stringBuilder.append(")");
            y2.b(string3, stringBuilder.toString());
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private MaxNativeAdView a(String string2) {
        Object object;
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return null;
        }
        Object object2 = object = this.e;
        synchronized (object2) {
            return (MaxNativeAdView)this.g.remove((Object)string2);
        }
    }

    private void a(com.applovin.impl.mediation.a.d d2) {
        if (!d2.M().get()) {
            this.sdk.R().a(d2, this);
        }
    }

    private void a(MaxNativeAdView maxNativeAdView) {
        b b2 = maxNativeAdView.getAdViewTracker();
        if (b2 != null) {
            if (h.c()) {
                if (maxNativeAdView.isAttachedToWindow()) {
                    b2.b();
                    return;
                }
            } else if (maxNativeAdView.getParent() != null) {
                b2.b();
            }
        }
    }

    private void a(final MaxNativeAdView maxNativeAdView, final com.applovin.impl.mediation.a.d d2, final MaxNativeAd maxNativeAd) {
        d2.a(maxNativeAdView);
        this.a(d2);
        Runnable runnable = new Runnable(){

            public void run() {
                if (y.a()) {
                    y y2 = MaxNativeAdLoaderImpl.this.logger;
                    String string2 = MaxNativeAdLoaderImpl.this.tag;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Rendering native ad view: ");
                    stringBuilder.append((Object)maxNativeAdView);
                    y2.b(string2, stringBuilder.toString());
                }
                maxNativeAdView.render(d2, (a.a)MaxNativeAdLoaderImpl.this.a, MaxNativeAdLoaderImpl.this.sdk);
                maxNativeAd.setNativeAdView(maxNativeAdView);
                if (!maxNativeAd.prepareForInteraction((List<View>)maxNativeAdView.getClickableViews(), (ViewGroup)maxNativeAdView)) {
                    maxNativeAd.prepareViewForInteraction(maxNativeAdView);
                }
            }
        };
        if (maxNativeAd.shouldPrepareViewForInteractionOnMainThread()) {
            AppLovinSdkUtils.runOnUiThread((Runnable)runnable);
            return;
        }
        this.sdk.G().a(new ac(this.sdk, "renderMaxNativeAd", runnable), r.b.k);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(String string2, MaxNativeAdView maxNativeAdView) {
        Object object;
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return;
        }
        Object object2 = object = this.e;
        synchronized (object2) {
            this.g.put((Object)string2, (Object)maxNativeAdView);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void destroy() {
        Object object;
        this.f = null;
        this.sdk.aj().b((f.a)this);
        Object object2 = object = this.e;
        synchronized (object2) {
            this.g.clear();
            this.h.clear();
        }
        super.destroy();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void destroy(MaxAd maxAd) {
        if (maxAd instanceof com.applovin.impl.mediation.a.d) {
            b b2;
            MaxNativeAd maxNativeAd;
            Object object;
            com.applovin.impl.mediation.a.d d2 = (com.applovin.impl.mediation.a.d)maxAd;
            if (d2.L()) {
                if (y.a()) {
                    y y2 = this.logger;
                    String string2 = this.tag;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Native ad (");
                    stringBuilder.append((Object)d2);
                    stringBuilder.append(") has already been destroyed");
                    y2.b(string2, stringBuilder.toString());
                }
                return;
            }
            Object object2 = object = this.e;
            synchronized (object2) {
                this.h.remove((Object)d2);
            }
            MaxNativeAdView maxNativeAdView = d2.I();
            if (maxNativeAdView != null && (b2 = maxNativeAdView.getAdViewTracker()) != null && maxAd.equals((Object)b2.c())) {
                maxNativeAdView.recycle();
            }
            if ((maxNativeAd = d2.getNativeAd()) != null && maxNativeAd.getAdViewTracker() != null) {
                maxNativeAd.getAdViewTracker().a();
            }
            this.sdk.R().a(d2);
            this.sdk.am().destroyAd(d2);
            this.sdk.ar().a(this.adUnitId, d2.d());
            return;
        }
        if (y.a()) {
            y y3 = this.logger;
            String string3 = this.tag;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Destroy failed on non-native ad(");
            stringBuilder.append((Object)maxAd);
            stringBuilder.append(")");
            y3.b(string3, stringBuilder.toString());
        }
    }

    public String getPlacement() {
        return this.b;
    }

    public void handleNativeAdViewRendered(MaxAd maxAd) {
        MaxNativeAd maxNativeAd = ((com.applovin.impl.mediation.a.d)maxAd).getNativeAd();
        if (maxNativeAd == null) {
            if (y.a()) {
                this.logger.e(this.tag, "Failed to handle native ad rendered. Could not retrieve MaxNativeAd. The ad may have already been destroyed.");
            }
            return;
        }
        b b2 = maxNativeAd.getAdViewTracker();
        if (b2 == null) {
            if (y.a()) {
                this.logger.e(this.tag, "Failed to handle native ad rendered. Could not retrieve tracker. Ad might not have been registered via MaxNativeAdLoader.a(...).");
            }
            return;
        }
        b2.b();
    }

    public void loadAd(MaxNativeAdView maxNativeAdView) {
        if (y.a()) {
            y y2 = this.logger;
            String string2 = this.tag;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Loading native ad for '");
            stringBuilder.append(this.adUnitId);
            stringBuilder.append("' into '");
            stringBuilder.append((Object)maxNativeAdView);
            stringBuilder.append("' and notifying ");
            stringBuilder.append((Object)this.a);
            stringBuilder.append("...");
            y2.b(string2, stringBuilder.toString());
        }
        Map map = this.extraParameters;
        String string3 = maxNativeAdView != null ? "custom_ad_view" : "no_ad_view";
        map.put((Object)"integration_type", (Object)string3);
        String string4 = UUID.randomUUID().toString().toLowerCase(Locale.US);
        this.a(string4, maxNativeAdView);
        this.sdk.am().loadAd(this.adUnitId, string4, MaxAdFormat.NATIVE, this.d, (Map<String, Object>)this.localExtraParameters, (Map<String, Object>)this.extraParameters, o.au(), this.a);
    }

    @Override
    public void onAdExpired(g g2) {
        if (y.a()) {
            y y2 = this.logger;
            String string2 = this.tag;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Ad expired for ad unit id ");
            stringBuilder.append(this.getAdUnitId());
            y2.b(string2, stringBuilder.toString());
        }
        if (y.a()) {
            y y3 = this.logger;
            String string3 = this.tag;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("MaxNativeAdListener.onNativeAdExpired(nativeAd=");
            stringBuilder.append((Object)g2);
            stringBuilder.append("), listener=");
            stringBuilder.append((Object)this.f);
            y3.b(string3, stringBuilder.toString());
        }
        com.applovin.impl.sdk.utils.o.b(this.f, (MaxAd)((com.applovin.impl.mediation.a.d)g2), true, true);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onCreativeIdGenerated(String string2, String string3) {
        com.applovin.impl.mediation.a.d d2;
        Object object;
        Iterator iterator = this.h.iterator();
        do {
            if (!iterator.hasNext()) return;
        } while (!(d2 = (com.applovin.impl.mediation.a.d)iterator.next()).j().equalsIgnoreCase(string2));
        if (d2 == null) return;
        d2.b(string3);
        com.applovin.impl.sdk.utils.o.a(this.adReviewListener, string3, d2);
        Object object2 = object = this.e;
        synchronized (object2) {
            this.h.remove((Object)d2);
            return;
        }
    }

    public void registerClickableViews(final List<View> list, final ViewGroup viewGroup, MaxAd maxAd) {
        com.applovin.impl.mediation.a.d d2 = (com.applovin.impl.mediation.a.d)maxAd;
        final MaxNativeAd maxNativeAd = d2.getNativeAd();
        if (maxNativeAd == null) {
            if (y.a()) {
                this.logger.e(this.tag, "Failed to register native ad. Could not retrieve MaxNativeAd. The ad may have already been destroyed.");
            }
            return;
        }
        this.sdk.ac().a(d2);
        this.a(d2);
        maxNativeAd.setClickableViews(list);
        maxNativeAd.setAdViewTracker(new b(d2, viewGroup, this.a, this.sdk));
        Runnable runnable = new Runnable(){

            public void run() {
                if (!maxNativeAd.prepareForInteraction((List<View>)list, viewGroup)) {
                    y.j(MaxNativeAdLoaderImpl.this.tag, "Failed to prepare native ad for interaction...");
                }
            }
        };
        if (maxNativeAd.shouldPrepareViewForInteractionOnMainThread()) {
            AppLovinSdkUtils.runOnUiThread((Runnable)runnable);
            return;
        }
        this.sdk.G().a(new ac(this.sdk, "renderMaxNativeAd", runnable), r.b.k);
    }

    public boolean render(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
        if (!(maxAd instanceof com.applovin.impl.mediation.a.d)) {
            y.j(this.tag, "Failed to render native ad. `ad` needs to be of type `MediatedNativeAd` to render.");
            return false;
        }
        if (maxNativeAdView == null) {
            y.j(this.tag, "Failed to render native ad. `adView` to render cannot be null.");
            return false;
        }
        com.applovin.impl.mediation.a.d d2 = (com.applovin.impl.mediation.a.d)maxAd;
        MaxNativeAd maxNativeAd = d2.getNativeAd();
        if (maxNativeAd == null) {
            if (y.a()) {
                this.logger.e(this.tag, "Failed to render native ad. Could not retrieve MaxNativeAd. The ad may have already been destroyed.");
            }
            return false;
        }
        if (maxNativeAd.isExpired() && !this.sdk.a(com.applovin.impl.sdk.c.a.E).booleanValue()) {
            y.j(this.tag, "Cancelled rendering for expired native ad. Check if an ad is expired before displaying using `MaxAd.getNativeAd().isExpired()`");
            return false;
        }
        this.a(maxNativeAdView, d2, maxNativeAd);
        this.a(maxNativeAdView);
        return true;
    }

    public void setCustomData(String string2) {
        w.a(string2, this.tag);
        this.c = string2;
    }

    @Override
    public void setLocalExtraParameter(String string2, Object object) {
        super.setLocalExtraParameter(string2, object);
        if (KEY_EXTRA_PARAMETER_AD_REQUEST_TYPE.equalsIgnoreCase(string2) && object instanceof d.a) {
            this.d = (d.a)((Object)object);
        }
    }

    public void setNativeAdListener(MaxNativeAdListener maxNativeAdListener) {
        if (y.a()) {
            y y2 = this.logger;
            String string2 = this.tag;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Setting native ad listener: ");
            stringBuilder.append((Object)maxNativeAdListener);
            y2.b(string2, stringBuilder.toString());
        }
        this.f = maxNativeAdListener;
    }

    public void setPlacement(String string2) {
        this.b = string2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MaxNativeAdLoader{adUnitId='");
        stringBuilder.append(this.adUnitId);
        stringBuilder.append('\'');
        stringBuilder.append(", nativeAdListener=");
        stringBuilder.append((Object)this.f);
        stringBuilder.append(", revenueListener=");
        stringBuilder.append((Object)this.revenueListener);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    private class a
    implements a.a {
        private a() {
        }

        private void a(MaxNativeAdView maxNativeAdView) {
            b b2 = maxNativeAdView.getAdViewTracker();
            if (b2 == null) {
                return;
            }
            com.applovin.impl.mediation.a.d d2 = b2.c();
            if (d2 != null) {
                if (y.a()) {
                    MaxNativeAdLoaderImpl.this.logger.b(MaxNativeAdLoaderImpl.this.tag, "Destroying previous ad");
                }
                MaxNativeAdLoaderImpl.this.destroy(d2);
            }
        }

        public void onAdClicked(MaxAd maxAd) {
            if (y.a()) {
                y y2 = MaxNativeAdLoaderImpl.this.logger;
                String string2 = MaxNativeAdLoaderImpl.this.tag;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("MaxNativeAdListener.onNativeAdClicked(nativeAd=");
                stringBuilder.append((Object)maxAd);
                stringBuilder.append("), listener=");
                stringBuilder.append((Object)MaxNativeAdLoaderImpl.this.f);
                y2.b(string2, stringBuilder.toString());
            }
            com.applovin.impl.sdk.utils.o.a(MaxNativeAdLoaderImpl.this.f, maxAd, true, true);
        }

        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
        }

        public void onAdDisplayed(MaxAd maxAd) {
        }

        public void onAdHidden(MaxAd maxAd) {
        }

        public void onAdLoadFailed(String string2, MaxError maxError) {
            String string3 = ((MaxErrorImpl)maxError).getLoadTag();
            MaxNativeAdLoaderImpl.this.a(string3);
            if (y.a()) {
                y y2 = MaxNativeAdLoaderImpl.this.logger;
                String string4 = MaxNativeAdLoaderImpl.this.tag;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("MaxNativeAdListener.onNativeAdLoadFailed(adUnitId=");
                stringBuilder.append(string2);
                stringBuilder.append(", error=");
                stringBuilder.append((Object)maxError);
                stringBuilder.append("), listener=");
                stringBuilder.append((Object)MaxNativeAdLoaderImpl.this.f);
                y2.b(string4, stringBuilder.toString());
            }
            com.applovin.impl.sdk.utils.o.a(MaxNativeAdLoaderImpl.this.f, string2, maxError, true, true);
        }

        public void onAdLoaded(final MaxAd maxAd) {
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                /*
                 * Enabled aggressive block sorting
                 * Enabled unnecessary exception pruning
                 * Enabled aggressive exception aggregation
                 */
                public void run() {
                    Object object;
                    if (y.a()) {
                        MaxNativeAdLoaderImpl.this.logger.b(MaxNativeAdLoaderImpl.this.tag, "Native ad loaded");
                    }
                    com.applovin.impl.mediation.a.d d2 = (com.applovin.impl.mediation.a.d)maxAd;
                    d2.e(MaxNativeAdLoaderImpl.this.b);
                    d2.f(MaxNativeAdLoaderImpl.this.c);
                    MaxNativeAdLoaderImpl.this.sdk.ac().a(d2);
                    Object object2 = object = MaxNativeAdLoaderImpl.this.e;
                    synchronized (object2) {
                        MaxNativeAdLoaderImpl.this.h.add((Object)d2);
                    }
                    String string2 = d2.d();
                    MaxNativeAdView maxNativeAdView = MaxNativeAdLoaderImpl.this.a(string2);
                    if (maxNativeAdView == null) {
                        String string3;
                        if (y.a()) {
                            MaxNativeAdLoaderImpl.this.logger.b(MaxNativeAdLoaderImpl.this.tag, "No custom view provided, checking template");
                        }
                        if (StringUtils.isValidString(string3 = d2.J())) {
                            if (y.a()) {
                                y y2 = MaxNativeAdLoaderImpl.this.logger;
                                String string4 = MaxNativeAdLoaderImpl.this.tag;
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("Using template: ");
                                stringBuilder.append(string3);
                                stringBuilder.append("...");
                                y2.b(string4, stringBuilder.toString());
                            }
                            maxNativeAdView = new MaxNativeAdView(string3, o.au());
                        }
                    }
                    if (maxNativeAdView == null) {
                        if (y.a()) {
                            MaxNativeAdLoaderImpl.this.logger.b(MaxNativeAdLoaderImpl.this.tag, "No native ad view to render. Returning the native ad to be rendered later.");
                        }
                        if (y.a()) {
                            y y3 = MaxNativeAdLoaderImpl.this.logger;
                            String string5 = MaxNativeAdLoaderImpl.this.tag;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("MaxNativeAdListener.onNativeAdLoaded(nativeAdView=null, nativeAd=");
                            stringBuilder.append((Object)maxAd);
                            stringBuilder.append("), listener=");
                            stringBuilder.append((Object)MaxNativeAdLoaderImpl.this.f);
                            y3.b(string5, stringBuilder.toString());
                        }
                        com.applovin.impl.sdk.utils.o.a(MaxNativeAdLoaderImpl.this.f, null, maxAd, true, true);
                        MaxNativeAdLoaderImpl.this.a(d2);
                        return;
                    }
                    a.this.a(maxNativeAdView);
                    MaxNativeAdLoaderImpl.this.a(maxNativeAdView, d2, d2.getNativeAd());
                    if (y.a()) {
                        y y4 = MaxNativeAdLoaderImpl.this.logger;
                        String string6 = MaxNativeAdLoaderImpl.this.tag;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("MaxNativeAdListener.onNativeAdLoaded(nativeAdView=");
                        stringBuilder.append((Object)maxNativeAdView);
                        stringBuilder.append(", nativeAd=");
                        stringBuilder.append((Object)maxAd);
                        stringBuilder.append("), listener=");
                        stringBuilder.append((Object)MaxNativeAdLoaderImpl.this.f);
                        y4.b(string6, stringBuilder.toString());
                    }
                    com.applovin.impl.sdk.utils.o.a(MaxNativeAdLoaderImpl.this.f, maxNativeAdView, maxAd, true, true);
                    MaxNativeAdLoaderImpl.this.a(d2);
                    MaxNativeAdLoaderImpl.this.a(maxNativeAdView);
                }
            });
        }

        @Override
        public void onAdRequestStarted(String string2) {
        }

        public void onAdRevenuePaid(MaxAd maxAd) {
            if (y.a()) {
                y y2 = MaxNativeAdLoaderImpl.this.logger;
                String string2 = MaxNativeAdLoaderImpl.this.tag;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("MaxAdRevenueListener.onAdRevenuePaid(ad=");
                stringBuilder.append((Object)maxAd);
                stringBuilder.append("), listener=");
                stringBuilder.append((Object)MaxNativeAdLoaderImpl.this.revenueListener);
                y2.b(string2, stringBuilder.toString());
            }
            com.applovin.impl.sdk.utils.o.a(MaxNativeAdLoaderImpl.this.revenueListener, maxAd, true, true);
        }

    }

}

