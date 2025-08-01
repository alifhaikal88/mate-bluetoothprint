/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.content.IntentFilter
 *  android.os.Bundle
 *  android.text.TextUtils
 *  android.util.Log
 *  android.view.ViewGroup
 *  androidx.lifecycle.Lifecycle
 *  com.applovin.impl.sdk.f
 *  com.applovin.mediation.MaxAd
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.MaxAdListener
 *  com.applovin.mediation.MaxAdRevenueListener
 *  com.applovin.mediation.MaxAdViewAdListener
 *  com.applovin.mediation.MaxError
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Float
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 *  java.util.concurrent.atomic.AtomicReference
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.applovin.impl.mediation.MaxAdapterParametersImpl;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.a.c;
import com.applovin.impl.mediation.a.g;
import com.applovin.impl.mediation.a.h;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.mediation.d;
import com.applovin.impl.mediation.e;
import com.applovin.impl.mediation.f;
import com.applovin.impl.mediation.g;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.l;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.v;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

public class MediationServiceImpl
implements AppLovinBroadcastManager.Receiver {
    private final o a;
    private final y b;
    private final AtomicReference<JSONObject> c = new AtomicReference();

    public MediationServiceImpl(o o2) {
        this.a = o2;
        this.b = o2.F();
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.render_process_gone"));
    }

    private g a(c c2) {
        g g2 = c2.m();
        if (g2 == null) {
            this.a.V().a(false);
            if (y.a()) {
                y y2 = this.b;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to show ");
                stringBuilder.append((Object)c2);
                stringBuilder.append(": adapter not found");
                y2.d("MediationService", stringBuilder.toString());
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("There may be an integration problem with the adapter for ad unit id '");
            stringBuilder.append(c2.getAdUnitId());
            stringBuilder.append("'. Please check if you have a supported version of that SDK integrated into your project.");
            y.j("MediationService", stringBuilder.toString());
            throw new IllegalStateException("Could not find adapter for provided ad");
        }
        return g2;
    }

    private void a(com.applovin.impl.mediation.a.a a2) {
        this.a.X().a(a2, "DID_LOAD");
        if (a2.i().endsWith("load")) {
            this.a.X().a(a2);
        }
        HashMap hashMap = new HashMap(3);
        hashMap.put((Object)"{LOAD_TIME_MS}", (Object)String.valueOf((long)a2.A()));
        if (a2.getFormat().isFullscreenAd()) {
            v.a a3 = this.a.V().b(a2.getAdUnitId());
            hashMap.put((Object)"{SHOW_ATTEMPT_COUNT}", (Object)String.valueOf((int)a3.b()));
            hashMap.put((Object)"{SHOW_ATTEMPT_TIMESTAMP_MS}", (Object)String.valueOf((long)a3.a()));
        }
        this.a("load", (Map<String, String>)hashMap, a2);
    }

    private void a(com.applovin.impl.mediation.a.a a2, a.a a3) {
        this.a.X().a(a2, "DID_CLICKED");
        this.a.X().a(a2, "DID_CLICK");
        if (a2.i().endsWith("click")) {
            this.a.X().a(a2);
            com.applovin.impl.sdk.utils.o.a(a3, (MaxAd)a2);
        }
        HashMap hashMap = new HashMap(1);
        String string2 = StringUtils.emptyIfNull(this.a.q());
        if (!this.a.a(b.el).booleanValue()) {
            string2 = "";
        }
        hashMap.put((Object)"{CUID}", (Object)string2);
        this.a("mclick", (Map<String, String>)hashMap, a2);
    }

    private void a(com.applovin.impl.mediation.a.a a2, MaxError maxError, MaxAdListener maxAdListener) {
        this.a(maxError, a2);
        this.destroyAd(a2);
        com.applovin.impl.sdk.utils.o.a(maxAdListener, a2.getAdUnitId(), maxError);
    }

    private void a(c c2, a.a a2) {
        this.a.V().a(false);
        this.a(c2, (MaxAdListener)a2);
        if (y.a()) {
            this.b.b("MediationService", "Scheduling impression for ad manually...");
        }
        this.processRawAdImpressionPostback(c2, a2);
    }

    private void a(final c c2, final MaxAdListener maxAdListener) {
        final long l2 = this.a.a(com.applovin.impl.sdk.c.a.F);
        if (l2 <= 0L) {
            return;
        }
        Runnable runnable = new Runnable(){

            public void run() {
                if (c2.E().get()) {
                    return;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Ad (");
                stringBuilder.append(c2.ad());
                stringBuilder.append(") has not been displayed after ");
                stringBuilder.append(l2);
                stringBuilder.append("ms. Failing ad display...");
                String string2 = stringBuilder.toString();
                y.j("MediationService", string2);
                MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-1, string2);
                MediationServiceImpl.this.b(c2, maxErrorImpl, maxAdListener);
                MediationServiceImpl.this.a.V().b(c2);
            }
        };
        AppLovinSdkUtils.runOnUiThreadDelayed((Runnable)runnable, (long)l2);
    }

    private void a(MaxError maxError, com.applovin.impl.mediation.a.a a2) {
        HashMap hashMap = new HashMap(3);
        hashMap.put((Object)"{LOAD_TIME_MS}", (Object)String.valueOf((long)a2.A()));
        if (a2.getFormat().isFullscreenAd()) {
            v.a a3 = this.a.V().b(a2.getAdUnitId());
            hashMap.put((Object)"{SHOW_ATTEMPT_COUNT}", (Object)String.valueOf((int)a3.b()));
            hashMap.put((Object)"{SHOW_ATTEMPT_TIMESTAMP_MS}", (Object)String.valueOf((long)a3.a()));
        }
        this.a("mlerr", (Map<String, String>)hashMap, maxError, a2);
    }

    private void a(MaxError maxError, com.applovin.impl.mediation.a.a a2, boolean bl) {
        this.a("mierr", (Map<String, String>)Collections.EMPTY_MAP, maxError, a2, bl);
    }

    private void a(String string2, h h2, g g2) {
        HashMap hashMap = new HashMap(2);
        CollectionUtils.putStringIfValid("{ADAPTER_VERSION}", g2.i(), (Map)hashMap);
        CollectionUtils.putStringIfValid("{SDK_VERSION}", g2.h(), (Map)hashMap);
        this.a("serr", (Map<String, String>)hashMap, new MaxErrorImpl(string2), h2);
    }

    private void a(String string2, Map<String, String> map, com.applovin.impl.mediation.a.f f2) {
        this.a(string2, map, null, f2);
    }

    private void a(String string2, Map<String, String> map, MaxError maxError, com.applovin.impl.mediation.a.f f2) {
        this.a(string2, map, maxError, f2, true);
    }

    private void a(String string2, Map<String, String> map, MaxError maxError, com.applovin.impl.mediation.a.f f2, boolean bl) {
        Map<String, String> map2 = CollectionUtils.map(map);
        String string3 = "";
        String string4 = bl ? StringUtils.emptyIfNull(f2.getPlacement()) : string3;
        map2.put((Object)"{PLACEMENT}", (Object)string4);
        String string5 = bl ? StringUtils.emptyIfNull(f2.aq()) : string3;
        map2.put((Object)"{CUSTOM_DATA}", (Object)string5);
        if (f2 instanceof com.applovin.impl.mediation.a.a) {
            com.applovin.impl.mediation.a.a a2 = (com.applovin.impl.mediation.a.a)f2;
            if (bl) {
                string3 = StringUtils.emptyIfNull(a2.getCreativeId());
            }
            map2.put((Object)"{CREATIVE_ID}", (Object)string3);
        }
        com.applovin.impl.mediation.c.d d2 = new com.applovin.impl.mediation.c.d(string2, map2, maxError, f2, this.a, bl);
        this.a.G().a(d2, r.b.n);
    }

    private void b(com.applovin.impl.mediation.a.a a2, MaxError maxError, MaxAdListener maxAdListener) {
        this.a.X().a(a2, "DID_FAIL_DISPLAY");
        this.a(maxError, a2, true);
        if (a2.E().compareAndSet(false, true)) {
            com.applovin.impl.sdk.utils.o.a(maxAdListener, (MaxAd)a2, maxError);
        }
    }

    private void b(c c2) {
        if (c2.getFormat() == MaxAdFormat.REWARDED || c2.getFormat() == MaxAdFormat.REWARDED_INTERSTITIAL) {
            com.applovin.impl.mediation.c.h h2 = new com.applovin.impl.mediation.c.h(c2, this.a);
            this.a.G().a(h2, r.b.t);
        }
    }

    public void collectSignal(String string2, MaxAdFormat maxAdFormat, final h h2, Context context, final g.a a2) {
        if (h2 != null) {
            if (context != null) {
                if (a2 != null) {
                    boolean bl = h2.b();
                    final g g2 = this.a.ak().a(h2, bl);
                    if (g2 != null) {
                        Activity activity = context instanceof Activity ? (Activity)context : this.a.at();
                        MaxAdapterParametersImpl maxAdapterParametersImpl = MaxAdapterParametersImpl.a(h2, string2, maxAdFormat);
                        if (this.a.a(com.applovin.impl.sdk.c.a.Q).booleanValue()) {
                            this.a.al().a(h2, activity);
                        }
                        MaxSignalCollectionListener maxSignalCollectionListener = new MaxSignalCollectionListener(){

                            @Override
                            public void onSignalCollected(String string2) {
                                a2.a(com.applovin.impl.mediation.a.g.a(h2, g2, string2));
                                g2.j();
                            }

                            @Override
                            public void onSignalCollectionFailed(String string2) {
                                MediationServiceImpl.this.a(string2, h2, g2);
                                a2.a(com.applovin.impl.mediation.a.g.b(h2, g2, string2));
                                g2.j();
                            }
                        };
                        if (h2.a()) {
                            if (this.a.al().a(h2)) {
                                if (y.a()) {
                                    y y2 = this.b;
                                    StringBuilder stringBuilder = new StringBuilder();
                                    stringBuilder.append("Collecting signal for now-initialized adapter: ");
                                    stringBuilder.append(g2.d());
                                    y2.b("MediationService", stringBuilder.toString());
                                }
                                g2.a(maxAdapterParametersImpl, h2, activity, maxSignalCollectionListener);
                                return;
                            }
                            if (y.a()) {
                                y y3 = this.b;
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("Skip collecting signal for not-initialized adapter: ");
                                stringBuilder.append(g2.d());
                                y3.e("MediationService", stringBuilder.toString());
                            }
                            a2.a(com.applovin.impl.mediation.a.g.a(h2, "Adapter not initialized yet"));
                            return;
                        }
                        if (y.a()) {
                            y y4 = this.b;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Collecting signal for adapter: ");
                            stringBuilder.append(g2.d());
                            y4.b("MediationService", stringBuilder.toString());
                        }
                        g2.a(maxAdapterParametersImpl, h2, activity, maxSignalCollectionListener);
                        return;
                    }
                    a2.a(com.applovin.impl.mediation.a.g.a(h2, "Could not load adapter"));
                    return;
                }
                throw new IllegalArgumentException("No callback specified");
            }
            throw new IllegalArgumentException("No context specified");
        }
        throw new IllegalArgumentException("No spec specified");
    }

    public void destroyAd(MaxAd maxAd) {
        g g2;
        com.applovin.impl.mediation.a.a a2;
        if (!(maxAd instanceof com.applovin.impl.mediation.a.a)) {
            return;
        }
        if (y.a()) {
            y y2 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Destroying ");
            stringBuilder.append((Object)maxAd);
            y2.c("MediationService", stringBuilder.toString());
        }
        if ((g2 = (a2 = (com.applovin.impl.mediation.a.a)maxAd).m()) != null) {
            g2.j();
            a2.G();
        }
        this.a.aj().b(a2.j());
    }

    public JSONObject getAndResetCustomPostBodyData() {
        return (JSONObject)this.c.getAndSet(null);
    }

    public void loadAd(String string2, String string3, MaxAdFormat maxAdFormat, d.a a2, Map<String, Object> map, Map<String, Object> map2, Context context, a.a a3) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            if (context != null) {
                if (a3 != null) {
                    if (TextUtils.isEmpty((CharSequence)this.a.u())) {
                        y.j("AppLovinSdk", "Mediation provider is null. Please set AppLovin SDK mediation provider via AppLovinSdk.getInstance(context).setMediationProvider()");
                    }
                    if (!this.a.d()) {
                        y.h("AppLovinSdk", "Attempted to load ad before SDK initialization. Please wait until after the SDK has initialized, e.g. AppLovinSdk.initializeSdk(Context, SdkInitializationListener).");
                    }
                    this.a.a();
                    if (string2.length() != 16 && !string2.startsWith("test_mode") && !this.a.ax().startsWith("05TMD")) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Please double-check the ad unit ");
                        stringBuilder.append(string2);
                        stringBuilder.append(" for ");
                        stringBuilder.append(maxAdFormat.getLabel());
                        stringBuilder.append(" : ");
                        stringBuilder.append(Log.getStackTraceString((Throwable)new Throwable("")));
                        y.j("MediationService", stringBuilder.toString());
                    }
                    if (this.a.a(maxAdFormat)) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Ad load failed due to disabled ad format ");
                        stringBuilder.append(maxAdFormat.getLabel());
                        y.j("MediationService", stringBuilder.toString());
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("Disabled ad format ");
                        stringBuilder2.append(maxAdFormat.getLabel());
                        com.applovin.impl.sdk.utils.o.a((MaxAdListener)a3, string2, (MaxError)new MaxErrorImpl(-1, stringBuilder2.toString()));
                        return;
                    }
                    com.applovin.impl.sdk.utils.o.a(a3, string2, true, true);
                    this.a.ar().a(string2, string3, maxAdFormat, a2, map, map2, context, a3);
                    return;
                }
                throw new IllegalArgumentException("No listener specified");
            }
            throw new IllegalArgumentException("No context specified");
        }
        throw new IllegalArgumentException("No ad unit ID specified");
    }

    public void loadThirdPartyMediatedAd(String string2, com.applovin.impl.mediation.a.a a2, Activity activity, a.a a3) {
        if (a2 != null) {
            if (y.a()) {
                y y2 = this.b;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Loading ");
                stringBuilder.append((Object)a2);
                stringBuilder.append("...");
                y2.b("MediationService", stringBuilder.toString());
            }
            this.a.X().a(a2, "WILL_LOAD");
            g g2 = this.a.ak().a(a2);
            if (g2 != null) {
                MaxAdapterParametersImpl maxAdapterParametersImpl = MaxAdapterParametersImpl.a(a2);
                if (this.a.a(com.applovin.impl.sdk.c.a.R).booleanValue()) {
                    this.a.al().a(a2, activity);
                }
                com.applovin.impl.mediation.a.a a4 = a2.a(g2);
                g2.a(string2, a4);
                a4.B();
                g2.a(string2, maxAdapterParametersImpl, a4, activity, new a(a4, a3));
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to load ");
            stringBuilder.append((Object)a2);
            stringBuilder.append(": adapter not loaded");
            String string3 = stringBuilder.toString();
            y.j("MediationService", string3);
            this.a(a2, new MaxErrorImpl(-5001, string3), a3);
            return;
        }
        throw new IllegalArgumentException("No mediated ad specified");
    }

    @Override
    public void onReceive(Intent intent, Map<String, Object> map) {
        Object object;
        if ("com.applovin.render_process_gone".equals((Object)intent.getAction()) && (object = this.a.V().c()) instanceof com.applovin.impl.mediation.a.a) {
            com.applovin.impl.mediation.a.a a2 = (com.applovin.impl.mediation.a.a)object;
            this.a(MaxAdapterError.WEBVIEW_ERROR, a2, true);
        }
    }

    public void processAdDisplayErrorPostbackForUserError(MaxError maxError, com.applovin.impl.mediation.a.a a2) {
        this.a(maxError, a2, false);
    }

    public void processAdLossPostback(com.applovin.impl.mediation.a.a a2, Float f2) {
        String string2 = f2 != null ? f2.toString() : "";
        HashMap hashMap = new HashMap(1);
        hashMap.put((Object)"{MBR}", (Object)string2);
        this.a("mloss", (Map<String, String>)hashMap, a2);
    }

    public void processAdapterInitializationPostback(com.applovin.impl.mediation.a.f f2, long l2, MaxAdapter.InitializationStatus initializationStatus, String string2) {
        HashMap hashMap = new HashMap(2);
        hashMap.put((Object)"{INIT_STATUS}", (Object)String.valueOf((int)initializationStatus.getCode()));
        hashMap.put((Object)"{INIT_TIME_MS}", (Object)String.valueOf((long)l2));
        this.a("minit", (Map<String, String>)hashMap, new MaxErrorImpl(string2), f2);
    }

    public void processCallbackAdImpressionPostback(com.applovin.impl.mediation.a.a a2, a.a a3) {
        if (a2.i().endsWith("cimp")) {
            this.a.X().a(a2);
            com.applovin.impl.sdk.utils.o.a(a3, (MaxAd)a2);
        }
        HashMap hashMap = new HashMap(1);
        String string2 = StringUtils.emptyIfNull(this.a.q());
        if (!this.a.a(b.el).booleanValue()) {
            string2 = "";
        }
        hashMap.put((Object)"{CUID}", (Object)string2);
        this.a("mcimp", (Map<String, String>)hashMap, a2);
    }

    public void processRawAdImpressionPostback(com.applovin.impl.mediation.a.a a2, a.a a3) {
        this.a.X().a(a2, "WILL_DISPLAY");
        if (a2.i().endsWith("mimp")) {
            this.a.X().a(a2);
            com.applovin.impl.sdk.utils.o.a(a3, (MaxAd)a2);
        }
        HashMap hashMap = new HashMap(2);
        if (a2 instanceof c) {
            hashMap.put((Object)"{TIME_TO_SHOW_MS}", (Object)String.valueOf((long)((c)a2).L()));
        }
        String string2 = StringUtils.emptyIfNull(this.a.q());
        if (!this.a.a(b.el).booleanValue()) {
            string2 = "";
        }
        hashMap.put((Object)"{CUID}", (Object)string2);
        this.a("mimp", (Map<String, String>)hashMap, a2);
    }

    public void processViewabilityAdImpressionPostback(com.applovin.impl.mediation.a.e e2, long l2, a.a a2) {
        if (e2.i().endsWith("vimp")) {
            this.a.X().a(e2);
            com.applovin.impl.sdk.utils.o.a(a2, (MaxAd)e2);
        }
        HashMap hashMap = new HashMap(3);
        hashMap.put((Object)"{VIEWABILITY_FLAGS}", (Object)String.valueOf((long)l2));
        hashMap.put((Object)"{USED_VIEWABILITY_TIMER}", (Object)String.valueOf((boolean)e2.X()));
        String string2 = StringUtils.emptyIfNull(this.a.q());
        if (!this.a.a(b.el).booleanValue()) {
            string2 = "";
        }
        hashMap.put((Object)"{CUID}", (Object)string2);
        this.a("mvimp", (Map<String, String>)hashMap, e2);
    }

    public void setCustomPostBodyData(JSONObject jSONObject) {
        this.c.set((Object)jSONObject);
    }

    public void showFullscreenAd(final c c2, final Activity activity, final a.a a2) {
        if (c2 != null) {
            if (activity == null && MaxAdFormat.APP_OPEN != c2.getFormat()) {
                throw new IllegalArgumentException("No activity specified");
            }
            this.a.V().a(true);
            final g g2 = this.a(c2);
            long l2 = c2.M();
            if (y.a()) {
                y y2 = this.b;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Showing ad ");
                stringBuilder.append(c2.getAdUnitId());
                stringBuilder.append(" with delay of ");
                stringBuilder.append(l2);
                stringBuilder.append("ms...");
                y2.c("MediationService", stringBuilder.toString());
            }
            Runnable runnable = new Runnable(){

                public void run() {
                    c2.a(true);
                    MediationServiceImpl.this.b(c2);
                    g2.a(c2, activity);
                    MediationServiceImpl.this.a(c2, a2);
                }
            };
            AppLovinSdkUtils.runOnUiThreadDelayed((Runnable)runnable, (long)l2);
            return;
        }
        throw new IllegalArgumentException("No ad specified");
    }

    public void showFullscreenAd(final c c2, final ViewGroup viewGroup, final Lifecycle lifecycle, final Activity activity, final a.a a2) {
        if (c2 != null) {
            if (activity != null) {
                this.a.V().a(true);
                final g g2 = this.a(c2);
                long l2 = c2.M();
                if (y.a()) {
                    y y2 = this.b;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Showing ad ");
                    stringBuilder.append(c2.getAdUnitId());
                    stringBuilder.append(" with delay of ");
                    stringBuilder.append(l2);
                    stringBuilder.append("ms...");
                    y2.c("MediationService", stringBuilder.toString());
                }
                Runnable runnable = new Runnable(){

                    public void run() {
                        c2.a(true);
                        MediationServiceImpl.this.b(c2);
                        g2.a(c2, viewGroup, lifecycle, activity);
                        MediationServiceImpl.this.a(c2, a2);
                    }
                };
                AppLovinSdkUtils.runOnUiThreadDelayed((Runnable)runnable, (long)l2);
                return;
            }
            throw new IllegalArgumentException("No activity specified");
        }
        throw new IllegalArgumentException("No ad specified");
    }

    public class a
    implements a.a,
    MaxAdListener,
    MaxAdRevenueListener,
    MaxAdViewAdListener,
    MaxRewardedAdListener {
        private final com.applovin.impl.mediation.a.a b;
        private a.a c;

        public a(com.applovin.impl.mediation.a.a a2, a.a a3) {
            this.b = a2;
            this.c = a3;
        }

        public void a(a.a a2) {
            this.c = a2;
        }

        public void a(MaxAd maxAd, Bundle bundle) {
            this.b.a(bundle);
            this.b.D();
            MediationServiceImpl.this.a(this.b);
            com.applovin.impl.sdk.utils.o.a(this.c, maxAd);
        }

        public void a(MaxAd maxAd, MaxError maxError, Bundle bundle) {
            this.b.a(bundle);
            MediationServiceImpl.this.b(this.b, maxError, this.c);
            if ((maxAd.getFormat() == MaxAdFormat.REWARDED || maxAd.getFormat() == MaxAdFormat.REWARDED_INTERSTITIAL) && maxAd instanceof c) {
                ((c)maxAd).R();
            }
        }

        public void a(MaxAd maxAd, MaxReward maxReward, Bundle bundle) {
            this.b.a(bundle);
            com.applovin.impl.sdk.utils.o.a((MaxAdListener)this.c, maxAd, maxReward);
            com.applovin.impl.mediation.c.g g2 = new com.applovin.impl.mediation.c.g((c)maxAd, MediationServiceImpl.this.a);
            MediationServiceImpl.this.a.G().a(g2, r.b.t);
        }

        public void b(MaxAd maxAd, Bundle bundle) {
            this.b.a(bundle);
            MediationServiceImpl.this.b;
            if (y.a()) {
                MediationServiceImpl.this.b.b("MediationService", "Scheduling impression for ad via callback...");
            }
            MediationServiceImpl.this.processCallbackAdImpressionPostback(this.b, this.c);
            MediationServiceImpl.this.a.J().a(com.applovin.impl.sdk.d.f.c);
            MediationServiceImpl.this.a.J().a(com.applovin.impl.sdk.d.f.f);
            if (maxAd.getFormat().isFullscreenAd()) {
                c c2 = (c)maxAd;
                if (c2.W()) {
                    MediationServiceImpl.this.a.X().a(this.b, "DID_DISPLAY");
                    MediationServiceImpl.this.a.V().a(this.b);
                    com.applovin.impl.sdk.utils.o.b(this.c, maxAd);
                    return;
                }
                MediationServiceImpl.this.b;
                if (y.a()) {
                    y y2 = MediationServiceImpl.this.b;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Received ad display callback before attempting show");
                    String string2 = c2.u() ? " for hybrid ad" : "";
                    stringBuilder.append(string2);
                    y2.d("MediationService", stringBuilder.toString());
                    return;
                }
            } else {
                MediationServiceImpl.this.a.X().a(this.b, "DID_DISPLAY");
                com.applovin.impl.sdk.utils.o.b(this.c, maxAd);
            }
        }

        public void c(final MaxAd maxAd, Bundle bundle) {
            this.b.a(bundle);
            MediationServiceImpl.this.a.X().a((com.applovin.impl.mediation.a.a)maxAd, "DID_HIDE");
            long l2 = maxAd instanceof c ? ((c)maxAd).N() : 0L;
            AppLovinSdkUtils.runOnUiThreadDelayed((Runnable)new Runnable(){

                public void run() {
                    if (maxAd.getFormat().isFullscreenAd()) {
                        MediationServiceImpl.this.a.V().b((Object)maxAd);
                    }
                    com.applovin.impl.sdk.utils.o.c(a.this.c, maxAd);
                }
            }, (long)l2);
        }

        public void d(MaxAd maxAd, Bundle bundle) {
            this.b.a(bundle);
            MediationServiceImpl.this.a(this.b, this.c);
            com.applovin.impl.sdk.utils.o.d(this.c, maxAd);
        }

        public void e(MaxAd maxAd, Bundle bundle) {
            this.b.a(bundle);
            com.applovin.impl.sdk.utils.o.g(this.c, maxAd);
        }

        public void f(MaxAd maxAd, Bundle bundle) {
            this.b.a(bundle);
            com.applovin.impl.sdk.utils.o.h(this.c, maxAd);
        }

        public void onAdClicked(MaxAd maxAd) {
            this.d(maxAd, null);
        }

        public void onAdCollapsed(MaxAd maxAd) {
            this.f(maxAd, null);
        }

        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            this.a(maxAd, maxError, null);
        }

        public void onAdDisplayed(MaxAd maxAd) {
            this.b(maxAd, null);
        }

        public void onAdExpanded(MaxAd maxAd) {
            this.e(maxAd, null);
        }

        public void onAdHidden(MaxAd maxAd) {
            this.c(maxAd, null);
        }

        public void onAdLoadFailed(String string2, MaxError maxError) {
            this.b.D();
            MediationServiceImpl.this.a(this.b, maxError, this.c);
        }

        public void onAdLoaded(MaxAd maxAd) {
            this.a(maxAd, null);
        }

        @Override
        public void onAdRequestStarted(String string2) {
        }

        public void onAdRevenuePaid(MaxAd maxAd) {
        }

        @Override
        public void onRewardedVideoCompleted(MaxAd maxAd) {
            com.applovin.impl.sdk.utils.o.f(this.c, maxAd);
        }

        @Override
        public void onRewardedVideoStarted(MaxAd maxAd) {
            com.applovin.impl.sdk.utils.o.e(this.c, maxAd);
        }

        @Override
        public void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
            this.a(maxAd, maxReward, null);
        }

    }

}

