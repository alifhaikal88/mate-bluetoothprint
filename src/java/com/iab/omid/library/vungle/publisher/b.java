/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Handler
 *  android.webkit.WebSettings
 *  android.webkit.WebView
 *  com.iab.omid.library.vungle.adsession.AdSessionContext
 *  com.iab.omid.library.vungle.adsession.VerificationScriptResource
 *  com.iab.omid.library.vungle.adsession.a
 *  com.iab.omid.library.vungle.publisher.AdSessionStatePublisher
 *  com.iab.omid.library.vungle.utils.c
 *  com.iab.omid.library.vungle.utils.f
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.net.URL
 *  java.util.Map
 *  java.util.Set
 *  java.util.concurrent.TimeUnit
 *  org.json.JSONObject
 */
package com.iab.omid.library.vungle.publisher;

import android.content.Context;
import android.os.Handler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.iab.omid.library.vungle.adsession.AdSessionContext;
import com.iab.omid.library.vungle.adsession.VerificationScriptResource;
import com.iab.omid.library.vungle.internal.g;
import com.iab.omid.library.vungle.publisher.AdSessionStatePublisher;
import com.iab.omid.library.vungle.utils.c;
import com.iab.omid.library.vungle.utils.f;
import java.net.URL;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

public class b
extends AdSessionStatePublisher {
    private WebView f;
    private Long g = null;
    private final Map<String, VerificationScriptResource> h;
    private final String i;

    public b(Map<String, VerificationScriptResource> map, String string) {
        this.h = map;
        this.i = string;
    }

    public void a(com.iab.omid.library.vungle.adsession.a a2, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map map = adSessionContext.getInjectedResourcesMap();
        for (String string : map.keySet()) {
            c.a((JSONObject)jSONObject, (String)string, (Object)((VerificationScriptResource)map.get((Object)string)).toJsonObject());
        }
        this.a(a2, adSessionContext, jSONObject);
    }

    public void b() {
        super.b();
        long l2 = this.g == null ? 4000L : TimeUnit.MILLISECONDS.convert(f.b() - this.g, TimeUnit.NANOSECONDS);
        long l3 = Math.max((long)(4000L - l2), (long)2000L);
        new Handler().postDelayed(new Runnable(){
            private final WebView a;
            {
                this.a = b.this.f;
            }

            public void run() {
                this.a.destroy();
            }
        }, l3);
        this.f = null;
    }

    public void i() {
        super.i();
        this.j();
    }

    void j() {
        WebView webView;
        this.f = webView = new WebView(com.iab.omid.library.vungle.internal.f.b().a());
        webView.getSettings().setJavaScriptEnabled(true);
        this.f.getSettings().setAllowContentAccess(false);
        this.a(this.f);
        g.a().c(this.f, this.i);
        for (String string : this.h.keySet()) {
            String string2 = ((VerificationScriptResource)this.h.get((Object)string)).getResourceUrl().toExternalForm();
            g.a().a(this.f, string2, string);
        }
        this.g = f.b();
    }

}

