/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.util.Pair
 *  android.view.View
 *  android.view.Window
 *  java.lang.Float
 *  java.lang.Math
 *  java.lang.Object
 */
package com.bytedance.sdk.openadsdk.core.nativeexpress.a;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.view.Window;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.utils.ad;

public class a {
    public static float a(Context context) {
        return ad.c(context, ad.i(context));
    }

    public static Pair<Float, Float> a(Window window, int n2) {
        float[] arrf = new float[2];
        View view = window.getDecorView();
        arrf[0] = view.getWidth() - 2 * view.getPaddingLeft();
        arrf[1] = view.getHeight() - 2 * view.getPaddingTop();
        arrf[0] = ad.c(window.getContext(), arrf[0]);
        arrf[1] = ad.c(window.getContext(), arrf[1]);
        if (arrf[0] < 10.0f || arrf[1] < 10.0f) {
            l.b("DynamicViewUtils", "get root view size error, so run backup");
            int n3 = ad.c(window.getContext(), ad.a());
            arrf = a.a(window.getContext(), n3, n2);
        }
        float f2 = Math.max((float)arrf[0], (float)arrf[1]);
        float f3 = Math.min((float)arrf[0], (float)arrf[1]);
        if (n2 == 1) {
            arrf[0] = f3;
            arrf[1] = f2;
        } else {
            arrf[0] = f2;
            arrf[1] = f3;
        }
        return new Pair((Object)Float.valueOf((float)arrf[0]), (Object)Float.valueOf((float)arrf[1]));
    }

    private static float[] a(Context context, int n2, int n3) {
        float f2;
        boolean bl;
        float f3;
        boolean bl2 = n3 == 1;
        if (bl2 != (bl = (f3 = a.a(context)) > (f2 = a.b(context)))) {
            float f4 = f3 + f2;
            f2 = f4 - f2;
            f3 = f4 - f2;
        }
        if (n3 == 1) {
            f3 -= (float)n2;
        } else {
            f2 -= (float)n2;
        }
        return new float[]{f2, f3};
    }

    public static float b(Context context) {
        return ad.c(context, ad.j(context));
    }
}

