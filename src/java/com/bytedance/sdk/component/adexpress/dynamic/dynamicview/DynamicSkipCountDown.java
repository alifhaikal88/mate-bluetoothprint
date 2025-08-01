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
 *  android.view.ViewParent
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.TextView
 *  com.bytedance.sdk.component.adexpress.d
 *  com.bytedance.sdk.component.adexpress.dynamic.b.h
 *  com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicButton
 *  com.bytedance.sdk.component.utils.s
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.d;
import com.bytedance.sdk.component.adexpress.dynamic.b.h;
import com.bytedance.sdk.component.adexpress.dynamic.c;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicButton;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.utils.s;

public class DynamicSkipCountDown
extends DynamicButton
implements c {
    public DynamicSkipCountDown(Context context, DynamicRootView dynamicRootView, h h2) {
        super(context, dynamicRootView, h2);
        dynamicRootView.setTimeOutListener(this);
    }

    @Override
    public void a(CharSequence charSequence, boolean bl, int n2, boolean bl2) {
        if (n2 == 0) {
            if (this.getParent() != null) {
                ((ViewGroup)this.getParent()).removeView((View)this);
            }
        } else {
            String string2 = s.a((Context)d.a(), (String)"tt_reward_full_skip_count_down");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(" | ");
            Object[] arrobject = new Object[]{n2};
            stringBuilder.append(String.format((String)string2, (Object[])arrobject));
            String string3 = stringBuilder.toString();
            ((TextView)this.o).setText((CharSequence)string3);
        }
        this.requestLayout();
    }

    public void f() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.g, this.h);
        layoutParams.leftMargin = this.i;
        layoutParams.gravity = 16;
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams.setMarginStart(layoutParams.leftMargin);
            layoutParams.setMarginEnd(layoutParams.rightMargin);
        }
        this.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
    }

    protected FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    protected void onMeasure(int n2, int n3) {
        super.onMeasure(n2, n3);
        if (TextUtils.isEmpty((CharSequence)((TextView)this.o).getText())) {
            this.setMeasuredDimension(0, this.h);
        }
    }
}

