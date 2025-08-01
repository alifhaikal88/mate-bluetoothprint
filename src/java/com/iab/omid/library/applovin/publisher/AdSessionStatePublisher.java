/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.webkit.WebView
 *  com.iab.omid.library.applovin.adsession.AdEvents
 *  com.iab.omid.library.applovin.adsession.AdSessionConfiguration
 *  com.iab.omid.library.applovin.adsession.AdSessionContext
 *  com.iab.omid.library.applovin.adsession.ErrorType
 *  com.iab.omid.library.applovin.adsession.VerificationScriptResource
 *  com.iab.omid.library.applovin.adsession.a
 *  com.iab.omid.library.applovin.adsession.media.MediaEvents
 *  com.iab.omid.library.applovin.internal.f
 *  com.iab.omid.library.applovin.internal.g
 *  com.iab.omid.library.applovin.utils.a
 *  com.iab.omid.library.applovin.utils.b
 *  com.iab.omid.library.applovin.utils.c
 *  com.iab.omid.library.applovin.utils.f
 *  com.iab.omid.library.applovin.weakreference.b
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Date
 *  java.util.List
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.iab.omid.library.applovin.publisher;

import android.content.Context;
import android.webkit.WebView;
import com.iab.omid.library.applovin.adsession.AdEvents;
import com.iab.omid.library.applovin.adsession.AdSessionConfiguration;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.AdSessionContextType;
import com.iab.omid.library.applovin.adsession.ErrorType;
import com.iab.omid.library.applovin.adsession.Partner;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import com.iab.omid.library.applovin.adsession.media.MediaEvents;
import com.iab.omid.library.applovin.internal.g;
import com.iab.omid.library.applovin.utils.b;
import com.iab.omid.library.applovin.utils.c;
import com.iab.omid.library.applovin.utils.f;
import java.util.Date;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public abstract class AdSessionStatePublisher {
    private com.iab.omid.library.applovin.weakreference.b a;
    private AdEvents b;
    private MediaEvents c;
    private a d;
    private long e;

    public AdSessionStatePublisher() {
        this.a();
        this.a = new com.iab.omid.library.applovin.weakreference.b(null);
    }

    public void a() {
        this.e = f.b();
        this.d = a.a;
    }

    public void a(float f2) {
        g.a().a(this.getWebView(), f2);
    }

    void a(WebView webView) {
        this.a = new com.iab.omid.library.applovin.weakreference.b(webView);
    }

    public void a(AdEvents adEvents) {
        this.b = adEvents;
    }

    public void a(AdSessionConfiguration adSessionConfiguration) {
        g.a().a(this.getWebView(), adSessionConfiguration.toJsonObject());
    }

    public void a(ErrorType errorType, String string) {
        g.a().a(this.getWebView(), errorType, string);
    }

    public void a(com.iab.omid.library.applovin.adsession.a a2, AdSessionContext adSessionContext) {
        this.a(a2, adSessionContext, null);
    }

    protected void a(com.iab.omid.library.applovin.adsession.a a2, AdSessionContext adSessionContext, JSONObject jSONObject) {
        String string = a2.getAdSessionId();
        JSONObject jSONObject2 = new JSONObject();
        c.a((JSONObject)jSONObject2, (String)"environment", (Object)"app");
        c.a((JSONObject)jSONObject2, (String)"adSessionType", (Object)((Object)adSessionContext.getAdSessionContextType()));
        c.a((JSONObject)jSONObject2, (String)"deviceInfo", (Object)b.d());
        c.a((JSONObject)jSONObject2, (String)"deviceCategory", (Object)com.iab.omid.library.applovin.utils.a.a().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put((Object)"clid");
        jSONArray.put((Object)"vlid");
        c.a((JSONObject)jSONObject2, (String)"supports", (Object)jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        c.a((JSONObject)jSONObject3, (String)"partnerName", (Object)adSessionContext.getPartner().getName());
        c.a((JSONObject)jSONObject3, (String)"partnerVersion", (Object)adSessionContext.getPartner().getVersion());
        c.a((JSONObject)jSONObject2, (String)"omidNativeInfo", (Object)jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        c.a((JSONObject)jSONObject4, (String)"libraryVersion", (Object)"1.4.1-Applovin");
        c.a((JSONObject)jSONObject4, (String)"appId", (Object)com.iab.omid.library.applovin.internal.f.b().a().getApplicationContext().getPackageName());
        c.a((JSONObject)jSONObject2, (String)"app", (Object)jSONObject4);
        if (adSessionContext.getContentUrl() != null) {
            c.a((JSONObject)jSONObject2, (String)"contentUrl", (Object)adSessionContext.getContentUrl());
        }
        if (adSessionContext.getCustomReferenceData() != null) {
            c.a((JSONObject)jSONObject2, (String)"customReferenceData", (Object)adSessionContext.getCustomReferenceData());
        }
        JSONObject jSONObject5 = new JSONObject();
        for (VerificationScriptResource verificationScriptResource : adSessionContext.getVerificationScriptResources()) {
            c.a((JSONObject)jSONObject5, (String)verificationScriptResource.getVendorKey(), (Object)verificationScriptResource.getVerificationParameters());
        }
        g.a().a(this.getWebView(), string, jSONObject2, jSONObject5, jSONObject);
    }

    public void a(MediaEvents mediaEvents) {
        this.c = mediaEvents;
    }

    public void a(String string) {
        g.a().a(this.getWebView(), string, null);
    }

    public void a(String string, long l2) {
        a a2;
        a a3;
        if (l2 >= this.e && (a3 = this.d) != (a2 = a.c)) {
            this.d = a2;
            g.a().a(this.getWebView(), string);
        }
    }

    public void a(String string, JSONObject jSONObject) {
        g.a().a(this.getWebView(), string, jSONObject);
    }

    public void a(Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        c.a((JSONObject)jSONObject, (String)"timestamp", (Object)date.getTime());
        g.a().c(this.getWebView(), jSONObject);
    }

    public void a(JSONObject jSONObject) {
        g.a().b(this.getWebView(), jSONObject);
    }

    public void a(boolean bl) {
        if (this.e()) {
            String string = bl ? "foregrounded" : "backgrounded";
            g.a().b(this.getWebView(), string);
        }
    }

    public void b() {
        this.a.clear();
    }

    public void b(String string, long l2) {
        if (l2 >= this.e) {
            this.d = a.b;
            g.a().a(this.getWebView(), string);
        }
    }

    public AdEvents c() {
        return this.b;
    }

    public MediaEvents d() {
        return this.c;
    }

    public boolean e() {
        return this.a.get() != null;
    }

    public void f() {
        g.a().a(this.getWebView());
    }

    public void g() {
        g.a().b(this.getWebView());
    }

    public WebView getWebView() {
        return (WebView)this.a.get();
    }

    public void h() {
        g.a().c(this.getWebView());
    }

    public void i() {
    }

    static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        public static final /* enum */ a c;
        private static final /* synthetic */ a[] d;

        static {
            a a2;
            a a3;
            a a4;
            a = a2 = new a();
            b = a3 = new a();
            c = a4 = new a();
            d = new a[]{a2, a3, a4};
        }

        public static a valueOf(String string) {
            return (a)Enum.valueOf(a.class, (String)string);
        }

        public static a[] values() {
            return (a[])d.clone();
        }
    }

}

