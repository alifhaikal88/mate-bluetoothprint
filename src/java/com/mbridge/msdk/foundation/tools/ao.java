/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewParent
 *  java.lang.Object
 */
package com.mbridge.msdk.foundation.tools;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

public final class ao {
    public static void a(View view) {
        ViewParent viewParent;
        if (view != null && (viewParent = view.getParent()) instanceof ViewGroup) {
            ((ViewGroup)viewParent).removeView(view);
        }
    }
}

