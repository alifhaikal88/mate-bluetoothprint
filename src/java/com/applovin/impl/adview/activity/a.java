/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.ComponentName
 *  android.content.ServiceConnection
 *  android.os.Bundle
 *  android.os.Handler
 *  android.os.IBinder
 *  android.os.Message
 *  android.os.Messenger
 *  android.os.RemoteException
 *  android.text.TextUtils
 *  com.applovin.adview.AppLovinFullscreenActivity
 *  com.applovin.impl.adview.activity.b.a
 *  com.applovin.impl.adview.activity.b.a$a
 *  com.applovin.impl.sdk.ad.b
 *  com.applovin.impl.sdk.ad.d
 *  com.applovin.impl.sdk.ad.e
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.s
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.JsonUtils
 *  com.applovin.impl.sdk.y
 *  com.applovin.sdk.AppLovinAd
 *  com.applovin.sdk.AppLovinAdClickListener
 *  com.applovin.sdk.AppLovinAdDisplayListener
 *  com.applovin.sdk.AppLovinAdLoadListener
 *  com.applovin.sdk.AppLovinAdVideoPlaybackListener
 *  java.lang.CharSequence
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.applovin.impl.adview.activity;

import android.app.Activity;
import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.adview.activity.FullscreenAdService;
import com.applovin.impl.adview.activity.b.a;
import com.applovin.impl.adview.q;
import com.applovin.impl.sdk.ad.d;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.e.s;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

public class a
implements ServiceConnection {
    private final o a;
    private final y b;
    private final WeakReference<AppLovinFullscreenActivity> c;
    private final AtomicBoolean d = new AtomicBoolean();
    private Messenger e;

    public a(AppLovinFullscreenActivity appLovinFullscreenActivity, o o2) {
        this.a = o2;
        this.b = o2.F();
        this.c = new WeakReference((Object)appLovinFullscreenActivity);
    }

    private void a() {
        AppLovinFullscreenActivity appLovinFullscreenActivity = (AppLovinFullscreenActivity)this.c.get();
        if (appLovinFullscreenActivity != null) {
            if (y.a()) {
                this.b.b("AppLovinFullscreenActivity", "Dismissing...");
            }
            appLovinFullscreenActivity.dismiss();
            return;
        }
        if (y.a()) {
            this.b.e("AppLovinFullscreenActivity", "Unable to dismiss parent Activity");
        }
    }

    private void a(com.applovin.impl.sdk.ad.b b2, String string2) {
        try {
            JSONObject jSONObject = new JSONObject(string2);
            String string3 = JsonUtils.getString((JSONObject)jSONObject, (String)"zone_id", (String)"");
            if (!TextUtils.isEmpty((CharSequence)string3)) {
                r r2 = this.a.G();
                s s2 = new s(jSONObject, d.a((String)string3), b2, new AppLovinAdLoadListener(){

                    public void adReceived(final AppLovinAd appLovinAd) {
                        final AppLovinFullscreenActivity appLovinFullscreenActivity = (AppLovinFullscreenActivity)a.this.c.get();
                        if (appLovinFullscreenActivity != null) {
                            a.this.b;
                            if (y.a()) {
                                a.this.b.b("AppLovinFullscreenActivity", "Presenting ad...");
                            }
                            final a a2 = new a();
                            com.applovin.impl.adview.activity.b.a.a((e)((e)appLovinAd), (AppLovinAdClickListener)a2, (AppLovinAdDisplayListener)a2, (AppLovinAdVideoPlaybackListener)a2, null, (o)a.this.a, (Activity)appLovinFullscreenActivity, (a.a)new a.a(){

                                public void a(com.applovin.impl.adview.activity.b.a a22) {
                                    appLovinFullscreenActivity.setPresenter(a22);
                                    a22.d();
                                }

                                public void a(String string2, Throwable throwable) {
                                    q.a((e)appLovinAd, a2, string2, throwable, appLovinFullscreenActivity);
                                }
                            });
                            return;
                        }
                        a.this.b;
                        if (y.a()) {
                            y y2 = a.this.b;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Unable to present ad, parent activity has been GC'd - ");
                            stringBuilder.append((Object)appLovinAd);
                            y2.e("AppLovinFullscreenActivity", stringBuilder.toString());
                        }
                    }

                    public void failedToReceiveAd(int n2) {
                        a.this.a();
                    }

                }, this.a);
                r2.a((com.applovin.impl.sdk.e.d)s2);
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("No zone identifier found in ad response: ");
            stringBuilder.append((Object)jSONObject);
            throw new IllegalStateException(stringBuilder.toString());
        }
        catch (JSONException jSONException) {
            if (y.a()) {
                y y2 = this.b;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to process ad: ");
                stringBuilder.append(string2);
                y2.b("AppLovinFullscreenActivity", stringBuilder.toString(), (Throwable)jSONException);
            }
            this.a();
            return;
        }
    }

    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (this.d.compareAndSet(false, true)) {
            if (y.a()) {
                y y2 = this.b;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Fullscreen ad service connected to ");
                stringBuilder.append((Object)componentName);
                y2.b("AppLovinFullscreenActivity", stringBuilder.toString());
            }
            this.e = new Messenger(iBinder);
            Message message = Message.obtain(null, (int)FullscreenAdService.b.a.a());
            message.replyTo = new Messenger((Handler)new b(this));
            try {
                if (y.a()) {
                    this.b.b("AppLovinFullscreenActivity", "Requesting ad from FullscreenAdService...");
                }
                this.e.send(message);
                return;
            }
            catch (RemoteException remoteException) {
                if (y.a()) {
                    this.b.b("AppLovinFullscreenActivity", "Failed to send ad request message to FullscreenAdService", (Throwable)remoteException);
                }
                this.a();
            }
        }
    }

    public void onServiceDisconnected(ComponentName componentName) {
        if (this.d.compareAndSet(true, false) && y.a()) {
            y y2 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("FullscreenAdService disconnected from ");
            stringBuilder.append((Object)componentName);
            y2.b("AppLovinFullscreenActivity", stringBuilder.toString());
        }
    }

    private class a
    implements AppLovinAdClickListener,
    AppLovinAdDisplayListener,
    AppLovinAdVideoPlaybackListener {
        private a() {
        }

        private void a(Bundle bundle, FullscreenAdService.b b2) {
            Message message = Message.obtain(null, (int)b2.a());
            if (bundle != null) {
                message.setData(bundle);
            }
            try {
                a.this.e.send(message);
                return;
            }
            catch (RemoteException remoteException) {
                a.this.b;
                if (y.a()) {
                    y y2 = a.this.b;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Failed to forward callback (");
                    stringBuilder.append(b2.a());
                    stringBuilder.append(")");
                    y2.b("AppLovinFullscreenActivity", stringBuilder.toString(), (Throwable)remoteException);
                }
                return;
            }
        }

        private void a(FullscreenAdService.b b2) {
            this.a(null, b2);
        }

        public void adClicked(AppLovinAd appLovinAd) {
            this.a(FullscreenAdService.b.c);
        }

        public void adDisplayed(AppLovinAd appLovinAd) {
            this.a(FullscreenAdService.b.b);
        }

        public void adHidden(AppLovinAd appLovinAd) {
            this.a(FullscreenAdService.b.f);
        }

        public void videoPlaybackBegan(AppLovinAd appLovinAd) {
            this.a(FullscreenAdService.b.d);
        }

        public void videoPlaybackEnded(AppLovinAd appLovinAd, double d2, boolean bl) {
            Bundle bundle = new Bundle();
            bundle.putDouble("percent_viewed", d2);
            bundle.putBoolean("fully_watched", bl);
            this.a(bundle, FullscreenAdService.b.e);
        }
    }

    private static class b
    extends Handler {
        private final WeakReference<a> a;

        private b(a a2) {
            this.a = new WeakReference((Object)a2);
        }

        public void handleMessage(Message message) {
            a a2;
            if (message.what == FullscreenAdService.b.a.a() && (a2 = (a)this.a.get()) != null) {
                String string2 = message.getData().getString("raw_full_ad_response");
                a2.a(com.applovin.impl.sdk.ad.b.a((int)message.getData().getInt("ad_source")), string2);
                return;
            }
            super.handleMessage(message);
        }
    }

}

