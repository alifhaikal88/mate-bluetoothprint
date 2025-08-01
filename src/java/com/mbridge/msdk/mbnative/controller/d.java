/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.view.View
 *  android.view.Window
 *  androidx.core.view.ViewCompat
 *  java.lang.Object
 *  java.lang.Throwable
 */
package com.mbridge.msdk.mbnative.controller;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.core.view.ViewCompat;

public final class d {
    public static View a(Context context, View view) {
        View view2 = context == null ? null : (!(context instanceof Activity) ? null : ((Activity)context).getWindow().getDecorView().findViewById(16908290));
        View view3 = d.a(view);
        if (view2 != null) {
            return view2;
        }
        return view3;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private static View a(View var0) {
        if (var0 == null) {
            return null;
        }
        try {
            ViewCompat.isAttachedToWindow((View)var0);
            ** GOTO lbl-1000
        }
        catch (Throwable v0) {
            try lbl-1000: // 2 sources:
            {
                var2_1 = var0.getRootView();
                if (var2_1 == null) {
                    return null;
                }
                var3_2 = var2_1.findViewById(16908290);
                if (var3_2 == null) return var2_1;
                return var3_2;
            }
            catch (Throwable v1) {
                return null;
            }
        }
    }
}

