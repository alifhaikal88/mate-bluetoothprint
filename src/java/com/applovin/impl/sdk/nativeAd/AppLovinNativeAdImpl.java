/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.net.Uri
 *  android.os.Bundle
 *  android.view.View
 *  android.view.View$OnAttachStateChangeListener
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewParent
 *  android.webkit.WebView
 *  android.widget.Button
 *  com.applovin.impl.c.a
 *  com.applovin.impl.mediation.debugger.ui.testmode.c
 *  com.applovin.impl.sdk.AppLovinAdServiceImpl
 *  com.applovin.impl.sdk.ad
 *  com.applovin.impl.sdk.ad$a
 *  com.applovin.impl.sdk.ae
 *  com.applovin.impl.sdk.array.ArrayDirectDownloadAd
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.d.a
 *  com.applovin.impl.sdk.nativeAd.AppLovinMediaView
 *  com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
 *  com.applovin.impl.sdk.nativeAd.AppLovinNativeAdEventListener
 *  com.applovin.impl.sdk.nativeAd.AppLovinOptionsView
 *  com.applovin.impl.sdk.nativeAd.AppLovinVastMediaView
 *  com.applovin.impl.sdk.network.PostbackServiceImpl
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.JsonUtils
 *  com.applovin.impl.sdk.utils.u
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.sdk.AppLovinPostbackListener
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.iab.omid.library.applovin.adsession.VerificationScriptResource
 *  com.safedk.android.internal.partials.AppLovinNetworkBridge
 *  java.lang.Boolean
 *  java.lang.Double
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.nativeAd;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.Button;
import com.applovin.impl.adview.d;
import com.applovin.impl.mediation.debugger.ui.testmode.c;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.a.e;
import com.applovin.impl.sdk.ad;
import com.applovin.impl.sdk.ae;
import com.applovin.impl.sdk.array.ArrayDirectDownloadAd;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.nativeAd.AppLovinMediaView;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAd;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdEventListener;
import com.applovin.impl.sdk.nativeAd.AppLovinOptionsView;
import com.applovin.impl.sdk.nativeAd.AppLovinVastMediaView;
import com.applovin.impl.sdk.network.PostbackServiceImpl;
import com.applovin.impl.sdk.network.l;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.h;
import com.applovin.impl.sdk.utils.u;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinPostbackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class AppLovinNativeAdImpl
extends AppLovinAdBase
implements View.OnClickListener,
AppLovinNativeAd {
    private static final String AD_RESPONSE_TYPE_APPLOVIN = "applovin";
    private static final String AD_RESPONSE_TYPE_ORTB = "ortb";
    private static final String AD_RESPONSE_TYPE_UNDEFINED = "undefined";
    private static final String DEFAULT_APPLOVIN_PRIVACY_URL = "https://www.applovin.com/privacy/";
    private static final float MINIMUM_STARS_TO_RENDER = 3.0f;
    private static final String TAG = "AppLovinNativeAd";
    private static final int VIEWABLE_MRC100_PERCENTAGE = 100;
    private static final int VIEWABLE_MRC50_PERCENTAGE = 50;
    private static final int VIEWABLE_MRC_REQUIRED_SECONDS = 1;
    private static final int VIEWABLE_VIDEO_MRC_REQUIRED_SECONDS = 2;
    private final e adEventTracker = new e(this);
    private final String advertiser;
    private final String body;
    private final String callToAction;
    private final Uri clickDestinationBackupUri;
    private final Uri clickDestinationUri;
    private final List<String> clickTrackingUrls;
    private AppLovinNativeAdEventListener eventListener;
    private Uri iconUri;
    private final List<l> impressionRequests;
    private final AtomicBoolean impressionTracked = new AtomicBoolean();
    private final List<String> jsTrackers;
    private Uri mainImageUri;
    private AppLovinMediaView mediaView;
    private ViewGroup nativeAdView;
    private final a onAttachStateChangeHandler = new a(this);
    private AppLovinOptionsView optionsView;
    private Uri privacyDestinationUri;
    private Uri privacyIconUri;
    private final List<View> registeredViews = new ArrayList();
    private final Double starRating;
    private final String tag;
    private final String title;
    private final com.applovin.impl.c.a vastAd;
    private View videoView;
    private final b viewableMRC100Callback;
    private ad viewableMRC100Tracker;
    private final b viewableMRC50Callback;
    private ad viewableMRC50Tracker;
    private b viewableVideoMRC50Callback;
    private ad viewableVideoMRC50Tracker;

    private AppLovinNativeAdImpl(Builder builder) {
        com.applovin.impl.c.a a2;
        super(builder.adObject, builder.fullResponse, builder.sdk);
        this.title = builder.title;
        this.advertiser = builder.advertiser;
        this.body = builder.body;
        this.callToAction = builder.callToAction;
        this.iconUri = builder.iconUri;
        this.mainImageUri = builder.mainImageUri;
        this.privacyIconUri = builder.privacyIconUri;
        this.vastAd = a2 = builder.vastAd;
        this.clickDestinationUri = builder.clickDestinationUri;
        this.clickDestinationBackupUri = builder.clickDestinationBackupUri;
        this.clickTrackingUrls = builder.clickTrackingUrls;
        this.jsTrackers = builder.jsTrackers;
        this.impressionRequests = builder.impressionRequests;
        Double d2 = builder.starRating;
        if (d2 == null || !(d2 >= 3.0)) {
            d2 = null;
        }
        this.starRating = d2;
        if (builder.privacyDestinationUri != null) {
            this.privacyDestinationUri = builder.privacyDestinationUri;
        } else if (!this.isDspAd() || this.getSdk().as().a()) {
            this.privacyDestinationUri = Uri.parse((String)DEFAULT_APPLOVIN_PRIVACY_URL);
        }
        this.viewableMRC50Callback = new b((List<l>)builder.viewableMRC50Requests);
        this.viewableMRC100Callback = new b((List<l>)builder.viewableMRC100Requests);
        if (a2 != null && a2.hasVideoUrl()) {
            this.viewableVideoMRC50Callback = new b((List<l>)builder.viewableVideo50Requests);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppLovinNativeAd:");
        stringBuilder.append(this.getAdIdNumber());
        this.tag = stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List<com.applovin.impl.sdk.d.a> getDirectClickTrackingPostbacks() {
        Object object;
        Object object2 = object = this.adObjectLock;
        synchronized (object2) {
            String string = this.getStringFromAdObject("click_tracking_url", null);
            return w.a((String)"click_tracking_urls", (JSONObject)this.adObject, (String)this.getClCode(), (String)string, (o)this.sdk);
        }
    }

    private boolean isDspAd() {
        return AD_RESPONSE_TYPE_ORTB.equalsIgnoreCase(this.getType());
    }

    private void launchUri(Uri uri, Uri uri2, Context context) {
        if (u.a((Uri)uri, (Context)context, (o)this.sdk)) {
            this.sdk.F();
            if (y.a()) {
                y y2 = this.sdk.F();
                String string = this.tag;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Opening URL: ");
                stringBuilder.append((Object)uri);
                y2.b(string, stringBuilder.toString());
                return;
            }
        } else if (u.a((Uri)uri2, (Context)context, (o)this.sdk)) {
            this.sdk.F();
            if (y.a()) {
                y y3 = this.sdk.F();
                String string = this.tag;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Opening backup URL: ");
                stringBuilder.append((Object)uri2);
                y3.b(string, stringBuilder.toString());
            }
        }
    }

    private void maybeHandleOnAttachedToWindow(View view) {
        if (this.impressionTracked.compareAndSet(false, true)) {
            List<String> list;
            ad ad2;
            ad ad3;
            this.viewableMRC50Tracker = ad3 = new ad((View)this.nativeAdView, this.sdk, (ad.a)this.viewableMRC50Callback);
            ad3.a(0, 50.0f, 50.0f, TimeUnit.SECONDS.toMillis(1L), (View)this.nativeAdView);
            this.viewableMRC100Tracker = ad2 = new ad((View)this.nativeAdView, this.sdk, (ad.a)this.viewableMRC100Callback);
            ad2.a(0, 100.0f, 100.0f, TimeUnit.SECONDS.toMillis(1L), (View)this.nativeAdView);
            com.applovin.impl.c.a a2 = this.vastAd;
            if (a2 != null && a2.hasVideoUrl()) {
                ad ad4;
                this.viewableVideoMRC50Tracker = ad4 = new ad((View)this.nativeAdView, this.sdk, (ad.a)this.viewableVideoMRC50Callback);
                ad4.a(0, 50.0f, 50.0f, TimeUnit.SECONDS.toMillis(2L), this.videoView);
            }
            if ((list = this.jsTrackers) != null && list.size() > 0) {
                if (((Boolean)this.sdk.a(com.applovin.impl.sdk.c.b.gG)).booleanValue()) {
                    for (String string : this.jsTrackers) {
                        this.sdk.W().a(string);
                    }
                } else {
                    String string = (String)this.jsTrackers.get(0);
                    if (StringUtils.isValidString(string)) {
                        final d d2 = new d(null, this.sdk, view.getContext());
                        AppLovinNetworkBridge.webviewLoadData((WebView)d2, (String)string, (String)"text/html", (String)"UTF-8");
                        AppLovinSdkUtils.runOnUiThreadDelayed((Runnable)new Runnable(){

                            public void run() {
                                d2.stopLoading();
                            }
                        }, (long)TimeUnit.SECONDS.toMillis(5L));
                    }
                }
            }
            for (l l2 : this.impressionRequests) {
                this.sdk.ah().dispatchPostbackRequest(l2, null);
            }
            this.adEventTracker.a(view);
            this.adEventTracker.d();
        }
    }

    public void destroy() {
        this.unregisterViewsForInteraction();
        this.eventListener = null;
        this.adEventTracker.e();
    }

    public e getAdEventTracker() {
        return this.adEventTracker;
    }

    @Override
    public long getAdIdNumber() {
        return this.getLongFromAdObject("ad_id", -1L);
    }

    public String getAdvertiser() {
        return this.advertiser;
    }

    public String getBody() {
        return this.body;
    }

    public String getCachePrefix() {
        return this.getStringFromAdObject("cache_prefix", null);
    }

    public String getCallToAction() {
        return this.callToAction;
    }

    public Bundle getDirectDownloadParameters() {
        JSONObject jSONObject = this.getJsonObjectFromAdObject("ah_parameters", null);
        Bundle bundle = null;
        if (jSONObject != null) {
            bundle = JsonUtils.toBundle((JSONObject)jSONObject);
        }
        return bundle;
    }

    public String getDirectDownloadToken() {
        return this.getStringFromAdObject("ah_dd_token", null);
    }

    public Uri getIconUri() {
        return this.iconUri;
    }

    public Uri getMainImageUri() {
        return this.mainImageUri;
    }

    public AppLovinMediaView getMediaView() {
        return this.mediaView;
    }

    @Override
    public String getOpenMeasurementContentUrl() {
        return this.getStringFromAdObject("omid_content_url", null);
    }

    @Override
    public String getOpenMeasurementCustomReferenceData() {
        return this.getStringFromAdObject("omid_custom_ref_data", "");
    }

    /*
     * Exception decompiling
     */
    @Override
    public List<VerificationScriptResource> getOpenMeasurementVerificationScriptResources() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 6[FORLOOP]
        // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public AppLovinOptionsView getOptionsView() {
        return this.optionsView;
    }

    public Uri getPrivacyDestinationUri() {
        return this.privacyDestinationUri;
    }

    public Uri getPrivacyIconUri() {
        return this.privacyIconUri;
    }

    public Double getStarRating() {
        return this.starRating;
    }

    public String getTitle() {
        return this.title;
    }

    public String getType() {
        return this.getStringFromAdObject("type", AD_RESPONSE_TYPE_UNDEFINED);
    }

    public com.applovin.impl.c.a getVastAd() {
        return this.vastAd;
    }

    protected void handleNativeAdClick(final Uri uri, final Uri uri2, final Context context) {
        for (String string : this.clickTrackingUrls) {
            this.sdk.ah().dispatchPostbackAsync(string, null);
        }
        com.applovin.impl.sdk.utils.o.a(this.eventListener, this);
        if (this.isDirectDownloadEnabled()) {
            this.sdk.af().startDirectInstallOrDownloadProcess(this, false, new ArrayService.DirectDownloadListener(){

                @Override
                public void onAppDetailsDismissed() {
                }

                @Override
                public void onAppDetailsDisplayed() {
                }

                @Override
                public void onFailure() {
                    AppLovinNativeAdImpl.this.launchUri(uri, uri2, context);
                }
            });
            return;
        }
        this.launchUri(uri, uri2, context);
    }

    public boolean isDirectDownloadEnabled() {
        return StringUtils.isValidString(this.getDirectDownloadToken());
    }

    @Override
    public boolean isOpenMeasurementEnabled() {
        return this.getBooleanFromAdObject("omsdk_enabled", false);
    }

    public void onClick(View view) {
        this.sdk.F();
        if (y.a()) {
            this.sdk.F().b(this.tag, "Handle view clicked");
        }
        this.sdk.v().maybeSubmitPersistentPostbacks(this.getDirectClickTrackingPostbacks());
        this.handleNativeAdClick(this.clickDestinationUri, this.clickDestinationBackupUri, view.getContext());
    }

    public void registerViewsForInteraction(List<View> list, ViewGroup viewGroup) {
        this.nativeAdView = viewGroup;
        if (h.c() && this.nativeAdView.isAttachedToWindow()) {
            this.maybeHandleOnAttachedToWindow((View)this.nativeAdView);
        } else if (!h.c() && this.nativeAdView.getParent() != null) {
            this.maybeHandleOnAttachedToWindow((View)this.nativeAdView);
        } else {
            this.nativeAdView.addOnAttachStateChangeListener((View.OnAttachStateChangeListener)this.onAttachStateChangeHandler);
        }
        this.sdk.F();
        if (y.a()) {
            y y2 = this.sdk.F();
            String string = this.tag;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Registered ad view for impressions: ");
            stringBuilder.append((Object)this.nativeAdView);
            y2.b(string, stringBuilder.toString());
        }
        if (this.clickDestinationUri == null && this.clickDestinationBackupUri == null) {
            this.sdk.F();
            if (y.a()) {
                this.sdk.F().b(this.tag, "Skipping click registration - no click URLs provided");
            }
            return;
        }
        for (View view : list) {
            if (view.hasOnClickListeners()) {
                this.sdk.F();
                if (y.a()) {
                    y y3 = this.sdk.F();
                    String string = this.tag;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("View has an onClickListener already - ");
                    stringBuilder.append((Object)view);
                    y3.d(string, stringBuilder.toString());
                }
            }
            if (!view.isClickable()) {
                this.sdk.F();
                if (y.a()) {
                    y y4 = this.sdk.F();
                    String string = this.tag;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("View is not clickable - ");
                    stringBuilder.append((Object)view);
                    y4.d(string, stringBuilder.toString());
                }
            }
            if (!view.isEnabled()) {
                this.sdk.F();
                if (y.a()) {
                    y y5 = this.sdk.F();
                    String string = this.tag;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("View is not enabled - ");
                    stringBuilder.append((Object)view);
                    y5.e(string, stringBuilder.toString());
                }
            }
            if (view instanceof Button) {
                this.sdk.F();
                if (y.a()) {
                    y y6 = this.sdk.F();
                    String string = this.tag;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Registering click for button: ");
                    stringBuilder.append((Object)view);
                    y6.b(string, stringBuilder.toString());
                }
            } else {
                this.sdk.F();
                if (y.a()) {
                    y y7 = this.sdk.F();
                    String string = this.tag;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Registering click for view: ");
                    stringBuilder.append((Object)view);
                    y7.b(string, stringBuilder.toString());
                }
            }
            view.setOnClickListener((View.OnClickListener)this);
            this.registeredViews.add((Object)view);
        }
        this.sdk.F();
        if (y.a()) {
            y y8 = this.sdk.F();
            String string = this.tag;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Registered views: ");
            stringBuilder.append(this.registeredViews);
            y8.b(string, stringBuilder.toString());
        }
    }

    public void setEventListener(AppLovinNativeAdEventListener appLovinNativeAdEventListener) {
        this.eventListener = appLovinNativeAdEventListener;
    }

    public void setIconUri(Uri uri) {
        this.iconUri = uri;
    }

    public void setMainImageUri(Uri uri) {
        this.mainImageUri = uri;
    }

    public void setPrivacyIconUri(Uri uri) {
        this.privacyIconUri = uri;
    }

    public void setUpNativeAdViewComponents() {
        com.applovin.impl.c.a a2 = this.vastAd;
        if (a2 != null && a2.hasVideoUrl()) {
            try {
                o o2 = this.sdk;
                this.mediaView = new AppLovinVastMediaView(this, o2, o.au());
            }
            catch (Throwable throwable) {
                this.sdk.F();
                if (y.a()) {
                    this.sdk.F().a(this.tag, "Failed to create ExoPlayer VAST media view. Falling back to static image for media view.", throwable);
                }
                this.sdk.ag().a(TAG, "createExoPlayerVASTMediaView", throwable);
                o o3 = this.sdk;
                this.mediaView = new AppLovinMediaView(this, o3, o.au());
            }
        } else {
            o o4 = this.sdk;
            this.mediaView = new AppLovinMediaView(this, o4, o.au());
        }
        if (this.privacyDestinationUri != null) {
            o o5 = this.sdk;
            this.optionsView = new AppLovinOptionsView(this, o5, o.au());
            return;
        }
        this.sdk.F();
        if (y.a()) {
            this.sdk.F().b(this.tag, "Privacy icon will not render because no native ad privacy URL is provided.");
        }
    }

    public void setVideoView(View view) {
        this.videoView = view;
    }

    public boolean shouldInjectOpenMeasurementScriptDuringCaching() {
        return false;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppLovinNativeAd{adIdNumber=");
        stringBuilder.append(this.getAdIdNumber());
        stringBuilder.append(" - ");
        stringBuilder.append(this.getTitle());
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    public void unregisterViewsForInteraction() {
        ad ad2;
        AppLovinMediaView appLovinMediaView;
        ad ad3;
        AppLovinOptionsView appLovinOptionsView;
        ViewGroup viewGroup;
        Iterator iterator = this.registeredViews.iterator();
        while (iterator.hasNext()) {
            ((View)iterator.next()).setOnClickListener(null);
        }
        this.sdk.F();
        if (y.a()) {
            y y2 = this.sdk.F();
            String string = this.tag;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unregistered views: ");
            stringBuilder.append(this.registeredViews);
            y2.b(string, stringBuilder.toString());
        }
        this.registeredViews.clear();
        ad ad4 = this.viewableMRC50Tracker;
        if (ad4 != null) {
            ad4.a();
        }
        if ((ad2 = this.viewableMRC100Tracker) != null) {
            ad2.a();
        }
        if ((ad3 = this.viewableVideoMRC50Tracker) != null) {
            ad3.a();
        }
        if ((viewGroup = this.nativeAdView) != null) {
            viewGroup.removeOnAttachStateChangeListener((View.OnAttachStateChangeListener)this.onAttachStateChangeHandler);
            this.nativeAdView = null;
        }
        if ((appLovinMediaView = this.mediaView) != null) {
            appLovinMediaView.destroy();
        }
        if ((appLovinOptionsView = this.optionsView) != null) {
            appLovinOptionsView.destroy();
        }
    }

    public static class Builder {
        private final JSONObject adObject;
        private String advertiser;
        private String body;
        private String callToAction;
        private Uri clickDestinationBackupUri;
        private Uri clickDestinationUri;
        private List<String> clickTrackingUrls;
        private final JSONObject fullResponse;
        private Uri iconUri;
        private List<l> impressionRequests;
        private List<String> jsTrackers;
        private Uri mainImageUri;
        private Uri privacyDestinationUri;
        private Uri privacyIconUri;
        private final o sdk;
        private Double starRating;
        private String title;
        private com.applovin.impl.c.a vastAd;
        private List<l> viewableMRC100Requests;
        private List<l> viewableMRC50Requests;
        private List<l> viewableVideo50Requests;

        public Builder(JSONObject jSONObject, JSONObject jSONObject2, o o2) {
            this.adObject = jSONObject;
            this.fullResponse = jSONObject2;
            this.sdk = o2;
        }

        public AppLovinNativeAdImpl build() {
            return new AppLovinNativeAdImpl(this);
        }

        public Builder setAdvertiser(String string) {
            this.advertiser = string;
            return this;
        }

        public Builder setBody(String string) {
            this.body = string;
            return this;
        }

        public Builder setCallToAction(String string) {
            this.callToAction = string;
            return this;
        }

        public Builder setClickDestinationBackupUri(Uri uri) {
            this.clickDestinationBackupUri = uri;
            return this;
        }

        public Builder setClickDestinationUri(Uri uri) {
            this.clickDestinationUri = uri;
            return this;
        }

        public Builder setClickTrackingUrls(List<String> list) {
            this.clickTrackingUrls = list;
            return this;
        }

        public Builder setIconUri(Uri uri) {
            this.iconUri = uri;
            return this;
        }

        public Builder setImpressionRequests(List<l> list) {
            this.impressionRequests = list;
            return this;
        }

        public Builder setJsTrackers(List<String> list) {
            this.jsTrackers = list;
            return this;
        }

        public Builder setMainImageUri(Uri uri) {
            this.mainImageUri = uri;
            return this;
        }

        public Builder setPrivacyDestinationUri(Uri uri) {
            this.privacyDestinationUri = uri;
            return this;
        }

        public Builder setPrivacyIconUri(Uri uri) {
            this.privacyIconUri = uri;
            return this;
        }

        public Builder setStarRating(Double d2) {
            this.starRating = d2;
            return this;
        }

        public Builder setTitle(String string) {
            this.title = string;
            return this;
        }

        public Builder setVastAd(com.applovin.impl.c.a a2) {
            this.vastAd = a2;
            return this;
        }

        public Builder setViewableMRC100Requests(List<l> list) {
            this.viewableMRC100Requests = list;
            return this;
        }

        public Builder setViewableMRC50Requests(List<l> list) {
            this.viewableMRC50Requests = list;
            return this;
        }

        public Builder setViewableVideo50Requests(List<l> list) {
            this.viewableVideo50Requests = list;
            return this;
        }
    }

    private static class a
    implements View.OnAttachStateChangeListener {
        private final AppLovinNativeAdImpl a;

        public a(AppLovinNativeAdImpl appLovinNativeAdImpl) {
            this.a = appLovinNativeAdImpl;
        }

        public AppLovinNativeAdImpl a() {
            return this.a;
        }

        protected boolean a(Object object) {
            return object instanceof a;
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof a)) {
                return false;
            }
            a a2 = (a)object;
            if (!a2.a(this)) {
                return false;
            }
            AppLovinNativeAdImpl appLovinNativeAdImpl = this.a();
            AppLovinNativeAdImpl appLovinNativeAdImpl2 = a2.a();
            return !(appLovinNativeAdImpl == null ? appLovinNativeAdImpl2 != null : !appLovinNativeAdImpl.equals((Object)appLovinNativeAdImpl2));
        }

        public int hashCode() {
            AppLovinNativeAdImpl appLovinNativeAdImpl = this.a();
            int n2 = appLovinNativeAdImpl == null ? 43 : appLovinNativeAdImpl.hashCode();
            return 59 + n2;
        }

        public void onViewAttachedToWindow(View view) {
            this.a.maybeHandleOnAttachedToWindow(view);
        }

        public void onViewDetachedFromWindow(View view) {
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("AppLovinNativeAdImpl.OnAttachStateChangeHandler(ad=");
            stringBuilder.append((Object)this.a());
            stringBuilder.append(")");
            return stringBuilder.toString();
        }
    }

    private class b
    implements ad.a {
        private final List<l> b;

        public b(List<l> list) {
            this.b = list;
        }

        public List<l> a() {
            return this.b;
        }

        protected boolean a(Object object) {
            return object instanceof b;
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof b)) {
                return false;
            }
            b b2 = (b)object;
            if (!b2.a(this)) {
                return false;
            }
            List<l> list = this.a();
            List<l> list2 = b2.a();
            return !(list == null ? list2 != null : !list.equals(list2));
        }

        public int hashCode() {
            List<l> list = this.a();
            int n2 = list == null ? 43 : list.hashCode();
            return 59 + n2;
        }

        public void onLogVisibilityImpression() {
            for (l l2 : this.b) {
                AppLovinNativeAdImpl.this.sdk.ah().dispatchPostbackRequest(l2, null);
            }
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("AppLovinNativeAdImpl.VisibilityCallback(requests=");
            stringBuilder.append(this.a());
            stringBuilder.append(")");
            return stringBuilder.toString();
        }
    }

}

