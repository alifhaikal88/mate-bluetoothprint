/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.BroadcastReceiver
 *  android.content.Context
 *  android.content.Intent
 *  android.content.IntentFilter
 *  android.util.Log
 *  com.ironsource.sdk.service.Connectivity.BroadcastReceiverStrategy
 *  java.lang.Exception
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  org.json.JSONObject
 */
package com.ironsource.sdk.service.Connectivity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.ironsource.sdk.service.Connectivity.BroadcastReceiverStrategy;
import com.ironsource.sdk.service.Connectivity.c;
import com.ironsource.sdk.service.Connectivity.d;
import org.json.JSONObject;

public final class a
implements c {
    final d a;
    private BroadcastReceiver b = new BroadcastReceiver(this){
        private /* synthetic */ a a;
        {
            this.a = a2;
        }

        public void onReceive(Context context, Intent intent) {
            com.safedk.android.utils.Logger.d((String)"IronSource|SafeDK: Execution> Lcom/ironsource/sdk/service/Connectivity/BroadcastReceiverStrategy$1;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            this.safedk_BroadcastReceiverStrategy$1_onReceive_6138480ef8b5a6c3c757f98451ee55dd(context, intent);
        }

        public void safedk_BroadcastReceiverStrategy$1_onReceive_6138480ef8b5a6c3c757f98451ee55dd(Context context, Intent intent) {
            String string = com.ironsource.d.a.a(context);
            if (string.equals((Object)"none")) {
                this.a.a.a();
                return;
            }
            d d2 = this.a.a;
            new JSONObject();
            d2.a(string);
        }
    };

    public a(d d2) {
        this.a = d2;
    }

    @Override
    public final void a() {
        this.b = null;
    }

    @Override
    public final void a(Context context) {
        try {
            context.registerReceiver(this.b, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    @Override
    public final void b(Context context) {
        try {
            context.unregisterReceiver(this.b);
            return;
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder("unregisterConnectionReceiver - ");
            stringBuilder.append((Object)exception);
            Log.e((String)"ContentValues", (String)stringBuilder.toString());
        }
        catch (IllegalArgumentException illegalArgumentException) {}
    }

    @Override
    public final JSONObject c(Context context) {
        return new JSONObject();
    }
}

