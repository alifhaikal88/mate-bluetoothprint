/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Handler
 *  android.webkit.WebSettings
 *  android.webkit.WebView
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
package com.iab.omid.library.adcolony.publisher;

import android.content.Context;
import android.os.Handler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.iab.omid.library.adcolony.adsession.AdSessionContext;
import com.iab.omid.library.adcolony.adsession.VerificationScriptResource;
import com.iab.omid.library.adcolony.adsession.a;
import com.iab.omid.library.adcolony.b.e;
import com.iab.omid.library.adcolony.d.d;
import com.iab.omid.library.adcolony.publisher.AdSessionStatePublisher;
import java.net.URL;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

public class b
extends AdSessionStatePublisher {
    private WebView a;
    private Long b = null;
    private final Map<String, VerificationScriptResource> c;
    private final String d;

    public b(Map<String, VerificationScriptResource> map, String string2) {
        this.c = map;
        this.d = string2;
    }

    @Override
    public void a() {
        super.a();
        this.j();
    }

    @Override
    public void a(a a2, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> map = adSessionContext.getInjectedResourcesMap();
        for (String string2 : map.keySet()) {
            com.iab.omid.library.adcolony.d.b.a(jSONObject, string2, (VerificationScriptResource)map.get((Object)string2));
        }
        this.a(a2, adSessionContext, jSONObject);
    }

    @Override
    public void b() {
        super.b();
        long l2 = this.b == null ? 4000L : TimeUnit.MILLISECONDS.convert(d.a() - this.b, TimeUnit.NANOSECONDS);
        long l3 = Math.max((long)(4000L - l2), (long)2000L);
        new Handler().postDelayed(new Runnable(){
            private final WebView b;
            {
                this.b = b.this.a;
            }

            public void run() {
                this.b.destroy();
            }
        }, l3);
        this.a = null;
    }

    void j() {
        WebView webView;
        this.a = webView = new WebView(com.iab.omid.library.adcolony.b.d.a().b());
        webView.getSettings().setJavaScriptEnabled(true);
        this.a(this.a);
        e.a().a(this.a, this.d);
        for (String string2 : this.c.keySet()) {
            String string3 = ((VerificationScriptResource)this.c.get((Object)string2)).getResourceUrl().toExternalForm();
            e.a().a(this.a, string3, string2);
        }
        this.b = d.a();
    }

}

