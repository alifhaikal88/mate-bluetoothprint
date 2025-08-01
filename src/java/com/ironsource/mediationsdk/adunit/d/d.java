/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  com.ironsource.mediationsdk.IronSource
 *  com.ironsource.mediationsdk.IronSource$AD_UNIT
 *  com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter
 *  com.ironsource.mediationsdk.adunit.b.b
 *  com.ironsource.mediationsdk.adunit.b.c
 *  com.ironsource.mediationsdk.adunit.b.d
 *  com.ironsource.mediationsdk.adunit.b.h
 *  com.ironsource.mediationsdk.adunit.b.j
 *  com.ironsource.mediationsdk.adunit.d.a.c
 *  com.ironsource.mediationsdk.adunit.d.a.c$a
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  com.ironsource.mediationsdk.model.Placement
 *  com.ironsource.mediationsdk.model.a
 *  java.lang.Integer
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Arrays
 *  java.util.Map
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.adunit.d;

import android.app.Activity;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.adunit.adapter.listener.NativeAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.b.b;
import com.ironsource.mediationsdk.adunit.b.h;
import com.ironsource.mediationsdk.adunit.b.j;
import com.ironsource.mediationsdk.adunit.d.a;
import com.ironsource.mediationsdk.adunit.d.a.c;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1={"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u00032\u00020\u0004B7\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0002\b\u0003\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0002\u0010\rJ\u0006\u0010\u0017\u001a\u00020\u0018J\u001c\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0018H\u0014J\u0018\u0010 \u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010!\u001a\u00020\u0018H\u0016R\"\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\u0013@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006\""}, d2={"Lcom/ironsource/mediationsdk/adunit/smash/NativeAdSmash;", "Lcom/ironsource/mediationsdk/adunit/smash/bases/BaseAdUnitSmash;", "Lcom/ironsource/mediationsdk/adunit/manager/listeners/AdUnitManagerListener;", "Lcom/ironsource/mediationsdk/adunit/adapter/listener/NativeAdListener;", "Lcom/ironsource/mediationsdk/adunit/events/AdUnitEventsInterface;", "adSmashData", "Lcom/ironsource/mediationsdk/adunit/smash/AdSmashData;", "adapter", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/listener/AdapterAdListener;", "placement", "Lcom/ironsource/mediationsdk/model/Placement;", "listener", "(Lcom/ironsource/mediationsdk/adunit/smash/AdSmashData;Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;Lcom/ironsource/mediationsdk/model/Placement;Lcom/ironsource/mediationsdk/adunit/manager/listeners/AdUnitManagerListener;)V", "<set-?>", "Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;", "adapterNativeAdData", "getAdapterNativeAdData", "()Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;", "nativeAdViewBinder", "getNativeAdViewBinder", "()Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;", "destroyNativeAd", "", "getEventsAdditionalDataMap", "", "", "", "event", "Lcom/ironsource/mediationsdk/adunit/events/AdUnitEvents;", "loadAdWithAdapter", "onAdLoadSuccess", "onAdOpened", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class d
extends c<com.ironsource.mediationsdk.adunit.c.b.c>
implements NativeAdListener,
com.ironsource.mediationsdk.adunit.b.c {
    public AdapterNativeAdData a;
    public AdapterNativeAdViewBinder b;

    public d(a a2, BaseAdAdapter<?, AdapterAdListener> baseAdAdapter, Placement placement, com.ironsource.mediationsdk.adunit.c.b.c c2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"adSmashData");
        super(a2, baseAdAdapter, new com.ironsource.mediationsdk.model.a(a2.c, a2.c.getNativeAdSettings(), IronSource.AD_UNIT.NATIVE_AD), c2);
        this.h = placement;
    }

    public final Map<String, Object> a(b b2) {
        Intrinsics.checkNotNullParameter((Object)b2, (String)"event");
        Map map = super.a(b2);
        if (this.h != null) {
            Intrinsics.checkNotNullExpressionValue((Object)map, (String)"data");
            map.put((Object)"placement", (Object)this.x());
        }
        Intrinsics.checkNotNullExpressionValue((Object)map, (String)"data");
        return map;
    }

    public final void a() {
        if (this.e instanceof AdapterNativeAdInterface) {
            j j2;
            if (ContextProvider.getInstance().getCurrentActiveActivity() != null) {
                BaseAdAdapter baseAdAdapter = this.e;
                Intrinsics.checkNotNull((Object)baseAdAdapter, (String)"null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface<com.ironsource.mediationsdk.adunit.adapter.listener.NativeAdListener>");
                AdapterNativeAdInterface adapterNativeAdInterface = (AdapterNativeAdInterface)baseAdAdapter;
                AdData adData = this.i;
                Intrinsics.checkNotNullExpressionValue((Object)adData, (String)"mCurrentAdData");
                Activity activity = ContextProvider.getInstance().getCurrentActiveActivity();
                Intrinsics.checkNotNullExpressionValue((Object)activity, (String)"getInstance().currentActiveActivity");
                adapterNativeAdInterface.loadAd(adData, activity, (AdapterAdListener)this);
                return;
            }
            IronLog.INTERNAL.error(this.b("activity must not be null"));
            com.ironsource.mediationsdk.adunit.b.d d2 = this.f;
            if (d2 != null && (j2 = d2.g) != null) {
                j2.n("activity must not be null");
            }
            return;
        }
        IronLog.INTERNAL.error(this.b("adapter not instance of AdapterNativeAdInterface"));
    }

    public final void c() {
        h h2;
        block6 : {
            IronLog.INTERNAL.verbose(this.o());
            this.a(c.a.a);
            if (this.e == null) {
                IronLog.INTERNAL.warning("mAdapter == null");
                return;
            }
            try {
                if (this.e instanceof AdapterNativeAdInterface) {
                    BaseAdAdapter baseAdAdapter = this.e;
                    Intrinsics.checkNotNull((Object)baseAdAdapter, (String)"null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface<*>");
                    AdapterNativeAdInterface adapterNativeAdInterface = (AdapterNativeAdInterface)baseAdAdapter;
                    AdData adData = this.i;
                    Intrinsics.checkNotNullExpressionValue((Object)adData, (String)"mCurrentAdData");
                    adapterNativeAdInterface.destroyAd(adData);
                } else {
                    IronLog.INTERNAL.error(this.b("adapter not instance of AdapterNativeAdInterface"));
                }
            }
            catch (Throwable throwable) {
                j j2;
                StringBuilder stringBuilder = new StringBuilder("destroyNativeAd - exception = ");
                stringBuilder.append(throwable.getLocalizedMessage());
                String string2 = stringBuilder.toString();
                IronLog.INTERNAL.error(this.b(string2));
                com.ironsource.mediationsdk.adunit.b.d d2 = this.f;
                if (d2 == null || (j2 = d2.g) == null) break block6;
                j2.n(string2);
            }
        }
        com.ironsource.mediationsdk.adunit.b.d d3 = this.f;
        if (d3 != null && (h2 = d3.c) != null) {
            Integer n2 = this.t();
            Intrinsics.checkNotNullExpressionValue((Object)n2, (String)"sessionDepth");
            h2.a(((Number)n2).intValue());
        }
    }

    @Override
    public final void onAdLoadSuccess(AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder adapterNativeAdViewBinder) {
        Intrinsics.checkNotNullParameter((Object)adapterNativeAdData, (String)"adapterNativeAdData");
        Intrinsics.checkNotNullParameter((Object)adapterNativeAdViewBinder, (String)"nativeAdViewBinder");
        this.a = adapterNativeAdData;
        this.b = adapterNativeAdViewBinder;
        this.onAdLoadSuccess();
    }

    @Override
    public final void onAdOpened() {
        IronLog.INTERNAL.verbose(this.w());
        if (this.g()) {
            super.onAdOpened();
            return;
        }
        if (this.g != c.a.g) {
            j j2;
            Object[] arrobject = new Object[]{this.o(), this.g};
            String string2 = String.format((String)"unexpected onAdOpened for %s, state - %s", (Object[])Arrays.copyOf((Object[])arrobject, (int)2));
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"format(format, *args)");
            com.ironsource.mediationsdk.adunit.b.d d2 = this.f;
            if (d2 != null && (j2 = d2.g) != null) {
                j2.m(string2);
            }
        }
    }
}

