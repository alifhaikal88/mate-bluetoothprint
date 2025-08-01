/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.BroadcastReceiver
 *  android.content.Intent
 *  android.content.IntentFilter
 *  android.os.SystemClock
 *  android.util.Log
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.bytedance.sdk.openadsdk.utils;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import android.util.Log;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.o;

public class e {
    static int a = -1;
    static float b;
    private static long c;

    public static a a() {
        if (c == 0L || SystemClock.elapsedRealtime() - c > 60000L) {
            Intent intent = o.a().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("obtainCurrentState: registerReceiver result is ");
            stringBuilder.append((Object)intent);
            Log.d((String)"BatteryDataWatcher", (String)stringBuilder.toString());
            if (intent != null) {
                e.a(intent);
                c = SystemClock.elapsedRealtime();
            }
        }
        a a2 = new a(a, b);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("obtainCurrentState: ");
        stringBuilder.append(a2.a);
        stringBuilder.append(", ");
        stringBuilder.append(a2.b);
        l.b("BatteryDataWatcher", stringBuilder.toString());
        return a2;
    }

    private static void a(Intent intent) {
        a = intent.getIntExtra("status", -1) == 2 ? 1 : 0;
        int n2 = intent.getIntExtra("level", -1);
        int n3 = intent.getIntExtra("scale", -1);
        b = (float)(n2 * 100) / (float)n3;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("updateFromIntent: status=");
        stringBuilder.append(a);
        stringBuilder.append(", level=");
        stringBuilder.append(b);
        l.b("BatteryDataWatcher", stringBuilder.toString());
    }

    public static class a {
        public final int a;
        public final float b;

        public a(int n2, float f2) {
            this.a = n2;
            this.b = f2;
        }
    }

}

