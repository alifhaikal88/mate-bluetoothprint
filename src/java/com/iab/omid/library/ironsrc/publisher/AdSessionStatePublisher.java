/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.webkit.WebView
 *  com.iab.omid.library.ironsrc.adsession.AdEvents
 *  com.iab.omid.library.ironsrc.adsession.AdSessionConfiguration
 *  com.iab.omid.library.ironsrc.adsession.AdSessionContext
 *  com.iab.omid.library.ironsrc.adsession.AdSessionContextType
 *  com.iab.omid.library.ironsrc.adsession.ErrorType
 *  com.iab.omid.library.ironsrc.adsession.Partner
 *  com.iab.omid.library.ironsrc.adsession.VerificationScriptResource
 *  com.iab.omid.library.ironsrc.adsession.a
 *  com.iab.omid.library.ironsrc.adsession.media.MediaEvents
 *  com.iab.omid.library.ironsrc.weakreference.b
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Date
 *  java.util.List
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.iab.omid.library.ironsrc.publisher;

import android.content.Context;
import android.webkit.WebView;
import com.iab.omid.library.ironsrc.adsession.AdEvents;
import com.iab.omid.library.ironsrc.adsession.AdSessionConfiguration;
import com.iab.omid.library.ironsrc.adsession.AdSessionContext;
import com.iab.omid.library.ironsrc.adsession.AdSessionContextType;
import com.iab.omid.library.ironsrc.adsession.ErrorType;
import com.iab.omid.library.ironsrc.adsession.Partner;
import com.iab.omid.library.ironsrc.adsession.VerificationScriptResource;
import com.iab.omid.library.ironsrc.adsession.media.MediaEvents;
import com.iab.omid.library.ironsrc.internal.g;
import com.iab.omid.library.ironsrc.utils.b;
import com.iab.omid.library.ironsrc.utils.c;
import com.iab.omid.library.ironsrc.utils.f;
import java.util.Date;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public abstract class AdSessionStatePublisher {
    private com.iab.omid.library.ironsrc.weakreference.b a;
    private AdEvents b;
    private MediaEvents c;
    private a d;
    private long e;

    public AdSessionStatePublisher() {
        this.a();
        this.a = new com.iab.omid.library.ironsrc.weakreference.b(null);
    }

    public void a() {
        this.e = f.b();
        this.d = a.a;
    }

    public void a(float f2) {
        g.a().a(this.getWebView(), f2);
    }

    void a(WebView webView) {
        this.a = new com.iab.omid.library.ironsrc.weakreference.b(webView);
    }

    public void a(AdEvents adEvents) {
        this.b = adEvents;
    }

    public void a(AdSessionConfiguration adSessionConfiguration) {
        g.a().a(this.getWebView(), adSessionConfiguration.toJsonObject());
    }

    public void a(ErrorType errorType, String string2) {
        g.a().a(this.getWebView(), errorType, string2);
    }

    public void a(com.iab.omid.library.ironsrc.adsession.a a2, AdSessionContext adSessionContext) {
        this.a(a2, adSessionContext, null);
    }

    protected void a(com.iab.omid.library.ironsrc.adsession.a a2, AdSessionContext adSessionContext, JSONObject jSONObject) {
        String string2 = a2.getAdSessionId();
        JSONObject jSONObject2 = new JSONObject();
        c.a(jSONObject2, "environment", "app");
        c.a(jSONObject2, "adSessionType", (Object)adSessionContext.getAdSessionContextType());
        c.a(jSONObject2, "deviceInfo", (Object)b.d());
        c.a(jSONObject2, "deviceCategory", com.iab.omid.library.ironsrc.utils.a.a().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put((Object)"clid");
        jSONArray.put((Object)"vlid");
        c.a(jSONObject2, "supports", (Object)jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        c.a(jSONObject3, "partnerName", adSessionContext.getPartner().getName());
        c.a(jSONObject3, "partnerVersion", adSessionContext.getPartner().getVersion());
        c.a(jSONObject2, "omidNativeInfo", (Object)jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        c.a(jSONObject4, "libraryVersion", "1.4.2-Ironsrc");
        c.a(jSONObject4, "appId", com.iab.omid.library.ironsrc.internal.f.b().a().getApplicationContext().getPackageName());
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
        g.a().a(this.getWebView(), string2, jSONObject2, jSONObject5, jSONObject);
    }

    public void a(MediaEvents mediaEvents) {
        this.c = mediaEvents;
    }

    public void a(String string2) {
        g.a().a(this.getWebView(), string2, (JSONObject)null);
    }

    public void a(String string2, long l2) {
        a a2;
        a a3;
        if (l2 >= this.e && (a3 = this.d) != (a2 = a.c)) {
            this.d = a2;
            g.a().a(this.getWebView(), string2);
        }
    }

    public void a(String string2, JSONObject jSONObject) {
        g.a().a(this.getWebView(), string2, jSONObject);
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
            String string2 = bl ? "foregrounded" : "backgrounded";
            g.a().b(this.getWebView(), string2);
        }
    }

    public void b() {
        this.a.clear();
    }

    public void b(String string2, long l2) {
        if (l2 >= this.e) {
            this.d = a.b;
            g.a().a(this.getWebView(), string2);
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
            b = a4 = new a();
            c = a3 = new a();
            d = new a[]{a2, a4, a3};
        }

        public static a valueOf(String string2) {
            return (a)Enum.valueOf(a.class, (String)string2);
        }

        public static a[] values() {
            return (a[])d.clone();
        }
    }

}

