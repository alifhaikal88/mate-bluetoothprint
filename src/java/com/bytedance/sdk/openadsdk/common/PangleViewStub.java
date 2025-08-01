/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Canvas
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  java.lang.Object
 */
package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

public class PangleViewStub
extends View {
    private final a a;
    private View b;

    public PangleViewStub(Context context, a a2) {
        super(context);
        this.a = a2;
        this.a();
    }

    private void a() {
        this.setVisibility(8);
        this.setWillNotDraw(true);
    }

    private void a(View view, ViewGroup viewGroup) {
        int n2 = viewGroup.indexOfChild((View)this);
        viewGroup.removeViewInLayout((View)this);
        ViewGroup.LayoutParams layoutParams = this.getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, n2, layoutParams);
            return;
        }
        viewGroup.addView(view, n2);
    }

    private View b() {
        a a2;
        if (this.b == null && (a2 = this.a) != null) {
            this.b = a2.a(this.getContext());
            ViewParent viewParent = this.getParent();
            this.a(this.b, (ViewGroup)viewParent);
        }
        return this.b;
    }

    protected void dispatchDraw(Canvas canvas) {
    }

    public void draw(Canvas canvas) {
    }

    protected void onMeasure(int n2, int n3) {
        this.setMeasuredDimension(0, 0);
    }

    public void setVisibility(int n2) {
        View view = this.b;
        if (view != null) {
            view.setVisibility(n2);
            return;
        }
        super.setVisibility(n2);
        if (n2 == 0 || n2 == 4) {
            this.b();
        }
    }

    public static interface a {
        public View a(Context var1);
    }

}

