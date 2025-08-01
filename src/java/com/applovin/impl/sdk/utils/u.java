/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.graphics.Color
 *  android.net.Uri
 *  android.os.Bundle
 *  android.text.TextUtils
 *  android.webkit.URLUtil
 *  android.webkit.WebView
 *  com.applovin.adview.AppLovinAdView
 *  com.applovin.adview.AppLovinAdViewEventListener
 *  com.applovin.impl.adview.b
 *  com.applovin.impl.sdk.network.j
 *  com.applovin.impl.sdk.network.j$a
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.a
 *  com.safedk.android.analytics.brandsafety.BrandSafetyUtils
 *  com.safedk.android.internal.partials.AppLovinNetworkBridge
 *  com.safedk.android.utils.Logger
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.applovin.impl.sdk.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.URLUtil;
import android.webkit.WebView;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.impl.adview.b;
import com.applovin.impl.adview.d;
import com.applovin.impl.sdk.SessionTracker;
import com.applovin.impl.sdk.a;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.network.j;
import com.applovin.impl.sdk.network.k;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.o;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import com.safedk.android.utils.Logger;

public class u {
    public static void a(Uri uri, final b b2, final com.applovin.impl.sdk.o o2) {
        d d2 = b2.s();
        String string = uri.getQueryParameter("n");
        if (TextUtils.isEmpty((CharSequence)string)) {
            o2.F();
            if (y.a()) {
                o2.F().e("UriUtils", "Could not find url to load from query in original uri");
            }
            return;
        }
        String string2 = uri.getQueryParameter("load_type");
        if ("external".equalsIgnoreCase(string2)) {
            o2.F();
            if (y.a()) {
                y y2 = o2.F();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Loading new page externally: ");
                stringBuilder.append(string);
                y2.b("UriUtils", stringBuilder.toString());
            }
            u.a(Uri.parse((String)string), d2.getContext(), o2);
            o.c(b2.g(), (AppLovinAd)b2.p(), b2.r());
            return;
        }
        if ("internal".equalsIgnoreCase(string2)) {
            o2.F();
            if (y.a()) {
                y y3 = o2.F();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Loading new page in WebView: ");
                stringBuilder.append(string);
                y3.b("UriUtils", stringBuilder.toString());
            }
            AppLovinNetworkBridge.webviewLoadUrl((WebView)d2, (String)string);
            String string3 = uri.getQueryParameter("bg_color");
            if (StringUtils.isValidString(string3)) {
                d2.setBackgroundColor(Color.parseColor((String)string3));
                return;
            }
        } else {
            if ("in_app".equalsIgnoreCase(string2)) {
                o2.F();
                if (y.a()) {
                    y y4 = o2.F();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Loading new page in slide-up webview: ");
                    stringBuilder.append(string);
                    y4.b("UriUtils", stringBuilder.toString());
                }
                o2.E().a(new com.applovin.impl.sdk.utils.a(){

                    public void onActivityCreated(Activity activity, Bundle bundle) {
                        if (activity instanceof AppLovinWebViewActivity) {
                            ((AppLovinWebViewActivity)activity).loadUrl(String.this, null);
                            o.a(b2.g(), (AppLovinAd)b2.p(), b2.r());
                        }
                    }

                    public void onActivityDestroyed(Activity activity) {
                        if (activity instanceof AppLovinWebViewActivity) {
                            o.b(b2.g(), (AppLovinAd)b2.p(), b2.r());
                            o2.E().b(this);
                        }
                    }
                });
                Intent intent = new Intent(com.applovin.impl.sdk.o.au(), AppLovinWebViewActivity.class);
                intent.putExtra("sdk_key", o2.ax());
                intent.setFlags(268435456);
                u.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(com.applovin.impl.sdk.o.au(), intent);
                return;
            }
            o2.F();
            if (y.a()) {
                o2.F().e("UriUtils", "Could not find load type in original uri");
            }
        }
    }

    public static void a(Uri uri, e e2, com.applovin.impl.sdk.o o2) {
        String string = uri.getQueryParameter("n");
        if (URLUtil.isValidUrl((String)string)) {
            String string2 = StringUtils.appendQueryParameter(string, "clcode", e2.getClCode());
            boolean bl = Boolean.parseBoolean((String)uri.getQueryParameter("fire_from_webview"));
            o2.ai().a(j.p().c(string2).a(false).d(bl).a());
            return;
        }
        o2.F();
        if (y.a()) {
            y y2 = o2.F();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Could not find postback url to fire from query in original uri: ");
            stringBuilder.append((Object)uri);
            y2.e("UriUtils", stringBuilder.toString());
        }
    }

    public static boolean a(Uri uri) {
        if (uri == null) {
            return false;
        }
        boolean bl = "applovin".equalsIgnoreCase(uri.getScheme());
        boolean bl2 = false;
        if (bl) {
            boolean bl3 = "com.applovin.sdk".equalsIgnoreCase(uri.getHost());
            bl2 = false;
            if (bl3) {
                boolean bl4 = "/adservice/deeplink".equals((Object)uri.getPath());
                bl2 = false;
                if (bl4) {
                    bl2 = true;
                }
            }
        }
        return bl2;
    }

    public static boolean a(Uri uri, Context context, com.applovin.impl.sdk.o o2) {
        boolean bl = false;
        if (uri == null) {
            return false;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            if (!(context instanceof Activity)) {
                intent.setFlags(268435456);
            }
            if ("market".equals((Object)intent.getScheme())) {
                intent.setPackage("com.android.vending");
            }
            o2.U().pauseForClick();
            u.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
            bl = true;
        }
        catch (Throwable throwable) {
            o2.F();
            if (y.a()) {
                y y2 = o2.F();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to open \"");
                stringBuilder.append((Object)uri);
                stringBuilder.append("\".");
                y2.b("UriUtils", stringBuilder.toString(), throwable);
            }
            s s2 = o2.ag();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("openUri:");
            stringBuilder.append(uri.getHost());
            s2.a("UriUtils", stringBuilder.toString(), throwable);
        }
        if (!bl) {
            o2.U().resumeForClick();
        }
        return bl;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context context, Intent intent) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick((Intent)intent, (String)"com.applovin");
        context.startActivity(intent);
    }

}

