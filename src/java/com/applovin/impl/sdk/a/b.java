/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  android.webkit.WebView
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.iab.omid.library.applovin.adsession.AdEvents
 *  com.iab.omid.library.applovin.adsession.AdSession
 *  com.iab.omid.library.applovin.adsession.AdSessionConfiguration
 *  com.iab.omid.library.applovin.adsession.AdSessionContext
 *  com.iab.omid.library.applovin.adsession.ErrorType
 *  com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Collections
 *  java.util.List
 */
package com.applovin.impl.sdk.a;

import android.view.View;
import android.webkit.WebView;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.a.d;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinSdkUtils;
import com.iab.omid.library.applovin.adsession.AdEvents;
import com.iab.omid.library.applovin.adsession.AdSession;
import com.iab.omid.library.applovin.adsession.AdSessionConfiguration;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.ErrorType;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import java.util.Collections;
import java.util.List;

public abstract class b {
    protected final AppLovinAdBase a;
    protected final o b;
    protected final y c;
    protected final String d;
    protected boolean e;
    protected AdSession f;
    protected AdEvents g;

    public b(AppLovinAdBase appLovinAdBase) {
        this.a = appLovinAdBase;
        this.b = appLovinAdBase.getSdk();
        this.c = appLovinAdBase.getSdk().F();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AdEventTracker:");
        stringBuilder.append(appLovinAdBase.getAdIdNumber());
        String string = stringBuilder.toString();
        if (StringUtils.isValidString(appLovinAdBase.getDspName())) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(string);
            stringBuilder2.append(":");
            stringBuilder2.append(appLovinAdBase.getDspName());
            string = stringBuilder2.toString();
        }
        this.d = string;
    }

    protected abstract AdSessionConfiguration a();

    protected abstract AdSessionContext a(WebView var1);

    public void a(View view) {
        this.a(view, (List<d>)Collections.emptyList());
    }

    public void a(final View view, final List<d> list) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("update main view: ");
        stringBuilder.append((Object)view);
        this.a(stringBuilder.toString(), new Runnable(){

            public void run() {
                b.this.f.registerAdView(view);
                b.this.f.removeAllFriendlyObstructions();
                for (d d2 : list) {
                    if (d2.a() == null) continue;
                    try {
                        b.this.f.addFriendlyObstruction(d2.a(), d2.b(), d2.c());
                    }
                    catch (Throwable throwable) {
                        if (!y.a()) continue;
                        y y2 = b.this.c;
                        String string = b.this.d;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Failed to add friendly obstruction (");
                        stringBuilder.append((Object)d2);
                        stringBuilder.append(")");
                        y2.b(string, stringBuilder.toString(), throwable);
                    }
                }
            }
        });
    }

    protected void a(AdSession adSession) {
    }

    public void a(final String string) {
        this.a("track error", new Runnable(){

            public void run() {
                b.this.f.error(ErrorType.VIDEO, string);
            }
        });
    }

    protected void a(final String string, final Runnable runnable) {
        AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

            public void run() {
                try {
                    if (!b.this.e) {
                        return;
                    }
                    if (y.a()) {
                        y y2 = b.this.c;
                        String string2 = b.this.d;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Running operation: ");
                        stringBuilder.append(string);
                        y2.b(string2, stringBuilder.toString());
                    }
                    runnable.run();
                    return;
                }
                catch (Throwable throwable) {
                    if (y.a()) {
                        y y3 = b.this.c;
                        String string3 = b.this.d;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Failed to run operation: ");
                        stringBuilder.append(string);
                        y3.b(string3, stringBuilder.toString(), throwable);
                    }
                    return;
                }
            }
        });
    }

    public void b() {
        this.b(null);
    }

    public void b(final WebView webView) {
        AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

            public void run() {
                b b2;
                AdSessionConfiguration adSessionConfiguration;
                if (!b.this.a.isOpenMeasurementEnabled()) {
                    if (y.a()) {
                        b.this.c.c(b.this.d, "Skip starting session - Open Measurement disabled");
                    }
                    return;
                }
                if (b.this.f != null) {
                    if (y.a()) {
                        y y2 = b.this.c;
                        String string = b.this.d;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Attempting to start session again for ad: ");
                        stringBuilder.append((Object)b.this.a);
                        y2.d(string, stringBuilder.toString());
                    }
                    return;
                }
                if (y.a()) {
                    b.this.c.b(b.this.d, "Starting session");
                }
                if ((adSessionConfiguration = b.this.a()) == null) {
                    return;
                }
                AdSessionContext adSessionContext = b.this.a(webView);
                if (adSessionContext == null) {
                    return;
                }
                try {
                    b.this.f = AdSession.createAdSession((AdSessionConfiguration)adSessionConfiguration, (AdSessionContext)adSessionContext);
                }
                catch (Throwable throwable) {
                    if (y.a()) {
                        b.this.c.b(b.this.d, "Failed to create session", throwable);
                    }
                    return;
                }
                try {
                    b b3 = b.this;
                    b3.g = AdEvents.createAdEvents((AdSession)b3.f);
                    b2 = b.this;
                }
                catch (Throwable throwable) {
                    if (y.a()) {
                        b.this.c.b(b.this.d, "Failed to create ad events", throwable);
                    }
                    return;
                }
                b2.a(b2.f);
                b.this.f.start();
                b.this.e = true;
                if (y.a()) {
                    b.this.c.b(b.this.d, "Session started");
                }
            }
        });
    }

    public void c() {
        this.a("track loaded", new Runnable(){

            public void run() {
                b.this.g.loaded();
            }
        });
    }

    public void d() {
        this.a("track impression event", new Runnable(){

            public void run() {
                b.this.g.impressionOccurred();
            }
        });
    }

    public void e() {
        this.a("stop session", new Runnable(){

            public void run() {
                b.this.e = false;
                b.this.f.finish();
                b.this.f = null;
                b.this.g = null;
            }
        });
    }

}

