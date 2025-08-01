/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  com.bytedance.sdk.component.adexpress.layout.TTDynamicHandShake
 *  com.bytedance.sdk.component.adexpress.widget.ShakeClickView
 *  com.bytedance.sdk.component.adexpress.widget.SlideUpView
 *  java.lang.CharSequence
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.adexpress.layout.TTDynamicHandShake;
import com.bytedance.sdk.component.adexpress.widget.ShakeClickView;
import com.bytedance.sdk.component.adexpress.widget.SlideUpView;

public class ClickSlideUpShakeView
extends SlideUpView {
    private ShakeClickView a;

    public ClickSlideUpShakeView(Context context, int n2, int n3, int n4) {
        super(context);
        this.a(context, n2, n3, n4);
    }

    private void a(Context context, int n2, int n3, int n4) {
        ShakeClickView shakeClickView;
        this.a = shakeClickView = new ShakeClickView(context, (View)new TTDynamicHandShake(context), n2, n3, n4);
        this.addView((View)shakeClickView);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        layoutParams.addRule(12);
        this.a.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
    }

    public ShakeClickView getShakeView() {
        return this.a;
    }

    public void setShakeText(String string2) {
        if (this.a == null) {
            return;
        }
        if (TextUtils.isEmpty((CharSequence)string2)) {
            this.a.setShakeText("");
            return;
        }
        this.a.setShakeText(string2);
    }
}

