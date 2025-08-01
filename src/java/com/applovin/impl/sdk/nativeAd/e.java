/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.text.TextUtils
 *  android.webkit.URLUtil
 *  com.applovin.impl.c.a
 *  com.applovin.impl.sdk.AppLovinError
 *  com.applovin.impl.sdk.ad.b
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
 *  com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.CharSequence
 *  java.lang.Double
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.List
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.nativeAd;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.a.b;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.e.u;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAd;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import com.applovin.impl.sdk.nativeAd.a;
import com.applovin.impl.sdk.network.l;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class e
extends d
implements a.a,
AppLovinAdLoadListener {
    private final JSONObject a;
    private final JSONObject b;
    private final AppLovinNativeAdLoadListener c;
    private String d = "";
    private String e = "";
    private String i = "";
    private Double j = null;
    private String k = "";
    private Uri l = null;
    private Uri m = null;
    private com.applovin.impl.c.a n;
    private Uri o = null;
    private Uri p = null;
    private Uri q = null;
    private Uri r = null;
    private final List<String> s = new ArrayList();
    private final List<String> t = new ArrayList();
    private final List<l> u = new ArrayList();
    private final List<l> v = new ArrayList();
    private final List<l> w = new ArrayList();
    private final List<l> x = new ArrayList();

    public e(JSONObject jSONObject, JSONObject jSONObject2, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, o o2) {
        super("TaskRenderNativeAd", o2);
        this.a = jSONObject;
        this.b = jSONObject2;
        this.c = appLovinNativeAdLoadListener;
    }

    private void a() {
        AppLovinNativeAdImpl appLovinNativeAdImpl = new AppLovinNativeAdImpl.Builder(JsonUtils.shallowCopy(this.a), JsonUtils.shallowCopy(this.b), this.f).setTitle(this.d).setAdvertiser(this.e).setBody(this.i).setCallToAction(this.k).setStarRating(this.j).setIconUri(this.l).setMainImageUri(this.m).setPrivacyIconUri(this.o).setVastAd(this.n).setPrivacyDestinationUri(this.p).setClickDestinationUri(this.q).setClickDestinationBackupUri(this.r).setClickTrackingUrls(this.s).setJsTrackers(this.t).setImpressionRequests(this.u).setViewableMRC50Requests(this.v).setViewableMRC100Requests(this.w).setViewableVideo50Requests(this.x).build();
        appLovinNativeAdImpl.getAdEventTracker().b();
        if (y.a()) {
            y y2 = this.h;
            String string2 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Starting cache task for type: ");
            stringBuilder.append(appLovinNativeAdImpl.getType());
            stringBuilder.append("...");
            y2.b(string2, stringBuilder.toString());
        }
        a a2 = new a(appLovinNativeAdImpl, this.f, this);
        this.f.G().a((d)a2, r.b.a);
    }

    private void a(JSONObject jSONObject) {
        block9 : {
            String string2;
            JSONArray jSONArray;
            if (jSONObject == null) {
                return;
            }
            String string3 = JsonUtils.getString(jSONObject, "url", null);
            if (StringUtils.isValidString(string3)) {
                this.q = Uri.parse((String)string3);
                if (y.a()) {
                    y y2 = this.h;
                    String string4 = this.g;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Processed click destination URL: ");
                    stringBuilder.append((Object)this.q);
                    y2.b(string4, stringBuilder.toString());
                }
            }
            if (StringUtils.isValidString(string2 = JsonUtils.getString(jSONObject, "fallback", null))) {
                this.r = Uri.parse((String)string2);
                if (y.a()) {
                    y y3 = this.h;
                    String string5 = this.g;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Processed click destination backup URL: ");
                    stringBuilder.append((Object)this.r);
                    y3.b(string5, stringBuilder.toString());
                }
            }
            if ((jSONArray = JsonUtils.getJSONArray(jSONObject, "clicktrackers", null)) != null) {
                try {
                    this.s.addAll(JsonUtils.toList(jSONArray));
                    if (y.a()) {
                        y y4 = this.h;
                        String string6 = this.g;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Processed click tracking URLs: ");
                        stringBuilder.append(this.s);
                        y4.b(string6, stringBuilder.toString());
                        return;
                    }
                }
                catch (Throwable throwable) {
                    if (!y.a()) break block9;
                    this.h.b(this.g, "Failed to render click tracking URLs", throwable);
                }
            }
        }
    }

    private void b(final AppLovinNativeAdImpl appLovinNativeAdImpl) {
        AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

            public void run() {
                e.this.h;
                if (y.a()) {
                    e.this.h.b(e.this.g, "Preparing native ad view components...");
                }
                try {
                    appLovinNativeAdImpl.setUpNativeAdViewComponents();
                }
                catch (Throwable throwable) {
                    e.this.h;
                    if (y.a()) {
                        e.this.h.b(e.this.g, "Failed to prepare native ad view components", throwable);
                    }
                    e.this.b(throwable.getMessage());
                    e.this.f.ag().a(e.this.g, "prepareNativeComponents", throwable);
                    return;
                }
                e.this.h;
                if (y.a()) {
                    e.this.h.b(e.this.g, "Successfully prepared native ad view components");
                }
                appLovinNativeAdImpl.getAdEventTracker().c();
                e.this.c.onNativeAdLoaded((AppLovinNativeAd)appLovinNativeAdImpl);
            }
        });
    }

    private void b(String string2) {
        AppLovinError appLovinError = new AppLovinError(-6, string2);
        this.c.onNativeAdLoadFailed(appLovinError);
    }

    @Override
    public void a(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        if (y.a()) {
            this.h.b(this.g, "Successfully cached and loaded ad");
        }
        this.b(appLovinNativeAdImpl);
    }

    @Override
    public void adReceived(AppLovinAd appLovinAd) {
        if (y.a()) {
            this.h.b(this.g, "VAST ad rendered successfully");
        }
        this.n = (com.applovin.impl.c.a)appLovinAd;
        this.a();
    }

    @Override
    public void failedToReceiveAd(int n2) {
        if (y.a()) {
            this.h.e(this.g, "VAST ad failed to render");
        }
        this.a();
    }

    public void run() {
        String string2;
        JSONObject jSONObject;
        String string3 = JsonUtils.getString(this.a, "privacy_icon_url", null);
        if (URLUtil.isValidUrl((String)string3)) {
            this.o = Uri.parse((String)string3);
        }
        if (URLUtil.isValidUrl((String)(string2 = JsonUtils.getString(this.a, "privacy_url", null)))) {
            this.p = Uri.parse((String)string2);
        }
        if ((jSONObject = JsonUtils.getJSONObject(this.a, "ortb_response", null)) != null && jSONObject.length() != 0) {
            String string4 = JsonUtils.getString(jSONObject, "version", null);
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "value", null);
            if (y.a()) {
                y y2 = this.h;
                String string5 = this.g;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Rendering native ad for oRTB version: ");
                stringBuilder.append(string4);
                y2.b(string5, stringBuilder.toString());
            }
            JSONObject jSONObject3 = JsonUtils.getJSONObject(jSONObject2, "native", jSONObject2);
            this.a(JsonUtils.getJSONObject(jSONObject3, "link", null));
            JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject3, "assets", null);
            if (jSONArray != null && jSONArray.length() != 0) {
                JSONArray jSONArray2;
                JSONArray jSONArray3;
                String string6 = "";
                for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                    JSONObject jSONObject4 = JsonUtils.getJSONObject(jSONArray, i2, null);
                    if (jSONObject4.has("title")) {
                        this.d = JsonUtils.getString(JsonUtils.getJSONObject(jSONObject4, "title", null), "text", null);
                        if (!y.a()) continue;
                        y y3 = this.h;
                        String string7 = this.g;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Processed title: ");
                        stringBuilder.append(this.d);
                        y3.b(string7, stringBuilder.toString());
                        continue;
                    }
                    if (jSONObject4.has("link")) {
                        this.a(JsonUtils.getJSONObject(jSONObject4, "link", null));
                        continue;
                    }
                    if (jSONObject4.has("img")) {
                        int n2 = JsonUtils.getInt(jSONObject4, "id", -1);
                        JSONObject jSONObject5 = JsonUtils.getJSONObject(jSONObject4, "img", null);
                        int n3 = JsonUtils.getInt(jSONObject5, "type", -1);
                        String string8 = JsonUtils.getString(jSONObject5, "url", null);
                        if (n3 != 1 && 3 != n2) {
                            if (n3 != 3 && 2 != n2) {
                                if (y.a()) {
                                    y y4 = this.h;
                                    String string9 = this.g;
                                    StringBuilder stringBuilder = new StringBuilder();
                                    stringBuilder.append("Unrecognized image: ");
                                    stringBuilder.append((Object)jSONObject4);
                                    y4.d(string9, stringBuilder.toString());
                                }
                                int n4 = JsonUtils.getInt(jSONObject5, "w", -1);
                                int n5 = JsonUtils.getInt(jSONObject5, "h", -1);
                                if (n4 > 0 && n5 > 0) {
                                    if ((double)((float)n4 / (float)n5) > 1.0) {
                                        if (y.a()) {
                                            y y5 = this.h;
                                            String string10 = this.g;
                                            StringBuilder stringBuilder = new StringBuilder();
                                            stringBuilder.append("Inferring main image from ");
                                            stringBuilder.append(n4);
                                            stringBuilder.append("x");
                                            stringBuilder.append(n5);
                                            stringBuilder.append("...");
                                            y5.b(string10, stringBuilder.toString());
                                        }
                                        this.m = Uri.parse((String)string8);
                                        continue;
                                    }
                                    if (y.a()) {
                                        y y6 = this.h;
                                        String string11 = this.g;
                                        StringBuilder stringBuilder = new StringBuilder();
                                        stringBuilder.append("Inferring icon image from ");
                                        stringBuilder.append(n4);
                                        stringBuilder.append("x");
                                        stringBuilder.append(n5);
                                        stringBuilder.append("...");
                                        y6.b(string11, stringBuilder.toString());
                                    }
                                    this.l = Uri.parse((String)string8);
                                    continue;
                                }
                                if (!y.a()) continue;
                                this.h.d(this.g, "Skipping...");
                                continue;
                            }
                            this.m = Uri.parse((String)string8);
                            if (!y.a()) continue;
                            y y7 = this.h;
                            String string12 = this.g;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Processed main image URL: ");
                            stringBuilder.append((Object)this.m);
                            y7.b(string12, stringBuilder.toString());
                            continue;
                        }
                        this.l = Uri.parse((String)string8);
                        if (!y.a()) continue;
                        y y8 = this.h;
                        String string13 = this.g;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Processed icon URL: ");
                        stringBuilder.append((Object)this.l);
                        y8.b(string13, stringBuilder.toString());
                        continue;
                    }
                    if (jSONObject4.has("video")) {
                        string6 = JsonUtils.getString(JsonUtils.getJSONObject(jSONObject4, "video", null), "vasttag", null);
                        if (StringUtils.isValidString(string6)) {
                            if (!y.a()) continue;
                            this.h.b(this.g, "Processed VAST video");
                            continue;
                        }
                        if (!y.a()) continue;
                        y y9 = this.h;
                        String string14 = this.g;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Ignoring invalid \"vasttag\" for video: ");
                        stringBuilder.append((Object)jSONObject4);
                        y9.d(string14, stringBuilder.toString());
                        continue;
                    }
                    if (jSONObject4.has("data")) {
                        int n6 = JsonUtils.getInt(jSONObject4, "id", -1);
                        JSONObject jSONObject6 = JsonUtils.getJSONObject(jSONObject4, "data", null);
                        int n7 = JsonUtils.getInt(jSONObject6, "type", -1);
                        String string15 = JsonUtils.getString(jSONObject6, "value", null);
                        if (n7 != 1 && n6 != 8) {
                            if (n7 != 2 && n6 != 4) {
                                if (n7 != 12 && n6 != 5) {
                                    if (n7 != 3 && n6 != 6) {
                                        if (!y.a()) continue;
                                        y y10 = this.h;
                                        String string16 = this.g;
                                        StringBuilder stringBuilder = new StringBuilder();
                                        stringBuilder.append("Skipping unsupported data: ");
                                        stringBuilder.append((Object)jSONObject4);
                                        y10.d(string16, stringBuilder.toString());
                                        continue;
                                    }
                                    double d2 = w.a((String)string15, (double)-1.0);
                                    if (d2 == -1.0) {
                                        if (!y.a()) continue;
                                        y y11 = this.h;
                                        String string17 = this.g;
                                        StringBuilder stringBuilder = new StringBuilder();
                                        stringBuilder.append("Received invalid star rating: ");
                                        stringBuilder.append(string15);
                                        y11.b(string17, stringBuilder.toString());
                                        continue;
                                    }
                                    this.j = d2;
                                    if (!y.a()) continue;
                                    y y12 = this.h;
                                    String string18 = this.g;
                                    StringBuilder stringBuilder = new StringBuilder();
                                    stringBuilder.append("Processed star rating: ");
                                    stringBuilder.append((Object)this.j);
                                    y12.b(string18, stringBuilder.toString());
                                    continue;
                                }
                                this.k = string15;
                                if (!y.a()) continue;
                                y y13 = this.h;
                                String string19 = this.g;
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("Processed cta: ");
                                stringBuilder.append(this.k);
                                y13.b(string19, stringBuilder.toString());
                                continue;
                            }
                            this.i = string15;
                            if (!y.a()) continue;
                            y y14 = this.h;
                            String string20 = this.g;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Processed body: ");
                            stringBuilder.append(this.i);
                            y14.b(string20, stringBuilder.toString());
                            continue;
                        }
                        this.e = string15;
                        if (!y.a()) continue;
                        y y15 = this.h;
                        String string21 = this.g;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Processed advertiser: ");
                        stringBuilder.append(this.e);
                        y15.b(string21, stringBuilder.toString());
                        continue;
                    }
                    if (!y.a()) continue;
                    y y16 = this.h;
                    String string22 = this.g;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unsupported asset object: ");
                    stringBuilder.append((Object)jSONObject4);
                    y16.e(string22, stringBuilder.toString());
                }
                String string23 = JsonUtils.getString(jSONObject3, "jstracker", null);
                if (StringUtils.isValidString(string23)) {
                    this.t.add((Object)string23);
                    if (y.a()) {
                        y y17 = this.h;
                        String string24 = this.g;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Processed jstracker: ");
                        stringBuilder.append(string23);
                        y17.b(string24, stringBuilder.toString());
                    }
                }
                if ((jSONArray3 = JsonUtils.getJSONArray(jSONObject3, "imptrackers", null)) != null) {
                    for (int i3 = 0; i3 < jSONArray3.length(); ++i3) {
                        String string25;
                        Object object = JsonUtils.getObjectAtIndex(jSONArray3, i3, null);
                        if (!(object instanceof String) || TextUtils.isEmpty((CharSequence)(string25 = (String)object))) continue;
                        this.u.add(new l.a(this.f).d(string25).h(false).g(false).b());
                        if (!y.a()) continue;
                        y y18 = this.h;
                        String string26 = this.g;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Processed imptracker URL: ");
                        stringBuilder.append(string25);
                        y18.b(string26, stringBuilder.toString());
                    }
                }
                if ((jSONArray2 = JsonUtils.getJSONArray(jSONObject3, "eventtrackers", null)) != null) {
                    for (int i4 = 0; i4 < jSONArray2.length(); ++i4) {
                        JSONObject jSONObject7 = JsonUtils.getJSONObject(jSONArray2, i4, null);
                        int n8 = JsonUtils.getInt(jSONObject7, "event", -1);
                        int n9 = JsonUtils.getInt(jSONObject7, "method", -1);
                        String string27 = JsonUtils.getString(jSONObject7, "url", null);
                        if (TextUtils.isEmpty((CharSequence)string27)) continue;
                        if (n9 != 1 && n9 != 2) {
                            if (!y.a()) continue;
                            y y19 = this.h;
                            String string28 = this.g;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Unsupported method for event tracker: ");
                            stringBuilder.append((Object)jSONObject7);
                            y19.e(string28, stringBuilder.toString());
                            continue;
                        }
                        if (n9 == 2 && string27.startsWith("<script")) {
                            this.t.add((Object)string27);
                            continue;
                        }
                        l.a a2 = new l.a(this.f).d(string27).h(false).g(false);
                        boolean bl = n9 == 2;
                        l l2 = a2.i(bl).b();
                        if (n8 == 1) {
                            this.u.add(l2);
                            if (!y.a()) continue;
                            y y20 = this.h;
                            String string29 = this.g;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Processed impression URL: ");
                            stringBuilder.append(string27);
                            y20.b(string29, stringBuilder.toString());
                            continue;
                        }
                        if (n8 == 2) {
                            this.v.add(l2);
                            if (!y.a()) continue;
                            y y21 = this.h;
                            String string30 = this.g;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Processed viewable MRC50 URL: ");
                            stringBuilder.append(string27);
                            y21.b(string30, stringBuilder.toString());
                            continue;
                        }
                        if (n8 == 3) {
                            this.w.add(l2);
                            if (!y.a()) continue;
                            y y22 = this.h;
                            String string31 = this.g;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Processed viewable MRC100 URL: ");
                            stringBuilder.append(string27);
                            y22.b(string31, stringBuilder.toString());
                            continue;
                        }
                        if (n8 == 4) {
                            this.x.add(l2);
                            if (!y.a()) continue;
                            y y23 = this.h;
                            String string32 = this.g;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Processed viewable video 50 URL: ");
                            stringBuilder.append(string27);
                            y23.b(string32, stringBuilder.toString());
                            continue;
                        }
                        if (n8 == 555) {
                            if (!y.a()) continue;
                            y y24 = this.h;
                            String string33 = this.g;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Ignoring processing of OMID URL: ");
                            stringBuilder.append(string27);
                            y24.b(string33, stringBuilder.toString());
                            continue;
                        }
                        if (!y.a()) continue;
                        y y25 = this.h;
                        String string34 = this.g;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Unsupported event tracker: ");
                        stringBuilder.append((Object)jSONObject7);
                        y25.e(string34, stringBuilder.toString());
                    }
                }
                if (StringUtils.isValidString(string6)) {
                    if (y.a()) {
                        this.h.b(this.g, "Processing VAST video...");
                    }
                    JSONObject jSONObject8 = JsonUtils.shallowCopy(this.a);
                    JSONObject jSONObject9 = JsonUtils.shallowCopy(this.b);
                    com.applovin.impl.sdk.ad.b b2 = com.applovin.impl.sdk.ad.b.a;
                    o o2 = this.f;
                    u u2 = u.a(string6, jSONObject8, jSONObject9, b2, this, o2);
                    this.f.G().a((d)u2);
                    return;
                }
                this.a();
                return;
            }
            if (y.a()) {
                y y26 = this.h;
                String string35 = this.g;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to retrieve assets - failing ad load: ");
                stringBuilder.append((Object)this.a);
                y26.e(string35, stringBuilder.toString());
            }
            this.b("Unable to retrieve assets");
            return;
        }
        if (y.a()) {
            y y27 = this.h;
            String string36 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("No oRtb response provided: ");
            stringBuilder.append((Object)this.a);
            y27.e(string36, stringBuilder.toString());
        }
        this.b("No oRtb response provided");
    }

}

