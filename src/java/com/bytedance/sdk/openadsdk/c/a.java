/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.component.utils.w
 *  com.bytedance.sdk.openadsdk.AdSlot
 *  com.bytedance.sdk.openadsdk.AdSlot$Builder
 *  com.bytedance.sdk.openadsdk.api.PAGLoadListener
 *  com.bytedance.sdk.openadsdk.api.PAGRequest
 *  com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener
 *  com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest
 *  com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize
 *  com.bytedance.sdk.openadsdk.api.factory.IADLoader
 *  com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
 *  com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener
 *  com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest
 *  com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener
 *  com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest
 *  com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener
 *  com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest
 *  com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener
 *  com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest
 *  com.bytedance.sdk.openadsdk.apiImpl.a
 *  com.bytedance.sdk.openadsdk.apiImpl.a.a
 *  com.bytedance.sdk.openadsdk.apiImpl.b.a
 *  com.bytedance.sdk.openadsdk.apiImpl.c.a
 *  com.bytedance.sdk.openadsdk.apiImpl.d.b
 *  com.bytedance.sdk.openadsdk.apiImpl.feed.e
 *  com.bytedance.sdk.openadsdk.common.b
 *  com.bytedance.sdk.openadsdk.core.nativeexpress.e
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.utils.ac
 *  com.bytedance.sdk.openadsdk.utils.n
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.reflect.Method
 *  java.util.Map
 */
package com.bytedance.sdk.openadsdk.c;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.w;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGLoadListener;
import com.bytedance.sdk.openadsdk.api.PAGRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.factory.IADLoader;
import com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.bytedance.sdk.openadsdk.common.b;
import com.bytedance.sdk.openadsdk.core.nativeexpress.e;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.n;
import java.lang.reflect.Method;
import java.util.Map;

public class a
implements IADTypeLoaderFactory {
    public IADLoader<PAGBannerRequest, PAGBannerAdLoadListener> createBannerAdLoader() {
        return new IADLoader<PAGBannerRequest, PAGBannerAdLoadListener>(){

            public void a(String string2, PAGBannerRequest pAGBannerRequest, final PAGBannerAdLoadListener pAGBannerAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.apiImpl.a.a((String)string2, (PAGRequest)pAGBannerRequest, (PAGLoadListener)pAGBannerAdLoadListener)) {
                    return;
                }
                AdSlot.Builder builder = new AdSlot.Builder().setCodeId(string2);
                com.bytedance.sdk.openadsdk.apiImpl.a.a((AdSlot.Builder)builder, (PAGRequest)pAGBannerRequest);
                if (!TextUtils.isEmpty((CharSequence)pAGBannerRequest.getAdString())) {
                    builder.withBid(pAGBannerRequest.getAdString());
                }
                PAGBannerSize pAGBannerSize = null;
                if (pAGBannerRequest != null) {
                    pAGBannerSize = pAGBannerRequest.getAdSize();
                }
                if (pAGBannerSize != null) {
                    builder.setExpressViewAcceptedSize((float)pAGBannerSize.getWidth(), (float)pAGBannerSize.getHeight());
                }
                final AdSlot adSlot = builder.setRequestExtraMap(pAGBannerRequest.getExtraInfo()).build();
                final com.bytedance.sdk.openadsdk.apiImpl.a.a a2 = new com.bytedance.sdk.openadsdk.apiImpl.a.a(pAGBannerAdLoadListener);
                h h2 = new h("loadBannerExpressAd"){

                    public void run() {
                        if (!o.d().p() && ac.s()) {
                            PAGBannerAdLoadListener pAGBannerAdLoadListener2 = pAGBannerAdLoadListener;
                            if (pAGBannerAdLoadListener2 != null) {
                                pAGBannerAdLoadListener2.onError(-18, "Blind mode does not allow requesting ads");
                            }
                            return;
                        }
                        if (com.bytedance.sdk.openadsdk.apiImpl.a.a((PAGLoadListener)a2)) {
                            return;
                        }
                        adSlot.setNativeAdType(1);
                        adSlot.setDurationSlotType(1);
                        e.a((Context)o.a()).a(adSlot, 1, (b)a2, 5000);
                    }
                };
                com.bytedance.sdk.openadsdk.apiImpl.a.a((h)h2, (PAGLoadListener)a2, (AdSlot)adSlot);
            }

            public /* synthetic */ void loadAd(String string2, PAGRequest pAGRequest, b b2) {
                this.a(string2, (PAGBannerRequest)pAGRequest, (PAGBannerAdLoadListener)b2);
            }

        };
    }

    public IADLoader<PAGInterstitialRequest, PAGInterstitialAdLoadListener> createInterstitialAdLoader() {
        return new IADLoader<PAGInterstitialRequest, PAGInterstitialAdLoadListener>(){

            public void a(String string2, PAGInterstitialRequest pAGInterstitialRequest, final PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.apiImpl.a.a((String)string2, (PAGRequest)pAGInterstitialRequest, (PAGLoadListener)pAGInterstitialAdLoadListener)) {
                    return;
                }
                if (!n.a((long)n.a, (String)"load_interstitial_ad")) {
                    if (pAGInterstitialAdLoadListener != null) {
                        pAGInterstitialAdLoadListener.onError(-17, "Insufficient running memory");
                    }
                    return;
                }
                AdSlot.Builder builder = new AdSlot.Builder().setRequestExtraMap(pAGInterstitialRequest.getExtraInfo()).setCodeId(string2);
                com.bytedance.sdk.openadsdk.apiImpl.a.a((AdSlot.Builder)builder, (PAGRequest)pAGInterstitialRequest);
                if (!TextUtils.isEmpty((CharSequence)pAGInterstitialRequest.getAdString())) {
                    builder.withBid(pAGInterstitialRequest.getAdString());
                }
                final AdSlot adSlot = builder.build();
                final com.bytedance.sdk.openadsdk.apiImpl.b.a a2 = new com.bytedance.sdk.openadsdk.apiImpl.b.a(pAGInterstitialAdLoadListener);
                h h2 = new h("loadInterstitialAd"){

                    /*
                     * Enabled force condition propagation
                     * Lifted jumps to return sites
                     */
                    public void run() {
                        if (!o.d().p() && ac.s()) {
                            PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener;
                            if (pAGInterstitialAdLoadListener2 == null) return;
                            pAGInterstitialAdLoadListener2.onError(-18, "Blind mode does not allow requesting ads");
                            return;
                        }
                        if (com.bytedance.sdk.openadsdk.apiImpl.a.a((PAGLoadListener)a2)) {
                            return;
                        }
                        Method method = w.a((String)"com.bytedance.sdk.openadsdk.TTC3Proxy", (String)"loadFull", (Class[])new Class[]{Context.class, AdSlot.class, PAGInterstitialAdLoadListener.class});
                        if (method == null) return;
                        try {
                            Object[] arrobject = new Object[]{o.a(), adSlot, a2};
                            method.invoke(null, arrobject);
                            return;
                        }
                        catch (Throwable throwable) {
                            l.b((String)"ADNFactory", (String)"reward component maybe not exist, pls check2", (Throwable)throwable);
                        }
                    }
                };
                com.bytedance.sdk.openadsdk.apiImpl.a.a((h)h2, (PAGLoadListener)a2, (AdSlot)adSlot);
            }

            public /* synthetic */ void loadAd(String string2, PAGRequest pAGRequest, b b2) {
                this.a(string2, (PAGInterstitialRequest)pAGRequest, (PAGInterstitialAdLoadListener)b2);
            }

        };
    }

    public IADLoader<PAGNativeRequest, PAGNativeAdLoadListener> createNativeAdLoader() {
        return new IADLoader<PAGNativeRequest, PAGNativeAdLoadListener>(){

            public void a(String string2, PAGNativeRequest pAGNativeRequest, final PAGNativeAdLoadListener pAGNativeAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.apiImpl.a.a((String)string2, (PAGRequest)pAGNativeRequest, (PAGLoadListener)pAGNativeAdLoadListener)) {
                    return;
                }
                final com.bytedance.sdk.openadsdk.apiImpl.feed.e e2 = new com.bytedance.sdk.openadsdk.apiImpl.feed.e(pAGNativeAdLoadListener);
                AdSlot.Builder builder = new AdSlot.Builder().setCodeId(string2);
                String string3 = pAGNativeRequest != null ? pAGNativeRequest.getAdString() : null;
                AdSlot.Builder builder2 = builder.withBid(string3);
                com.bytedance.sdk.openadsdk.apiImpl.a.a((AdSlot.Builder)builder2, (PAGRequest)pAGNativeRequest);
                final AdSlot adSlot = builder2.setRequestExtraMap(pAGNativeRequest.getExtraInfo()).build();
                h h2 = new h("loadFeedAd"){

                    /*
                     * Enabled force condition propagation
                     * Lifted jumps to return sites
                     */
                    public void run() {
                        if (!o.d().p() && ac.s()) {
                            PAGNativeAdLoadListener pAGNativeAdLoadListener2 = pAGNativeAdLoadListener;
                            if (pAGNativeAdLoadListener2 == null) return;
                            pAGNativeAdLoadListener2.onError(-18, "Blind mode does not allow requesting ads");
                            return;
                        }
                        if (com.bytedance.sdk.openadsdk.apiImpl.a.a((PAGLoadListener)e2)) {
                            return;
                        }
                        Method method = w.a((String)"com.bytedance.sdk.openadsdk.TTC5Proxy", (String)"loadFeed", (Class[])new Class[]{Context.class, AdSlot.class, PAGNativeAdLoadListener.class});
                        if (method == null) return;
                        try {
                            Object[] arrobject = new Object[]{o.a(), adSlot, e2};
                            method.invoke(null, arrobject);
                            return;
                        }
                        catch (Throwable throwable) {
                            l.b((String)"ADNFactory", (String)"feed component maybe not exist, pls check1", (Throwable)throwable);
                        }
                    }
                };
                com.bytedance.sdk.openadsdk.apiImpl.a.a((h)h2, (PAGLoadListener)e2, (AdSlot)adSlot);
            }

            public /* synthetic */ void loadAd(String string2, PAGRequest pAGRequest, b b2) {
                this.a(string2, (PAGNativeRequest)pAGRequest, (PAGNativeAdLoadListener)b2);
            }

        };
    }

    public IADLoader<PAGAppOpenRequest, PAGAppOpenAdLoadListener> createOpenAdLoader() {
        return new IADLoader<PAGAppOpenRequest, PAGAppOpenAdLoadListener>(){
            private int b;

            public void a(String string2, PAGAppOpenRequest pAGAppOpenRequest, final PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.apiImpl.a.a((String)string2, (PAGRequest)pAGAppOpenRequest, (PAGLoadListener)pAGAppOpenAdLoadListener)) {
                    return;
                }
                AdSlot.Builder builder = new AdSlot.Builder();
                com.bytedance.sdk.openadsdk.apiImpl.a.a((AdSlot.Builder)builder, (PAGRequest)pAGAppOpenRequest);
                if (!TextUtils.isEmpty((CharSequence)pAGAppOpenRequest.getAdString())) {
                    builder.withBid(pAGAppOpenRequest.getAdString());
                }
                final AdSlot adSlot = builder.setCodeId(string2).setRequestExtraMap(pAGAppOpenRequest.getExtraInfo()).build();
                if (pAGAppOpenRequest != null) {
                    this.b = pAGAppOpenRequest.getTimeout();
                }
                final com.bytedance.sdk.openadsdk.apiImpl.c.a a2 = new com.bytedance.sdk.openadsdk.apiImpl.c.a(pAGAppOpenAdLoadListener);
                h h2 = new h("loadSplashAd"){

                    /*
                     * Enabled aggressive block sorting
                     * Enabled unnecessary exception pruning
                     * Enabled aggressive exception aggregation
                     */
                    public void run() {
                        try {
                            if (!o.d().p() && ac.s()) {
                                PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener2 = pAGAppOpenAdLoadListener;
                                if (pAGAppOpenAdLoadListener2 == null) return;
                                {
                                    pAGAppOpenAdLoadListener2.onError(-18, "Blind mode does not allow requesting ads");
                                    return;
                                }
                            }
                            if (com.bytedance.sdk.openadsdk.apiImpl.a.a((PAGLoadListener)a2)) {
                                return;
                            }
                            Class[] arrclass = new Class[]{Context.class, AdSlot.class, PAGAppOpenAdLoadListener.class, Integer.TYPE};
                            Method method = w.a((String)"com.bytedance.sdk.openadsdk.TTC2Proxy", (String)"load", (Class[])arrclass);
                            if (method == null) return;
                            {
                                Object[] arrobject = new Object[]{o.a(), adSlot, a2, 1.this.b};
                                method.invoke(null, arrobject);
                                return;
                            }
                        }
                        catch (Throwable throwable) {
                            l.c((String)"ADNFactory", (String)"open component maybe not exist, please check", (Throwable)throwable);
                        }
                    }
                };
                com.bytedance.sdk.openadsdk.apiImpl.a.a((h)h2, (PAGLoadListener)a2, (AdSlot)adSlot);
            }

            public /* synthetic */ void loadAd(String string2, PAGRequest pAGRequest, b b2) {
                this.a(string2, (PAGAppOpenRequest)pAGRequest, (PAGAppOpenAdLoadListener)b2);
            }

        };
    }

    public IADLoader<PAGRewardedRequest, PAGRewardedAdLoadListener> createRewardAdLoader() {
        return new IADLoader<PAGRewardedRequest, PAGRewardedAdLoadListener>(){

            public void a(String string2, PAGRewardedRequest pAGRewardedRequest, final PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.apiImpl.a.a((String)string2, (PAGRequest)pAGRewardedRequest, (PAGLoadListener)pAGRewardedAdLoadListener)) {
                    return;
                }
                if (!n.a((long)n.a, (String)"load_reward_ad")) {
                    if (pAGRewardedAdLoadListener != null) {
                        pAGRewardedAdLoadListener.onError(-17, "Insufficient running memory");
                    }
                    return;
                }
                AdSlot.Builder builder = new AdSlot.Builder().setCodeId(string2);
                if (!TextUtils.isEmpty((CharSequence)pAGRewardedRequest.getAdString())) {
                    builder.withBid(pAGRewardedRequest.getAdString());
                }
                com.bytedance.sdk.openadsdk.apiImpl.a.a((AdSlot.Builder)builder, (PAGRequest)pAGRewardedRequest);
                final AdSlot adSlot = builder.setRequestExtraMap(pAGRewardedRequest.getExtraInfo()).build();
                final com.bytedance.sdk.openadsdk.apiImpl.d.b b2 = new com.bytedance.sdk.openadsdk.apiImpl.d.b(pAGRewardedAdLoadListener);
                h h2 = new h("loadRewardVideoAd"){

                    /*
                     * Enabled force condition propagation
                     * Lifted jumps to return sites
                     */
                    public void run() {
                        if (!o.d().p() && ac.s()) {
                            PAGRewardedAdLoadListener pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener;
                            if (pAGRewardedAdLoadListener2 == null) return;
                            pAGRewardedAdLoadListener2.onError(-18, "Blind mode does not allow requesting ads");
                            return;
                        }
                        if (com.bytedance.sdk.openadsdk.apiImpl.a.a((PAGLoadListener)b2)) {
                            return;
                        }
                        Method method = w.a((String)"com.bytedance.sdk.openadsdk.TTC3Proxy", (String)"loadReward", (Class[])new Class[]{Context.class, AdSlot.class, PAGRewardedAdLoadListener.class});
                        if (method == null) return;
                        try {
                            Object[] arrobject = new Object[]{o.a(), adSlot, b2};
                            method.invoke(null, arrobject);
                            return;
                        }
                        catch (Throwable throwable) {
                            l.b((String)"ADNFactory", (String)"reward component maybe not exist, pls check1", (Throwable)throwable);
                        }
                    }
                };
                com.bytedance.sdk.openadsdk.apiImpl.a.a((h)h2, (PAGLoadListener)b2, (AdSlot)adSlot);
            }

            public /* synthetic */ void loadAd(String string2, PAGRequest pAGRequest, b b2) {
                this.a(string2, (PAGRewardedRequest)pAGRequest, (PAGRewardedAdLoadListener)b2);
            }

        };
    }

}

