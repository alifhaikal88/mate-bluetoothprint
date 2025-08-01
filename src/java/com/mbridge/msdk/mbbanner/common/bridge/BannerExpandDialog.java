/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Dialog
 *  android.content.Context
 *  android.content.DialogInterface
 *  android.content.DialogInterface$OnDismissListener
 *  android.content.Intent
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.graphics.drawable.BitmapDrawable
 *  android.graphics.drawable.ColorDrawable
 *  android.graphics.drawable.Drawable
 *  android.net.Uri
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.util.DisplayMetrics
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.Window
 *  android.view.WindowManager
 *  android.view.WindowManager$LayoutParams
 *  android.webkit.ValueCallback
 *  android.webkit.WebView
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.TextView
 *  com.mbridge.msdk.c.b.a
 *  com.mbridge.msdk.click.b.a
 *  com.mbridge.msdk.foundation.c.a
 *  com.mbridge.msdk.foundation.controller.b
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.foundation.tools.w
 *  com.mbridge.msdk.mbbanner.common.b.a
 *  com.mbridge.msdk.mbsignalcommon.b.b
 *  com.mbridge.msdk.mbsignalcommon.mraid.a
 *  com.mbridge.msdk.mbsignalcommon.mraid.b
 *  com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView
 *  com.mbridge.msdk.mbsignalcommon.windvane.d
 *  com.mbridge.msdk.out.Campaign
 *  com.mbridge.msdk.widget.MBAdChoice
 *  com.safedk.android.analytics.brandsafety.BrandSafetyUtils
 *  com.safedk.android.internal.partials.MintegralNetworkBridge
 *  com.safedk.android.utils.Logger
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.mbridge.msdk.mbbanner.common.bridge;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.mbbanner.common.b.a;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.mbsignalcommon.windvane.d;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.widget.MBAdChoice;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public class BannerExpandDialog
extends Dialog {
    private final String a = "BannerExpandDialog";
    private String b;
    private boolean c;
    private FrameLayout d;
    private WindVaneWebView e;
    private TextView f;
    private String g;
    private List<CampaignEx> h;
    private a i;
    private com.mbridge.msdk.mbsignalcommon.mraid.b j = new com.mbridge.msdk.mbsignalcommon.mraid.b(){

        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context context, Intent intent) {
            Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (intent == null) {
                return;
            }
            BrandSafetyUtils.detectAdClick((Intent)intent, (String)"com.mintegral.msdk");
            context.startActivity(intent);
        }

        public final void close() {
            BannerExpandDialog.this.dismiss();
        }

        public final void expand(String string2, boolean bl) {
        }

        public final CampaignEx getMraidCampaign() {
            return null;
        }

        public final void open(String string2) {
            block5 : {
                if (BannerExpandDialog.this.e != null && System.currentTimeMillis() - BannerExpandDialog.d((BannerExpandDialog)BannerExpandDialog.this).lastTouchTime > (long)com.mbridge.msdk.click.b.a.c && com.mbridge.msdk.click.b.a.a((CampaignEx)((CampaignEx)BannerExpandDialog.this.h.get(0)), (String)BannerExpandDialog.this.e.getUrl(), (int)com.mbridge.msdk.click.b.a.a)) {
                    return;
                }
                aa.d((String)"BannerExpandDialog", (String)string2);
                if (BannerExpandDialog.this.h.size() <= 1) break block5;
                5.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(b.d().g(), new Intent("android.intent.action.VIEW", Uri.parse((String)string2)));
                string2 = null;
            }
            try {
                if (BannerExpandDialog.this.i != null) {
                    BannerExpandDialog.this.i.a(true, string2);
                    return;
                }
            }
            catch (Throwable throwable) {
                aa.b((String)"BannerExpandDialog", (String)"open", (Throwable)throwable);
            }
        }

        public final void unload() {
            this.close();
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public final void useCustomClose(boolean bl) {
            int n2;
            TextView textView;
            try {
                textView = BannerExpandDialog.this.f;
                n2 = bl ? 4 : 0;
            }
            catch (Throwable throwable) {
                aa.b((String)"BannerExpandDialog", (String)"useCustomClose", (Throwable)throwable);
                return;
            }
            textView.setVisibility(n2);
        }
    };

    public BannerExpandDialog(Context context, Bundle bundle, a a2) {
        super(context);
        if (bundle != null) {
            this.b = bundle.getString("url");
            this.c = bundle.getBoolean("shouldUseCustomClose");
        }
        this.i = a2;
    }

    private void a() {
        if (this.getWindow() != null) {
            this.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
            this.getWindow().getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams layoutParams = this.getWindow().getAttributes();
            layoutParams.width = -1;
            layoutParams.height = -1;
            this.getWindow().setAttributes(layoutParams);
            if (Build.VERSION.SDK_INT >= 16) {
                int n2 = 519;
                if (Build.VERSION.SDK_INT >= 19) {
                    n2 = 4615;
                }
                this.getWindow().getDecorView().setSystemUiVisibility(n2);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static /* synthetic */ void a(BannerExpandDialog bannerExpandDialog) {
        JSONObject jSONObject;
        String string2;
        try {
            int n2 = b.d().g().getResources().getConfiguration().orientation;
            jSONObject = new JSONObject();
            string2 = n2 == 2 ? "landscape" : (n2 == 1 ? "portrait" : "undefined");
        }
        catch (Throwable throwable) {
            aa.b((String)"BannerExpandDialog", (String)"notifyMraid", (Throwable)throwable);
            return;
        }
        jSONObject.put("orientation", (Object)string2);
        jSONObject.put("locked", (Object)"true");
        float f2 = w.l((Context)b.d().g());
        float f3 = w.m((Context)b.d().g());
        HashMap hashMap = w.n((Context)b.d().g());
        int n3 = (Integer)hashMap.get((Object)"width");
        int n4 = (Integer)hashMap.get((Object)"height");
        HashMap hashMap2 = new HashMap();
        hashMap2.put((Object)"placementType", (Object)"Interstitial");
        hashMap2.put((Object)"state", (Object)"expanded");
        hashMap2.put((Object)"viewable", (Object)"true");
        hashMap2.put((Object)"currentAppOrientation", (Object)jSONObject);
        int[] arrn = new int[2];
        bannerExpandDialog.e.getLocationInWindow(arrn);
        com.mbridge.msdk.mbsignalcommon.mraid.a a2 = com.mbridge.msdk.mbsignalcommon.mraid.a.a();
        WindVaneWebView windVaneWebView = bannerExpandDialog.e;
        a2.a((WebView)windVaneWebView, (float)arrn[0], (float)arrn[1], (float)windVaneWebView.getWidth(), (float)bannerExpandDialog.e.getHeight());
        com.mbridge.msdk.mbsignalcommon.mraid.a a3 = com.mbridge.msdk.mbsignalcommon.mraid.a.a();
        WindVaneWebView windVaneWebView2 = bannerExpandDialog.e;
        a3.b((WebView)windVaneWebView2, (float)arrn[0], (float)arrn[1], (float)windVaneWebView2.getWidth(), (float)bannerExpandDialog.e.getHeight());
        com.mbridge.msdk.mbsignalcommon.mraid.a.a().b((WebView)bannerExpandDialog.e, f2, f3);
        com.mbridge.msdk.mbsignalcommon.mraid.a.a().c((WebView)bannerExpandDialog.e, (float)n3, (float)n4);
        com.mbridge.msdk.mbsignalcommon.mraid.a.a().a((WebView)bannerExpandDialog.e, (Map)hashMap2);
        com.mbridge.msdk.mbsignalcommon.mraid.a.a().a((WebView)bannerExpandDialog.e);
    }

    protected void onCreate(Bundle bundle) {
        TextView textView;
        WindVaneWebView windVaneWebView;
        CampaignEx campaignEx;
        FrameLayout frameLayout;
        super.onCreate(bundle);
        this.requestWindowFeature(1);
        this.setCanceledOnTouchOutside(false);
        this.setCancelable(true);
        this.d = frameLayout = new FrameLayout(this.getContext());
        frameLayout.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        this.e = windVaneWebView = new WindVaneWebView(this.getContext().getApplicationContext());
        windVaneWebView.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        this.d.addView((View)this.e);
        this.f = textView = new TextView(this.getContext());
        textView.setBackgroundColor(0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(96, 96);
        layoutParams.gravity = 8388661;
        layoutParams.setMargins(30, 30, 30, 30);
        this.f.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        TextView textView2 = this.f;
        int n2 = this.c ? 4 : 0;
        textView2.setVisibility(n2);
        this.f.setOnClickListener(new View.OnClickListener(){

            public final void onClick(View view) {
                BannerExpandDialog.this.dismiss();
            }
        });
        BitmapDrawable bitmapDrawable = b.d().a(this.g, 296);
        if (bitmapDrawable != null) {
            ImageView imageView = new ImageView(b.d().g());
            af.a(imageView, bitmapDrawable, this.d.getResources().getDisplayMetrics());
            this.d.addView((View)imageView, new ViewGroup.LayoutParams(-1, -1));
        }
        this.d.addView((View)this.f);
        this.setContentView((View)this.d);
        this.a();
        this.e.setWebViewListener((d)new com.mbridge.msdk.mbsignalcommon.b.b(){

            public final void a(WebView webView, String string2) {
                super.a(webView, string2);
                StringBuilder stringBuilder = new StringBuilder("javascript:");
                stringBuilder.append(com.mbridge.msdk.c.b.a.a().b());
                if (Build.VERSION.SDK_INT <= 19) {
                    MintegralNetworkBridge.webviewLoadUrl((WebView)webView, (String)stringBuilder.toString());
                } else {
                    webView.evaluateJavascript(stringBuilder.toString(), (ValueCallback)new ValueCallback<String>(){});
                }
                BannerExpandDialog.a(BannerExpandDialog.this);
            }

        });
        this.e.setObject((Object)this.j);
        MintegralNetworkBridge.webviewLoadUrl((WebView)this.e, (String)this.b);
        List<CampaignEx> list = this.h;
        if (list != null && list.size() > 0 && (campaignEx = (CampaignEx)this.h.get(0)) != null && campaignEx.getPrivacyButtonTemplateVisibility() != 0) {
            MBAdChoice mBAdChoice = new MBAdChoice(b.d().g());
            mBAdChoice.setCampaign((Campaign)campaignEx);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(af.b(b.d().g(), 12.0f), af.b(b.d().g(), 12.0f));
            layoutParams2.gravity = 85;
            layoutParams2.bottomMargin = layoutParams.topMargin;
            layoutParams2.rightMargin = layoutParams.rightMargin;
            mBAdChoice.setFeedbackDialogEventListener(new com.mbridge.msdk.foundation.c.a(){

                public final void a() {
                }

                public final void a(String string2) {
                    BannerExpandDialog.this.a();
                }

                public final void b() {
                    BannerExpandDialog.this.a();
                }
            });
            this.d.addView((View)mBAdChoice, (ViewGroup.LayoutParams)layoutParams2);
        }
        this.setOnDismissListener(new DialogInterface.OnDismissListener(){

            public final void onDismiss(DialogInterface dialogInterface) {
                if (BannerExpandDialog.this.i != null) {
                    BannerExpandDialog.this.i.a(false);
                }
                MintegralNetworkBridge.webviewLoadDataWithBaseURL((WebView)BannerExpandDialog.this.e, null, (String)"", (String)"text/html", (String)"utf-8", null);
                BannerExpandDialog.this.d.removeView((View)BannerExpandDialog.this.e);
                BannerExpandDialog.this.e.release();
                BannerExpandDialog.this.e = null;
                BannerExpandDialog.this.i = null;
            }
        });
    }

    public void setCampaignList(String string2, List<CampaignEx> list) {
        this.g = string2;
        this.h = list;
    }

}

