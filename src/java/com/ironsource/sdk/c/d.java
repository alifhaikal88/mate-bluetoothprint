/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  android.util.Log
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewParent
 *  android.webkit.JavascriptInterface
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  com.ironsource.sdk.a.a
 *  com.ironsource.sdk.a.f
 *  com.ironsource.sdk.c.c
 *  com.ironsource.sdk.c.f
 *  com.ironsource.sdk.c.f$a
 *  com.ironsource.sdk.utils.Logger
 *  com.safedk.android.internal.partials.IronSourceNetworkBridge
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashMap
 *  java.util.Map
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.ironsource.sdk.c;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.ironsource.sdk.a;
import com.ironsource.sdk.a.h;
import com.ironsource.sdk.b.b;
import com.ironsource.sdk.c.c;
import com.ironsource.sdk.c.f;
import com.ironsource.sdk.utils.Logger;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class d
implements f {
    private static final String e = "d";
    public String a;
    WebView b;
    b c;
    public a d;
    private final String f;
    private Context g;

    public d(com.ironsource.sdk.b.a a2, Context context, String string, a a3) {
        b b2;
        this.g = context;
        this.c = b2 = new b();
        b2.d = string;
        this.f = string;
        this.c.a = a2;
        this.d = a3;
    }

    static /* synthetic */ void a(d d2, String string) {
        WebView webView;
        Logger.i((String)e, (String)"ISNAdViewWebPresenter | createWebView");
        d2.b = webView = new WebView(d2.g);
        webView.addJavascriptInterface((Object)new c(d2), "containerMsgHandler");
        d2.b.setWebViewClient((WebViewClient)new com.ironsource.sdk.b.c(new f.a(d2, string){
            private /* synthetic */ String a;
            private /* synthetic */ d b;
            {
                this.b = d2;
                this.a = string;
            }

            public final void a(String string) {
                String string2 = e;
                StringBuilder stringBuilder = new StringBuilder("ISNAdViewWebPresenter | WebViewClient | reportOnError: ");
                stringBuilder.append(string);
                Logger.i((String)string2, (String)stringBuilder.toString());
                this.b.b(this.a, string);
            }

            public final void b(String string) {
                String string2 = e;
                StringBuilder stringBuilder = new StringBuilder("ISNAdViewWebPresenter | WebViewClient | onRenderProcessGone: ");
                stringBuilder.append(string);
                Logger.i((String)string2, (String)stringBuilder.toString());
                try {
                    ((ViewGroup)this.b.b.getParent()).removeView((View)this.b.b);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
                this.b.c();
            }
        }));
        com.ironsource.sdk.utils.d.a(d2.b);
        d2.c.c = d2.b;
    }

    static /* synthetic */ String b(d d2, String string) {
        if (string.startsWith(".")) {
            StringBuilder stringBuilder = new StringBuilder("file://");
            stringBuilder.append(d2.a);
            String string2 = string.substring(1 + string.indexOf("/"));
            stringBuilder.append(string2.substring(string2.indexOf("/")));
            string = stringBuilder.toString();
        }
        return string;
    }

    private void c() {
        d d2 = this;
        synchronized (d2) {
            this.a("", "");
            return;
        }
    }

    public final WebView a() {
        return this.b;
    }

    public final void a(String string, String string2) {
        d d2 = this;
        synchronized (d2) {
            block4 : {
                Context context = this.g;
                if (context != null) break block4;
                return;
            }
            Logger.i((String)e, (String)"performCleanup");
            com.ironsource.environment.thread.a.a.a(new Runnable(this, string, string2){
                private /* synthetic */ String a;
                private /* synthetic */ String b;
                private /* synthetic */ d c;
                {
                    this.c = d2;
                    this.a = string;
                    this.b = string2;
                }

                public final void run() {
                    try {
                        if (this.c.b != null) {
                            this.c.b.destroy();
                        }
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("adViewId", (Object)this.c.f);
                        if (this.c.c != null) {
                            this.c.c.a(this.a, jSONObject);
                            b b2 = this.c.c;
                            b2.a = null;
                            b2.b = null;
                        }
                        this.c.c = null;
                        this.c.g = null;
                        return;
                    }
                    catch (Exception exception) {
                        String string = e;
                        StringBuilder stringBuilder = new StringBuilder("performCleanup | could not destroy ISNAdView webView ID: ");
                        stringBuilder.append(this.c.f);
                        Log.e((String)string, (String)stringBuilder.toString());
                        com.ironsource.sdk.a.f.a((h.a)h.r, (Map)new com.ironsource.sdk.a.a().a((String)"callfailreason", (Object)exception.getMessage()).a);
                        this.c.b(this.b, exception.getMessage());
                        return;
                    }
                }
            });
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(String string, String string2, String string3) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            this.b(string3, "action parameter empty");
            return;
        }
        String string4 = e;
        StringBuilder stringBuilder = new StringBuilder("trying to perform WebView Action: ");
        stringBuilder.append(string);
        Logger.i((String)string4, (String)stringBuilder.toString());
        try {
            if (string.equals((Object)"onPause")) {
                this.b.onPause();
            } else {
                if (!string.equals((Object)"onResume")) {
                    this.b(string3, "action not supported");
                    return;
                }
                this.b.onResume();
            }
            this.c.a(string2);
            return;
        }
        catch (Exception exception) {
            this.b(string3, "failed to perform action");
            return;
        }
    }

    public final void a(JSONObject jSONObject, String string, String string2) {
        try {
            this.c.b(string);
            return;
        }
        catch (Exception exception) {
            String string3 = e;
            StringBuilder stringBuilder = new StringBuilder("sendHandleGetViewVisibility fail with reason: ");
            stringBuilder.append(exception.getMessage());
            Logger.i((String)string3, (String)stringBuilder.toString());
            return;
        }
    }

    public final void b(String string, String string2) {
        b b2 = this.c;
        if (b2 != null) {
            b2.a(string, string2);
        }
    }

    public final void b(JSONObject jSONObject, String string, String string2) {
        try {
            this.c.a(jSONObject.getString("params"), string, string2);
            return;
        }
        catch (Exception exception) {
            String string3 = e;
            StringBuilder stringBuilder = new StringBuilder("sendMessageToAd fail message: ");
            stringBuilder.append(exception.getMessage());
            Logger.i((String)string3, (String)stringBuilder.toString());
            throw exception;
        }
    }

    @JavascriptInterface
    public void handleMessageFromAd(String string) {
        b b2 = this.c;
        try {
            JSONObject jSONObject = new JSONObject(string);
            String string2 = jSONObject.optString("method");
            if (!TextUtils.isEmpty((CharSequence)string2) && b2.c(string2)) {
                if (string2.equalsIgnoreCase("handleGetViewVisibility")) {
                    b2.a(b2.a(jSONObject).toString(), null, null);
                    return;
                }
            } else {
                b2.a(jSONObject.optString("controllerMsgTopic", "containerSendMessage"), jSONObject);
            }
            return;
        }
        catch (JSONException jSONException) {
            String string3 = b2.e;
            StringBuilder stringBuilder = new StringBuilder("ISNAdViewLogic | receiveMessageFromExternal | Error while trying handle message: ");
            stringBuilder.append(string);
            Log.e((String)string3, (String)stringBuilder.toString());
            jSONException.printStackTrace();
            return;
        }
    }

}

