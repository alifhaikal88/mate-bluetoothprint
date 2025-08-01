/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.util.DisplayMetrics
 *  android.util.TypedValue
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.ironsource.mediationsdk;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;

public class AdapterUtils {
    public static final int MIN_TABLET_DP_SIZE = 600;

    public static int dpToPixels(Context context, int n2) {
        if (context == null) {
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, "AdapterUtils dpToPixels - context is null, returning dpSize", 3);
            return n2;
        }
        return (int)TypedValue.applyDimension((int)1, (float)n2, (DisplayMetrics)context.getResources().getDisplayMetrics());
    }

    public static String getScreenSizeParams(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        float f2 = (float)displayMetrics.heightPixels / displayMetrics.density;
        float f3 = Math.min((float)((float)displayMetrics.widthPixels / displayMetrics.density), (float)f2);
        float f4 = displayMetrics.xdpi;
        float f5 = displayMetrics.ydpi;
        float f6 = (float)displayMetrics.widthPixels / f4;
        float f7 = (float)displayMetrics.heightPixels / f5;
        double d2 = Math.sqrt((double)(f6 * f6 + f7 * f7));
        int n2 = context.getResources().getConfiguration().smallestScreenWidthDp;
        StringBuilder stringBuilder = new StringBuilder("smallestWidth = ");
        stringBuilder.append(f3);
        stringBuilder.append(" diagonalInches = ");
        stringBuilder.append(d2);
        stringBuilder.append(" smallScreenDpApi =  ");
        stringBuilder.append(n2);
        return stringBuilder.toString();
    }

    public static boolean isLargeScreen(Context context) {
        if (context == null) {
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, "AdapterUtils isLargeScreen - context is null", 3);
            return false;
        }
        return context.getResources().getConfiguration().smallestScreenWidthDp >= 600;
    }
}

