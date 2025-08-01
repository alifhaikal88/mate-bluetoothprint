/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.webkit.WebSettings
 *  android.webkit.WebView
 *  com.applovin.impl.sdk.c.d
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.impl.sdk;

import android.content.Context;
import android.os.Build;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.applovin.impl.sdk.c.d;
import com.applovin.impl.sdk.c.e;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.utils.h;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.concurrent.atomic.AtomicBoolean;

public class af {
    private static WebView a;
    private static String b;
    private static final Object c;
    private static final AtomicBoolean d;

    static {
        c = new Object();
        d = new AtomicBoolean();
        if (af.b()) {
            b = e.b(d.Q, "", o.au());
        } else {
            b = "";
            e.a(d.Q, null, o.au());
            e.a(d.R, null, o.au());
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String a() {
        Object object;
        Object object2 = object = c;
        synchronized (object2) {
            return b;
        }
    }

    public static void a(o o2) {
    }

    public static void b(o o2) {
        if (!af.b()) {
            if (d.getAndSet(true)) {
                return;
            }
            if (h.b()) {
                AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                    /*
                     * Enabled aggressive block sorting
                     * Enabled unnecessary exception pruning
                     * Enabled aggressive exception aggregation
                     * Converted monitor instructions to comments
                     * Lifted jumps to return sites
                     */
                    public void run() {
                        try {
                            Object object;
                            Object object2 = object = c;
                            // MONITORENTER : object2
                        }
                        catch (Throwable throwable) {
                            o.this.F();
                            if (y.a()) {
                                o.this.F().b("WebViewDataCollector", "Failed to collect user agent", throwable);
                            }
                            o.this.ag().a("WebViewDataCollector", "collectUserAgent", throwable);
                            return;
                        }
                        b = WebSettings.getDefaultUserAgent((Context)o.au());
                        e.a(d.Q, b, o.au());
                        e.a(d.R, Build.VERSION.RELEASE, o.au());
                        // MONITOREXIT : object2
                    }
                });
                return;
            }
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                /*
                 * Enabled aggressive block sorting
                 * Enabled unnecessary exception pruning
                 * Enabled aggressive exception aggregation
                 * Converted monitor instructions to comments
                 * Lifted jumps to return sites
                 */
                public void run() {
                    try {
                        Object object;
                        af.a(o.this);
                        Object object2 = object = c;
                        // MONITORENTER : object2
                    }
                    catch (Throwable throwable) {
                        o.this.F();
                        if (y.a()) {
                            o.this.F().b("WebViewDataCollector", "Failed to collect user agent", throwable);
                        }
                        o.this.ag().a("WebViewDataCollector", "collectUserAgent", throwable);
                        return;
                    }
                    b = a.getSettings().getUserAgentString();
                    e.a(d.Q, b, o.au());
                    e.a(d.R, Build.VERSION.RELEASE, o.au());
                    // MONITOREXIT : object2
                }
            });
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b() {
        Object object;
        Object object2 = object = c;
        synchronized (object2) {
            String string2 = e.b(d.R, "", o.au());
            return Build.VERSION.RELEASE.equals((Object)string2);
        }
    }

}

