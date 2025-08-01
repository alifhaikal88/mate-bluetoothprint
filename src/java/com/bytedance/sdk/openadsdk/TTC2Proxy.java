/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.bytedance.sdk.openadsdk.component.g
 *  java.lang.Object
 */
package com.bytedance.sdk.openadsdk;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.common.b;
import com.bytedance.sdk.openadsdk.component.g;
import com.bytedance.sdk.openadsdk.component.g.a;

public class TTC2Proxy {
    private TTC2Proxy() {
    }

    public static void a(Context context) {
        a.a(context);
    }

    public static void load(Context context, AdSlot adSlot, PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener, int n2) {
        adSlot.setDurationSlotType(3);
        g.a((Context)context).a(adSlot, (b)pAGAppOpenAdLoadListener, n2);
    }
}

