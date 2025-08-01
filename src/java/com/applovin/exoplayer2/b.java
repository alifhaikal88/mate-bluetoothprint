/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.BroadcastReceiver
 *  android.content.Context
 *  android.content.Intent
 *  android.content.IntentFilter
 *  android.os.Handler
 *  com.safedk.android.utils.Logger
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.applovin.exoplayer2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import com.safedk.android.utils.Logger;

final class b {
    private final Context a;
    private final a b;
    private boolean c;

    public b(Context context, Handler handler, b b2) {
        this.a = context.getApplicationContext();
        this.b = new a(handler, b2);
    }

    public void a(boolean bl) {
        if (bl && !this.c) {
            this.a.registerReceiver((BroadcastReceiver)this.b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            this.c = true;
            return;
        }
        if (!bl && this.c) {
            this.a.unregisterReceiver((BroadcastReceiver)this.b);
            this.c = false;
        }
    }

    private final class a
    extends BroadcastReceiver
    implements Runnable {
        private final b b;
        private final Handler c;

        public a(Handler handler, b b3) {
            this.c = handler;
            this.b = b3;
        }

        public void onReceive(Context context, Intent intent) {
            Logger.d((String)"AppLovin|SafeDK: Execution> Lcom/applovin/exoplayer2/b$a;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            this.safedk_b$a_onReceive_176058427dc00243db95b136878085e7(context, intent);
        }

        public void run() {
            if (b.this.c) {
                this.b.a();
            }
        }

        public void safedk_b$a_onReceive_176058427dc00243db95b136878085e7(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals((Object)intent.getAction())) {
                this.c.post((Runnable)this);
            }
        }
    }

    public static interface b {
        public void a();
    }

}

