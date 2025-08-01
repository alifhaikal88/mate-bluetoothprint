/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewGroup$MarginLayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  java.lang.Object
 */
package com.bytedance.sdk.openadsdk.core.customview;

import android.os.Build;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

public class a {
    public static int a(int n2) {
        int n3 = n2 & 3;
        int n4 = n2 & 5;
        if (n3 == 3 || n4 == 5) {
            n2 |= 8388608;
        }
        return n2;
    }

    public static void a(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams && Build.VERSION.SDK_INT >= 17) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams)layoutParams;
            marginLayoutParams.setMarginStart(marginLayoutParams.leftMargin);
            marginLayoutParams.setMarginEnd(marginLayoutParams.rightMargin);
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams)layoutParams;
            layoutParams2.gravity = a.a(layoutParams2.gravity);
        }
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams)layoutParams;
            layoutParams3.gravity = a.a(layoutParams3.gravity);
        }
        if (layoutParams instanceof RelativeLayout.LayoutParams && Build.VERSION.SDK_INT >= 17) {
            int n2;
            int n3;
            int n4;
            int n5;
            RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams)layoutParams;
            int[] arrn = layoutParams4.getRules();
            if (arrn[9] != 0) {
                layoutParams4.addRule(20);
            }
            if (arrn[11] != 0) {
                layoutParams4.addRule(21);
            }
            if ((n2 = arrn[0]) != 0) {
                layoutParams4.addRule(16, n2);
            }
            if ((n4 = arrn[1]) != 0) {
                layoutParams4.addRule(17, n4);
            }
            if ((n5 = arrn[5]) != 0) {
                layoutParams4.addRule(18, n5);
            }
            if ((n3 = arrn[7]) != 0) {
                layoutParams4.addRule(19, n3);
            }
        }
    }
}

