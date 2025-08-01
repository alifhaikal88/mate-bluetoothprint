/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.applovin.impl.adview.j
 *  com.applovin.impl.adview.j$a
 */
package com.applovin.impl.adview;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.applovin.impl.adview.j;

public class n
extends FrameLayout {
    private j a;
    private int b;

    public n(j.a a2, Activity activity) {
        j j2;
        super((Context)activity);
        this.setBackgroundColor(0);
        this.a = j2 = j.a((j.a)a2, (Context)activity);
        this.addView((View)j2);
    }

    public void a(int n2, int n3, int n4, int n5) {
        this.b = n2;
        int n6 = n4 + (n3 + n2);
        ViewGroup.LayoutParams layoutParams = this.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = n6;
            layoutParams.width = n6;
        } else {
            this.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(n6, n6));
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(n2, n2, n5);
        layoutParams2.setMargins(n4, n4, n4, 0);
        this.a.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        this.a.a(n2);
    }

    public void a(j.a a2) {
        if (a2 != null) {
            j j2;
            if (a2 == this.a.getStyle()) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            this.removeView((View)this.a);
            this.a = j2 = j.a((j.a)a2, (Context)this.getContext());
            this.addView((View)j2);
            this.a.setLayoutParams(layoutParams);
            this.a.a(this.b);
        }
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }
}

