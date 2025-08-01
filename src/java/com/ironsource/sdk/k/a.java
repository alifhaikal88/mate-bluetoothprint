/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.sdk.k.c
 *  com.ironsource.sdk.k.d
 *  com.ironsource.sdk.k.d$a
 *  com.ironsource.sdk.k.e
 *  com.ironsource.sdk.k.e$a
 *  com.ironsource.sdk.k.e$b
 *  com.ironsource.sdk.k.g
 *  com.ironsource.sdk.k.g$a
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Calendar
 *  java.util.HashMap
 *  java.util.LinkedHashMap
 *  java.util.Map
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.json.JSONObject
 */
package com.ironsource.sdk.k;

import com.ironsource.sdk.a.h;
import com.ironsource.sdk.g.d;
import com.ironsource.sdk.k.d;
import com.ironsource.sdk.k.e;
import com.ironsource.sdk.k.g;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1={"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0002 #\u0018\u0000 .2\u00020\u0001:\u0001.B!\b\u0000\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010\u001d\u001a\u00020\u001eH\u0002J\r\u0010\u001f\u001a\u00020 H\u0002\u00a2\u0006\u0002\u0010!J\r\u0010\"\u001a\u00020#H\u0002\u00a2\u0006\u0002\u0010$J\b\u0010%\u001a\u00020&H\u0016J\u0018\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0016J\b\u0010,\u001a\u00020\u0019H\u0002J\u0010\u0010-\u001a\u00020&2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016R\"\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n@RX\u0096\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\"\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0003@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0003@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006/"}, d2={"Lcom/ironsource/sdk/nativeAd/ISNNativeAd;", "Lcom/ironsource/sdk/nativeAd/ISNNativeAdInterface;", "id", "", "controller", "Lcom/ironsource/sdk/nativeAd/NativeAdControllerApiInterface;", "eventTracker", "Lcom/ironsource/sdk/Events/ISNEventTrackerInterface;", "(Ljava/lang/String;Lcom/ironsource/sdk/nativeAd/NativeAdControllerApiInterface;Lcom/ironsource/sdk/Events/ISNEventTrackerInterface;)V", "<set-?>", "Lcom/ironsource/sdk/nativeAd/ISNNativeAdData;", "adData", "getAdData", "()Lcom/ironsource/sdk/nativeAd/ISNNativeAdData;", "demandSourceName", "getDemandSourceName", "()Ljava/lang/String;", "isBidding", "listener", "Lcom/ironsource/sdk/nativeAd/ISNNativeAdInterface$Listener;", "getListener", "()Lcom/ironsource/sdk/nativeAd/ISNNativeAdInterface$Listener;", "setListener", "(Lcom/ironsource/sdk/nativeAd/ISNNativeAdInterface$Listener;)V", "startTime", "", "Ljava/lang/Long;", "viewHolder", "Lcom/ironsource/sdk/nativeAd/ISNNativeAdViewHolder;", "baseEventParams", "Lcom/ironsource/sdk/Events/ISNEventParams;", "createControllerApiListener", "com/ironsource/sdk/nativeAd/ISNNativeAd$createControllerApiListener$1", "()Lcom/ironsource/sdk/nativeAd/ISNNativeAd$createControllerApiListener$1;", "createViewHolderListener", "com/ironsource/sdk/nativeAd/ISNNativeAd$createViewHolderListener$1", "()Lcom/ironsource/sdk/nativeAd/ISNNativeAd$createViewHolderListener$1;", "destroy", "", "load", "activity", "Landroid/app/Activity;", "loadParams", "Lorg/json/JSONObject;", "loadDuration", "register", "Companion", "sdk5_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class a
implements d {
    public static final a a = new a(0);
    public final g b;
    public final com.ironsource.sdk.a.b c;
    public String d;
    public String e;
    public Long f;
    public d.a g;
    public e h;
    private final String i;
    private com.ironsource.sdk.k.c j;

    public a(String string2, g g2, com.ironsource.sdk.a.b b2) {
        Intrinsics.checkNotNullParameter((Object)string2, (String)"id");
        Intrinsics.checkNotNullParameter((Object)g2, (String)"controller");
        Intrinsics.checkNotNullParameter((Object)b2, (String)"eventTracker");
        this.i = string2;
        this.b = g2;
        this.c = b2;
        g2.a(new g.a(this){
            private /* synthetic */ a a;
            {
                this.a = a2;
            }

            public final void a() {
                d.a a2 = this.a.g;
                if (a2 != null) {
                    a2.onNativeAdClicked();
                }
            }

            public final void a(com.ironsource.sdk.k.c c2) {
                Intrinsics.checkNotNullParameter((Object)c2, (String)"adData");
                a.a(this.a, c2);
                com.ironsource.sdk.a.b b2 = this.a.c;
                h.a a2 = h.l;
                Intrinsics.checkNotNullExpressionValue((Object)a2, (String)"loadAdSuccess");
                HashMap<String, Object> hashMap = a.b((a)this.a).a;
                Intrinsics.checkNotNullExpressionValue(hashMap, (String)"baseEventParams().data");
                b2.a(a2, (Map<String, ? extends Object>)((Map)hashMap));
                d.a a3 = this.a.g;
                if (a3 != null) {
                    a3.onNativeAdLoadSuccess(c2);
                }
            }

            public final void a(String string2) {
                Intrinsics.checkNotNullParameter((Object)string2, (String)"reason");
                com.ironsource.sdk.a.a a2 = this.a.b().a("callfailreason", string2);
                com.ironsource.sdk.a.b b2 = this.a.c;
                h.a a3 = h.g;
                Intrinsics.checkNotNullExpressionValue((Object)a3, (String)"loadAdFailed");
                HashMap<String, Object> hashMap = a2.a;
                Intrinsics.checkNotNullExpressionValue(hashMap, (String)"eventParams.data");
                b2.a(a3, (Map<String, ? extends Object>)((Map)hashMap));
                d.a a4 = this.a.g;
                if (a4 != null) {
                    a4.onNativeAdLoadFailed(string2);
                }
            }

            public final void b() {
                d.a a2 = this.a.g;
                if (a2 != null) {
                    a2.onNativeAdShown();
                }
            }
        });
    }

    public static final /* synthetic */ void a(a a2, com.ironsource.sdk.k.c c2) {
        a2.j = c2;
    }

    private final long c() {
        Long l2 = this.f;
        if (l2 != null) {
            long l3 = l2;
            return Calendar.getInstance().getTimeInMillis() - l3;
        }
        return -1L;
    }

    public final com.ironsource.sdk.k.c a() {
        return this.j;
    }

    public final void a(e e2) {
        Intrinsics.checkNotNullParameter((Object)e2, (String)"viewHolder");
        Map map = (Map)new LinkedHashMap();
        HashMap<String, Object> hashMap = this.b().a;
        Intrinsics.checkNotNullExpressionValue(hashMap, (String)"baseEventParams().data");
        map.putAll((Map)hashMap);
        String string2 = e2.a().toString();
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"viewHolder.viewsStatus().toString()");
        map.put((Object)"generalmessage", (Object)string2);
        com.ironsource.sdk.a.b b2 = this.c;
        h.a a2 = h.n;
        Intrinsics.checkNotNullExpressionValue((Object)a2, (String)"registerAd");
        b2.a(a2, (Map<String, ? extends Object>)map);
        this.h = e2;
        e2.a = new e.a(this){
            private /* synthetic */ a a;
            {
                this.a = a2;
            }

            public final void a(com.ironsource.sdk.g.g g2) {
                Intrinsics.checkNotNullParameter((Object)g2, (String)"viewVisibilityParams");
                this.a.b.a(g2);
            }

            public final void a(e.b b2) {
                Intrinsics.checkNotNullParameter((Object)b2, (String)"viewName");
                if (a.a[b2.ordinal()] == 1) {
                    this.a.b.b();
                    return;
                }
                JSONObject jSONObject = new JSONObject().put("viewName", (Object)b2.a);
                g g2 = this.a.b;
                Intrinsics.checkNotNullExpressionValue((Object)jSONObject, (String)"clickParams");
                g2.a(jSONObject);
            }

            @Metadata(k=3, mv={1, 7, 1}, xi=48)
            public final class a {
                public static final /* synthetic */ int[] a;

                static {
                    int[] arrn = new int[e.b.values().length];
                    arrn[e.b.h.ordinal()] = 1;
                    a = arrn;
                }
            }

        };
        this.b.a(e2);
    }

    public final com.ironsource.sdk.a.a b() {
        com.ironsource.sdk.a.a a2 = new com.ironsource.sdk.a.a().a("isbiddinginstance", this.e).a("demandsourcename", this.d).a("producttype", d.e.f.toString()).a("custom_c", this.c());
        Intrinsics.checkNotNullExpressionValue((Object)a2, (String)"ISNEventParams()\n\t\t\t.add\u2026CUSTOM_C, loadDuration())");
        return a2;
    }

    @Metadata(d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007\u00a8\u0006\u0005"}, d2={"Lcom/ironsource/sdk/nativeAd/ISNNativeAd$Companion;", "", "()V", "create", "Lcom/ironsource/sdk/nativeAd/ISNNativeAd;", "sdk5_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte by) {
            this();
        }
    }

}

