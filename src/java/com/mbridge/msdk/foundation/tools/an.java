/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Rect
 *  android.graphics.drawable.Drawable
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewParent
 *  android.webkit.WebView
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.mbridge.msdk.foundation.tools;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.tools.aa;

public final class an {
    private static boolean a;

    private static int a(View view, ViewGroup viewGroup) {
        int n2;
        for (n2 = 0; n2 < viewGroup.getChildCount(); ++n2) {
            if (viewGroup.getChildAt(n2) != view) continue;
            return n2;
        }
        return n2;
    }

    private static boolean a(View view) {
        if (view != null && view.getTag() instanceof String && "mb_wm".equals(view.getTag())) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 19 && (view.getBackground() == null || view.getBackground().getAlpha() <= 127)) {
            return false;
        }
        return !(view.getAlpha() <= 0.5f);
    }

    public static boolean a(View view, int n2) {
        float f2;
        if (view == null) {
            return true;
        }
        if (view.getVisibility() != 0) {
            aa.d("ViewUtils", "Banner Judge : Banner's not visible.");
            return true;
        }
        float f3 = view.getAlpha();
        if (f3 < (f2 = 0.5f)) {
            aa.d("ViewUtils", "Banner Judge : Banner's alpha must set up 50%.");
            return true;
        }
        if (view.getParent() != null && view.getParent() instanceof ViewGroup && ((ViewGroup)view.getParent()).getVisibility() != 0) {
            aa.d("ViewUtils", "View Judge : View's container is not visible.");
            return true;
        }
        Rect rect = new Rect();
        boolean bl = view.getGlobalVisibleRect(rect);
        if (n2 == 1) {
            f2 = 0.0f;
        }
        boolean bl2 = (float)((rect.bottom - rect.top) * (rect.right - rect.left)) > f2 * (float)(view.getMeasuredHeight() * view.getMeasuredWidth());
        boolean bl3 = bl && bl2;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("View Judge : partVisible is ");
        stringBuilder.append(bl);
        stringBuilder.append(" halfPercentVisible is ");
        stringBuilder.append(bl2);
        aa.d("ViewUtils", stringBuilder.toString());
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("View Judge : totalViewVisible is ");
        stringBuilder2.append(bl3);
        aa.d("ViewUtils", stringBuilder2.toString());
        if (!bl3) {
            return true;
        }
        View view2 = view;
        while (view2.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup)view2.getParent();
            for (int i2 = 1 + an.a((View)view2, (ViewGroup)viewGroup); i2 < viewGroup.getChildCount(); ++i2) {
                ViewGroup viewGroup2;
                View view3 = viewGroup.getChildAt(i2);
                if (view3.getVisibility() != 0 || !an.a(view, view3, n2)) continue;
                if (view3 instanceof ViewGroup && (viewGroup2 = (ViewGroup)view3).getChildCount() > 0) {
                    aa.d("ViewUtils", "View Judge : Covered by ViewGroup.");
                    boolean bl4 = an.a(view, viewGroup2, n2);
                    a = false;
                    if (!bl4) continue;
                    return true;
                }
                if (!an.a(view3)) continue;
                aa.d("ViewUtils", "View Judge : View Covered and Cover View is not transparent.");
                return true;
            }
            view2 = viewGroup;
        }
        aa.d("ViewUtils", "View Judge : Well done, View is not covered.");
        return false;
    }

    private static boolean a(View view, View view2, int n2) {
        boolean bl;
        block2 : {
            block3 : {
                Rect rect = new Rect();
                view.getGlobalVisibleRect(rect);
                Rect rect2 = new Rect();
                view2.getGlobalVisibleRect(rect2);
                boolean bl2 = Rect.intersects((Rect)rect, (Rect)rect2);
                bl = false;
                if (!bl2) break block2;
                int n3 = Math.min((int)rect.right, (int)rect2.right) - Math.max((int)rect.left, (int)rect2.left);
                int n4 = Math.min((int)rect.bottom, (int)rect2.bottom) - Math.max((int)rect.top, (int)rect2.top);
                if (n2 != 1 && 2 * (n3 * n4) >= view.getMeasuredHeight() * view.getMeasuredWidth()) break block3;
                bl = false;
                if (n2 != 1) break block2;
                int n5 = n3 * n4;
                int n6 = view.getMeasuredHeight() * view.getMeasuredWidth();
                bl = false;
                if (n5 < n6) break block2;
            }
            bl = true;
        }
        return bl;
    }

    private static boolean a(View view, ViewGroup viewGroup, int n2) {
        for (int i2 = 0; i2 < viewGroup.getChildCount(); ++i2) {
            aa.d("ViewUtils", "View Judge : Start Loop");
            View view2 = viewGroup.getChildAt(i2);
            if (view2.getVisibility() != 0 || !an.a(view, view2, n2)) continue;
            if (view2 instanceof WebView && view2.getVisibility() == 0) {
                aa.d("ViewUtils", "View Judge : View Covered by WebView.");
                a = true;
            }
            if (an.a(view2)) {
                aa.d("ViewUtils", "View Judge : View Covered and Cover ViewGroup is not transparent.");
                a = true;
            }
            if (a) break;
            if (!(view2 instanceof ViewGroup)) continue;
            an.a(view, (ViewGroup)view2, n2);
        }
        return a;
    }
}

