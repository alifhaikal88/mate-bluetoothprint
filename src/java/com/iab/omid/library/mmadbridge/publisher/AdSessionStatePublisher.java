/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.webkit.WebView
 *  com.iab.omid.library.mmadbridge.adsession.AdEvents
 *  com.iab.omid.library.mmadbridge.adsession.AdSessionConfiguration
 *  com.iab.omid.library.mmadbridge.adsession.AdSessionContextType
 *  com.iab.omid.library.mmadbridge.adsession.ErrorType
 *  com.iab.omid.library.mmadbridge.adsession.Partner
 *  com.iab.omid.library.mmadbridge.adsession.VerificationScriptResource
 *  com.iab.omid.library.mmadbridge.adsession.media.MediaEvents
 *  com.iab.omid.library.mmadbridge.internal.f
 *  com.iab.omid.library.mmadbridge.internal.g
 *  com.iab.omid.library.mmadbridge.weakreference.b
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Date
 *  java.util.List
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.iab.omid.library.mmadbridge.publisher;

import android.content.Context;
import android.webkit.WebView;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSessionConfiguration;
import com.iab.omid.library.mmadbridge.adsession.AdSessionContext;
import com.iab.omid.library.mmadbridge.adsession.AdSessionContextType;
import com.iab.omid.library.mmadbridge.adsession.ErrorType;
import com.iab.omid.library.mmadbridge.adsession.Partner;
import com.iab.omid.library.mmadbridge.adsession.VerificationScriptResource;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.iab.omid.library.mmadbridge.internal.g;
import com.iab.omid.library.mmadbridge.utils.b;
import com.iab.omid.library.mmadbridge.utils.c;
import com.iab.omid.library.mmadbridge.utils.f;
import java.util.Date;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public abstract class AdSessionStatePublisher {
    private com.iab.omid.library.mmadbridge.weakreference.b a;
    private AdEvents b;
    private MediaEvents c;
    private a d;
    private long e;

    public AdSessionStatePublisher() {
        this.a();
        this.a = new com.iab.omid.library.mmadbridge.weakreference.b(null);
    }

    public void a() {
        this.e = f.b();
        this.d = a.a;
    }

    public void a(float f2) {
        g.a().a(this.getWebView(), f2);
    }

    void a(WebView webView) {
        this.a = new com.iab.omid.library.mmadbridge.weakreference.b(webView);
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

    public void a(com.iab.omid.library.mmadbridge.adsession.a a2, AdSessionContext adSessionContext) {
        this.a(a2, adSessionContext, null);
    }

    protected void a(com.iab.omid.library.mmadbridge.adsession.a a2, AdSessionContext adSessionContext, JSONObject jSONObject) {
        String string = a2.getAdSessionId();
        JSONObject jSONObject2 = new JSONObject();
        c.a(jSONObject2, "environment", "app");
        c.a(jSONObject2, "adSessionType", (Object)adSessionContext.getAdSessionContextType());
        c.a(jSONObject2, "deviceInfo", (Object)b.d());
        c.a(jSONObject2, "deviceCategory", com.iab.omid.library.mmadbridge.utils.a.a().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put((Object)"clid");
        jSONArray.put((Object)"vlid");
        c.a(jSONObject2, "supports", (Object)jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        c.a(jSONObject3, "partnerName", adSessionContext.getPartner().getName());
        c.a(jSONObject3, "partnerVersion", adSessionContext.getPartner().getVersion());
        c.a(jSONObject2, "omidNativeInfo", (Object)jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        c.a(jSONObject4, "libraryVersion", "1.4.2-Mmadbridge");
        c.a(jSONObject4, "appId", com.iab.omid.library.mmadbridge.internal.f.b().a().getApplicationContext().getPackageName());
        c.a(jSONObject2, "app", (Object)jSONObject4);
        if (adSessionContext.getContentUrl() != null) {
            c.a(jSONObject2, "contentUrl", adSessionContext.getContentUrl());
        }
        if (adSessionContext.getCustomReferenceData() != null) {
            c.a(jSONObject2, "customReferenceData", adSessionContext.getCustomReferenceData());
        }
        JSONObject jSONObject5 = new JSONObject();
        for (VerificationScriptResource verificationScriptResource : adSessionContext.getVerificationScriptResources()) {
            c.a(jSONObject5, verificationScriptResource.getVendorKey(), verificationScriptResource.getVerificationParameters());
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
        c.a(jSONObject, "timestamp", date.getTime());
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
            a = a4 = new a();
            b = a3 = new a();
            c = a2 = new a();
            d = new a[]{a4, a3, a2};
        }

        public static a valueOf(String string) {
            return (a)Enum.valueOf(a.class, (String)string);
        }

        public static a[] values() {
            return (a[])d.clone();
        }
    }

}

