/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.BroadcastReceiver
 *  android.content.Context
 *  android.content.Intent
 *  android.content.IntentFilter
 *  android.media.AudioManager
 *  com.safedk.android.utils.Logger
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.ref.WeakReference
 */
package com.mbridge.msdk.mbsignalcommon.mraid;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

public final class d {
    public static double a = -1.0;
    private Context b;
    private AudioManager c;
    private boolean d = false;
    private b e;
    private a f;

    public d(Context context) {
        this.b = context;
        this.c = (AudioManager)context.getApplicationContext().getSystemService("audio");
    }

    public final double a() {
        double d2;
        AudioManager audioManager = this.c;
        int n2 = -1;
        int n3 = audioManager != null ? audioManager.getStreamMaxVolume(3) : -1;
        AudioManager audioManager2 = this.c;
        if (audioManager2 != null) {
            n2 = audioManager2.getStreamVolume(3);
        }
        double d3 = n2;
        Double.isNaN((double)d3);
        double d4 = d3 * 100.0;
        double d5 = n3;
        Double.isNaN((double)d5);
        a = d2 = d4 / d5;
        return d2;
    }

    public final void a(b b2) {
        this.e = b2;
    }

    public final b b() {
        return this.e;
    }

    public final void c() {
        if (this.b != null) {
            this.f = new a(this);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
            this.b.registerReceiver((BroadcastReceiver)this.f, intentFilter);
            this.d = true;
        }
    }

    public final void d() {
        Context context;
        if (this.d && (context = this.b) != null) {
            try {
                context.unregisterReceiver((BroadcastReceiver)this.f);
                this.e = null;
                this.d = false;
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    private static final class a
    extends BroadcastReceiver {
        private WeakReference<d> a;

        public a(d d2) {
            this.a = new WeakReference((Object)d2);
        }

        public final void onReceive(Context context, Intent intent) {
            Logger.d((String)"Mintegral|SafeDK: Execution> Lcom/mbridge/msdk/mbsignalcommon/mraid/d$a;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            this.safedk_d$a_onReceive_d66cde53d88929333e9081a191c3018c(context, intent);
        }

        public void safedk_d$a_onReceive_d66cde53d88929333e9081a191c3018c(Context context, Intent intent) {
            double d2;
            d d3;
            b b2;
            if ("android.media.VOLUME_CHANGED_ACTION".equals((Object)intent.getAction()) && intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) == 3 && (d3 = (d)this.a.get()) != null && (b2 = d3.b()) != null && (d2 = d3.a()) >= 0.0) {
                b2.a(d2);
            }
        }
    }

    public static interface b {
        public void a(double var1);
    }

}

