/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.ActivityNotFoundException
 *  android.content.Context
 *  android.content.Intent
 *  android.graphics.Bitmap
 *  android.net.Uri
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.os.Handler
 *  android.text.TextUtils
 *  android.view.ContextThemeWrapper
 *  android.view.KeyEvent
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnSystemUiVisibilityChangeListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.view.Window
 *  android.webkit.RenderProcessGoneDetail
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebSettings
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  android.widget.ProgressBar
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  com.ironsource.sdk.controller.g
 *  com.ironsource.sdk.controller.n
 *  com.ironsource.sdk.utils.Logger
 *  com.ironsource.sdk.utils.SDKUtils
 *  com.safedk.android.analytics.brandsafety.BrandSafetyUtils
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  com.safedk.android.internal.partials.IronSourceNetworkBridge
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Iterator
 *  java.util.List
 */
package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.ironsource.sdk.controller.A;
import com.ironsource.sdk.controller.g;
import com.ironsource.sdk.controller.n;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import com.ironsource.sdk.utils.b;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.Iterator;
import java.util.List;

public class OpenUrlActivity
extends Activity {
    private static final int a = SDKUtils.generateViewId();
    private static final int b = SDKUtils.generateViewId();
    private WebView c = null;
    private A d;
    private ProgressBar e;
    private boolean f;
    private RelativeLayout g;
    private String h;
    private Handler i = new Handler();
    private boolean j = false;
    private final Runnable k = new Runnable(this){
        private /* synthetic */ OpenUrlActivity a;
        {
            this.a = openUrlActivity;
        }

        public final void run() {
            this.a.getWindow().getDecorView().setSystemUiVisibility(SDKUtils.getActivityUIFlags((boolean)this.a.j));
        }
    };

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.supersonicads", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public void finish() {
        A a2;
        if (this.f && (a2 = this.d) != null) {
            a2.d("secondaryClose");
        }
        super.finish();
    }

    public void loadUrl(String string2) {
        this.c.stopLoading();
        this.c.clearHistory();
        try {
            IronSourceNetworkBridge.webviewLoadUrl((WebView)this.c, (String)string2);
            return;
        }
        catch (Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder("OpenUrlActivity:: loadUrl: ");
            stringBuilder.append(throwable.toString());
            Logger.e((String)"OpenUrlActivity", (String)stringBuilder.toString());
            return;
        }
    }

    public void onBackPressed() {
        if (this.c.canGoBack()) {
            this.c.goBack();
            return;
        }
        super.onBackPressed();
    }

    protected void onCreate(Bundle bundle) {
        com.safedk.android.utils.Logger.d((String)"IronSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/OpenUrlActivity;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_OpenUrlActivity_onCreate_ee9ba4efd269900bcfed8bc4d5849eff(bundle);
    }

    protected void onDestroy() {
        super.onDestroy();
        WebView webView = this.c;
        if (webView != null) {
            webView.destroy();
        }
    }

    public boolean onKeyDown(int n2, KeyEvent keyEvent) {
        if (this.j && (n2 == 25 || n2 == 24)) {
            this.i.postDelayed(this.k, 500L);
        }
        return super.onKeyDown(n2, keyEvent);
    }

    protected void onPause() {
        super.onPause();
        A a2 = this.d;
        if (a2 != null) {
            ViewGroup viewGroup;
            a2.a(false, "secondary");
            if (this.g != null && (viewGroup = (ViewGroup)this.c.getParent()) != null) {
                if (viewGroup.findViewById(a) != null) {
                    viewGroup.removeView((View)this.c);
                }
                if (viewGroup.findViewById(b) != null) {
                    viewGroup.removeView((View)this.e);
                }
            }
        }
    }

    protected void onResume() {
        A a2;
        super.onResume();
        if (this.c == null) {
            WebView webView;
            this.c = webView = new WebView(this.getApplicationContext());
            webView.setId(a);
            this.c.getSettings().setJavaScriptEnabled(true);
            this.c.setWebViewClient((WebViewClient)new a(this, 0));
            this.loadUrl(this.h);
        }
        if (this.findViewById(a) == null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            this.g.addView((View)this.c, (ViewGroup.LayoutParams)layoutParams);
        }
        if (this.e == null) {
            ProgressBar progressBar = Build.VERSION.SDK_INT >= 11 ? new ProgressBar((Context)new ContextThemeWrapper((Context)this, 16973939)) : new ProgressBar((Context)this);
            this.e = progressBar;
            this.e.setId(b);
        }
        if (this.findViewById(b) == null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            this.e.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
            this.e.setVisibility(4);
            this.g.addView((View)this.e);
        }
        if ((a2 = this.d) != null) {
            a2.a(true, "secondary");
        }
    }

    public void onWindowFocusChanged(boolean bl) {
        super.onWindowFocusChanged(bl);
        if (this.j && bl) {
            this.runOnUiThread(this.k);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void safedk_OpenUrlActivity_onCreate_ee9ba4efd269900bcfed8bc4d5849eff(Bundle bundle) {
        super.onCreate(bundle);
        Logger.i((String)"OpenUrlActivity", (String)"onCreate()");
        try {
            boolean bl;
            RelativeLayout relativeLayout;
            this.d = (A)com.ironsource.sdk.d.b.a((Context)this).a.a;
            this.requestWindowFeature(1);
            this.getWindow().setFlags(1024, 1024);
            Bundle bundle2 = this.getIntent().getExtras();
            this.h = bundle2.getString(A.c);
            this.f = bundle2.getBoolean(A.d);
            this.j = bl = this.getIntent().getBooleanExtra("immersive", false);
            if (bl) {
                this.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener(this){
                    private /* synthetic */ OpenUrlActivity a;
                    {
                        this.a = openUrlActivity;
                    }

                    public final void onSystemUiVisibilityChange(int n2) {
                        if ((n2 & 4098) == 0) {
                            this.a.i.removeCallbacks(this.a.k);
                            this.a.i.postDelayed(this.a.k, 500L);
                        }
                    }
                });
                this.runOnUiThread(this.k);
            }
            this.g = relativeLayout = new RelativeLayout((Context)this);
            this.setContentView((View)relativeLayout, new ViewGroup.LayoutParams(-1, -1));
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            this.finish();
            return;
        }
    }

    final class a
    extends WebViewClient {
        private /* synthetic */ OpenUrlActivity a;

        private a(OpenUrlActivity openUrlActivity) {
            this.a = openUrlActivity;
        }

        /* synthetic */ a(OpenUrlActivity openUrlActivity, byte by) {
            this(openUrlActivity);
        }

        public static void safedk_OpenUrlActivity_startActivity_f3fab2e4f438d2ae99dda7510c7f3df1(OpenUrlActivity openUrlActivity, Intent intent) {
            com.safedk.android.utils.Logger.d((String)"SafeDK-Special|SafeDK: Call> Lcom/ironsource/sdk/controller/OpenUrlActivity;->startActivity(Landroid/content/Intent;)V");
            if (intent == null) {
                return;
            }
            BrandSafetyUtils.detectAdClick((Intent)intent, (String)"com.supersonicads");
            openUrlActivity.startActivity(intent);
        }

        public void onLoadResource(WebView webView, String string2) {
            super.onLoadResource(webView, string2);
            CreativeInfoManager.onResourceLoaded((String)"com.supersonicads", (WebView)webView, (String)string2);
        }

        public final void onPageFinished(WebView webView, String string2) {
            com.safedk.android.utils.Logger.d((String)"IronSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/OpenUrlActivity$a;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            CreativeInfoManager.onWebViewPageFinished((String)"com.supersonicads", (WebView)webView, (String)string2);
            this.safedk_OpenUrlActivity$a_onPageFinished_20ae9c468fb64cf605110629e28506cd(webView, string2);
        }

        public final void onPageStarted(WebView webView, String string2, Bitmap bitmap) {
            super.onPageStarted(webView, string2, bitmap);
            this.a.e.setVisibility(0);
        }

        public final void onReceivedError(WebView webView, int n2, String string2, String string3) {
            super.onReceivedError(webView, n2, string2, string3);
        }

        public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            StringBuilder stringBuilder = new StringBuilder("Chromium process crashed - detail.didCrash():");
            stringBuilder.append(renderProcessGoneDetail.didCrash());
            Logger.e((String)"OpenUrlActivity", (String)stringBuilder.toString());
            this.a.finish();
            return true;
        }

        public void safedk_OpenUrlActivity$a_onPageFinished_20ae9c468fb64cf605110629e28506cd(WebView webView, String string2) {
            super.onPageFinished(webView, string2);
            this.a.e.setVisibility(4);
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.supersonicads", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, String string2) {
            return CreativeInfoManager.onWebViewResponse((String)"com.supersonicads", (String)string2, (WebResourceResponse)super.shouldInterceptRequest(webView, string2));
        }

        public final boolean shouldOverrideUrlLoading(WebView webView, String string2) {
            List<String> list = b.a().b();
            if (!list.isEmpty()) {
                Iterator iterator = list.iterator();
                while (iterator.hasNext()) {
                    block7 : {
                        if (!string2.contains((CharSequence)((String)iterator.next()))) continue;
                        try {
                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse((String)string2));
                            a.safedk_OpenUrlActivity_startActivity_f3fab2e4f438d2ae99dda7510c7f3df1(this.a, intent);
                            this.a.d.b();
                        }
                        catch (Exception exception) {
                            StringBuilder stringBuilder = new StringBuilder();
                            if (exception instanceof ActivityNotFoundException) {
                                stringBuilder.append("no activity to handle url");
                            } else {
                                stringBuilder.append("activity failed to open with unspecified reason");
                            }
                            if (this.a.d == null) break block7;
                            A a2 = this.a.d;
                            String string3 = stringBuilder.toString();
                            if (TextUtils.isEmpty((CharSequence)string2)) {
                                string2 = "unknown url";
                            }
                            String string4 = string2;
                            String string5 = TextUtils.isEmpty((CharSequence)string3) ? "activity failed to open with unspecified reason" : string3;
                            a2.b(A.b("failedToStartStoreActivity", A.a("errMsg", string5, "url", string4, null, null, null, null, null, false)));
                        }
                    }
                    this.a.finish();
                    return true;
                }
            }
            return super.shouldOverrideUrlLoading(webView, string2);
        }
    }

}

