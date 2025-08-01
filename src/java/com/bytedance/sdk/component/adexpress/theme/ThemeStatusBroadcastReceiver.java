/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.BroadcastReceiver
 *  android.content.Context
 *  android.content.Intent
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.ref.WeakReference
 */
package com.bytedance.sdk.component.adexpress.theme;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bytedance.sdk.component.adexpress.theme.a;
import com.bytedance.sdk.component.utils.l;
import java.lang.ref.WeakReference;

public class ThemeStatusBroadcastReceiver
extends BroadcastReceiver {
    private WeakReference<a> a;

    public void a(a a2) {
        this.a = new WeakReference((Object)a2);
    }

    public void onReceive(Context context, Intent intent) {
        l.b("ThemeStatusBroadcastReceiver", "====ubject status update====");
        if (intent == null) {
            return;
        }
        int n2 = intent.getIntExtra("theme_status_change", 0);
        WeakReference<a> weakReference = this.a;
        if (weakReference != null) {
            if (weakReference.get() == null) {
                return;
            }
            ((a)this.a.get()).b(n2);
        }
    }
}

