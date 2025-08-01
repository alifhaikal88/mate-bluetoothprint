/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.PointF
 *  android.net.Uri
 *  android.net.Uri$Builder
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.StrictMode
 *  android.os.StrictMode$ThreadPolicy
 *  android.text.TextUtils
 *  com.applovin.impl.sdk.network.j
 *  com.applovin.impl.sdk.network.j$a
 *  com.applovin.sdk.AppLovinAdType
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicReference
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk;

import android.content.Context;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.text.TextUtils;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.SessionTracker;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.ad.c;
import com.applovin.impl.sdk.ad.d;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.ad.f;
import com.applovin.impl.sdk.ad.i;
import com.applovin.impl.sdk.array.ArrayDirectDownloadAd;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.e.m;
import com.applovin.impl.sdk.e.n;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.e.s;
import com.applovin.impl.sdk.g;
import com.applovin.impl.sdk.network.PostbackServiceImpl;
import com.applovin.impl.sdk.network.j;
import com.applovin.impl.sdk.network.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.p;
import com.applovin.impl.sdk.q;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.u;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdService;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinPostbackListener;
import com.applovin.sdk.AppLovinSdkSettings;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

public class AppLovinAdServiceImpl
implements AppLovinAdService {
    private final o a;
    private final y b;
    private final Handler c = new Handler(Looper.getMainLooper());
    private final Map<d, c> d;
    private final Object e = new Object();
    private final Map<String, String> f = new HashMap();
    private final AtomicReference<JSONObject> g = new AtomicReference();

    AppLovinAdServiceImpl(o o2) {
        HashMap hashMap;
        this.a = o2;
        this.b = o2.F();
        this.d = hashMap = new HashMap(6);
        hashMap.put((Object)d.g(), (Object)new c());
        hashMap.put((Object)d.h(), (Object)new c());
        hashMap.put((Object)d.i(), (Object)new c());
        hashMap.put((Object)d.j(), (Object)new c());
        hashMap.put((Object)d.k(), (Object)new c());
        hashMap.put((Object)d.l(), (Object)new c());
    }

    private Uri a(Uri uri, String string2) {
        try {
            Uri uri2 = Uri.parse((String)uri.getQueryParameter(string2));
            return uri2;
        }
        catch (Throwable throwable) {
            this.a.F();
            if (y.a()) {
                y y2 = this.a.F();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to parse query parameter into Uri: ");
                stringBuilder.append(string2);
                y2.d("AppLovinAdService", stringBuilder.toString());
            }
            this.a.ag().a("AppLovinAdService", "buildDeepLinkPlusUrl", throwable);
            return null;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private c a(d d2) {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            c c2 = (c)this.d.get((Object)d2);
            if (c2 == null) {
                c2 = new c();
                this.d.put((Object)d2, (Object)c2);
            }
            return c2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String a(String string2, long l2, int n2, String string3, boolean bl) {
        try {
            if (!StringUtils.isValidString(string2)) {
                return null;
            }
            if (n2 >= 0) {
                if (n2 <= 100) return Uri.parse((String)string2).buildUpon().appendQueryParameter("et_s", Long.toString((long)l2)).appendQueryParameter("pv", Integer.toString((int)n2)).appendQueryParameter("vid_ts", string3).appendQueryParameter("uvs", Boolean.toString((boolean)bl)).build().toString();
            }
        }
        catch (Throwable throwable) {
            if (y.a()) {
                y y2 = this.b;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unknown error parsing the video end url: ");
                stringBuilder.append(string2);
                y2.b("AppLovinAdService", stringBuilder.toString(), throwable);
            }
            this.a.ag().a("AppLovinAdService", "buildVideoEndUrl", throwable);
            return null;
        }
        n2 = 0;
        return Uri.parse((String)string2).buildUpon().appendQueryParameter("et_s", Long.toString((long)l2)).appendQueryParameter("pv", Integer.toString((int)n2)).appendQueryParameter("vid_ts", string3).appendQueryParameter("uvs", Boolean.toString((boolean)bl)).build().toString();
    }

    private String a(String string2, long l2, long l3, List<Long> list, boolean bl, int n2) {
        if (StringUtils.isValidString(string2)) {
            Uri.Builder builder = Uri.parse((String)string2).buildUpon().appendQueryParameter("et_ms", Long.toString((long)l2)).appendQueryParameter("vs_ms", Long.toString((long)l3));
            if (list != null && list.size() > 0) {
                builder.appendQueryParameter("ec_ms", list.toString());
            }
            if (n2 != com.applovin.impl.sdk.j.a) {
                builder.appendQueryParameter("musw_ch", Boolean.toString((boolean)bl));
                builder.appendQueryParameter("musw_st", Boolean.toString((boolean)com.applovin.impl.sdk.j.a(n2)));
            }
            return builder.build().toString();
        }
        return null;
    }

    private void a(final int n2, final AppLovinAdLoadListener appLovinAdLoadListener) {
        this.c.post(new Runnable(){

            public void run() {
                try {
                    AppLovinAdLoadListener appLovinAdLoadListener2 = appLovinAdLoadListener;
                    if (appLovinAdLoadListener2 instanceof i) {
                        ((i)appLovinAdLoadListener2).failedToReceiveAdV2(new AppLovinError(n2, ""));
                        return;
                    }
                    appLovinAdLoadListener2.failedToReceiveAd(n2);
                    return;
                }
                catch (Throwable throwable) {
                    y.c("AppLovinAdService", "Unable to notify listener about ad load failure", throwable);
                    AppLovinAdServiceImpl.this.a.ag().a("AppLovinAdService", "notifyAdLoadFailedCallback", throwable);
                    return;
                }
            }
        });
    }

    private void a(Uri uri, e e2, AppLovinAdView appLovinAdView, com.applovin.impl.adview.b b2) {
        if (u.a(uri, appLovinAdView.getContext(), this.a)) {
            com.applovin.impl.sdk.utils.o.c(b2.g(), (AppLovinAd)e2, appLovinAdView);
        }
        b2.o();
    }

    private void a(Uri uri, e e2, AppLovinAdView appLovinAdView, com.applovin.impl.adview.b b2, Context context, o o2) {
        if (uri != null && StringUtils.isValidString(uri.getQuery())) {
            Uri uri2 = this.a(uri, "primaryUrl");
            List<Uri> list = this.b(uri, "primaryTrackingUrl");
            Uri uri3 = this.a(uri, "fallbackUrl");
            List<Uri> list2 = this.b(uri, "fallbackTrackingUrl");
            if (uri2 == null && uri3 == null) {
                o2.F();
                if (y.a()) {
                    o2.F().e("AppLovinAdService", "Failed to parse both primary and backup URLs for Deep Link+ command");
                }
                return;
            }
            if (!this.a(uri2, "primary", list, e2, appLovinAdView, b2, context, o2)) {
                this.a(uri3, "backup", list2, e2, appLovinAdView, b2, context, o2);
            }
            if (b2 != null) {
                b2.o();
                return;
            }
        } else {
            o2.F();
            if (y.a()) {
                o2.F().e("AppLovinAdService", "Failed to execute Deep Link+ command - no query parameters found");
            }
        }
    }

    private void a(Uri uri, e e2, com.applovin.impl.adview.b b2, final com.applovin.impl.adview.activity.b.a a2) {
        if (y.a()) {
            y y2 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Forwarding click ");
            stringBuilder.append((Object)uri);
            y2.b("AppLovinAdService", stringBuilder.toString());
        }
        e2.setMaxAdValue("forwarding_clicked_url", uri.toString());
        String string2 = (String)this.a.ay().getExtraParameters().get((Object)"close_ad_on_forwarding_click_scheme");
        if (StringUtils.isValidString(string2) && Boolean.parseBoolean((String)string2)) {
            if (a2 != null) {
                this.c.post(new Runnable(){

                    public void run() {
                        if (a2 != null) {
                            AppLovinAdServiceImpl.this.b;
                            if (y.a()) {
                                AppLovinAdServiceImpl.this.b.b("AppLovinAdService", "Dismissing ad after forwarding click");
                            }
                            a2.h();
                        }
                    }
                });
                return;
            }
            if (b2 != null && !w.a(e2.getSize())) {
                if (y.a()) {
                    this.b.b("AppLovinAdService", "Closing ad after forwarding click");
                }
                b2.l();
            }
        }
    }

    private void a(AppLovinError appLovinError, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (appLovinAdLoadListener instanceof i) {
            ((i)appLovinAdLoadListener).failedToReceiveAdV2(appLovinError);
            return;
        }
        appLovinAdLoadListener.failedToReceiveAd(appLovinError.getCode());
    }

    private void a(d d2, b b2) {
        AppLovinAdImpl appLovinAdImpl = this.a.Q().a(d2);
        if (appLovinAdImpl != null) {
            if (y.a()) {
                y y2 = this.b;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Using pre-loaded ad: ");
                stringBuilder.append((Object)appLovinAdImpl);
                stringBuilder.append(" for ");
                stringBuilder.append((Object)d2);
                y2.b("AppLovinAdService", stringBuilder.toString());
            }
            b2.adReceived(appLovinAdImpl);
            return;
        }
        this.a(new n(d2, b2, this.a));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(d d2, AppLovinAdLoadListener appLovinAdLoadListener) {
        Object object;
        if (d2 == null) {
            throw new IllegalArgumentException("No zone specified");
        }
        if (appLovinAdLoadListener == null) {
            throw new IllegalArgumentException("No callback specified");
        }
        this.a.F();
        if (y.a()) {
            y y2 = this.a.F();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Loading next ad of zone {");
            stringBuilder.append((Object)d2);
            stringBuilder.append("}...");
            y2.b("AppLovinAdService", stringBuilder.toString());
        }
        c c2 = this.a(d2);
        Object object2 = object = c2.a;
        synchronized (object2) {
            c2.c.add((Object)appLovinAdLoadListener);
            if (!c2.b) {
                c2.b = true;
                this.a(d2, new b(c2));
            } else if (y.a()) {
                this.b.b("AppLovinAdService", "Already waiting on an ad load...");
            }
            return;
        }
    }

    private void a(e e2, Uri uri, com.applovin.impl.adview.activity.b.a a2, Context context) {
        if (this.a(uri.getScheme())) {
            this.a(uri, e2, null, a2);
            return;
        }
        if (u.a(uri)) {
            this.a(uri, e2, null, null, context, this.a);
            return;
        }
        u.a(uri, context, this.a);
    }

    private void a(e e2, AppLovinAdView appLovinAdView, com.applovin.impl.adview.b b2, Uri uri) {
        if (this.a(uri.getScheme())) {
            this.a(uri, e2, b2, null);
            return;
        }
        if (u.a(uri)) {
            this.a(uri, e2, appLovinAdView, b2, appLovinAdView.getContext(), this.a);
            return;
        }
        this.a(uri, e2, appLovinAdView, b2);
    }

    private void a(com.applovin.impl.sdk.d.a a2) {
        if (StringUtils.isValidString(a2.a())) {
            String string2 = a2.a();
            String string3 = StringUtils.isValidString(a2.b()) ? a2.b() : null;
            this.a.ai().a(j.p().c(string2).d(string3).b(a2.c()).a(false).d(a2.d()).a());
            return;
        }
        if (y.a()) {
            this.b.d("AppLovinAdService", "Requested a postback dispatch for a null URL; nothing to do...");
        }
    }

    private void a(com.applovin.impl.sdk.e.d d2) {
        if (!this.a.d()) {
            y.h("AppLovinSdk", "Attempted to load ad before SDK initialization. Please wait until after the SDK has initialized, e.g. AppLovinSdk.initializeSdk(Context, SdkInitializationListener).");
        }
        this.a.a();
        this.a.G().a(d2, r.b.a);
    }

    private void a(final AppLovinAd appLovinAd, final AppLovinAdLoadListener appLovinAdLoadListener) {
        this.c.post(new Runnable(){

            public void run() {
                try {
                    appLovinAdLoadListener.adReceived(appLovinAd);
                    return;
                }
                catch (Throwable throwable) {
                    y.c("AppLovinAdService", "Unable to notify listener about a newly loaded ad", throwable);
                    AppLovinAdServiceImpl.this.a.ag().a("AppLovinAdService", "notifyAdLoadedCallback", throwable);
                    return;
                }
            }
        });
    }

    private boolean a(Uri uri, String string2, List<Uri> list, e e2, AppLovinAdView appLovinAdView, com.applovin.impl.adview.b b2, Context context, o o2) {
        boolean bl;
        o2.F();
        if (y.a()) {
            y y2 = o2.F();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Opening ");
            stringBuilder.append(string2);
            stringBuilder.append(" URL: ");
            stringBuilder.append((Object)uri);
            y2.b("AppLovinAdService", stringBuilder.toString());
        }
        if (bl = u.a(uri, context, o2)) {
            o2.F();
            if (y.a()) {
                y y3 = o2.F();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("URL opened successfully, dispatching tracking URLs: ");
                stringBuilder.append(list);
                y3.b("AppLovinAdService", stringBuilder.toString());
            }
            for (Uri uri2 : list) {
                o2.ah().dispatchPostbackAsync(uri2.toString(), null);
            }
            if (b2 != null) {
                com.applovin.impl.sdk.utils.o.c(b2.g(), (AppLovinAd)e2, appLovinAdView);
                return bl;
            }
        } else {
            o2.F();
            if (y.a()) {
                o2.F().e("AppLovinAdService", "URL failed to open");
            }
        }
        return bl;
    }

    private boolean a(String string2) {
        String string3 = (String)this.a.ay().getExtraParameters().get((Object)"forwarding_click_scheme");
        return StringUtils.isValidString(string3) && StringUtils.isValidString(string2) && string2.equalsIgnoreCase(string3);
    }

    private List<Uri> b(Uri uri, String string2) {
        List list = uri.getQueryParameters(string2);
        ArrayList arrayList = new ArrayList(list.size());
        for (String string3 : list) {
            try {
                arrayList.add((Object)Uri.parse((String)string3));
            }
            catch (Throwable throwable) {
                this.a.F();
                if (y.a()) {
                    y y2 = this.a.F();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unable to parse query parameter into Uri: ");
                    stringBuilder.append(string2);
                    y2.d("AppLovinAdService", stringBuilder.toString());
                }
                this.a.ag().a("AppLovinAdService", "buildDeepLinkPlusUrlList", throwable);
            }
        }
        return arrayList;
    }

    private void b(final AppLovinError appLovinError, final AppLovinAdLoadListener appLovinAdLoadListener) {
        this.c.post(new Runnable(){

            public void run() {
                try {
                    AppLovinAdLoadListener appLovinAdLoadListener2 = appLovinAdLoadListener;
                    if (appLovinAdLoadListener2 instanceof i) {
                        ((i)appLovinAdLoadListener2).failedToReceiveAdV2(appLovinError);
                        return;
                    }
                    appLovinAdLoadListener2.failedToReceiveAd(appLovinError.getCode());
                    return;
                }
                catch (Throwable throwable) {
                    y.c("AppLovinAdService", "Unable to notify listener about ad load failure", throwable);
                    AppLovinAdServiceImpl.this.a.ag().a("AppLovinAdService", "notifyAdLoadFailedCallbackV2", throwable);
                    return;
                }
            }
        });
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void addCustomQueryParams(Map<String, String> map) {
        Map<String, String> map2;
        Map<String, String> map3 = map2 = this.f;
        synchronized (map3) {
            this.f.putAll(map);
            return;
        }
    }

    public AppLovinAd dequeueAd(d d2) {
        AppLovinAdImpl appLovinAdImpl = this.a.Q().b(d2);
        if (y.a()) {
            y y2 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Dequeued ad: ");
            stringBuilder.append((Object)appLovinAdImpl);
            stringBuilder.append(" for zone: ");
            stringBuilder.append((Object)d2);
            stringBuilder.append("...");
            y2.b("AppLovinAdService", stringBuilder.toString());
        }
        return appLovinAdImpl;
    }

    public JSONObject getAndResetCustomPostBody() {
        return (JSONObject)this.g.getAndSet(null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Map<String, String> getAndResetCustomQueryParams() {
        Map<String, String> map;
        Map<String, String> map2 = map = this.f;
        synchronized (map2) {
            Map<String, String> map3 = CollectionUtils.map(this.f);
            this.f.clear();
            return map3;
        }
    }

    @Override
    public String getBidToken() {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.allowThreadDiskReads();
        String string2 = this.a.M() != null ? this.a.M().a() : this.a.K().a();
        StrictMode.setThreadPolicy((StrictMode.ThreadPolicy)threadPolicy);
        return string2;
    }

    @Override
    public void loadNextAd(AppLovinAdSize appLovinAdSize, AppLovinAdLoadListener appLovinAdLoadListener) {
        this.a(d.a(appLovinAdSize, AppLovinAdType.REGULAR), appLovinAdLoadListener);
    }

    public void loadNextAd(String string2, AppLovinAdSize appLovinAdSize, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (y.a()) {
            y y2 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Loading next ad of zone {");
            stringBuilder.append(string2);
            stringBuilder.append("} with size ");
            stringBuilder.append((Object)appLovinAdSize);
            y2.b("AppLovinAdService", stringBuilder.toString());
        }
        this.a(d.a(appLovinAdSize, AppLovinAdType.REGULAR, string2), appLovinAdLoadListener);
    }

    @Override
    public void loadNextAdForAdToken(String string2, AppLovinAdLoadListener appLovinAdLoadListener) {
        String string3 = string2 != null ? string2.trim() : null;
        if (TextUtils.isEmpty((CharSequence)string3)) {
            y.j("AppLovinAdService", "Empty ad token");
            this.a(new AppLovinError(-8, "Empty ad token"), appLovinAdLoadListener);
            return;
        }
        com.applovin.impl.sdk.ad.c c2 = new com.applovin.impl.sdk.ad.c(string3, this.a);
        AppLovinAdLoadListener appLovinAdLoadListener2 = this.a.a(com.applovin.impl.sdk.c.b.az) != false ? new a(appLovinAdLoadListener) : appLovinAdLoadListener;
        if (c2.b() == c.a.b) {
            if (y.a()) {
                y y2 = this.b;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Loading next ad for token: ");
                stringBuilder.append((Object)c2);
                y2.b("AppLovinAdService", stringBuilder.toString());
            }
            this.a(new com.applovin.impl.sdk.e.o(c2, appLovinAdLoadListener2, this.a));
            return;
        }
        if (c2.b() == c.a.c) {
            JSONObject jSONObject = c2.d();
            if (jSONObject != null) {
                com.applovin.impl.sdk.utils.i.g(jSONObject, this.a);
                com.applovin.impl.sdk.utils.i.e(jSONObject, this.a);
                com.applovin.impl.sdk.utils.i.d(jSONObject, this.a);
                com.applovin.impl.sdk.utils.i.f(jSONObject, this.a);
                g.a(this.a);
                if (JsonUtils.getJSONArray(jSONObject, "ads", new JSONArray()).length() > 0) {
                    if (y.a()) {
                        y y3 = this.b;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Rendering ad for token: ");
                        stringBuilder.append((Object)c2);
                        y3.b("AppLovinAdService", stringBuilder.toString());
                    }
                    d d2 = w.a(jSONObject, this.a);
                    s s2 = new s(jSONObject, d2, com.applovin.impl.sdk.ad.b.f, appLovinAdLoadListener2, this.a);
                    this.a(s2);
                    return;
                }
                if (y.a()) {
                    y y4 = this.b;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("No ad returned from the server for token: ");
                    stringBuilder.append((Object)c2);
                    y4.e("AppLovinAdService", stringBuilder.toString());
                }
                this.a(AppLovinError.NO_FILL, appLovinAdLoadListener);
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to retrieve ad response JSON from token: ");
            stringBuilder.append(c2.a());
            String string4 = stringBuilder.toString();
            AppLovinError appLovinError = new AppLovinError(-8, string4);
            y.j("AppLovinAdService", string4);
            this.a(appLovinError, appLovinAdLoadListener);
            return;
        }
        AppLovinError appLovinError = new AppLovinError(-8, "Invalid token type");
        y.j("AppLovinAdService", "Invalid token type");
        this.a(appLovinError, appLovinAdLoadListener);
    }

    @Override
    public void loadNextAdForZoneId(String string2, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            if (y.a()) {
                y y2 = this.b;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Loading next ad of zone {");
                stringBuilder.append(string2);
                stringBuilder.append("}");
                y2.b("AppLovinAdService", stringBuilder.toString());
            }
            this.a(d.a(string2), appLovinAdLoadListener);
            return;
        }
        throw new IllegalArgumentException("No zone id specified");
    }

    @Override
    public void loadNextAdForZoneIds(List<String> list, AppLovinAdLoadListener appLovinAdLoadListener) {
        List<String> list2 = CollectionUtils.removeTrimmedEmptyStrings(list);
        if (list2 != null && !list2.isEmpty()) {
            if (y.a()) {
                y y2 = this.b;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Loading next ad for zones: ");
                stringBuilder.append(list2);
                y2.b("AppLovinAdService", stringBuilder.toString());
            }
            this.a(new m(list2, appLovinAdLoadListener, this.a));
            return;
        }
        y.j("AppLovinAdService", "No zones were provided");
        this.a(-7, appLovinAdLoadListener);
    }

    public void loadNextIncentivizedAd(String string2, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (y.a()) {
            y y2 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Loading next incentivized ad of zone {");
            stringBuilder.append(string2);
            stringBuilder.append("}");
            y2.b("AppLovinAdService", stringBuilder.toString());
        }
        this.a(d.b(string2), appLovinAdLoadListener);
    }

    public void maybeSubmitPersistentPostbacks(List<com.applovin.impl.sdk.d.a> list) {
        if (list != null && !list.isEmpty()) {
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                this.a((com.applovin.impl.sdk.d.a)iterator.next());
            }
        }
    }

    public void setCustomPostBody(JSONObject jSONObject) {
        this.g.set((Object)jSONObject);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppLovinAdService{adLoadStates=");
        stringBuilder.append(this.d);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public void trackAndLaunchClick(final e e2, final AppLovinAdView appLovinAdView, final com.applovin.impl.adview.b b2, final Uri uri, PointF pointF, boolean bl, boolean bl2) {
        if (e2 == null) {
            if (y.a()) {
                this.b.e("AppLovinAdService", "Unable to track ad view click. No ad specified");
            }
            return;
        }
        if (y.a()) {
            this.b.b("AppLovinAdService", "Tracking click on an ad...");
        }
        this.maybeSubmitPersistentPostbacks(e2.a(pointF, bl, bl2));
        if (appLovinAdView != null && uri != null) {
            if (e2.isDirectDownloadEnabled()) {
                ArrayService arrayService = this.a.af();
                ArrayService.DirectDownloadListener directDownloadListener = new ArrayService.DirectDownloadListener(){

                    @Override
                    public void onAppDetailsDismissed() {
                        if (b2 != null) {
                            AppLovinAdServiceImpl.this.a.U().resumeForClick();
                            com.applovin.impl.sdk.utils.o.b(b2.g(), (AppLovinAd)e2, appLovinAdView);
                        }
                    }

                    @Override
                    public void onAppDetailsDisplayed() {
                        AppLovinAdServiceImpl.this.a.U().pauseForClick();
                        com.applovin.impl.adview.b b22 = b2;
                        if (b22 != null) {
                            b22.o();
                            com.applovin.impl.sdk.utils.o.a(b2.g(), (AppLovinAd)e2, appLovinAdView);
                        }
                    }

                    @Override
                    public void onFailure() {
                        AppLovinAdServiceImpl.this.b;
                        if (y.a()) {
                            AppLovinAdServiceImpl.this.b.b("AppLovinAdService", "Could not execute Direct Install/Direct Download - falling back to normal click logic");
                        }
                        AppLovinAdServiceImpl.this.a(e2, appLovinAdView, b2, uri);
                    }
                };
                arrayService.startDirectInstallOrDownloadProcess(e2, bl2, directDownloadListener);
                return;
            }
            this.a(e2, appLovinAdView, b2, uri);
            return;
        }
        if (y.a()) {
            this.b.e("AppLovinAdService", "Unable to launch click - adView has been prematurely destroyed");
        }
    }

    public void trackAndLaunchVideoClick(final e e2, final Uri uri, PointF pointF, boolean bl, final com.applovin.impl.adview.activity.b.a a2, final Context context) {
        if (e2 == null) {
            if (y.a()) {
                this.b.e("AppLovinAdService", "Unable to track video click. No ad specified");
            }
            return;
        }
        if (y.a()) {
            this.b.b("AppLovinAdService", "Tracking VIDEO click on an ad...");
        }
        this.maybeSubmitPersistentPostbacks(e2.a(pointF, bl));
        if (e2.isDirectDownloadEnabled()) {
            ArrayService arrayService = this.a.af();
            ArrayService.DirectDownloadListener directDownloadListener = new ArrayService.DirectDownloadListener(){

                @Override
                public void onAppDetailsDismissed() {
                    AppLovinAdServiceImpl.this.a.U().resumeForClick();
                }

                @Override
                public void onAppDetailsDisplayed() {
                    AppLovinAdServiceImpl.this.a.U().pauseForClick();
                }

                @Override
                public void onFailure() {
                    AppLovinAdServiceImpl.this.b;
                    if (y.a()) {
                        AppLovinAdServiceImpl.this.b.b("AppLovinAdService", "Could not execute Direct Install/Direct Download - falling back to normal click logic");
                    }
                    AppLovinAdServiceImpl.this.a(e2, uri, a2, context);
                }
            };
            arrayService.startDirectInstallOrDownloadProcess(e2, bl, directDownloadListener);
            return;
        }
        this.a(e2, uri, a2, context);
    }

    public void trackAppKilled(e e2) {
        List<com.applovin.impl.sdk.d.a> list;
        if (e2 == null) {
            if (y.a()) {
                this.b.e("AppLovinAdService", "Unable to track app killed. No ad specified");
            }
            return;
        }
        if (y.a()) {
            this.b.b("AppLovinAdService", "Tracking app killed during ad...");
        }
        if ((list = e2.ax()) != null && !list.isEmpty()) {
            for (com.applovin.impl.sdk.d.a a2 : list) {
                this.a(new com.applovin.impl.sdk.d.a(a2.a(), a2.b()));
            }
        } else if (y.a()) {
            y y2 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to track app killed during AD #");
            stringBuilder.append(e2.getAdIdNumber());
            stringBuilder.append(". Missing app killed tracking URL.");
            y2.d("AppLovinAdService", stringBuilder.toString());
        }
    }

    public void trackFullScreenAdClosed(e e2, long l2, List<Long> list, long l3, boolean bl, int n2) {
        List<com.applovin.impl.sdk.d.a> list2;
        if (e2 == null) {
            if (y.a()) {
                this.b.e("AppLovinAdService", "Unable to track ad closed. No ad specified.");
            }
            return;
        }
        if (y.a()) {
            this.b.b("AppLovinAdService", "Tracking ad closed...");
        }
        if ((list2 = e2.aw()) != null && !list2.isEmpty()) {
            for (com.applovin.impl.sdk.d.a a2 : list2) {
                String string2 = this.a(a2.a(), l2, l3, list, bl, n2);
                String string3 = this.a(a2.b(), l2, l3, list, bl, n2);
                if (StringUtils.isValidString(string2)) {
                    this.a(new com.applovin.impl.sdk.d.a(string2, string3));
                    continue;
                }
                if (!y.a()) continue;
                y y2 = this.b;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to parse url: ");
                stringBuilder.append(a2.a());
                y2.e("AppLovinAdService", stringBuilder.toString());
            }
        } else if (y.a()) {
            y y3 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to track ad closed for AD #");
            stringBuilder.append(e2.getAdIdNumber());
            stringBuilder.append(". Missing ad close tracking URL.");
            stringBuilder.append(e2.getAdIdNumber());
            y3.d("AppLovinAdService", stringBuilder.toString());
        }
    }

    public void trackImpression(e e2) {
        if (e2 == null) {
            if (y.a()) {
                this.b.e("AppLovinAdService", "Unable to track impression click. No ad specified");
            }
            return;
        }
        if (y.a()) {
            this.b.b("AppLovinAdService", "Tracking impression on ad...");
        }
        this.maybeSubmitPersistentPostbacks(e2.ay());
    }

    public void trackVideoEnd(e e2, long l2, int n2, boolean bl) {
        List<com.applovin.impl.sdk.d.a> list;
        if (e2 == null) {
            if (y.a()) {
                this.b.e("AppLovinAdService", "Unable to track video end. No ad specified");
            }
            return;
        }
        if (y.a()) {
            this.b.b("AppLovinAdService", "Tracking video end on ad...");
        }
        if ((list = e2.av()) != null && !list.isEmpty()) {
            String string2 = Long.toString((long)System.currentTimeMillis());
            for (com.applovin.impl.sdk.d.a a2 : list) {
                if (StringUtils.isValidString(a2.a())) {
                    String string3 = this.a(a2.a(), l2, n2, string2, bl);
                    String string4 = this.a(a2.b(), l2, n2, string2, bl);
                    if (string3 != null) {
                        this.a(new com.applovin.impl.sdk.d.a(string3, string4));
                        continue;
                    }
                    if (!y.a()) continue;
                    y y2 = this.b;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Failed to parse url: ");
                    stringBuilder.append(a2.a());
                    y2.e("AppLovinAdService", stringBuilder.toString());
                    continue;
                }
                if (!y.a()) continue;
                this.b.d("AppLovinAdService", "Requested a postback dispatch for an empty video end URL; nothing to do...");
            }
        } else if (y.a()) {
            y y3 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to submit persistent postback for AD #");
            stringBuilder.append(e2.getAdIdNumber());
            stringBuilder.append(". Missing video end tracking URL.");
            y3.d("AppLovinAdService", stringBuilder.toString());
        }
    }

    private class a
    implements i {
        private AppLovinAdLoadListener b;

        public a(AppLovinAdLoadListener appLovinAdLoadListener) {
            this.b = appLovinAdLoadListener;
        }

        @Override
        public void adReceived(AppLovinAd appLovinAd) {
            AppLovinAdLoadListener appLovinAdLoadListener;
            if (!(appLovinAd instanceof f)) {
                com.applovin.impl.sdk.d d2 = AppLovinAdServiceImpl.this.a.Q();
                AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl)appLovinAd;
                d2.a(appLovinAdImpl);
                appLovinAd = new f(appLovinAdImpl.getAdZone(), AppLovinAdServiceImpl.this.a);
            }
            if ((appLovinAdLoadListener = this.b) != null) {
                appLovinAdLoadListener.adReceived(appLovinAd);
                return;
            }
            if (!AppLovinAdServiceImpl.this.a.a(com.applovin.impl.sdk.c.b.aA).booleanValue()) {
                return;
            }
            throw new IllegalStateException("Unable to notify listener about ad load");
        }

        @Override
        public void failedToReceiveAd(int n2) {
            this.failedToReceiveAdV2(new AppLovinError(n2, ""));
        }

        @Override
        public void failedToReceiveAdV2(AppLovinError appLovinError) {
            AppLovinAdServiceImpl.this.b(appLovinError, this.b);
            this.b = null;
        }
    }

    private class b
    implements i {
        private final c b;

        private b(c c2) {
            this.b = c2;
        }

        /*
         * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
         * Loose catch block
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Converted monitor instructions to comments
         * Lifted jumps to return sites
         */
        @Override
        public void adReceived(AppLovinAd appLovinAd) {
            Object object;
            AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl)appLovinAd;
            d d2 = appLovinAdImpl.getAdZone();
            if (!(appLovinAd instanceof f)) {
                AppLovinAdServiceImpl.this.a.Q().a(appLovinAdImpl);
                appLovinAd = new f(d2, AppLovinAdServiceImpl.this.a);
            }
            Object object2 = object = this.b.a;
            // MONITORENTER : object2
            HashSet hashSet = new HashSet(this.b.c);
            this.b.c.clear();
            this.b.b = false;
            // MONITOREXIT : object2
            Iterator iterator = hashSet.iterator();
            while (iterator.hasNext()) {
                AppLovinAdLoadListener appLovinAdLoadListener = (AppLovinAdLoadListener)iterator.next();
                AppLovinAdServiceImpl.this.a(appLovinAd, appLovinAdLoadListener);
            }
            return;
            {
                catch (Throwable throwable) {}
                {
                    // MONITOREXIT : object2
                    throw throwable;
                }
            }
        }

        /*
         * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
         * Loose catch block
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Converted monitor instructions to comments
         * Lifted jumps to return sites
         */
        @Override
        public void failedToReceiveAd(int n2) {
            Object object;
            Object object2 = object = this.b.a;
            // MONITORENTER : object2
            HashSet hashSet = new HashSet(this.b.c);
            this.b.c.clear();
            this.b.b = false;
            // MONITOREXIT : object2
            Iterator iterator = hashSet.iterator();
            while (iterator.hasNext()) {
                AppLovinAdLoadListener appLovinAdLoadListener = (AppLovinAdLoadListener)iterator.next();
                AppLovinAdServiceImpl.this.a(n2, appLovinAdLoadListener);
            }
            return;
            {
                catch (Throwable throwable) {}
                {
                    // MONITOREXIT : object2
                    throw throwable;
                }
            }
        }

        /*
         * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
         * Loose catch block
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Converted monitor instructions to comments
         * Lifted jumps to return sites
         */
        @Override
        public void failedToReceiveAdV2(AppLovinError appLovinError) {
            Object object;
            Object object2 = object = this.b.a;
            // MONITORENTER : object2
            HashSet hashSet = new HashSet(this.b.c);
            this.b.c.clear();
            this.b.b = false;
            // MONITOREXIT : object2
            Iterator iterator = hashSet.iterator();
            while (iterator.hasNext()) {
                AppLovinAdLoadListener appLovinAdLoadListener = (AppLovinAdLoadListener)iterator.next();
                if (appLovinAdLoadListener instanceof i) {
                    AppLovinAdServiceImpl.this.b(appLovinError, appLovinAdLoadListener);
                    continue;
                }
                AppLovinAdServiceImpl.this.a(appLovinError.getCode(), appLovinAdLoadListener);
            }
            return;
            {
                catch (Throwable throwable) {}
                {
                    // MONITOREXIT : object2
                    throw throwable;
                }
            }
        }
    }

    private static class c {
        final Object a = new Object();
        boolean b;
        final Collection<AppLovinAdLoadListener> c = new HashSet();

        private c() {
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("AdLoadState{, isWaitingForAd=");
            stringBuilder.append(this.b);
            stringBuilder.append(", pendingAdListeners=");
            stringBuilder.append(this.c);
            stringBuilder.append('}');
            return stringBuilder.toString();
        }
    }

}

