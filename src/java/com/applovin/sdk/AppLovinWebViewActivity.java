/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.net.Uri
 *  android.os.Bundle
 *  android.text.TextUtils
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.Window
 *  android.webkit.RenderProcessGoneDetail
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebSettings
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.sdk.AppLovinSdk
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  com.safedk.android.internal.partials.AppLovinNetworkBridge
 *  com.safedk.android.utils.Logger
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Set
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.applovin.impl.sdk.ab;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkSettings;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import com.safedk.android.utils.Logger;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

public class AppLovinWebViewActivity
extends Activity {
    public static final String EVENT_DISMISSED_VIA_BACK_BUTTON = "dismissed_via_back_button";
    public static final String INTENT_EXTRA_KEY_IMMERSIVE_MODE_ON = "immersive_mode_on";
    public static final String INTENT_EXTRA_KEY_LOAD_URL = "load_url";
    public static final String INTENT_EXTRA_KEY_SDK_KEY = "sdk_key";
    public static final String URI_PATH_WEBVIEW_EVENT = "webview_event";
    private final AtomicBoolean a = new AtomicBoolean();
    private String b;
    private WebView c;
    private EventListener d;

    private void a(final o o2) {
        WebView webView;
        this.c = webView = w.a((Context)this, (String)"WebView Activity");
        if (webView == null) {
            this.finish();
            return;
        }
        this.setContentView((View)webView);
        WebSettings webSettings = this.c.getSettings();
        webSettings.setSupportMultipleWindows(false);
        webSettings.setJavaScriptEnabled(true);
        this.c.setVerticalScrollBarEnabled(true);
        this.c.setHorizontalScrollBarEnabled(true);
        this.c.setScrollBarStyle(33554432);
        this.c.setWebViewClient((WebViewClient)new ab(){

            @Override
            public void onLoadResource(WebView webView, String string2) {
                super.onLoadResource(webView, string2);
                CreativeInfoManager.onResourceLoaded((String)"com.applovin", (WebView)webView, (String)string2);
            }

            @Override
            public void onPageFinished(WebView webView, String string2) {
                super.onPageFinished(webView, string2);
                CreativeInfoManager.onWebViewPageFinished((String)"com.applovin", (WebView)webView, (String)string2);
            }

            @Override
            public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                if (AppLovinWebViewActivity.this.c == webView) {
                    AppLovinWebViewActivity.this.c.destroy();
                    AppLovinWebViewActivity.this.c = null;
                    AppLovinWebViewActivity.this.runOnUiThread(new Runnable(){

                        public void run() {
                            if (((Boolean)o2.a(b.gh)).booleanValue() && AppLovinWebViewActivity.this.a.compareAndSet(false, true)) {
                                AppLovinWebViewActivity.this.a(o2);
                                if (StringUtils.isValidString(AppLovinWebViewActivity.this.b)) {
                                    AppLovinNetworkBridge.webviewLoadUrl((WebView)AppLovinWebViewActivity.this.c, (String)AppLovinWebViewActivity.this.b);
                                    return;
                                }
                            } else {
                                AppLovinWebViewActivity.this.finish();
                            }
                        }
                    });
                }
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
            }

            @Override
            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.applovin", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
            }

            @Override
            public WebResourceResponse shouldInterceptRequest(WebView webView, String string2) {
                return CreativeInfoManager.onWebViewResponse((String)"com.applovin", (String)string2, (WebResourceResponse)super.shouldInterceptRequest(webView, string2));
            }

            public boolean shouldOverrideUrlLoading(WebView webView, String string2) {
                Uri uri = Uri.parse((String)string2);
                String string3 = uri.getScheme();
                String string4 = uri.getHost();
                String string5 = uri.getPath();
                o2.F();
                if (y.a()) {
                    y y2 = o2.F();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Handling url load: ");
                    stringBuilder.append(string2);
                    y2.b("AppLovinWebViewActivity", stringBuilder.toString());
                }
                if ("applovin".equalsIgnoreCase(string3) && "com.applovin.sdk".equalsIgnoreCase(string4) && AppLovinWebViewActivity.this.d != null) {
                    if (string5.endsWith(AppLovinWebViewActivity.URI_PATH_WEBVIEW_EVENT)) {
                        Set set = uri.getQueryParameterNames();
                        String string6 = set.isEmpty() ? "" : (String)set.toArray()[0];
                        if (StringUtils.isValidString(string6)) {
                            String string7 = uri.getQueryParameter(string6);
                            o2.F();
                            if (y.a()) {
                                y y3 = o2.F();
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("Parsed WebView event parameter name: ");
                                stringBuilder.append(string6);
                                stringBuilder.append(" and value: ");
                                stringBuilder.append(string7);
                                y3.b("AppLovinWebViewActivity", stringBuilder.toString());
                            }
                            AppLovinWebViewActivity.this.d.onReceivedEvent(string7);
                        } else {
                            o2.F();
                            if (y.a()) {
                                o2.F().e("AppLovinWebViewActivity", "Failed to parse WebView event parameter");
                            }
                        }
                    }
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView, string2);
            }

        });
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.applovin", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public void loadUrl(String string2, EventListener eventListener) {
        this.d = eventListener;
        this.b = string2;
        this.a.set(false);
        WebView webView = this.c;
        if (webView != null) {
            AppLovinNetworkBridge.webviewLoadUrl((WebView)webView, (String)string2);
        }
    }

    public void onBackPressed() {
        EventListener eventListener = this.d;
        if (eventListener != null) {
            eventListener.onReceivedEvent(EVENT_DISMISSED_VIA_BACK_BUTTON);
        }
        super.onBackPressed();
    }

    protected void onCreate(Bundle bundle) {
        Logger.d((String)"AppLovin|SafeDK: Execution> Lcom/applovin/sdk/AppLovinWebViewActivity;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_AppLovinWebViewActivity_onCreate_7ef668340e7414ae1169952ac61923dc(bundle);
    }

    protected void safedk_AppLovinWebViewActivity_onCreate_7ef668340e7414ae1169952ac61923dc(Bundle bundle) {
        String string2;
        super.onCreate(bundle);
        String string3 = this.getIntent().getStringExtra(INTENT_EXTRA_KEY_SDK_KEY);
        if (TextUtils.isEmpty((CharSequence)string3)) {
            y.j("AppLovinWebViewActivity", "No SDK key specified");
            this.finish();
            return;
        }
        this.a(AppLovinSdk.getInstance((String)string3, (AppLovinSdkSettings)new AppLovinSdkSettings(this.getApplicationContext()), (Context)this.getApplicationContext()).a());
        if (this.getIntent().getBooleanExtra(INTENT_EXTRA_KEY_IMMERSIVE_MODE_ON, false)) {
            this.getWindow().getDecorView().setSystemUiVisibility(5894);
        }
        this.b = string2 = this.getIntent().getStringExtra(INTENT_EXTRA_KEY_LOAD_URL);
        if (StringUtils.isValidString(string2)) {
            AppLovinNetworkBridge.webviewLoadUrl((WebView)this.c, (String)this.b);
        }
    }

    public static interface EventListener {
        public void onReceivedEvent(String var1);
    }

}

