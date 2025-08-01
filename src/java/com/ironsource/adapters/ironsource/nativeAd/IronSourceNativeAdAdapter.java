/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  com.ironsource.adapters.ironsource.IronSourceAdapter
 *  com.ironsource.mediationsdk.IronSource
 *  com.ironsource.mediationsdk.IronSource$AD_UNIT
 *  com.ironsource.mediationsdk.adapter.AbstractNativeAdAdapter
 *  com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdSmashListener
 *  com.ironsource.mediationsdk.adunit.adapter.utility.NativeAdProperties
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  com.ironsource.sdk.IronSourceNetwork
 *  com.ironsource.sdk.a.a
 *  com.ironsource.sdk.a.b
 *  com.ironsource.sdk.a.c
 *  com.ironsource.sdk.c.a
 *  com.ironsource.sdk.controller.g
 *  com.ironsource.sdk.k.a
 *  com.ironsource.sdk.k.d
 *  com.ironsource.sdk.k.d$a
 *  com.ironsource.sdk.k.e
 *  com.ironsource.sdk.k.e$a
 *  com.ironsource.sdk.k.f
 *  com.ironsource.sdk.k.g
 *  com.ironsource.sdk.utils.a.d
 *  java.lang.Exception
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Calendar
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.UUID
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.json.JSONObject
 */
package com.ironsource.adapters.ironsource.nativeAd;

import android.app.Activity;
import com.ironsource.adapters.ironsource.IronSourceAdapter;
import com.ironsource.adapters.ironsource.nativeAd.IronSourceNativeAdAdapter$$ExternalSyntheticLambda0;
import com.ironsource.adapters.ironsource.nativeAd.IronSourceNativeAdListener;
import com.ironsource.adapters.ironsource.nativeAd.IronSourceNativeAdViewBinder;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adapter.AbstractNativeAdAdapter;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdSmashListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.NativeAdProperties;
import com.ironsource.mediationsdk.e;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.sdk.IronSourceNetwork;
import com.ironsource.sdk.a.b;
import com.ironsource.sdk.a.c;
import com.ironsource.sdk.a.h;
import com.ironsource.sdk.c.a;
import com.ironsource.sdk.controller.g;
import com.ironsource.sdk.k.d;
import com.ironsource.sdk.k.e;
import com.ironsource.sdk.k.f;
import com.ironsource.sdk.utils.a.d;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J,\u0010\u000b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0016J,\u0010\u0010\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J,\u0010\u0015\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u001a\u0010\u0017\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\rH\u0002J\u001a\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2={"Lcom/ironsource/adapters/ironsource/nativeAd/IronSourceNativeAdAdapter;", "Lcom/ironsource/mediationsdk/adapter/AbstractNativeAdAdapter;", "Lcom/ironsource/adapters/ironsource/IronSourceAdapter;", "adapter", "(Lcom/ironsource/adapters/ironsource/IronSourceAdapter;)V", "nativeAd", "Lcom/ironsource/sdk/nativeAd/ISNNativeAd;", "destroyNativeAd", "", "config", "Lorg/json/JSONObject;", "getNativeAdBiddingData", "", "", "", "adData", "initNativeAdForBidding", "appKey", "userId", "listener", "Lcom/ironsource/mediationsdk/ads/nativead/interfaces/NativeAdSmashListener;", "loadNativeAdForBidding", "serverData", "prepareLoadParams", "releaseMemory", "adUnit", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "ironsourceadapter_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class IronSourceNativeAdAdapter
extends AbstractNativeAdAdapter<IronSourceAdapter> {
    private com.ironsource.sdk.k.a nativeAd;

    public static /* synthetic */ void $r8$lambda$caKZ9vg9TH-D84oPUp3blH9s4Xk(IronSourceNativeAdAdapter ironSourceNativeAdAdapter, JSONObject jSONObject, NativeAdSmashListener nativeAdSmashListener, String string2) {
        IronSourceNativeAdAdapter.loadNativeAdForBidding$lambda-0(ironSourceNativeAdAdapter, jSONObject, nativeAdSmashListener, string2);
    }

    public IronSourceNativeAdAdapter(IronSourceAdapter ironSourceAdapter) {
        Intrinsics.checkNotNullParameter((Object)ironSourceAdapter, (String)"adapter");
        super((Object)ironSourceAdapter);
    }

    private static final void loadNativeAdForBidding$lambda-0(IronSourceNativeAdAdapter ironSourceNativeAdAdapter, JSONObject jSONObject, NativeAdSmashListener nativeAdSmashListener, String string2) {
        Intrinsics.checkNotNullParameter((Object)((Object)ironSourceNativeAdAdapter), (String)"this$0");
        Intrinsics.checkNotNullParameter((Object)jSONObject, (String)"$config");
        Intrinsics.checkNotNullParameter((Object)nativeAdSmashListener, (String)"$listener");
        try {
            String string3 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"randomUUID().toString()");
            g g2 = IronSourceNetwork.getControllerManager();
            Intrinsics.checkNotNullExpressionValue((Object)g2, (String)"controllerManager");
            f f2 = new f(string3, g2, null, null, 12);
            com.ironsource.sdk.k.a a2 = new com.ironsource.sdk.k.a(string3, (com.ironsource.sdk.k.g)f2, (b)new c());
            a2.g = new IronSourceNativeAdListener(new IronSourceNativeAdViewBinder((com.ironsource.sdk.k.d)a2, ironSourceNativeAdAdapter.getNativeAdProperties(jSONObject)), nativeAdSmashListener);
            Activity activity = ContextProvider.getInstance().getCurrentActiveActivity();
            JSONObject jSONObject2 = ironSourceNativeAdAdapter.prepareLoadParams(jSONObject, string2);
            Intrinsics.checkNotNullExpressionValue((Object)activity, (String)"activity");
            Intrinsics.checkNotNullParameter((Object)activity, (String)"activity");
            Intrinsics.checkNotNullParameter((Object)jSONObject2, (String)"loadParams");
            a2.f = Calendar.getInstance().getTimeInMillis();
            a2.d = jSONObject2.optString("demandSourceName");
            a2.e = jSONObject2.optString("inAppBidding");
            b b2 = a2.c;
            h.a a3 = h.f;
            Intrinsics.checkNotNullExpressionValue((Object)a3, (String)"loadAd");
            HashMap hashMap = a2.b().a;
            Intrinsics.checkNotNullExpressionValue((Object)hashMap, (String)"baseEventParams().data");
            b2.a(a3, (Map)hashMap);
            JSONObject jSONObject3 = new JSONObject(jSONObject2.toString());
            jSONObject3.put("loadStartTime", (Object)String.valueOf((Object)a2.f));
            a2.b.a(activity, jSONObject3);
            ironSourceNativeAdAdapter.nativeAd = a2;
            return;
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder("IronSourceAdapter loadNativeAd exception ");
            stringBuilder.append(exception.getMessage());
            nativeAdSmashListener.onNativeAdLoadFailed(new IronSourceError(510, stringBuilder.toString()));
            return;
        }
    }

    private final JSONObject prepareLoadParams(JSONObject jSONObject, String string2) {
        String string3 = ((IronSourceAdapter)this.getAdapter()).getDemandSourceName(jSONObject);
        JSONObject jSONObject2 = new JSONObject().put("demandSourceName", (Object)string3).put("apiVersion", (Object)"2").put("inAppBidding", true);
        String string4 = ((IronSourceAdapter)this.getAdapter()).ADM_KEY;
        e.a();
        JSONObject jSONObject3 = jSONObject2.put(string4, (Object)e.c(string2));
        HashMap hashMap = ((IronSourceAdapter)this.getAdapter()).getInitParams();
        Intrinsics.checkNotNullExpressionValue((Object)hashMap, (String)"extraParams");
        for (Map.Entry entry : ((Map)hashMap).entrySet()) {
            jSONObject3.put((String)entry.getKey(), (Object)((String)entry.getValue()));
        }
        Intrinsics.checkNotNullExpressionValue((Object)jSONObject3, (String)"loadParams");
        return jSONObject3;
    }

    public final void destroyNativeAd(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter((Object)jSONObject, (String)"config");
        com.ironsource.sdk.k.a a2 = this.nativeAd;
        if (a2 != null) {
            com.ironsource.sdk.k.e e2 = a2.h;
            if (e2 != null) {
                e2.a = null;
            }
            a2.b.a();
        }
    }

    public final Map<String, Object> getNativeAdBiddingData(JSONObject jSONObject, JSONObject jSONObject2) {
        Intrinsics.checkNotNullParameter((Object)jSONObject, (String)"config");
        return ((IronSourceAdapter)this.getAdapter()).getBiddingData();
    }

    public final void initNativeAdForBidding(String string2, String string3, JSONObject jSONObject, NativeAdSmashListener nativeAdSmashListener) {
        Intrinsics.checkNotNullParameter((Object)jSONObject, (String)"config");
        Intrinsics.checkNotNullParameter((Object)nativeAdSmashListener, (String)"listener");
        ((IronSourceAdapter)this.getAdapter()).initSDK(string2, jSONObject);
        nativeAdSmashListener.onNativeAdInitSuccess();
    }

    public final void loadNativeAdForBidding(JSONObject jSONObject, JSONObject jSONObject2, String string2, NativeAdSmashListener nativeAdSmashListener) {
        Intrinsics.checkNotNullParameter((Object)jSONObject, (String)"config");
        Intrinsics.checkNotNullParameter((Object)nativeAdSmashListener, (String)"listener");
        this.postOnUIThread((Runnable)new IronSourceNativeAdAdapter$$ExternalSyntheticLambda0(this, jSONObject, nativeAdSmashListener, string2));
    }

    public final void releaseMemory(IronSource.AD_UNIT aD_UNIT, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter((Object)aD_UNIT, (String)"adUnit");
    }
}

