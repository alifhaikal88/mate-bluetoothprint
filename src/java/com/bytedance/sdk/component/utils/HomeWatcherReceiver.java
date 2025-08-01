/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.BroadcastReceiver
 *  android.content.Context
 *  android.content.Intent
 *  android.util.Log
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.bytedance.sdk.component.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

public class HomeWatcherReceiver
extends BroadcastReceiver {
    private a a;

    public void a(a a2) {
        this.a = a2;
    }

    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        String string = intent.getAction();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onReceive: action: ");
        stringBuilder.append(string);
        Log.i((String)"HomeReceiver", (String)stringBuilder.toString());
        if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals((Object)string)) {
            String string2 = intent.getStringExtra("reason");
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("reason: ");
            stringBuilder2.append(string2);
            Log.i((String)"HomeReceiver", (String)stringBuilder2.toString());
            if ("homekey".equals((Object)string2)) {
                Log.i((String)"HomeReceiver", (String)"homekey");
                a a2 = this.a;
                if (a2 != null) {
                    a2.a();
                    return;
                }
            } else if ("recentapps".equals((Object)string2)) {
                Log.i((String)"HomeReceiver", (String)"long press home key or activity switch");
                a a3 = this.a;
                if (a3 != null) {
                    a3.b();
                    return;
                }
            } else if ("assist".equals((Object)string2)) {
                Log.i((String)"HomeReceiver", (String)"assist");
            }
        }
    }

    public static interface a {
        public void a();

        public void b();
    }

}

