/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.webkit.WebView
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.iab.omid.library.adcolony.publisher;

import android.content.Context;
import android.webkit.WebView;
import com.iab.omid.library.adcolony.adsession.AdEvents;
import com.iab.omid.library.adcolony.adsession.AdSessionConfiguration;
import com.iab.omid.library.adcolony.adsession.AdSessionContext;
import com.iab.omid.library.adcolony.adsession.AdSessionContextType;
import com.iab.omid.library.adcolony.adsession.ErrorType;
import com.iab.omid.library.adcolony.adsession.Partner;
import com.iab.omid.library.adcolony.adsession.VerificationScriptResource;
import com.iab.omid.library.adcolony.adsession.media.MediaEvents;
import com.iab.omid.library.adcolony.b.e;
import com.iab.omid.library.adcolony.d.d;
import com.iab.omid.library.adcolony.e.b;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public abstract class AdSessionStatePublisher {
    private b a;
    private AdEvents b;
    private MediaEvents c;
    private a d;
    private long e;

    public AdSessionStatePublisher() {
        this.i();
        this.a = new b(null);
    }

    public void a() {
    }

    public void a(float f2) {
        e.a().a(this.getWebView(), f2);
    }

    void a(WebView webView) {
        this.a = new b(webView);
    }

    public void a(AdEvents adEvents) {
        this.b = adEvents;
    }

    public void a(AdSessionConfiguration adSessionConfiguration) {
        e.a().a(this.getWebView(), adSessionConfiguration.toJsonObject());
    }

    public void a(ErrorType errorType, String string2) {
        e.a().a(this.getWebView(), errorType, string2);
    }

    public void a(com.iab.omid.library.adcolony.adsession.a a2, AdSessionContext adSessionContext) {
        this.a(a2, adSessionContext, null);
    }

    protected void a(com.iab.omid.library.adcolony.adsession.a a2, AdSessionContext adSessionContext, JSONObject jSONObject) {
        String string2 = a2.getAdSessionId();
        JSONObject jSONObject2 = new JSONObject();
        com.iab.omid.library.adcolony.d.b.a(jSONObject2, "environment", "app");
        com.iab.omid.library.adcolony.d.b.a(jSONObject2, "adSessionType", (Object)adSessionContext.getAdSessionContextType());
        com.iab.omid.library.adcolony.d.b.a(jSONObject2, "deviceInfo", (Object)com.iab.omid.library.adcolony.d.a.d());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put((Object)"clid");
        jSONArray.put((Object)"vlid");
        com.iab.omid.library.adcolony.d.b.a(jSONObject2, "supports", (Object)jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        com.iab.omid.library.adcolony.d.b.a(jSONObject3, "partnerName", adSessionContext.getPartner().getName());
        com.iab.omid.library.adcolony.d.b.a(jSONObject3, "partnerVersion", adSessionContext.getPartner().getVersion());
        com.iab.omid.library.adcolony.d.b.a(jSONObject2, "omidNativeInfo", (Object)jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        com.iab.omid.library.adcolony.d.b.a(jSONObject4, "libraryVersion", "1.3.30-Adcolony");
        com.iab.omid.library.adcolony.d.b.a(jSONObject4, "appId", com.iab.omid.library.adcolony.b.d.a().b().getApplicationContext().getPackageName());
        com.iab.omid.library.adcolony.d.b.a(jSONObject2, "app", (Object)jSONObject4);
        if (adSessionContext.getContentUrl() != null) {
            com.iab.omid.library.adcolony.d.b.a(jSONObject2, "contentUrl", adSessionContext.getContentUrl());
        }
        if (adSessionContext.getCustomReferenceData() != null) {
            com.iab.omid.library.adcolony.d.b.a(jSONObject2, "customReferenceData", adSessionContext.getCustomReferenceData());
        }
        JSONObject jSONObject5 = new JSONObject();
        for (VerificationScriptResource verificationScriptResource : adSessionContext.getVerificationScriptResources()) {
            com.iab.omid.library.adcolony.d.b.a(jSONObject5, verificationScriptResource.getVendorKey(), verificationScriptResource.getVerificationParameters());
        }
        e.a().a(this.getWebView(), string2, jSONObject2, jSONObject5, jSONObject);
    }

    public void a(MediaEvents mediaEvents) {
        this.c = mediaEvents;
    }

    public void a(String string2) {
        e.a().a(this.getWebView(), string2, (JSONObject)null);
    }

    public void a(String string2, long l2) {
        if (l2 >= this.e) {
            this.d = a.b;
            e.a().b(this.getWebView(), string2);
        }
    }

    public void a(String string2, JSONObject jSONObject) {
        e.a().a(this.getWebView(), string2, jSONObject);
    }

    public void a(JSONObject jSONObject) {
        e.a().b(this.getWebView(), jSONObject);
    }

    public void a(boolean bl) {
        if (this.e()) {
            String string2 = bl ? "foregrounded" : "backgrounded";
            e.a().c(this.getWebView(), string2);
        }
    }

    public void b() {
        this.a.clear();
    }

    public void b(String string2, long l2) {
        a a2;
        a a3;
        if (l2 >= this.e && (a2 = this.d) != (a3 = a.c)) {
            this.d = a3;
            e.a().b(this.getWebView(), string2);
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
        e.a().a(this.getWebView());
    }

    public void g() {
        e.a().b(this.getWebView());
    }

    public WebView getWebView() {
        return (WebView)this.a.get();
    }

    public void h() {
        e.a().c(this.getWebView());
    }

    public void i() {
        this.e = d.a();
        this.d = a.a;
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
            a = a3 = new a();
            b = a2 = new a();
            c = a4 = new a();
            d = new a[]{a3, a2, a4};
        }

        public static a valueOf(String string2) {
            return (a)Enum.valueOf(a.class, (String)string2);
        }

        public static a[] values() {
            return (a[])d.clone();
        }
    }

}

