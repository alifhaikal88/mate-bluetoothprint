/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Handler
 *  android.text.TextUtils
 *  android.util.AttributeSet
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.webkit.DownloadListener
 *  android.webkit.JsPromptResult
 *  android.webkit.JsResult
 *  android.webkit.WebChromeClient
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebSettings
 *  android.webkit.WebSettings$RenderPriority
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  com.safedk.android.internal.partials.MintegralNetworkBridge
 *  com.safedk.android.utils.Logger
 *  java.io.File
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.reflect.Method
 */
package com.mbridge.msdk.foundation.webview;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.foundation.webview.ProgressBar;
import com.mbridge.msdk.foundation.webview.ToolBar;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.lang.reflect.Method;

public class BrowserView
extends LinearLayout {
    private String a;
    private ProgressBar b;
    private WebView c;
    private ToolBar d;
    private a e;
    private CampaignEx f;

    public BrowserView(Context context) {
        super(context);
        this.init();
    }

    public BrowserView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.init();
    }

    public BrowserView(Context context, CampaignEx campaignEx) {
        super(context);
        this.f = campaignEx;
        this.init();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private WebView a() {
        var1_1 = new WebView(this.getContext());
        var4_2 = var1_1.getSettings();
        var4_2.setJavaScriptEnabled(true);
        var4_2.setAppCacheEnabled(true);
        var4_2.setAppCacheMaxSize(0x500000L);
        var4_2.setAllowFileAccess(true);
        var4_2.setBuiltInZoomControls(true);
        var4_2.setJavaScriptCanOpenWindowsAutomatically(true);
        var4_2.setDomStorageEnabled(true);
        var4_2.setSupportZoom(false);
        var4_2.setSavePassword(false);
        var4_2.setDatabaseEnabled(true);
        var4_2.setUseWideViewPort(true);
        var4_2.setLoadWithOverviewMode(true);
        var4_2.setRenderPriority(WebSettings.RenderPriority.HIGH);
        var5_3 = Build.VERSION.SDK_INT;
        if (var5_3 < 26) ** GOTO lbl25
        try {
            var4_2.setSafeBrowsingEnabled(false);
            ** GOTO lbl25
        }
        catch (Throwable var13_4) {
            try {
                aa.d("BrowserView", var13_4.getMessage());
lbl25: // 3 sources:
                if (Build.VERSION.SDK_INT >= 17) {
                    var4_2.setMediaPlaybackRequiresUserGesture(false);
                }
                var4_2.setAllowFileAccessFromFileURLs(false);
                var4_2.setAllowUniversalAccessFromFileURLs(false);
                try {
                    if (Build.VERSION.SDK_INT >= 21) {
                        var4_2.setMixedContentMode(0);
                    }
                }
                catch (Exception var6_5) {
                    aa.d("BrowserView", var6_5.getMessage());
                }
                var4_2.setDatabaseEnabled(true);
                var7_6 = this.getContext().getDir("database", 0).getPath();
                var4_2.setDatabasePath(var7_6);
                var4_2.setGeolocationEnabled(true);
                var4_2.setGeolocationDatabasePath(var7_6);
                try {
                    var9_7 = new Class[]{Boolean.TYPE};
                    var10_8 = WebSettings.class.getDeclaredMethod("setDisplayZoomControls", var9_7);
                    var10_8.setAccessible(true);
                    var11_9 = new Object[]{false};
                    var10_8.invoke((Object)var4_2, var11_9);
                }
                catch (Exception var8_10) {
                    aa.d("BrowserView", var8_10.getMessage());
                }
            }
            catch (Throwable var2_11) {
                aa.d("BrowserView", var2_11.getMessage());
            }
        }
        var1_1.setDownloadListener((DownloadListener)new MBDownloadListener(this.f));
        var1_1.setWebViewClient(new WebViewClient(){

            public final void onLoadResource(WebView webView, String string2) {
                Logger.d((String)"Mintegral|SafeDK: Execution> Lcom/mbridge/msdk/foundation/webview/BrowserView$2;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
                CreativeInfoManager.onResourceLoaded((String)"com.mintegral.msdk", (WebView)webView, (String)string2);
                this.safedk_BrowserView$2_onLoadResource_16cde6e8863a3215356df473c4ede09e(webView, string2);
            }

            public final void onPageFinished(WebView webView, String string2) {
                Logger.d((String)"Mintegral|SafeDK: Execution> Lcom/mbridge/msdk/foundation/webview/BrowserView$2;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                CreativeInfoManager.onWebViewPageFinished((String)"com.mintegral.msdk", (WebView)webView, (String)string2);
                this.safedk_BrowserView$2_onPageFinished_525eba162cde2816dfa886408a43c090(webView, string2);
            }

            public final void onPageStarted(WebView webView, String string2, Bitmap bitmap) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("\u5f00\u59cb! = ");
                stringBuilder.append(string2);
                aa.b("BrowserView", stringBuilder.toString());
                BrowserView.this.a = string2;
                if (BrowserView.this.e != null) {
                    BrowserView.this.e.a(webView, string2, bitmap);
                }
                BrowserView.this.b.setVisible(true);
                BrowserView.this.b.setProgressState(5);
            }

            public final void onReceivedError(WebView webView, int n2, String string2, String string3) {
                if (BrowserView.this.e != null) {
                    BrowserView.this.e.a(webView, n2, string2, string3);
                }
            }

            public void safedk_BrowserView$2_onLoadResource_16cde6e8863a3215356df473c4ede09e(WebView webView, String string2) {
                super.onLoadResource(webView, string2);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onLoadResource \u5f00\u59cb! = ");
                stringBuilder.append(string2);
                aa.b("BrowserView", stringBuilder.toString());
                if (BrowserView.this.e != null) {
                    BrowserView.this.e.a(webView, string2);
                }
            }

            public void safedk_BrowserView$2_onPageFinished_525eba162cde2816dfa886408a43c090(WebView webView, String string2) {
                if (BrowserView.this.e != null) {
                    BrowserView.this.e.c(webView, string2);
                }
            }

            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.mintegral.msdk", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
            }

            public WebResourceResponse shouldInterceptRequest(WebView webView, String string2) {
                return CreativeInfoManager.onWebViewResponse((String)"com.mintegral.msdk", (String)string2, (WebResourceResponse)super.shouldInterceptRequest(webView, string2));
            }

            public final boolean shouldOverrideUrlLoading(WebView webView, String string2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("js\u5927\u8df3! = ");
                stringBuilder.append(string2);
                aa.b("BrowserView", stringBuilder.toString());
                BrowserView.this.d.getItem("backward").setEnabled(true);
                BrowserView.this.d.getItem("forward").setEnabled(false);
                if (BrowserView.this.e != null) {
                    BrowserView.this.e.b(webView, string2);
                }
                return false;
            }
        });
        var3_12 = w.o() <= 10 ? new WebChromeClient(){

            public final boolean onJsAlert(WebView webView, String string2, String string3, JsResult jsResult) {
                return true;
            }

            public final boolean onJsConfirm(WebView webView, String string2, String string3, JsResult jsResult) {
                return true;
            }

            public final boolean onJsPrompt(WebView webView, String string2, String string3, String string4, JsPromptResult jsPromptResult) {
                return true;
            }

            public final void onProgressChanged(WebView webView, int n2) {
                if (n2 == 100) {
                    BrowserView.this.b.setProgressState(7);
                    new Handler().postDelayed(new Runnable(){

                        public final void run() {
                            BrowserView.this.b.setVisible(false);
                        }
                    }, 200L);
                }
            }

        } : new WebChromeClient(){

            public final void onProgressChanged(WebView webView, int n2) {
                if (n2 == 100) {
                    BrowserView.this.b.setProgressState(7);
                    new Handler().postDelayed(new Runnable(){

                        public final void run() {
                            BrowserView.this.b.setVisible(false);
                        }
                    }, 200L);
                }
            }

        };
        var1_1.setWebChromeClient(var3_12);
        return var1_1;
    }

    public void destroy() {
        WebView webView = this.c;
        if (webView != null) {
            webView.stopLoading();
            this.c.setWebViewClient(null);
            this.c.destroy();
            this.c = null;
            this.removeAllViews();
        }
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.viewOnTouch((String)"com.mintegral.msdk", (View)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public void init() {
        ProgressBar progressBar;
        this.setOrientation(1);
        this.setGravity(17);
        this.b = progressBar = new ProgressBar(this.getContext());
        progressBar.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, 4));
        try {
            if (this.c == null) {
                this.c = this.a();
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
            layoutParams.weight = 1.0f;
            this.c.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        }
        catch (Throwable throwable) {
            aa.b("BrowserView", "webview is error", throwable);
        }
        this.d = new ToolBar(this.getContext());
        int n2 = af.b(this.getContext(), 40.0f);
        this.d.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, n2));
        this.d.setBackgroundColor(-1);
        this.addView((View)this.b);
        WebView webView = this.c;
        if (webView != null) {
            this.addView((View)webView);
        }
        this.addView((View)this.d);
        this.b.initResource(true);
        this.d.getItem("backward").setEnabled(false);
        this.d.getItem("forward").setEnabled(false);
        this.d.setOnItemClickListener(new View.OnClickListener(){

            public final void onClick(View view) {
                String string2;
                if (BrowserView.this.c != null) {
                    BrowserView.this.c.stopLoading();
                }
                if (TextUtils.equals((CharSequence)(string2 = (String)view.getTag()), (CharSequence)"backward")) {
                    BrowserView.this.d.getItem("forward").setEnabled(true);
                    if (BrowserView.this.c != null && BrowserView.this.c.canGoBack()) {
                        BrowserView.this.c.goBack();
                    }
                    View view2 = BrowserView.this.d.getItem("backward");
                    WebView webView = BrowserView.this.c;
                    boolean bl = false;
                    if (webView != null) {
                        boolean bl2 = BrowserView.this.c.canGoBack();
                        bl = false;
                        if (bl2) {
                            bl = true;
                        }
                    }
                    view2.setEnabled(bl);
                    return;
                }
                if (TextUtils.equals((CharSequence)string2, (CharSequence)"forward")) {
                    BrowserView.this.d.getItem("backward").setEnabled(true);
                    if (BrowserView.this.c != null && BrowserView.this.c.canGoForward()) {
                        BrowserView.this.c.goForward();
                    }
                    View view3 = BrowserView.this.d.getItem("forward");
                    WebView webView = BrowserView.this.c;
                    boolean bl = false;
                    if (webView != null) {
                        boolean bl3 = BrowserView.this.c.canGoForward();
                        bl = false;
                        if (bl3) {
                            bl = true;
                        }
                    }
                    view3.setEnabled(bl);
                    return;
                }
                if (TextUtils.equals((CharSequence)string2, (CharSequence)"refresh")) {
                    View view4 = BrowserView.this.d.getItem("backward");
                    boolean bl = BrowserView.this.c != null && BrowserView.this.c.canGoBack();
                    view4.setEnabled(bl);
                    View view5 = BrowserView.this.d.getItem("forward");
                    WebView webView = BrowserView.this.c;
                    boolean bl4 = false;
                    if (webView != null) {
                        boolean bl5 = BrowserView.this.c.canGoForward();
                        bl4 = false;
                        if (bl5) {
                            bl4 = true;
                        }
                    }
                    view5.setEnabled(bl4);
                    if (BrowserView.this.c != null) {
                        MintegralNetworkBridge.webviewLoadUrl((WebView)BrowserView.this.c, (String)BrowserView.this.a);
                        return;
                    }
                } else if (TextUtils.equals((CharSequence)string2, (CharSequence)"exits") && BrowserView.this.e != null) {
                    BrowserView.this.e.a();
                }
            }
        });
    }

    public void loadUrl(String string2) {
        WebView webView = this.c;
        if (webView != null) {
            MintegralNetworkBridge.webviewLoadUrl((WebView)webView, (String)string2);
        }
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void setListener(a a2) {
        this.e = a2;
    }

    public void setWebView(WebView webView) {
        this.c = webView;
    }

    public static final class MBDownloadListener
    implements DownloadListener {
        private CampaignEx campaignEx;
        private String title;

        public MBDownloadListener() {
        }

        public MBDownloadListener(CampaignEx campaignEx) {
            this.campaignEx = campaignEx;
        }

        public final void onDownloadStart(String string2, String string3, String string4, String string5, long l2) {
        }

        public final void setTitle(String string2) {
            this.title = string2;
        }
    }

}

