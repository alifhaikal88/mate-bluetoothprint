/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.BroadcastReceiver
 *  android.content.Context
 *  android.content.Intent
 *  com.bytedance.sdk.openadsdk.core.theme.a
 *  com.safedk.android.utils.Logger
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.ref.WeakReference
 */
package com.bytedance.sdk.openadsdk.core.theme;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.theme.a;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

public class ThemeStatusBroadcastReceiver
extends BroadcastReceiver {
    private WeakReference<a> a;

    public void onReceive(Context context, Intent intent) {
        Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/theme/ThemeStatusBroadcastReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        this.safedk_ThemeStatusBroadcastReceiver_onReceive_1eb755fabc465d9a2097d64690323a6e(context, intent);
    }

    public void safedk_ThemeStatusBroadcastReceiver_onReceive_1eb755fabc465d9a2097d64690323a6e(Context context, Intent intent) {
        l.b("ThemeStatusBroadcastReceiver", "====Theme status updated====");
        if (intent == null) {
            return;
        }
        int n2 = intent.getIntExtra("theme_status_change", 0);
        WeakReference<a> weakReference = this.a;
        if (weakReference != null) {
            if (weakReference.get() == null) {
                return;
            }
            ((a)this.a.get()).a(n2);
        }
    }
}

