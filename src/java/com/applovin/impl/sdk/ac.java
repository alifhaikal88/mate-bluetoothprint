/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.graphics.Point
 *  android.graphics.Rect
 *  android.view.View
 *  android.view.ViewParent
 *  android.view.animation.Animation
 *  com.applovin.impl.mediation.a.e
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.impl.sdk;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.Animation;
import com.applovin.impl.mediation.a.e;
import com.applovin.impl.sdk.a;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.h;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinSdkUtils;

public class ac {
    private final o a;
    private final y b;
    private final View c;

    public ac(View view, o o2) {
        this.a = o2;
        this.b = o2.F();
        this.c = view;
    }

    public long a(e e2) {
        int n2;
        int n3;
        Activity activity;
        Animation animation;
        if (y.a()) {
            this.b.b("ViewabilityTracker", "Checking visibility...");
        }
        long l2 = 0L;
        Point point = h.a(this.c.getContext());
        if (!this.c.isShown()) {
            if (y.a()) {
                this.b.e("ViewabilityTracker", "View is hidden");
            }
            l2 = 2L;
        }
        if (this.c.getAlpha() < e2.R()) {
            if (y.a()) {
                this.b.e("ViewabilityTracker", "View is transparent");
            }
            l2 |= 4L;
        }
        if ((animation = this.c.getAnimation()) != null && animation.hasStarted() && !animation.hasEnded()) {
            if (y.a()) {
                this.b.e("ViewabilityTracker", "View is animating");
            }
            l2 |= 8L;
        }
        if (this.c.getParent() == null) {
            if (y.a()) {
                this.b.e("ViewabilityTracker", "No parent view found");
            }
            l2 |= 16L;
        }
        if ((n2 = AppLovinSdkUtils.pxToDp((Context)this.c.getContext(), (int)this.c.getWidth())) < Math.min((int)e2.P(), (int)point.x)) {
            if (y.a()) {
                y y2 = this.b;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("View has width (");
                stringBuilder.append(n2);
                stringBuilder.append(") below threshold");
                y2.e("ViewabilityTracker", stringBuilder.toString());
            }
            l2 |= 32L;
        }
        if ((n3 = AppLovinSdkUtils.pxToDp((Context)this.c.getContext(), (int)this.c.getHeight())) < e2.Q()) {
            if (y.a()) {
                y y3 = this.b;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("View has height (");
                stringBuilder.append(n3);
                stringBuilder.append(") below threshold");
                y3.e("ViewabilityTracker", stringBuilder.toString());
            }
            l2 |= 64L;
        }
        Rect rect = new Rect(0, 0, point.x, point.y);
        int[] arrn = new int[]{-1, -1};
        this.c.getLocationOnScreen(arrn);
        Rect rect2 = new Rect(arrn[0], arrn[1], arrn[0] + this.c.getWidth(), arrn[1] + this.c.getHeight());
        if (!Rect.intersects((Rect)rect, (Rect)rect2)) {
            if (y.a()) {
                y y4 = this.b;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Rect (");
                stringBuilder.append((Object)rect2);
                stringBuilder.append(") outside of screen's bounds (");
                stringBuilder.append((Object)rect);
                stringBuilder.append(")");
                y4.e("ViewabilityTracker", stringBuilder.toString());
            }
            l2 |= 128L;
        }
        if ((activity = this.a.E().a()) != null && !w.a((View)this.c, (Activity)activity)) {
            if (y.a()) {
                this.b.e("ViewabilityTracker", "View is not in top activity's view hierarchy");
            }
            l2 |= 256L;
        }
        if (y.a()) {
            y y5 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Returning flags: ");
            stringBuilder.append(Long.toBinaryString((long)l2));
            y5.b("ViewabilityTracker", stringBuilder.toString());
        }
        return l2;
    }
}

