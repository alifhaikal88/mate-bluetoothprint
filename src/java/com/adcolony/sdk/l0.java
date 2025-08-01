/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  android.graphics.Rect
 *  android.graphics.drawable.Drawable
 *  android.graphics.drawable.GradientDrawable
 *  android.net.Uri
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  android.widget.AbsoluteLayout
 *  android.widget.AbsoluteLayout$LayoutParams
 *  android.widget.ImageView
 *  com.adcolony.sdk.c0
 *  com.adcolony.sdk.c1
 *  com.adcolony.sdk.c1$c
 *  com.adcolony.sdk.c1$d
 *  com.adcolony.sdk.c1$e
 *  com.adcolony.sdk.c1$f
 *  com.adcolony.sdk.c1$g
 *  com.adcolony.sdk.f1
 *  com.adcolony.sdk.x0
 *  com.adcolony.sdk.z0
 *  com.iab.omid.library.adcolony.adsession.FriendlyObstructionPurpose
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  com.safedk.android.utils.Logger
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  kotlin.text.Regex
 */
package com.adcolony.sdk;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AbsoluteLayout;
import android.widget.ImageView;
import com.adcolony.sdk.b1;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.c1;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.q;
import com.adcolony.sdk.x0;
import com.adcolony.sdk.z0;
import com.iab.omid.library.adcolony.adsession.FriendlyObstructionPurpose;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.io.File;
import kotlin.text.Regex;

public final class l0
extends c1 {
    private final int F;
    private ImageView G;
    private String H;
    private String I;
    private int J;
    private int K;
    private boolean L;
    private boolean M;

    public l0(Context context, int n2, h0 h02, int n3) {
        super(context, n2, h02);
        this.F = n3;
        this.H = "";
        this.I = "";
    }

    private final void q() {
        Context context = com.adcolony.sdk.a.a();
        if (context != null && ((b1)((Object)this)).getParentContainer() != null && !this.M) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setShape(1);
            ImageView imageView = new ImageView(context);
            imageView.setImageURI(Uri.fromFile((File)new File(this.H)));
            imageView.setBackground((Drawable)gradientDrawable);
            imageView.setOnClickListener(new View.OnClickListener(){

                public final void onClick(View view) {
                    z0.a((Intent)new Intent("android.intent.action.VIEW", Uri.parse((String)this.I)));
                    com.adcolony.sdk.a.b().A().c(((b1)((Object)this)).getAdSessionId());
                }
            });
            this.G = imageView;
            this.r();
            this.addView((View)this.G);
        }
    }

    private final void r() {
        ImageView imageView = this.G;
        if (imageView == null) {
            return;
        }
        Rect rect = com.adcolony.sdk.a.b().n().w();
        int n2 = this.L ? ((b1)((Object)this)).getCurrentX() + ((b1)((Object)this)).getCurrentWidth() : rect.width();
        int n3 = this.L ? ((b1)((Object)this)).getCurrentY() + ((b1)((Object)this)).getCurrentHeight() : rect.height();
        float f2 = com.adcolony.sdk.a.b().n().s();
        int n4 = (int)(f2 * (float)this.J);
        int n5 = (int)(f2 * (float)this.K);
        imageView.setLayoutParams((ViewGroup.LayoutParams)new AbsoluteLayout.LayoutParams(n4, n5, n2 - n4, n3 - n5));
    }

    protected /* synthetic */ void a(h0 h02, int n2, com.adcolony.sdk.c c2) {
        f1 f12 = h02.a();
        this.H = c0.h((f1)f12, (String)"ad_choices_filepath");
        this.I = c0.h((f1)f12, (String)"ad_choices_url");
        this.J = c0.d((f1)f12, (String)"ad_choices_width");
        this.K = c0.d((f1)f12, (String)"ad_choices_height");
        this.L = c0.b((f1)f12, (String)"ad_choices_snap_to_webview");
        this.M = c0.b((f1)f12, (String)"disable_ad_choices");
        super.a(h02, n2, c2);
    }

    protected /* synthetic */ boolean a(f1 f12, String string) {
        if (!b1.super.a(f12, string)) {
            this.setEnableMessages(false);
        }
        return true;
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.webViewOnTouch((String)"com.jirbo.adcolony", (WebView)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    protected /* synthetic */ void e() {
        b1.super.e();
        int n2 = this.H.length();
        boolean bl = true;
        boolean bl2 = n2 > 0;
        if (bl2) {
            if (this.I.length() <= 0) {
                bl = false;
            }
            if (bl) {
                this.q();
            }
        }
    }

    protected /* synthetic */ int getAdc3ModuleId() {
        return this.F;
    }

    protected /* synthetic */ WebViewClient getWebViewClientApi21() {
        return new b();
    }

    protected /* synthetic */ WebViewClient getWebViewClientApi23() {
        return new c();
    }

    protected /* synthetic */ WebViewClient getWebViewClientApi24() {
        return new d();
    }

    protected /* synthetic */ WebViewClient getWebViewClientApi26() {
        return new e();
    }

    protected /* synthetic */ WebViewClient getWebViewClientDefault() {
        return new a();
    }

    protected /* synthetic */ void k() {
        boolean bl = ((b1)((Object)this)).getMraidFilepath().length() > 0;
        if (bl) {
            Regex regex = new Regex("script\\s*src\\s*=\\s*\"mraid.js\"");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("script src=\"file://");
            stringBuilder.append(((b1)((Object)this)).getMraidFilepath());
            stringBuilder.append('\"');
            String string = stringBuilder.toString();
            ((b1)((Object)this)).setMUrl(this.a(regex.replaceFirst((CharSequence)((b1)((Object)this)).getMUrl(), string), c0.h((f1)c0.f((f1)((b1)((Object)this)).getInfo(), (String)"device_info"), (String)"iab_filepath")));
        }
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public final void p() {
        ImageView imageView = this.G;
        if (imageView == null) {
            return;
        }
        com.adcolony.sdk.c c2 = ((b1)((Object)this)).getParentContainer();
        if (c2 == null) {
            return;
        }
        c2.a((View)imageView, FriendlyObstructionPurpose.OTHER);
    }

    protected /* synthetic */ void setBounds(h0 h02) {
        b1.super.setBounds(h02);
        this.r();
    }

    private final class a
    extends c1.c {
        public a() {
            super((c1)l0.this);
        }

        public void onLoadResource(WebView webView, String string) {
            super.onLoadResource(webView, string);
            CreativeInfoManager.onResourceLoaded((String)"com.jirbo.adcolony", (WebView)webView, (String)string);
        }

        public void onPageFinished(WebView webView, String string) {
            Logger.d((String)"AdColony|SafeDK: Execution> Lcom/adcolony/sdk/l0$a;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            CreativeInfoManager.onWebViewPageFinished((String)"com.jirbo.adcolony", (WebView)webView, (String)string);
            this.safedk_l0$a_onPageFinished_589517a32f113f2fcaa757e4214140a1(webView, string);
        }

        public void safedk_l0$a_onPageFinished_589517a32f113f2fcaa757e4214140a1(WebView webView, String string) {
            new f().a();
            super.onPageFinished(webView, string);
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.jirbo.adcolony", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, String string) {
            return CreativeInfoManager.onWebViewResponse((String)"com.jirbo.adcolony", (String)string, (WebResourceResponse)super.shouldInterceptRequest(webView, string));
        }
    }

    private final class b
    extends c1.d {
        public b() {
            super((c1)l0.this);
        }

        public void onLoadResource(WebView webView, String string) {
            super.onLoadResource(webView, string);
            CreativeInfoManager.onResourceLoaded((String)"com.jirbo.adcolony", (WebView)webView, (String)string);
        }

        public void onPageFinished(WebView webView, String string) {
            Logger.d((String)"AdColony|SafeDK: Execution> Lcom/adcolony/sdk/l0$b;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            CreativeInfoManager.onWebViewPageFinished((String)"com.jirbo.adcolony", (WebView)webView, (String)string);
            this.safedk_l0$b_onPageFinished_d79876367cda22b967dbd32bd8ba2b4f(webView, string);
        }

        public void safedk_l0$b_onPageFinished_d79876367cda22b967dbd32bd8ba2b4f(WebView webView, String string) {
            new f().a();
            super.onPageFinished(webView, string);
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.jirbo.adcolony", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, String string) {
            return CreativeInfoManager.onWebViewResponse((String)"com.jirbo.adcolony", (String)string, (WebResourceResponse)super.shouldInterceptRequest(webView, string));
        }
    }

    private final class c
    extends c1.e {
        public c() {
            super((c1)l0.this);
        }

        public void onLoadResource(WebView webView, String string) {
            super.onLoadResource(webView, string);
            CreativeInfoManager.onResourceLoaded((String)"com.jirbo.adcolony", (WebView)webView, (String)string);
        }

        public void onPageFinished(WebView webView, String string) {
            Logger.d((String)"AdColony|SafeDK: Execution> Lcom/adcolony/sdk/l0$c;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            CreativeInfoManager.onWebViewPageFinished((String)"com.jirbo.adcolony", (WebView)webView, (String)string);
            this.safedk_l0$c_onPageFinished_960cbc925df1d16a3d437eceba931627(webView, string);
        }

        public void safedk_l0$c_onPageFinished_960cbc925df1d16a3d437eceba931627(WebView webView, String string) {
            new f().a();
            super.onPageFinished(webView, string);
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.jirbo.adcolony", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, String string) {
            return CreativeInfoManager.onWebViewResponse((String)"com.jirbo.adcolony", (String)string, (WebResourceResponse)super.shouldInterceptRequest(webView, string));
        }
    }

    private final class d
    extends c1.f {
        public d() {
            super((c1)l0.this);
        }

        public void onLoadResource(WebView webView, String string) {
            super.onLoadResource(webView, string);
            CreativeInfoManager.onResourceLoaded((String)"com.jirbo.adcolony", (WebView)webView, (String)string);
        }

        public void onPageFinished(WebView webView, String string) {
            Logger.d((String)"AdColony|SafeDK: Execution> Lcom/adcolony/sdk/l0$d;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            CreativeInfoManager.onWebViewPageFinished((String)"com.jirbo.adcolony", (WebView)webView, (String)string);
            this.safedk_l0$d_onPageFinished_2ce56a81056334d14340ff4cf40bc0dc(webView, string);
        }

        public void safedk_l0$d_onPageFinished_2ce56a81056334d14340ff4cf40bc0dc(WebView webView, String string) {
            new f().a();
            super.onPageFinished(webView, string);
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.jirbo.adcolony", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, String string) {
            return CreativeInfoManager.onWebViewResponse((String)"com.jirbo.adcolony", (String)string, (WebResourceResponse)super.shouldInterceptRequest(webView, string));
        }
    }

    private final class e
    extends c1.g {
        public e() {
            super((c1)l0.this);
        }

        public void onLoadResource(WebView webView, String string) {
            super.onLoadResource(webView, string);
            CreativeInfoManager.onResourceLoaded((String)"com.jirbo.adcolony", (WebView)webView, (String)string);
        }

        public void onPageFinished(WebView webView, String string) {
            Logger.d((String)"AdColony|SafeDK: Execution> Lcom/adcolony/sdk/l0$e;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            CreativeInfoManager.onWebViewPageFinished((String)"com.jirbo.adcolony", (WebView)webView, (String)string);
            this.safedk_l0$e_onPageFinished_d330de28edacd44c6860f796a670d4a1(webView, string);
        }

        public void safedk_l0$e_onPageFinished_d330de28edacd44c6860f796a670d4a1(WebView webView, String string) {
            new f().a();
            super.onPageFinished(webView, string);
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.jirbo.adcolony", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, String string) {
            return CreativeInfoManager.onWebViewResponse((String)"com.jirbo.adcolony", (String)string, (WebResourceResponse)super.shouldInterceptRequest(webView, string));
        }
    }

    private final class f {
        public final void a() {
            if (!l0.this.getModuleInitialized()) {
                float f2 = com.adcolony.sdk.a.b().n().s();
                f1 f12 = ((b1)((Object)l0.this)).getInfo();
                l0 l02 = l0.this;
                c0.b((f1)f12, (String)"app_orientation", (int)z0.d((String)z0.f()));
                c0.b((f1)f12, (String)"x", (int)z0.a((View)l02));
                c0.b((f1)f12, (String)"y", (int)z0.b((View)l02));
                c0.b((f1)f12, (String)"width", (int)((int)((float)((b1)((Object)l02)).getCurrentWidth() / f2)));
                c0.b((f1)f12, (String)"height", (int)((int)((float)((b1)((Object)l02)).getCurrentHeight() / f2)));
                c0.a((f1)f12, (String)"ad_session_id", (String)((b1)((Object)l02)).getAdSessionId());
            }
        }
    }

}

