/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.util.AttributeSet
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.webkit.WebView
 *  android.widget.FrameLayout
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.mbsignalcommon.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

public class ActionBar
extends LinearLayout
implements View.OnClickListener {
    private WebView a;

    public ActionBar(Context context) {
        super(context);
    }

    public ActionBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void addAction(a a2) {
        this.addAction(a2, this.getChildCount());
    }

    public void addAction(a a2, int n2) {
        View view;
        View view2 = a2.a();
        if (view2 != null) {
            view = this.newActionItem();
            ((ViewGroup)((ViewGroup)view).getChildAt(0)).addView(view2);
            view2.setTag((Object)a2);
            view2.setOnClickListener((View.OnClickListener)this);
        } else {
            view = null;
        }
        this.addView(view, n2);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.viewOnTouch((String)"com.mintegral.msdk", (View)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public int getActionCount() {
        return this.getChildCount();
    }

    public WebView getWebView() {
        return this.a;
    }

    public View newActionItem() {
        Context context = this.getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        layoutParams.weight = 1.0f;
        linearLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        frameLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        linearLayout.addView((View)frameLayout);
        return linearLayout;
    }

    public void onClick(View view) {
        Object object = view.getTag();
        if (object instanceof a) {
            ((a)object).a(view, this.a);
        }
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public boolean removeAction(a a2) {
        int n2 = this.getChildCount();
        for (int i2 = 0; i2 < n2; ++i2) {
            Object object;
            View view = this.getChildAt(i2);
            if (view == null || !((object = view.getTag()) instanceof a) || !object.equals((Object)a2)) continue;
            this.removeView(view);
            return true;
        }
        return false;
    }

    public void removeActionAt(int n2) {
        if (n2 >= 0 && n2 < this.getChildCount()) {
            this.removeViewAt(n2);
        }
    }

    public void removeAllActions() {
        this.removeAllViews();
    }

    public void setWebView(WebView webView) {
        this.a = webView;
    }

    public static interface a {
        public View a();

        public void a(View var1, WebView var2);
    }

}

