/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.AlertDialog
 *  android.app.AlertDialog$Builder
 *  android.content.Context
 *  android.content.DialogInterface
 *  android.content.DialogInterface$OnClickListener
 *  android.content.DialogInterface$OnDismissListener
 *  android.content.Intent
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.StrictMode
 *  android.os.StrictMode$ThreadPolicy
 *  android.text.TextUtils
 *  android.view.ViewGroup
 *  androidx.lifecycle.Lifecycle
 *  androidx.lifecycle.LifecycleObserver
 *  com.applovin.adview.AppLovinFullscreenActivity
 *  com.applovin.adview.AppLovinFullscreenThemedActivity
 *  com.applovin.adview.AppLovinInterstitialAdDialog
 *  com.applovin.impl.adview.activity.b.a
 *  com.applovin.impl.adview.activity.b.a$a
 *  com.applovin.impl.sdk.AppLovinAdServiceImpl
 *  com.applovin.impl.sdk.a
 *  com.applovin.impl.sdk.ad.AppLovinAdImpl
 *  com.applovin.impl.sdk.ad.e
 *  com.applovin.impl.sdk.ad.h
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.d.f
 *  com.applovin.impl.sdk.d.g
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.StringUtils
 *  com.applovin.impl.sdk.utils.b
 *  com.applovin.impl.sdk.utils.i
 *  com.applovin.impl.sdk.utils.o
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.impl.sdk.y
 *  com.applovin.sdk.AppLovinAd
 *  com.applovin.sdk.AppLovinAdClickListener
 *  com.applovin.sdk.AppLovinAdDisplayListener
 *  com.applovin.sdk.AppLovinAdLoadListener
 *  com.applovin.sdk.AppLovinAdSize
 *  com.applovin.sdk.AppLovinAdVideoPlaybackListener
 *  com.applovin.sdk.AppLovinSdk
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.safedk.android.analytics.brandsafety.BrandSafetyUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.IllegalArgumentException
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.Map
 */
package com.applovin.impl.adview;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.adview.AppLovinFullscreenAdViewObserver;
import com.applovin.adview.AppLovinFullscreenThemedActivity;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.impl.adview.activity.b.a;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.ad.h;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.d.f;
import com.applovin.impl.sdk.d.g;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.i;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class q
implements AppLovinInterstitialAdDialog {
    protected final o a;
    private final WeakReference<Context> b;
    private final Map<String, Object> c = Collections.synchronizedMap((Map)new HashMap());
    private volatile AppLovinAdLoadListener d;
    private volatile AppLovinAdDisplayListener e;
    private volatile AppLovinAdVideoPlaybackListener f;
    private volatile AppLovinAdClickListener g;
    private volatile e h;

    public q(AppLovinSdk appLovinSdk, Context context) {
        if (appLovinSdk != null) {
            if (context != null) {
                this.a = appLovinSdk.a();
                this.b = new WeakReference((Object)context);
                return;
            }
            throw new IllegalArgumentException("No context specified");
        }
        throw new IllegalArgumentException("No sdk specified");
    }

    private String a(AppLovinAd appLovinAd, AppLovinAd appLovinAd2, Context context) {
        if (context == null) {
            y.j((String)"InterstitialAdDialogWrapper", (String)"Failed to show interstitial: stale activity reference provided");
            return "Failed to show interstitial: stale activity reference provided";
        }
        if (appLovinAd == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to retrieve the loaded ad: ");
            stringBuilder.append((Object)appLovinAd2);
            y.j((String)"InterstitialAdDialogWrapper", (String)stringBuilder.toString());
            return "Unable to retrieve the loaded ad";
        }
        if (((AppLovinAdImpl)appLovinAd).hasShown() && ((Boolean)this.a.a(b.cr)).booleanValue()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Attempting to show ad again: ");
            stringBuilder.append((Object)appLovinAd);
            y.j((String)"InterstitialAdDialogWrapper", (String)stringBuilder.toString());
            return "Attempting to show ad again";
        }
        return null;
    }

    private void a(final int n2) {
        AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

            public void run() {
                if (q.this.d != null) {
                    q.this.d.failedToReceiveAd(n2);
                }
            }
        });
    }

    private void a(Context context) {
        Class class_ = (Boolean)this.a.a(b.dj) != false ? AppLovinFullscreenThemedActivity.class : AppLovinFullscreenActivity.class;
        Intent intent = new Intent(context, class_);
        intent.putExtra("com.applovin.interstitial.sdk_key", this.a.ax());
        AppLovinFullscreenActivity.parentInterstitialWrapper = this;
        if (this.a.E().b() == null && ((Boolean)this.a.a(b.de)).booleanValue()) {
            intent.addFlags(8388608);
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.allowThreadDiskReads();
        if (context instanceof Activity) {
            q.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
            ((Activity)context).overridePendingTransition(0, 0);
        } else {
            intent.addFlags(268435456);
            q.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }
        StrictMode.setThreadPolicy((StrictMode.ThreadPolicy)threadPolicy);
    }

    private void a(e e2, final Context context) {
        this.g();
        this.h = e2;
        final long l2 = Math.max((long)0L, (long)((Long)this.a.a(b.cJ)));
        this.a.F();
        if (y.a()) {
            y y2 = this.a.F();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Presenting ad with delay of ");
            stringBuilder.append(l2);
            y2.b("InterstitialAdDialogWrapper", stringBuilder.toString());
        }
        this.a(e2, context, new Runnable(){

            public void run() {
                new Handler(context.getMainLooper()).postDelayed(new Runnable(){

                    public void run() {
                        q.this.a.F();
                        if (y.a()) {
                            q.this.a.F().b("InterstitialAdDialogWrapper", "Presenting ad in a fullscreen activity");
                        }
                        q.this.a(context);
                    }
                }, l2);
            }

        });
    }

    private void a(e e2, Context context, final Runnable runnable) {
        if (TextUtils.isEmpty((CharSequence)e2.Q()) && e2.am() && !i.a((Context)context) && context instanceof Activity) {
            AlertDialog alertDialog = new AlertDialog.Builder(context).setTitle((CharSequence)e2.an()).setMessage((CharSequence)e2.ao()).setPositiveButton((CharSequence)e2.ap(), null).create();
            alertDialog.setOnDismissListener(new DialogInterface.OnDismissListener(){

                public void onDismiss(DialogInterface dialogInterface) {
                    runnable.run();
                }
            });
            alertDialog.show();
            return;
        }
        runnable.run();
    }

    private void a(e e2, final ViewGroup viewGroup, final AppLovinFullscreenAdViewObserver appLovinFullscreenAdViewObserver, final Context context) {
        this.g();
        this.h = e2;
        final long l2 = Math.max((long)0L, (long)((Long)this.a.a(b.cJ)));
        this.a.F();
        if (y.a()) {
            y y2 = this.a.F();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Presenting ad with delay of ");
            stringBuilder.append(l2);
            y2.b("InterstitialAdDialogWrapper", stringBuilder.toString());
        }
        Runnable runnable = new Runnable(){

            public void run() {
                new Handler(context.getMainLooper()).postDelayed(new Runnable(){

                    public void run() {
                        q.this.a.F();
                        if (y.a()) {
                            y y2 = q.this.a.F();
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Presenting ad in a containerView(");
                            stringBuilder.append((Object)viewGroup);
                            stringBuilder.append(")");
                            y2.b("InterstitialAdDialogWrapper", stringBuilder.toString());
                        }
                        viewGroup.setBackgroundColor(-16777216);
                        a.a((e)q.this.h, (AppLovinAdClickListener)q.this.g, (AppLovinAdDisplayListener)q.this.e, (AppLovinAdVideoPlaybackListener)q.this.f, (Map)q.this.c, (o)q.this.a, (Activity)((Activity)context), (a.a)new a.a(){

                            public void a(a a2) {
                                if (com.applovin.impl.sdk.utils.b.a((Activity)((Activity)context))) {
                                    y.j((String)"InterstitialAdDialogWrapper", (String)"Failed to show interstitial: attempting to show ad when parent activity is finishing");
                                    q.a(q.this.h, q.this.e, "Failed to show interstitial: attempting to show ad when parent activity is finishing", null, null);
                                    return;
                                }
                                appLovinFullscreenAdViewObserver.setPresenter(a2);
                                try {
                                    a2.a(viewGroup);
                                    return;
                                }
                                catch (Throwable throwable) {
                                    StringBuilder stringBuilder = new StringBuilder();
                                    stringBuilder.append("Failed to show interstitial: presenter threw exception ");
                                    stringBuilder.append((Object)throwable);
                                    String string2 = stringBuilder.toString();
                                    y.j((String)"InterstitialAdDialogWrapper", (String)string2);
                                    q.a(q.this.h, q.this.e, string2, null, null);
                                    return;
                                }
                            }

                            public void a(String string2, Throwable throwable) {
                                q.a(q.this.h, q.this.e, string2, throwable, null);
                            }
                        });
                    }

                }, l2);
            }

        };
        this.a(e2, context, runnable);
    }

    public static void a(e e2, AppLovinAdDisplayListener appLovinAdDisplayListener, String string2, Throwable throwable, AppLovinFullscreenActivity appLovinFullscreenActivity) {
        y.c((String)"InterstitialAdDialogWrapper", (String)string2, (Throwable)throwable);
        if (appLovinAdDisplayListener instanceof h) {
            com.applovin.impl.sdk.utils.o.a((AppLovinAdDisplayListener)appLovinAdDisplayListener, (String)string2);
        } else {
            com.applovin.impl.sdk.utils.o.b((AppLovinAdDisplayListener)appLovinAdDisplayListener, (AppLovinAd)e2);
        }
        if (appLovinFullscreenActivity != null) {
            appLovinFullscreenActivity.dismiss();
        }
    }

    private void a(final AppLovinAd appLovinAd) {
        AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

            public void run() {
                if (q.this.d != null) {
                    q.this.d.adReceived(appLovinAd);
                }
            }
        });
    }

    private void a(AppLovinAd appLovinAd, String string2) {
        if (this.e != null) {
            if (this.e instanceof h) {
                ((h)this.e).onAdDisplayFailed(string2);
                return;
            }
            this.e.adHidden(appLovinAd);
        }
    }

    private void a(AppLovinAdLoadListener appLovinAdLoadListener) {
        this.a.v().loadNextAd(AppLovinAdSize.INTERSTITIAL, appLovinAdLoadListener);
    }

    private void g() {
        if (this.a.E().b() == null) {
            this.a.J().a(f.o);
        }
    }

    private Context h() {
        return (Context)this.b.get();
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context context, Intent intent) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick((Intent)intent, (String)"com.applovin");
        context.startActivity(intent);
    }

    public void a() {
        this.g = null;
        this.d = null;
        this.f = null;
        this.e = null;
    }

    public Map<String, Object> b() {
        return this.c;
    }

    public AppLovinAdDisplayListener c() {
        return this.e;
    }

    public AppLovinAdVideoPlaybackListener d() {
        return this.f;
    }

    public AppLovinAdClickListener e() {
        return this.g;
    }

    public e f() {
        return this.h;
    }

    public void setAdClickListener(AppLovinAdClickListener appLovinAdClickListener) {
        this.g = appLovinAdClickListener;
    }

    public void setAdDisplayListener(AppLovinAdDisplayListener appLovinAdDisplayListener) {
        this.e = appLovinAdDisplayListener;
    }

    public void setAdLoadListener(AppLovinAdLoadListener appLovinAdLoadListener) {
        this.d = appLovinAdLoadListener;
    }

    public void setAdVideoPlaybackListener(AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        this.f = appLovinAdVideoPlaybackListener;
    }

    public void setExtraInfo(String string2, Object object) {
        if (string2 != null) {
            this.c.put((Object)string2, object);
            return;
        }
        throw new IllegalArgumentException("No key specified");
    }

    public void show() {
        this.a(new AppLovinAdLoadListener(){

            public void adReceived(AppLovinAd appLovinAd) {
                q.this.a(appLovinAd);
                q.this.showAndRender(appLovinAd);
            }

            public void failedToReceiveAd(int n2) {
                q.this.a(n2);
            }
        });
    }

    public void showAndRender(AppLovinAd appLovinAd) {
        Context context;
        AppLovinAd appLovinAd2 = w.a((AppLovinAd)appLovinAd, (o)this.a);
        String string2 = this.a(appLovinAd2, appLovinAd, context = this.h());
        if (StringUtils.isValidString((String)string2)) {
            this.a(appLovinAd, string2);
            return;
        }
        this.a((e)appLovinAd2, context);
    }

    public void showAndRender(AppLovinAd appLovinAd, ViewGroup viewGroup, Lifecycle lifecycle) {
        if (viewGroup != null && lifecycle != null) {
            Context context;
            AppLovinAd appLovinAd2 = w.a((AppLovinAd)appLovinAd, (o)this.a);
            String string2 = this.a(appLovinAd2, appLovinAd, context = this.h());
            if (StringUtils.isValidString((String)string2)) {
                this.a(appLovinAd, string2);
                return;
            }
            AppLovinFullscreenAdViewObserver appLovinFullscreenAdViewObserver = new AppLovinFullscreenAdViewObserver(lifecycle, this, this.a);
            lifecycle.addObserver((LifecycleObserver)appLovinFullscreenAdViewObserver);
            this.a((e)appLovinAd2, viewGroup, appLovinFullscreenAdViewObserver, context);
            return;
        }
        y.j((String)"InterstitialAdDialogWrapper", (String)"Failed to show interstitial: attempting to show ad with null container view or lifecycle object");
        this.a(appLovinAd, "Failed to show interstitial: attempting to show ad with null container view or lifecycle object");
    }

    public String toString() {
        return "AppLovinInterstitialAdDialog{}";
    }

}

