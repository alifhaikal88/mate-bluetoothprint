/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.TextView
 *  com.bytedance.sdk.component.adexpress.c.e
 *  com.bytedance.sdk.component.adexpress.d
 *  com.bytedance.sdk.component.adexpress.dynamic.b.g
 *  com.bytedance.sdk.component.adexpress.dynamic.b.h
 *  com.bytedance.sdk.component.adexpress.dynamic.c.j
 *  com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp
 *  com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView
 *  com.bytedance.sdk.component.utils.s
 *  java.lang.CharSequence
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.d;
import com.bytedance.sdk.component.adexpress.dynamic.b.g;
import com.bytedance.sdk.component.adexpress.dynamic.b.h;
import com.bytedance.sdk.component.adexpress.dynamic.c.j;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.utils.s;

public class DynamicLogoAd
extends DynamicBaseWidgetImp {
    public DynamicLogoAd(Context context, DynamicRootView dynamicRootView, h h2) {
        super(context, dynamicRootView, h2);
        this.o = new TextView(context);
        this.o.setTag((Object)this.getClickArea());
        this.addView(this.o, (ViewGroup.LayoutParams)this.getWidgetLayoutParams());
    }

    private boolean a() {
        if (d.b()) {
            return false;
        }
        return !TextUtils.isEmpty((CharSequence)this.l.b) && this.l.b.contains((CharSequence)"adx:") || j.b();
    }

    public boolean i() {
        super.i();
        if (Build.VERSION.SDK_INT >= 17) {
            this.o.setTextAlignment(this.l.h());
        }
        ((TextView)this.o).setTextColor(this.l.g());
        ((TextView)this.o).setTextSize(this.l.e());
        if (d.b()) {
            ((TextView)this.o).setIncludeFontPadding(false);
            ((TextView)this.o).setTextSize(Math.min((float)((float)(e.b((Context)d.a(), (float)this.h) - this.l.b() - this.l.a()) - 0.5f), (float)this.l.e()));
            ((TextView)this.o).setText(s.b((Context)this.getContext(), (String)"tt_logo_en"));
        } else if (this.a()) {
            if (j.b()) {
                ((TextView)this.o).setText((CharSequence)j.a());
            } else {
                ((TextView)this.o).setText((CharSequence)j.a((String)this.l.b));
            }
        } else {
            ((TextView)this.o).setText(s.b((Context)this.getContext(), (String)"tt_logo_cn"));
        }
        return true;
    }
}

