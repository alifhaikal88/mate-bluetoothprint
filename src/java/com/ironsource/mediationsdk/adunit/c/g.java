/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.ironsource.mediationsdk.IronSourceSegment
 *  com.ironsource.mediationsdk.ads.nativead.internal.InternalNativeAdListener
 *  com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter
 *  com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo
 *  com.ironsource.mediationsdk.adunit.b.b
 *  com.ironsource.mediationsdk.adunit.b.d
 *  com.ironsource.mediationsdk.adunit.b.h
 *  com.ironsource.mediationsdk.adunit.b.j
 *  com.ironsource.mediationsdk.adunit.c.a.d
 *  com.ironsource.mediationsdk.adunit.c.d
 *  com.ironsource.mediationsdk.adunit.c.d$a
 *  com.ironsource.mediationsdk.adunit.c.d.a
 *  com.ironsource.mediationsdk.adunit.c.d.c
 *  com.ironsource.mediationsdk.adunit.c.d.e
 *  com.ironsource.mediationsdk.adunit.d.a.c
 *  com.ironsource.mediationsdk.adunit.e.c
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  com.ironsource.mediationsdk.model.Placement
 *  com.ironsource.mediationsdk.model.i
 *  com.ironsource.mediationsdk.services.a
 *  com.ironsource.mediationsdk.utils.j
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Arrays
 *  java.util.List
 *  java.util.Map
 *  java.util.UUID
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.adunit.c;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.ads.nativead.internal.InternalNativeAdListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.adunit.b.b;
import com.ironsource.mediationsdk.adunit.b.h;
import com.ironsource.mediationsdk.adunit.b.j;
import com.ironsource.mediationsdk.adunit.c.a.a;
import com.ironsource.mediationsdk.adunit.c.a.d;
import com.ironsource.mediationsdk.adunit.c.b.c;
import com.ironsource.mediationsdk.adunit.c.d;
import com.ironsource.mediationsdk.adunit.c.d.e;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.model.i;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1={"\u0000\u00a4\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\u00020\u0004BC\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\u0002\u0010\u0012J\b\u0010\u0017\u001a\u00020\u0018H\u0014J6\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00072\u0014\u0010\u001b\u001a\u0010\u0012\u0002\b\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u000bH\u0014J\u0006\u0010 \u001a\u00020!J\b\u0010\"\u001a\u00020\u000bH\u0014J\u0010\u0010#\u001a\u00020$2\u0006\u0010\u001a\u001a\u00020\u0007H\u0014J\u001c\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020'0&2\u0006\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020\u000bH\u0014J\b\u0010+\u001a\u00020\u0011H\u0014J\u0010\u0010,\u001a\u00020!2\b\u0010-\u001a\u0004\u0018\u00010.J\u001a\u0010/\u001a\u00020!2\b\u00100\u001a\u0004\u0018\u0001012\u0006\u00102\u001a\u00020\u0011H\u0014J \u00103\u001a\u00020!2\f\u00104\u001a\b\u0012\u0002\b\u0003\u0018\u0001052\b\u00106\u001a\u0004\u0018\u000107H\u0014J\u000e\u00108\u001a\u00020!2\u0006\u00109\u001a\u00020:J\b\u0010;\u001a\u00020!H\u0014J\b\u0010<\u001a\u00020\u0011H\u0014R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006="}, d2={"Lcom/ironsource/mediationsdk/adunit/manager/NativeAdManager;", "Lcom/ironsource/mediationsdk/adunit/manager/BaseAdUnitManager;", "Lcom/ironsource/mediationsdk/adunit/smash/NativeAdSmash;", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/listener/AdapterAdListener;", "Lcom/ironsource/mediationsdk/adunit/manager/listeners/AdUnitManagerListener;", "providersList", "", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", "configs", "Lcom/ironsource/mediationsdk/model/NativeAdConfigurations;", "userId", "", "publisherDataHolder", "Lcom/ironsource/mediationsdk/IronsourceObjectPublisherDataHolder;", "segment", "Lcom/ironsource/mediationsdk/IronSourceSegment;", "isOneToken", "", "(Ljava/util/List;Lcom/ironsource/mediationsdk/model/NativeAdConfigurations;Ljava/lang/String;Lcom/ironsource/mediationsdk/IronsourceObjectPublisherDataHolder;Lcom/ironsource/mediationsdk/IronSourceSegment;Z)V", "mObjectId", "Ljava/util/UUID;", "getMObjectId", "()Ljava/util/UUID;", "createAdUnitListenerWrapper", "Lcom/ironsource/mediationsdk/adunit/manager/wrappers/AdUnitListenerWrapper;", "createSmash", "providerSettings", "adapter", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;", "sessionDepth", "", "currentAuctionId", "destroyNativeAd", "", "getAdUnitPrefix", "getAdUnitSettings", "Lorg/json/JSONObject;", "getEventsAdditionalDataMap", "", "", "event", "Lcom/ironsource/mediationsdk/adunit/events/AdUnitEvents;", "getManagerName", "isAutomaticReloadInProgress", "loadNativeAd", "placement", "Lcom/ironsource/mediationsdk/model/Placement;", "sendOnLoadFailed", "error", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "isReload", "sendOnLoadSuccess", "smash", "Lcom/ironsource/mediationsdk/adunit/smash/bases/BaseAdUnitSmash;", "adInfo", "Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;", "setNativeAdListener", "nativeAdListener", "Lcom/ironsource/mediationsdk/ads/nativead/internal/InternalNativeAdListener;", "setupCallbackThrottlerDelayLoadFailureNotification", "shouldReportImpressionData", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class g
extends com.ironsource.mediationsdk.adunit.c.d<com.ironsource.mediationsdk.adunit.d.d, AdapterAdListener>
implements c {
    public final UUID a;

    public g(List<? extends NetworkSettings> list, i i2, String string, com.ironsource.mediationsdk.d.c c2, IronSourceSegment ironSourceSegment, boolean bl) {
        Intrinsics.checkNotNullParameter((Object)i2, (String)"configs");
        Intrinsics.checkNotNullParameter((Object)c2, (String)"publisherDataHolder");
        super((a)new d(string, list, i2), c2, ironSourceSegment, bl);
        this.a = UUID.randomUUID();
    }

    public final /* synthetic */ com.ironsource.mediationsdk.adunit.d.a.c a(NetworkSettings networkSettings, BaseAdAdapter baseAdAdapter, int n2, String string) {
        Intrinsics.checkNotNullParameter((Object)networkSettings, (String)"providerSettings");
        Intrinsics.checkNotNullParameter((Object)string, (String)"currentAuctionId");
        com.ironsource.mediationsdk.adunit.d.a a2 = new com.ironsource.mediationsdk.adunit.d.a(IronSource.AD_UNIT.NATIVE_AD, this.l.b(), n2, this.h, string, this.f, this.g, networkSettings, this.l.c);
        return new com.ironsource.mediationsdk.adunit.d.d(a2, baseAdAdapter, this.i, this);
    }

    public final Map<String, Object> a(b b2) {
        UUID uUID;
        Intrinsics.checkNotNullParameter((Object)b2, (String)"event");
        Map map = super.a(b2);
        Placement placement = this.i;
        if (placement != null) {
            Intrinsics.checkNotNullExpressionValue((Object)map, (String)"data");
            map.put((Object)"placement", (Object)placement.getPlacementName());
        }
        if ((uUID = this.a) != null) {
            Intrinsics.checkNotNullExpressionValue((Object)map, (String)"data");
            map.put((Object)"objectId", (Object)uUID);
        }
        Intrinsics.checkNotNullExpressionValue((Object)map, (String)"data");
        return map;
    }

    protected final JSONObject a(NetworkSettings networkSettings) {
        Intrinsics.checkNotNullParameter((Object)networkSettings, (String)"providerSettings");
        JSONObject jSONObject = networkSettings.getNativeAdSettings();
        Intrinsics.checkNotNullExpressionValue((Object)jSONObject, (String)"providerSettings.nativeAdSettings");
        return jSONObject;
    }

    public final void a(InternalNativeAdListener internalNativeAdListener) {
        Intrinsics.checkNotNullParameter((Object)internalNativeAdListener, (String)"nativeAdListener");
        this.a((com.ironsource.mediationsdk.adunit.c.d.a)new e(internalNativeAdListener));
    }

    protected final void a(com.ironsource.mediationsdk.adunit.d.a.c<?> c2, AdInfo adInfo) {
        if (c2 instanceof com.ironsource.mediationsdk.adunit.d.d) {
            com.ironsource.mediationsdk.adunit.c.d.a a2 = this.q;
            com.ironsource.mediationsdk.adunit.d.d d2 = (com.ironsource.mediationsdk.adunit.d.d)c2;
            a2.a(d2.a, d2.b, adInfo);
        }
    }

    protected final void a(IronSourceError ironSourceError, boolean bl) {
        this.q.a(ironSourceError);
    }

    public final void a(Placement placement) {
        String string;
        int n2;
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("placement = ");
        stringBuilder.append((Object)placement);
        ironLog.verbose(stringBuilder.toString());
        if (placement != null && !TextUtils.isEmpty((CharSequence)placement.getPlacementName())) {
            if (com.ironsource.mediationsdk.utils.j.a((Context)ContextProvider.getInstance().getApplicationContext(), (String)placement.getPlacementName(), (IronSource.AD_UNIT)this.l.a)) {
                Object[] arrobject = new Object[]{placement.getPlacementName()};
                string = String.format((String)"placement %s is capped", (Object[])Arrays.copyOf((Object[])arrobject, (int)1));
                Intrinsics.checkNotNullExpressionValue((Object)string, (String)"format(format, *args)");
                n2 = com.ironsource.mediationsdk.adunit.a.a.f(this.l.a);
            } else {
                n2 = 510;
                string = null;
            }
        } else {
            Object[] arrobject = new Object[1];
            String string2 = placement == null ? "placement is null" : "placement name is empty";
            arrobject[0] = string2;
            string = String.format((String)"can't load native ad - %s", (Object[])Arrays.copyOf((Object[])arrobject, (int)1));
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"format(format, *args)");
            n2 = com.ironsource.mediationsdk.adunit.a.a.b(this.l.a);
        }
        if (!TextUtils.isEmpty((CharSequence)string)) {
            IronLog.API.error(this.a(string));
            this.a(n2, string, false);
            return;
        }
        this.i = placement;
        this.i();
    }

    protected final com.ironsource.mediationsdk.adunit.c.d.a b() {
        return (com.ironsource.mediationsdk.adunit.c.d.a)new com.ironsource.mediationsdk.adunit.c.d.c();
    }

    protected final boolean c() {
        return false;
    }

    protected final String e() {
        return "OPW_NT";
    }

    protected final String f() {
        return "NA";
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void h() {
        IronLog.INTERNAL.verbose();
        try {
            com.ironsource.mediationsdk.adunit.d.d d2 = (com.ironsource.mediationsdk.adunit.d.d)this.b.c;
            if (d2 != null) {
                h h2;
                Integer n2 = d2.t();
                int n3 = n2 == null ? this.s.a(this.l.a) : n2.intValue();
                com.ironsource.mediationsdk.adunit.b.d d3 = this.p;
                if (d3 != null && (h2 = d3.c) != null) {
                    h2.a(n3);
                }
                d2.c();
                this.b.a(null);
            }
            this.i = null;
            this.a(d.a.a);
            return;
        }
        catch (Throwable throwable) {
            j j2;
            StringBuilder stringBuilder = new StringBuilder("destroyNativeAd - exception = ");
            stringBuilder.append(throwable.getLocalizedMessage());
            String string = stringBuilder.toString();
            IronLog.INTERNAL.error(this.a(string));
            com.ironsource.mediationsdk.adunit.b.d d4 = this.p;
            if (d4 != null && (j2 = d4.g) != null) {
                j2.n(string);
            }
            return;
        }
    }

    protected final void k() {
    }

    protected final boolean l() {
        return false;
    }
}

