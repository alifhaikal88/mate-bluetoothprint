/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  java.lang.Object
 */
package com.applovin.impl.sdk.utils;

import android.content.Context;
import android.content.res.Resources;
import com.applovin.impl.sdk.utils.h;

public class g {
    public static int a(int n2, Context context) {
        if (h.e()) {
            return context.getColor(n2);
        }
        return context.getResources().getColor(n2);
    }
}

