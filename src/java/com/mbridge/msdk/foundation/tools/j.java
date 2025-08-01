/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  com.mbridge.msdk.foundation.tools.aa
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.content.res.Resources;
import com.mbridge.msdk.foundation.tools.aa;

public class j {
    private static String a = "DomainSameTool";

    public static boolean a(Context context) {
        if (context == null) {
            return false;
        }
        try {
            Resources resources = context.getResources();
            int n2 = resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", "android"));
            boolean bl = false;
            if (n2 > 0) {
                bl = true;
            }
            return bl;
        }
        catch (Throwable throwable) {
            aa.b((String)a, (String)throwable.getMessage(), (Throwable)throwable);
            return false;
        }
    }
}

