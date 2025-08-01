/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.net.Uri
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnTouchListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.webkit.WebChromeClient
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebSettings
 *  android.webkit.WebSettings$LayoutAlgorithm
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.openadsdk.core.g.d
 *  com.bytedance.sdk.openadsdk.core.g.e
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.component.reward.a;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.d.i;
import com.bytedance.sdk.component.d.j;
import com.bytedance.sdk.component.d.k;
import com.bytedance.sdk.component.d.o;
import com.bytedance.sdk.component.d.u;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.component.reward.a.a;
import com.bytedance.sdk.openadsdk.component.reward.a.l;
import com.bytedance.sdk.openadsdk.core.aa;
import com.bytedance.sdk.openadsdk.core.b.e;
import com.bytedance.sdk.openadsdk.core.b.g;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.f.b;
import com.bytedance.sdk.openadsdk.f.d;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import org.json.JSONObject;

public class n
implements com.bytedance.sdk.openadsdk.i.g {
    private final Activity a;
    private final q b;
    private SSWebView c;
    private ImageView d;
    private boolean e;
    private g f;
    private boolean g;
    private volatile boolean h;
    private final a i;
    private int j;

    public n(a a2) {
        this.i = a2;
        this.b = a2.a;
        this.a = a2.V;
    }

    private void a(int n2, int n3) {
        if (n2 != 0 && n3 != 0) {
            int n4;
            if (this.d == null) {
                return;
            }
            float f2 = (float)n2 / (float)n3;
            int n5 = ad.c((Context)this.a);
            float f3 = n5;
            if (f2 <= f3 / (float)(n4 = ad.d((Context)this.a))) {
                n5 = (int)Math.ceil((double)(f3 * f2));
            } else {
                n4 = (int)Math.ceil((double)(f3 / f2));
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams)this.d.getLayoutParams();
            layoutParams.width = n5;
            layoutParams.height = n4;
            this.d.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
            this.d.setOnClickListener((View.OnClickListener)this.f);
            this.d.setOnTouchListener((View.OnTouchListener)this.f);
        }
    }

    private void a(final int n2, final String string) {
        if (this.h) {
            return;
        }
        this.h = true;
        String string2 = this.b.au() != null ? this.b.au().k() : "";
        final String string3 = string2;
        if (n2 == Integer.MAX_VALUE) {
            c.b(this.b, string3, "load_vast_endcard_success", null);
            return;
        }
        h h2 = new h("load_vast_endcard_fail"){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void run() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("reason_code", n2);
                    jSONObject.put("error_code", n2);
                    String string2 = string;
                    if (string2 != null) {
                        jSONObject.put("url", (Object)string2);
                    }
                    c.b(n.this.b, string3, "load_vast_endcard_fail", jSONObject);
                    return;
                }
                catch (Exception exception) {}
            }
        };
        c.a(h2);
    }

    private void a(SSWebView sSWebView) {
        sSWebView.setVerticalScrollBarEnabled(false);
        sSWebView.setHorizontalScrollBarEnabled(false);
        if (Build.VERSION.SDK_INT >= 21) {
            sSWebView.setMixedContentMode(0);
        }
        sSWebView.setJavaScriptEnabled(true);
        sSWebView.setJavaScriptCanOpenWindowsAutomatically(true);
        sSWebView.setDomStorageEnabled(true);
        sSWebView.setDatabaseEnabled(true);
        sSWebView.setAppCacheEnabled(true);
        sSWebView.setAllowFileAccess(false);
        sSWebView.setSupportZoom(true);
        sSWebView.setBuiltInZoomControls(true);
        sSWebView.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
        sSWebView.setUseWideViewPort(true);
    }

    private boolean a(String string) {
        q q2;
        if (string != null && (q2 = this.b) != null && q2.au() != null && this.f != null) {
            this.b.au().g(string);
            this.f.onClick((View)this.c);
            return true;
        }
        return false;
    }

    private void d() {
        this.a(Integer.MAX_VALUE, null);
    }

    private void e() {
        this.c.c_();
        this.a(this.c);
        this.c.setDisplayZoomControls(false);
        this.c.setWebChromeClient(new WebChromeClient(){

            public void onProgressChanged(WebView webView, int n2) {
                super.onProgressChanged(webView, n2);
                if (n2 == 100) {
                    n.this.d();
                }
            }
        });
        this.c.setWebViewClient(new SSWebView.a(){

            public void onLoadResource(WebView webView, String string) {
                super.onLoadResource(webView, string);
                CreativeInfoManager.onResourceLoaded((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (String)string);
            }

            public void onPageFinished(WebView webView, String string) {
                Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/a/n$5;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                CreativeInfoManager.onWebViewPageFinished((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (String)string);
                this.safedk_n$5_onPageFinished_51f238a010d57232e3572c5b246629c7(webView, string);
            }

            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                if (Build.VERSION.SDK_INT >= 21) {
                    if (!webResourceRequest.isForMainFrame()) {
                        return;
                    }
                    int n2 = webResourceResponse.getStatusCode();
                    Uri uri = webResourceRequest.getUrl();
                    String string = null;
                    if (uri != null) {
                        string = webResourceRequest.getUrl().toString();
                    }
                    n.this.a(n2, string);
                }
            }

            public void safedk_n$5_onPageFinished_51f238a010d57232e3572c5b246629c7(WebView webView, String string) {
                super.onPageFinished(webView, string);
                n.this.d();
            }

            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
            }

            public WebResourceResponse shouldInterceptRequest(WebView webView, String string) {
                return CreativeInfoManager.onWebViewResponse((String)"com.bytedance.sdk.openadsdk", (String)string, (WebResourceResponse)super.shouldInterceptRequest(webView, string));
            }

            public boolean shouldOverrideUrlLoading(WebView webView, String string) {
                if (n.this.a(string)) {
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView, string);
            }
        });
    }

    public void a() {
        DeviceUtils.AudioInfoReceiver.a(this);
        this.j = DeviceUtils.f();
        if (this.b.au() != null) {
            this.f = new g("VAST_END_CARD", this.b.au()){

                @Override
                public void a() {
                }
            };
            com.bytedance.sdk.openadsdk.core.g.c c2 = this.b.au().c();
            if (c2 != null) {
                SSWebView sSWebView;
                final String string = c2.e();
                if (!TextUtils.isEmpty((CharSequence)string)) {
                    this.e = true;
                    this.d = (ImageView)this.a.findViewById(com.bytedance.sdk.openadsdk.utils.i.h);
                    this.a(c2.b(), c2.c());
                    d.a(string).a(c2.b()).b(c2.c()).d(ad.d(com.bytedance.sdk.openadsdk.core.o.a())).c(ad.c(com.bytedance.sdk.openadsdk.core.o.a())).a(u.b).a(new b<Bitmap>(this.b, string, new o<Bitmap>(){

                        @Override
                        public void a(int n2, String string2, Throwable throwable) {
                            if (n.this.d != null) {
                                n.this.d.setVisibility(8);
                            }
                            n.this.a(-2, string);
                        }

                        @Override
                        public void a(k<Bitmap> k2) {
                            if (n.this.d != null && k2 != null) {
                                Bitmap bitmap = k2.b();
                                if (bitmap == null) {
                                    n.this.a(-1, string);
                                    return;
                                }
                                n.this.d.setImageBitmap(bitmap);
                                n.this.g = true;
                                n.this.d();
                            }
                        }
                    }));
                    return;
                }
                this.c = sSWebView = (SSWebView)this.a.findViewById(com.bytedance.sdk.openadsdk.utils.i.i);
                if (sSWebView == null) {
                    return;
                }
                this.e();
                String string2 = c2.d();
                if (string2 != null) {
                    this.e = true;
                    if (string2.startsWith("http")) {
                        this.c.a_(string2);
                        return;
                    }
                    String string3 = com.bytedance.sdk.openadsdk.core.g.e.a((String)string2);
                    String string4 = TextUtils.isEmpty((CharSequence)string3) ? string2 : string3;
                    this.c.setDefaultTextEncodingName("UTF -8");
                    this.c.a(null, string4, "text/html", "UTF-8", null);
                }
            }
        }
    }

    @Override
    public void a(int n2) {
        int n3 = this.j;
        if (n3 == 0 && n2 > 0) {
            this.b.au().a().i(this.i.G.g());
        } else if (n3 > 0 && n2 == 0) {
            this.b.au().a().h(this.i.G.g());
        }
        this.j = n2;
    }

    public void a(e e2) {
        g g2 = this.f;
        if (g2 != null) {
            g2.a(e2);
        }
    }

    public boolean a(l l2) {
        com.bytedance.sdk.openadsdk.core.g.c c2;
        if (!this.e) {
            return false;
        }
        ImageView imageView = this.d;
        if (imageView != null && this.g) {
            imageView.setVisibility(0);
        } else {
            SSWebView sSWebView = this.c;
            if (sSWebView != null) {
                sSWebView.setVisibility(0);
                if (this.c.getWebView() != null) {
                    this.c.getWebView().setOnTouchListener((View.OnTouchListener)this.f);
                }
            }
        }
        q q2 = this.b;
        if (q2 != null && q2.au() != null && (c2 = this.b.au().c()) != null) {
            long l3 = l2 != null ? l2.g() : -1L;
            c2.b(l3);
        }
        return true;
    }

    public void b() {
        DeviceUtils.AudioInfoReceiver.b(this);
        SSWebView sSWebView = this.c;
        if (sSWebView != null) {
            aa.a(sSWebView.getWebView());
        }
    }

    public boolean c() {
        if (!this.e) {
            return false;
        }
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.performClick();
            return true;
        }
        SSWebView sSWebView = this.c;
        if (sSWebView != null) {
            this.f.onClick((View)sSWebView);
            return true;
        }
        return false;
    }

}

