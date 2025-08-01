/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Service
 *  android.content.Intent
 *  android.os.Bundle
 *  android.os.Handler
 *  android.os.IBinder
 *  android.os.Message
 *  android.os.Messenger
 *  android.os.RemoteException
 *  com.applovin.adview.AppLovinFullscreenActivity
 *  com.applovin.impl.sdk.ad.b
 *  com.applovin.impl.sdk.ad.e
 *  com.applovin.impl.sdk.utils.o
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.impl.sdk.y
 *  com.applovin.sdk.AppLovinAd
 *  com.applovin.sdk.AppLovinAdClickListener
 *  com.applovin.sdk.AppLovinAdDisplayListener
 *  com.applovin.sdk.AppLovinAdVideoPlaybackListener
 *  com.safedk.android.utils.Logger
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.applovin.impl.adview.activity;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.adview.q;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.utils.o;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.safedk.android.utils.Logger;

public class FullscreenAdService
extends Service {
    public static final String DATA_KEY_AD_SOURCE = "ad_source";
    public static final String DATA_KEY_RAW_FULL_AD_RESPONSE = "raw_full_ad_response";
    private static final String TAG = "FullscreenAdService";

    public IBinder onBind(Intent intent) {
        Logger.d((String)"AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/activity/FullscreenAdService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        return this.safedk_FullscreenAdService_onBind_7be5bec184d841a0d898fc59c211095c(intent);
    }

    public IBinder safedk_FullscreenAdService_onBind_7be5bec184d841a0d898fc59c211095c(Intent intent) {
        return new Messenger((Handler)new a()).getBinder();
    }

    private static class a
    extends Handler {
        private a() {
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public void handleMessage(Message message) {
            try {
                q q2 = AppLovinFullscreenActivity.parentInterstitialWrapper;
                if (q2 == null) {
                    if (!w.b((int)1)) {
                        super.handleMessage(message);
                        return;
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("parentWrapper is null for ");
                    stringBuilder.append(message.what);
                    throw new RuntimeException(stringBuilder.toString());
                }
                e e2 = q2.f();
                if (message.what == b.a.a()) {
                    Bundle bundle = new Bundle();
                    bundle.putString(FullscreenAdService.DATA_KEY_RAW_FULL_AD_RESPONSE, e2.getRawFullResponse());
                    bundle.putInt(FullscreenAdService.DATA_KEY_AD_SOURCE, e2.getSource().a());
                    Message message2 = Message.obtain(null, (int)b.a.a());
                    message2.setData(bundle);
                    try {
                        message.replyTo.send(message2);
                        return;
                    }
                    catch (RemoteException remoteException) {
                        y.c((String)FullscreenAdService.TAG, (String)"Failed to respond to Fullscreen Activity in another process with ad", (Throwable)remoteException);
                        return;
                    }
                }
                if (message.what == b.b.a()) {
                    o.a((AppLovinAdDisplayListener)q2.c(), (AppLovinAd)e2);
                    return;
                }
                if (message.what == b.c.a()) {
                    o.a((AppLovinAdClickListener)q2.e(), (AppLovinAd)e2);
                    return;
                }
                if (message.what == b.d.a()) {
                    o.a((AppLovinAdVideoPlaybackListener)q2.d(), (AppLovinAd)e2);
                    return;
                }
                if (message.what == b.e.a()) {
                    Bundle bundle = message.getData();
                    double d2 = bundle.getDouble("percent_viewed");
                    boolean bl = bundle.getBoolean("fully_watched");
                    o.a((AppLovinAdVideoPlaybackListener)q2.d(), (AppLovinAd)e2, (double)d2, (boolean)bl);
                    return;
                }
                if (message.what == b.f.a()) {
                    o.b((AppLovinAdDisplayListener)q2.c(), (AppLovinAd)e2);
                    return;
                }
                super.handleMessage(message);
                return;
            }
            catch (Throwable throwable) {}
        }
    }

    public static final class b
    extends Enum<b> {
        public static final /* enum */ b a;
        public static final /* enum */ b b;
        public static final /* enum */ b c;
        public static final /* enum */ b d;
        public static final /* enum */ b e;
        public static final /* enum */ b f;
        private static final /* synthetic */ b[] h;
        private final int g;

        static {
            b b2;
            b b3;
            b b4;
            b b5;
            b b6;
            b b7;
            a = b3 = new b(0);
            b = b5 = new b(1);
            c = b4 = new b(2);
            d = b7 = new b(3);
            e = b6 = new b(4);
            f = b2 = new b(5);
            h = new b[]{b3, b5, b4, b7, b6, b2};
        }

        private b(int n3) {
            this.g = n3;
        }

        public static b valueOf(String string2) {
            return (b)Enum.valueOf(b.class, (String)string2);
        }

        public static b[] values() {
            return (b[])h.clone();
        }

        public int a() {
            return this.g;
        }
    }

}

