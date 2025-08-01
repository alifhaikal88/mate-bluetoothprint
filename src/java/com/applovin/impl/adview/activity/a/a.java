/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.applovin.impl.sdk.o
 *  java.lang.Object
 */
package com.applovin.impl.adview.activity.a;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.applovin.impl.adview.n;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.o;

abstract class a {
    final o a;
    final Activity b;
    final e c;
    final ViewGroup d;
    final FrameLayout.LayoutParams e;

    a(e e2, Activity activity, o o2) {
        FrameLayout.LayoutParams layoutParams;
        this.e = layoutParams = new FrameLayout.LayoutParams(-1, -1, 17);
        this.c = e2;
        this.a = o2;
        this.b = activity;
        FrameLayout frameLayout = new FrameLayout((Context)activity);
        this.d = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
    }

    public void a(View view) {
        this.d.removeView(view);
    }

    public void a(n n2) {
        if (n2 != null && n2.getParent() == null) {
            int n3 = this.c.ag() ? 3 : 5;
            int n4 = n3 | 48;
            this.a(this.c.ac(), n4, n2);
        }
    }

    void a(e.c c2, int n2, n n3) {
        n3.a(c2.a, c2.e, c2.d, n2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(n3.getLayoutParams());
        layoutParams.setMargins(c2.c, c2.b, c2.c, 0);
        layoutParams.gravity = n2;
        this.d.addView((View)n3, (ViewGroup.LayoutParams)layoutParams);
    }
}

