/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Handler
 *  android.webkit.WebSettings
 *  android.webkit.WebView
 *  com.iab.omid.library.applovin.adsession.AdSessionContext
 *  com.iab.omid.library.applovin.adsession.a
 *  com.iab.omid.library.applovin.internal.f
 *  com.iab.omid.library.applovin.internal.g
 *  com.iab.omid.library.applovin.utils.c
 *  com.iab.omid.library.applovin.utils.f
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
package com.iab.omid.library.applovin.publisher;

import android.content.Context;
import android.os.Handler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import com.iab.omid.library.applovin.internal.g;
import com.iab.omid.library.applovin.publisher.AdSessionStatePublisher;
import com.iab.omid.library.applovin.utils.c;
import com.iab.omid.library.applovin.utils.f;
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

    public b(Map<String, VerificationScriptResource> map, String string2) {
        this.h = map;
        this.i = string2;
    }

    @Override
    public void a(com.iab.omid.library.applovin.adsession.a a2, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map map = adSessionContext.getInjectedResourcesMap();
        for (String string2 : map.keySet()) {
            c.a((JSONObject)jSONObject, (String)string2, (Object)((VerificationScriptResource)map.get((Object)string2)).toJsonObject());
        }
        this.a(a2, adSessionContext, jSONObject);
    }

    @Override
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

    @Override
    public void i() {
        super.i();
        this.j();
    }

    void j() {
        WebView webView;
        this.f = webView = new WebView(com.iab.omid.library.applovin.internal.f.b().a());
        webView.getSettings().setJavaScriptEnabled(true);
        this.f.getSettings().setAllowContentAccess(false);
        this.a(this.f);
        g.a().c(this.f, this.i);
        for (String string2 : this.h.keySet()) {
            String string3 = ((VerificationScriptResource)this.h.get((Object)string2)).getResourceUrl().toExternalForm();
            g.a().a(this.f, string3, string2);
        }
        this.g = f.b();
    }

}

