/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.webkit.WebView
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.m
 *  com.applovin.impl.sdk.m$a
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.a
 *  com.applovin.impl.sdk.utils.i
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.sdk.AppLovinPrivacySettings
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.applovin.sdk.AppLovinUserService
 *  com.applovin.sdk.AppLovinUserService$OnConsentDialogDismissListener
 *  com.applovin.sdk.AppLovinWebViewActivity
 *  com.applovin.sdk.AppLovinWebViewActivity$EventListener
 *  com.safedk.android.analytics.brandsafety.BrandSafetyUtils
 *  com.safedk.android.internal.partials.AppLovinNetworkBridge
 *  com.safedk.android.utils.Logger
 *  java.io.Serializable
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.ref.WeakReference
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.impl.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.webkit.WebView;
import com.applovin.impl.sdk.a;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.m;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.i;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinPrivacySettings;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinUserService;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

public class n
implements m.a,
AppLovinWebViewActivity.EventListener {
    private static final AtomicBoolean a = new AtomicBoolean();
    private static WeakReference<AppLovinWebViewActivity> b;
    private final o c;
    private final y d;
    private AppLovinUserService.OnConsentDialogDismissListener e;
    private m f;
    private WeakReference<Activity> g = new WeakReference(null);
    private com.applovin.impl.sdk.utils.a h;
    private AtomicBoolean i = new AtomicBoolean();

    n(o o2) {
        this.c = o2;
        this.d = o2.F();
        if (o2.B() != null) {
            this.g = new WeakReference((Object)o2.B());
        }
        o.a((Context)o.au()).a(new com.applovin.impl.sdk.utils.a(){

            public void onActivityStarted(Activity activity) {
                n.this.g = new WeakReference((Object)activity);
            }
        });
        this.f = new m(this, o2);
    }

    private void a(boolean bl, long l2) {
        this.g();
        if (bl) {
            this.a(l2);
        }
    }

    private boolean a(o o2) {
        if (this.d()) {
            y.j("AppLovinSdk", "Consent dialog already showing");
            return false;
        }
        if (!i.a((Context)o.au())) {
            y.j("AppLovinSdk", "No internet available, skip showing of consent dialog");
            return false;
        }
        if (!((Boolean)o2.a(b.aH)).booleanValue()) {
            if (y.a()) {
                this.d.e("ConsentDialogManager", "Blocked publisher from showing consent dialog");
            }
            return false;
        }
        if (!StringUtils.isValidString((String)o2.a(b.aI))) {
            if (y.a()) {
                this.d.e("ConsentDialogManager", "AdServer returned empty consent dialog URL");
            }
            return false;
        }
        return true;
    }

    private void g() {
        this.c.E().b(this.h);
        if (this.d()) {
            AppLovinWebViewActivity appLovinWebViewActivity = (AppLovinWebViewActivity)b.get();
            b = null;
            if (appLovinWebViewActivity != null) {
                appLovinWebViewActivity.finish();
                AppLovinUserService.OnConsentDialogDismissListener onConsentDialogDismissListener = this.e;
                if (onConsentDialogDismissListener != null) {
                    onConsentDialogDismissListener.onDismiss();
                    this.e = null;
                }
            }
        }
    }

    public void a() {
        final Activity activity = (Activity)this.g.get();
        if (activity != null) {
            long l2 = (Long)this.c.a(b.aK);
            AppLovinSdkUtils.runOnUiThreadDelayed((Runnable)new Runnable(){

                public void run() {
                    n.this.a(activity, null);
                }
            }, (long)l2);
        }
    }

    public void a(final long l2) {
        AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

            public void run() {
                n.this.d;
                if (y.a()) {
                    n.this.d.b("ConsentDialogManager", "Scheduling repeating consent alert");
                }
                n.this.f.a(l2, n.this.c, (m.a)n.this);
            }
        });
    }

    public void a(final Activity activity, final AppLovinUserService.OnConsentDialogDismissListener onConsentDialogDismissListener) {
        activity.runOnUiThread(new Runnable(){

            public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity activity2, Intent intent) {
                Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
                if (intent == null) {
                    return;
                }
                BrandSafetyUtils.detectAdClick((Intent)intent, (String)"com.applovin");
                activity2.startActivity(intent);
            }

            public void run() {
                n n2 = n.this;
                if (n2.a(n2.c) && !a.getAndSet(true)) {
                    n.this.g = new WeakReference((Object)activity);
                    n.this.e = onConsentDialogDismissListener;
                    n.this.h = new com.applovin.impl.sdk.utils.a(){

                        public void onActivityStarted(Activity activity) {
                            if (activity instanceof AppLovinWebViewActivity) {
                                if (!n.this.d() || b.get() != activity) {
                                    AppLovinWebViewActivity appLovinWebViewActivity = (AppLovinWebViewActivity)activity;
                                    b = new WeakReference((Object)appLovinWebViewActivity);
                                    appLovinWebViewActivity.loadUrl((String)n.this.c.a(b.aI), (AppLovinWebViewActivity.EventListener)n.this);
                                }
                                a.set(false);
                            }
                        }
                    };
                    n.this.c.E().a(n.this.h);
                    Intent intent = new Intent((Context)activity, AppLovinWebViewActivity.class);
                    intent.putExtra("sdk_key", n.this.c.ax());
                    intent.putExtra("immersive_mode_on", (Serializable)n.this.c.a(b.aJ));
                    3.safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, intent);
                    return;
                }
                AppLovinUserService.OnConsentDialogDismissListener onConsentDialogDismissListener2 = onConsentDialogDismissListener;
                if (onConsentDialogDismissListener2 != null) {
                    onConsentDialogDismissListener2.onDismiss();
                }
            }

        });
    }

    public void b() {
    }

    public void c() {
        if (this.i.getAndSet(true)) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable((String)this.c.a(b.aI)){
            final /* synthetic */ String a;
            {
                this.a = string;
            }

            public void run() {
                n.this.c;
                WebView webView = w.a((Context)o.au(), (String)"preloading consent dialog", (boolean)true);
                if (webView == null) {
                    return;
                }
                AppLovinNetworkBridge.webviewLoadUrl((WebView)webView, (String)this.a);
            }
        });
    }

    boolean d() {
        WeakReference<AppLovinWebViewActivity> weakReference = b;
        return weakReference != null && weakReference.get() != null;
    }

    public void onReceivedEvent(String string) {
        if ("accepted".equalsIgnoreCase(string)) {
            AppLovinPrivacySettings.setHasUserConsent((boolean)true, (Context)o.au());
            this.g();
            return;
        }
        if ("rejected".equalsIgnoreCase(string)) {
            AppLovinPrivacySettings.setHasUserConsent((boolean)false, (Context)o.au());
            this.a((Boolean)this.c.a(b.aL), (Long)this.c.a(b.aQ));
            return;
        }
        if ("closed".equalsIgnoreCase(string)) {
            this.a((Boolean)this.c.a(b.aM), (Long)this.c.a(b.aR));
            return;
        }
        if ("dismissed_via_back_button".equalsIgnoreCase(string)) {
            this.a((Boolean)this.c.a(b.aN), (Long)this.c.a(b.aS));
        }
    }

}

