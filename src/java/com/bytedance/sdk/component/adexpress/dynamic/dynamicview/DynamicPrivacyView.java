/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnTouchListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.LinearLayout
 *  android.widget.TextView
 *  com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp
 *  java.lang.CharSequence
 *  java.lang.Object
 */
package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.dynamic.b.g;
import com.bytedance.sdk.component.adexpress.dynamic.b.h;
import com.bytedance.sdk.component.adexpress.dynamic.d.a;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;

public class DynamicPrivacyView
extends DynamicBaseWidgetImp {
    private TextView a;
    private TextView b;
    private TextView t;
    private LinearLayout u;

    public DynamicPrivacyView(Context context, DynamicRootView dynamicRootView, h h2) {
        super(context, dynamicRootView, h2);
        this.a = new TextView(this.k);
        this.b = new TextView(this.k);
        this.u = new LinearLayout(this.k);
        this.t = new TextView(this.k);
        this.a.setTag((Object)9);
        this.b.setTag((Object)10);
        this.u.addView((View)this.b);
        this.u.addView((View)this.t);
        this.u.addView((View)this.a);
        this.addView((View)this.u, (ViewGroup.LayoutParams)this.getWidgetLayoutParams());
    }

    protected boolean d() {
        this.a.setOnTouchListener((View.OnTouchListener)this.getDynamicClickListener());
        this.a.setOnClickListener((View.OnClickListener)this.getDynamicClickListener());
        this.b.setOnTouchListener((View.OnTouchListener)this.getDynamicClickListener());
        this.b.setOnClickListener((View.OnClickListener)this.getDynamicClickListener());
        return true;
    }

    protected FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(this.g, this.h);
    }

    public boolean i() {
        this.b.setText((CharSequence)"Permission list");
        this.t.setText((CharSequence)" | ");
        this.a.setText((CharSequence)"Privacy policy");
        if (this.l != null) {
            this.b.setTextColor(this.l.g());
            this.b.setTextSize(this.l.e());
            this.t.setTextColor(this.l.g());
            this.a.setTextColor(this.l.g());
            this.a.setTextSize(this.l.e());
        } else {
            this.b.setTextColor(-1);
            this.b.setTextSize(12.0f);
            this.t.setTextColor(-1);
            this.a.setTextColor(-1);
            this.a.setTextSize(12.0f);
        }
        return false;
    }
}

