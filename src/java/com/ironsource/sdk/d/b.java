/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Application
 *  android.app.Application$ActivityLifecycleCallbacks
 *  android.content.Context
 *  android.text.TextUtils
 *  com.ironsource.environment.c.e
 *  com.ironsource.mediationsdk.IronSourceBannerLayout
 *  com.ironsource.mediationsdk.IronSourceBannerLayout$a
 *  com.ironsource.sdk.a.a
 *  com.ironsource.sdk.a.f
 *  com.ironsource.sdk.a.g
 *  com.ironsource.sdk.b
 *  com.ironsource.sdk.c.b
 *  com.ironsource.sdk.controller.FeaturesManager
 *  com.ironsource.sdk.controller.c
 *  com.ironsource.sdk.controller.g
 *  com.ironsource.sdk.controller.k
 *  com.ironsource.sdk.d
 *  com.ironsource.sdk.e
 *  com.ironsource.sdk.f
 *  com.ironsource.sdk.f.b
 *  com.ironsource.sdk.g.a
 *  com.ironsource.sdk.g.c
 *  com.ironsource.sdk.h.e
 *  com.ironsource.sdk.j.a
 *  com.ironsource.sdk.j.a.a
 *  com.ironsource.sdk.j.a.b
 *  com.ironsource.sdk.j.a.c
 *  com.ironsource.sdk.j.a.d
 *  com.ironsource.sdk.j.b
 *  com.ironsource.sdk.j.c
 *  com.ironsource.sdk.j.e
 *  com.ironsource.sdk.service.a
 *  com.ironsource.sdk.service.c
 *  com.ironsource.sdk.service.d
 *  com.ironsource.sdk.utils.IronSourceStorageUtils
 *  com.ironsource.sdk.utils.Logger
 *  com.ironsource.sdk.utils.SDKUtils
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Map
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.ironsource.sdk.d;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.sdk.a.h;
import com.ironsource.sdk.controller.FeaturesManager;
import com.ironsource.sdk.controller.g;
import com.ironsource.sdk.controller.k;
import com.ironsource.sdk.d;
import com.ironsource.sdk.d.a;
import com.ironsource.sdk.d.c;
import com.ironsource.sdk.e;
import com.ironsource.sdk.f;
import com.ironsource.sdk.g.d;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public final class b
implements c,
e,
f,
com.ironsource.sdk.j.a.a,
com.ironsource.sdk.j.a.b,
com.ironsource.sdk.j.a.c,
com.ironsource.sdk.j.a.d {
    private static b g;
    public g a;
    com.ironsource.sdk.j.e b;
    String c;
    String d;
    k e;
    private final String f = "SupersonicAds";
    private long h;
    private com.ironsource.sdk.service.d i;
    private com.ironsource.sdk.service.c j;
    private boolean k = false;
    private com.ironsource.sdk.controller.c l;
    private FeaturesManager m = FeaturesManager.getInstance();

    private b(Context context) {
        this.b(context);
    }

    private b(String string2, String string3, Context context) {
        this.c = string2;
        this.d = string3;
        this.b(context);
    }

    public static b a(Context context) {
        Class<b> class_ = b.class;
        synchronized (b.class) {
            b b2 = b.a(context, 0);
            // ** MonitorExit[var3_1] (shouldn't be in output)
            return b2;
        }
    }

    public static b a(Context context, int n2) {
        Class<b> class_ = b.class;
        synchronized (b.class) {
            Logger.i((String)"IronSourceAdsPublisherAgent", (String)"getInstance()");
            if (g == null) {
                g = new b(context);
            }
            b b2 = g;
            // ** MonitorExit[var4_2] (shouldn't be in output)
            return b2;
        }
    }

    public static e a(String string2, String string3, Context context) {
        Class<b> class_ = b.class;
        synchronized (b.class) {
            if (g == null) {
                com.ironsource.sdk.a.f.a((h.a)h.a);
                g = new b(string2, string3, context);
            } else {
                com.ironsource.sdk.service.d.a().b(string2);
                com.ironsource.sdk.service.d.a().a(string3);
            }
            b b2 = g;
            // ** MonitorExit[var5_3] (shouldn't be in output)
            return b2;
        }
    }

    private static com.ironsource.sdk.j.c a(com.ironsource.sdk.g.c c2) {
        if (c2 == null) {
            return null;
        }
        return (com.ironsource.sdk.j.c)c2.g;
    }

    private void a(Context context, JSONObject jSONObject) {
        boolean bl;
        this.k = bl = jSONObject.optBoolean("enableLifeCycleListeners", false);
        if (bl) {
            try {
                a a2 = new a(this);
                ((Application)context).registerActivityLifecycleCallbacks((Application.ActivityLifecycleCallbacks)a2);
                return;
            }
            catch (Throwable throwable) {
                com.ironsource.sdk.a.a a3 = new com.ironsource.sdk.a.a();
                a3.a("generalmessage", (Object)throwable.getMessage());
                com.ironsource.sdk.a.f.a((h.a)h.t, (Map)a3.a);
            }
        }
    }

    private static com.ironsource.sdk.j.b b(com.ironsource.sdk.g.c c2) {
        if (c2 == null) {
            return null;
        }
        return (com.ironsource.sdk.j.b)c2.g;
    }

    private void b(Context context) {
        try {
            g g2;
            com.ironsource.sdk.controller.c c2;
            JSONObject jSONObject = SDKUtils.getNetworkConfiguration();
            com.ironsource.sdk.utils.b.a(context);
            IronSourceStorageUtils.initializeCacheDirectory((Context)context, (com.ironsource.sdk.h.e)new com.ironsource.sdk.h.e(SDKUtils.getNetworkConfiguration().optJSONObject("storage")));
            com.ironsource.sdk.utils.b.a().a(SDKUtils.getSDKVersion());
            this.i = this.c(context);
            this.e = new k();
            this.l = c2 = new com.ironsource.sdk.controller.c();
            if (context instanceof Activity) {
                c2.a((Activity)context);
            }
            int n2 = this.m.getDebugMode();
            this.a = g2 = new g(context, this.l, this.i, this.e, com.ironsource.environment.thread.a.a, n2, this.m.getDataManagerConfig(), this.c, this.d);
            Logger.enableLogging((int)n2);
            Logger.i((String)"IronSourceAdsPublisherAgent", (String)"C'tor");
            this.a(context, jSONObject);
            this.j = new com.ironsource.sdk.service.c();
            com.ironsource.environment.c.e.a((String)"sdkv", (Object)"7.5.2");
            this.j.a();
            this.j.a(context);
            this.j.b();
            this.j.c();
            this.j.b(context);
            this.j.d();
            this.h = 0L;
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    private void b(com.ironsource.sdk.b b2, Map<String, String> map) {
        StringBuilder stringBuilder = new StringBuilder("loadOnNewInstance ");
        stringBuilder.append(b2.b);
        Logger.d((String)"IronSourceAdsPublisherAgent", (String)stringBuilder.toString());
        this.a.a(new Runnable(this, b2, map){
            private /* synthetic */ com.ironsource.sdk.b a;
            private /* synthetic */ Map b;
            private /* synthetic */ b c;
            {
                this.c = b2;
                this.a = b3;
                this.b = map;
            }

            public final void run() {
                d.e e2 = this.a.a() ? d.e.a : d.e.c;
                com.ironsource.sdk.g.c c2 = this.c.e.a(e2, this.a);
                com.ironsource.sdk.a.a a2 = new com.ironsource.sdk.a.a();
                com.ironsource.sdk.a.a a3 = a2.a("isbiddinginstance", (Object)this.a.d).a("isoneflow", (Object)this.a.h).a("demandsourcename", (Object)this.a.c).a("producttype", (Object)d.a((com.ironsource.sdk.b)this.a));
                a3.a("custom_c", (Object)com.ironsource.sdk.service.a.c((String)this.a.b));
                com.ironsource.sdk.a.f.a((h.a)h.h, (Map)a2.a);
                if (e2 == d.e.a) {
                    this.c.a.a(this.c.c, this.c.d, c2, (com.ironsource.sdk.j.a.b)this.c);
                    this.c.a.a(c2, this.b, (com.ironsource.sdk.j.a.b)this.c);
                    return;
                }
                this.c.a.a(this.c.c, this.c.d, c2, (com.ironsource.sdk.j.a.c)this.c);
                this.c.a.a(c2, this.b, (com.ironsource.sdk.j.a.c)this.c);
            }
        });
    }

    private com.ironsource.sdk.service.d c(Context context) {
        com.ironsource.sdk.service.d d2 = com.ironsource.sdk.service.d.a();
        d2.b();
        d2.a(context, this.c, this.d);
        return d2;
    }

    private com.ironsource.sdk.g.c d(d.e e2, String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return null;
        }
        return this.e.a(e2, string2);
    }

    public final g a() {
        return this.a;
    }

    public final void a(Activity activity) {
        try {
            Logger.i((String)"IronSourceAdsPublisherAgent", (String)"release()");
            com.ironsource.sdk.utils.a.a();
            this.l.b();
            this.a.b((Context)activity);
            this.a.destroy();
            this.a = null;
        }
        catch (Exception exception) {}
        g = null;
    }

    public final void a(Activity activity, com.ironsource.sdk.b b2, Map<String, String> map) {
        this.l.a(activity);
        this.a(b2, map);
    }

    public final void a(Activity activity, Map<String, String> map) {
        if (activity != null) {
            this.l.a(activity);
        }
        this.a.a(new Runnable(this, map){
            private /* synthetic */ Map a;
            private /* synthetic */ b b;
            {
                this.b = b2;
                this.a = map;
            }

            public final void run() {
                this.b.a.a(this.a, this.b.b);
            }
        });
    }

    public final void a(com.ironsource.sdk.b b2) {
        StringBuilder stringBuilder = new StringBuilder("destroyInstance ");
        stringBuilder.append(b2.b);
        Logger.d((String)"IronSourceAdsPublisherAgent", (String)stringBuilder.toString());
        this.a.a(new Runnable(this, b2){
            private /* synthetic */ com.ironsource.sdk.b a;
            private /* synthetic */ b b;
            {
                this.b = b2;
                this.a = b3;
            }

            public final void run() {
                com.ironsource.sdk.g.c c2 = this.b.e.a(d.e.a, this.a);
                com.ironsource.sdk.a.a a2 = new com.ironsource.sdk.a.a();
                a2.a("isbiddinginstance", (Object)this.a.d).a("demandsourcename", (Object)this.a.c).a("producttype", (Object)d.a((com.ironsource.sdk.b)this.a));
                com.ironsource.sdk.a.f.a((h.a)h.m, (Map)a2.a);
                this.b.a.a(c2);
            }
        });
    }

    public final void a(com.ironsource.sdk.b b2, Map<String, String> map) {
        long l2 = System.currentTimeMillis();
        map.put((Object)"loadStartTime", (Object)String.valueOf((long)l2));
        com.ironsource.sdk.service.a.a((String)b2.b, (long)l2);
        com.ironsource.sdk.a.a a2 = new com.ironsource.sdk.a.a();
        a2.a("isbiddinginstance", (Object)b2.d).a("isoneflow", (Object)b2.h).a("demandsourcename", (Object)b2.c).a("producttype", (Object)d.a((com.ironsource.sdk.b)b2)).a("custom_c", (Object)l2);
        com.ironsource.sdk.a.f.a((h.a)h.f, (Map)a2.a);
        StringBuilder stringBuilder = new StringBuilder("loadAd ");
        stringBuilder.append(b2.b);
        Logger.d((String)"IronSourceAdsPublisherAgent", (String)stringBuilder.toString());
        boolean bl = b2.d || b2.h;
        if (bl) {
            try {
                map.put((Object)"adm", (Object)SDKUtils.decodeString((String)((String)map.get((Object)"adm"))));
            }
            catch (Exception exception) {
                com.ironsource.sdk.a.a a3 = new com.ironsource.sdk.a.a().a("callfailreason", (Object)exception.getMessage()).a("isbiddinginstance", (Object)b2.d).a("isoneflow", (Object)b2.h).a("demandsourcename", (Object)b2.c).a("producttype", (Object)d.a((com.ironsource.sdk.b)b2));
                com.ironsource.sdk.a.a a4 = a3.a("custom_c", (Object)com.ironsource.sdk.service.a.c((String)b2.b));
                com.ironsource.sdk.service.a.b((String)b2.b);
                com.ironsource.sdk.a.f.a((h.a)h.k, (Map)a4.a);
                exception.printStackTrace();
                StringBuilder stringBuilder2 = new StringBuilder("loadInAppBiddingAd failed decoding  ADM ");
                stringBuilder2.append(exception.getMessage());
                Logger.d((String)"IronSourceAdsPublisherAgent", (String)stringBuilder2.toString());
            }
            this.b(b2, map);
            return;
        }
        this.b(b2, map);
    }

    public final void a(d.e e2, String string2) {
        com.ironsource.sdk.j.c c2;
        com.ironsource.sdk.g.c c3 = this.d(e2, string2);
        if (c3 != null && e2 != d.e.e && e2 == d.e.c && (c2 = b.a(c3)) != null) {
            c2.onInterstitialClose();
        }
    }

    public final void a(d.e e2, String string2, com.ironsource.sdk.g.a a2) {
        com.ironsource.sdk.g.c c2 = this.d(e2, string2);
        if (c2 != null) {
            c2.a(2);
            if (e2 != d.e.e) {
                com.ironsource.sdk.j.b b2;
                if (e2 == d.e.c) {
                    com.ironsource.sdk.j.c c3 = b.a(c2);
                    if (c3 != null) {
                        c3.onInterstitialInitSuccess();
                    }
                    return;
                }
                if (e2 == d.e.a && (b2 = b.b(c2)) != null) {
                    b2.onBannerInitSuccess();
                }
            }
        }
    }

    public final void a(d.e e2, String string2, String string3) {
        com.ironsource.sdk.g.c c2 = this.d(e2, string2);
        com.ironsource.sdk.a.a a2 = new com.ironsource.sdk.a.a().a("demandsourcename", (Object)string2).a("producttype", (Object)e2).a("callfailreason", (Object)string3);
        if (c2 != null) {
            a2.a("custom_c", (Object)com.ironsource.sdk.service.a.c((String)c2.b));
            a2.a("isbiddinginstance", (Object)com.ironsource.sdk.a.g.a((com.ironsource.sdk.g.c)c2));
            com.ironsource.sdk.service.a.b((String)c2.b);
            c2.a(3);
            if (e2 != d.e.e) {
                com.ironsource.sdk.j.b b2;
                if (e2 == d.e.c) {
                    com.ironsource.sdk.j.c c3 = b.a(c2);
                    if (c3 != null) {
                        c3.onInterstitialInitFailed(string3);
                    }
                } else if (e2 == d.e.a && (b2 = b.b(c2)) != null) {
                    b2.onBannerLoadFail(string3);
                }
            }
        }
        com.ironsource.sdk.a.f.a((h.a)h.i, (Map)a2.a);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(d.e e2, String string2, String string3, JSONObject jSONObject) {
        com.ironsource.sdk.g.c c2 = this.d(e2, string2);
        if (c2 == null) return;
        if (TextUtils.isEmpty((CharSequence)string3)) {
            return;
        }
        try {
            StringBuilder stringBuilder = new StringBuilder("Received Event Notification: ");
            stringBuilder.append(string3);
            stringBuilder.append(" for demand source: ");
            stringBuilder.append(c2.a);
            Logger.i((String)"IronSourceAdsPublisherAgent", (String)stringBuilder.toString());
            d.e e3 = d.e.c;
            if (e2 == e3) {
                com.ironsource.sdk.j.c c3 = b.a(c2);
                if (c3 == null) return;
                jSONObject.put("demandSourceName", (Object)string2);
                c3.onInterstitialEventNotificationReceived(string3, jSONObject);
                return;
            }
            if (e2 != d.e.e) {
                if (e2 != d.e.a) return;
                com.ironsource.sdk.j.b b2 = b.b(c2);
                if (b2 == null) return;
                jSONObject.put("demandSourceName", (Object)string2);
                if (!string3.equalsIgnoreCase("impressions")) return;
                b2.onBannerShowSuccess();
                return;
            }
            IronSourceBannerLayout.a a2 = c2 == null ? null : (IronSourceBannerLayout.a)c2.g;
            if (a2 == null) return;
            jSONObject.put("demandSourceName", (Object)string2);
            return;
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
        }
    }

    public final void a(com.ironsource.sdk.j.e e2) {
        this.a.a(new Runnable(this, e2){
            private /* synthetic */ com.ironsource.sdk.j.e a;
            private /* synthetic */ b b;
            {
                this.b = b2;
                this.a = e2;
            }

            public final void run() {
                this.b.a.a(this.b.c, this.b.d, this.a);
            }
        });
    }

    public final void a(String string2) {
        this.d(d.e.e, string2);
    }

    public final void a(String string2, int n2) {
        this.d(d.e.e, string2);
    }

    public final void a(String string2, com.ironsource.sdk.c.b b2) {
        com.ironsource.sdk.j.b b3;
        com.ironsource.sdk.g.c c2 = this.d(d.e.a, string2);
        if (c2 != null && (b3 = b.b(c2)) != null) {
            b3.onBannerLoadSuccess(c2.h, b2);
        }
    }

    public final void a(String string2, String string3) {
        this.d(d.e.e, string2);
    }

    public final void a(String string2, String string3, com.ironsource.sdk.j.e e2) {
        this.c = string2;
        this.d = string3;
        this.a.a(new Runnable(this, string2, string3, e2){
            private /* synthetic */ String a;
            private /* synthetic */ String b;
            private /* synthetic */ com.ironsource.sdk.j.e c;
            private /* synthetic */ b d;
            {
                this.d = b2;
                this.a = string2;
                this.b = string3;
                this.c = e2;
            }

            public final void run() {
                this.d.a.a(this.a, this.b, this.c);
            }
        });
    }

    public final void a(String string2, String string3, Map<String, String> map, com.ironsource.sdk.j.e e2) {
        this.c = string2;
        this.d = string3;
        this.b = e2;
        g g2 = this.a;
        Runnable runnable = new Runnable(this, string2, string3, map, e2){
            private /* synthetic */ String a;
            private /* synthetic */ String b;
            private /* synthetic */ Map c;
            private /* synthetic */ com.ironsource.sdk.j.e d;
            private /* synthetic */ b e;
            {
                this.e = b2;
                this.a = string2;
                this.b = string3;
                this.c = map;
                this.d = e2;
            }

            public final void run() {
                this.e.a.a(this.a, this.b, this.c, this.d);
            }
        };
        g2.a(runnable);
    }

    public final void a(Map<String, String> map, com.ironsource.sdk.j.e e2) {
        this.b = e2;
        this.a.a(new Runnable(this, map, e2){
            private /* synthetic */ Map a;
            private /* synthetic */ com.ironsource.sdk.j.e b;
            private /* synthetic */ b c;
            {
                this.c = b2;
                this.a = map;
                this.b = e2;
            }

            public final void run() {
                this.c.a.a(this.c.c, this.c.d, this.a, this.b);
            }
        });
    }

    public final void a(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("gdprConsentStatus")) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("consent", Boolean.parseBoolean((String)jSONObject.getString("gdprConsentStatus")));
                this.i.a(jSONObject2);
            }
            catch (JSONException jSONException) {
                jSONException.printStackTrace();
            }
        }
        this.a.a(new Runnable(this, jSONObject){
            private /* synthetic */ JSONObject a;
            private /* synthetic */ b b;
            {
                this.b = b2;
                this.a = jSONObject;
            }

            public final void run() {
                this.b.a.a(this.a);
            }
        });
    }

    public final void b(Activity activity) {
        if (this.k) {
            return;
        }
        this.d(activity);
    }

    public final void b(Activity activity, com.ironsource.sdk.b b2, Map<String, String> map) {
        this.l.a(activity);
        StringBuilder stringBuilder = new StringBuilder("showAd ");
        stringBuilder.append(b2.b);
        Logger.i((String)"IronSourceAdsPublisherAgent", (String)stringBuilder.toString());
        com.ironsource.sdk.g.c c2 = this.e.a(d.e.c, b2.b);
        if (c2 == null) {
            return;
        }
        this.a.a(new Runnable(this, c2, map){
            private /* synthetic */ com.ironsource.sdk.g.c a;
            private /* synthetic */ Map b;
            private /* synthetic */ b c;
            {
                this.c = b2;
                this.a = c2;
                this.b = map;
            }

            public final void run() {
                this.c.a.b(this.a, this.b, (com.ironsource.sdk.j.a.c)this.c);
            }
        });
    }

    public final void b(d.e e2, String string2) {
        com.ironsource.sdk.g.c c2 = this.d(e2, string2);
        if (c2 != null && e2 != d.e.e) {
            com.ironsource.sdk.j.b b2;
            if (e2 == d.e.c) {
                com.ironsource.sdk.j.c c3 = b.a(c2);
                if (c3 != null) {
                    c3.onInterstitialClick();
                }
                return;
            }
            if (e2 == d.e.a && (b2 = b.b(c2)) != null) {
                b2.onBannerClick();
            }
        }
    }

    public final void b(String string2) {
        com.ironsource.sdk.g.c c2 = this.d(d.e.c, string2);
        com.ironsource.sdk.a.a a2 = new com.ironsource.sdk.a.a().a("demandsourcename", (Object)string2);
        if (c2 != null) {
            com.ironsource.sdk.a.a a3 = a2.a("producttype", (Object)com.ironsource.sdk.a.g.a((com.ironsource.sdk.g.c)c2, (d.e)d.e.c)).a("isbiddinginstance", (Object)com.ironsource.sdk.a.g.a((com.ironsource.sdk.g.c)c2));
            a3.a("custom_c", (Object)com.ironsource.sdk.service.a.c((String)c2.b));
            com.ironsource.sdk.service.a.b((String)c2.b);
            com.ironsource.sdk.j.c c3 = b.a(c2);
            if (c3 != null) {
                c3.onInterstitialLoadSuccess();
            }
        }
        com.ironsource.sdk.a.f.a((h.a)h.l, (Map)a2.a);
    }

    public final void b(String string2, int n2) {
        com.ironsource.sdk.g.c c2 = this.d(d.e.c, string2);
        com.ironsource.sdk.j.c c3 = b.a(c2);
        if (c2 != null) {
            if (c3 == null) {
                return;
            }
            c3.onInterstitialAdRewarded(string2, n2);
        }
    }

    public final void b(String string2, String string3) {
        com.ironsource.sdk.g.c c2 = this.d(d.e.c, string2);
        com.ironsource.sdk.a.a a2 = new com.ironsource.sdk.a.a();
        a2.a("callfailreason", (Object)string3).a("demandsourcename", (Object)string2);
        if (c2 != null) {
            com.ironsource.sdk.a.a a3 = a2.a("producttype", (Object)com.ironsource.sdk.a.g.a((com.ironsource.sdk.g.c)c2, (d.e)d.e.c));
            Object object = c2.e == 2 ? com.ironsource.sdk.f.b.a : com.ironsource.sdk.f.b.b;
            com.ironsource.sdk.a.a a4 = a3.a("generalmessage", object).a("isbiddinginstance", (Object)com.ironsource.sdk.a.g.a((com.ironsource.sdk.g.c)c2));
            a4.a("custom_c", (Object)com.ironsource.sdk.service.a.c((String)c2.b));
            com.ironsource.sdk.service.a.b((String)c2.b);
            com.ironsource.sdk.j.c c3 = b.a(c2);
            if (c3 != null) {
                c3.onInterstitialLoadFailed(string3);
            }
        }
        com.ironsource.sdk.a.f.a((h.a)h.g, (Map)a2.a);
    }

    public final boolean b(com.ironsource.sdk.b b2) {
        StringBuilder stringBuilder = new StringBuilder("isAdAvailable ");
        stringBuilder.append(b2.b);
        Logger.d((String)"IronSourceAdsPublisherAgent", (String)stringBuilder.toString());
        com.ironsource.sdk.g.c c2 = this.e.a(d.e.c, b2.b);
        if (c2 == null) {
            return false;
        }
        return c2.f;
    }

    public final void c(Activity activity) {
        if (this.k) {
            return;
        }
        this.e(activity);
    }

    public final void c(d.e e2, String string2) {
        com.ironsource.sdk.g.c c2 = this.d(e2, string2);
        if (c2 != null && e2 == d.e.c) {
            com.ironsource.sdk.j.c c3 = b.a(c2);
            if (c3 != null) {
                c3.onInterstitialOpen();
            }
            return;
        }
    }

    public final void c(String string2) {
        com.ironsource.sdk.j.c c2;
        com.ironsource.sdk.g.c c3 = this.d(d.e.c, string2);
        if (c3 != null && (c2 = b.a(c3)) != null) {
            c2.onInterstitialShowSuccess();
        }
    }

    public final void c(String string2, String string3) {
        com.ironsource.sdk.j.c c2;
        com.ironsource.sdk.g.c c3 = this.d(d.e.c, string2);
        if (c3 != null && (c2 = b.a(c3)) != null) {
            c2.onInterstitialShowFailed(string3);
        }
    }

    @Override
    public final void d(Activity activity) {
        try {
            this.a.e();
            this.a.b((Context)activity);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    public final void d(String string2, String string3) {
        com.ironsource.sdk.j.b b2;
        com.ironsource.sdk.g.c c2 = this.d(d.e.a, string2);
        if (c2 != null && (b2 = b.b(c2)) != null) {
            b2.onBannerLoadFail(string3);
        }
    }

    @Override
    public final void e(Activity activity) {
        this.l.a(activity);
        this.a.d();
        this.a.a((Context)activity);
    }

}

