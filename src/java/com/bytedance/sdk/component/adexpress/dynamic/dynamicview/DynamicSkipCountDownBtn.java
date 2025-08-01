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
 *  java.lang.CharSequence
 *  java.lang.String
 *  java.lang.StringBuilder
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
import com.bytedance.sdk.component.adexpress.dynamic.c;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicButton;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.utils.s;

public class DynamicSkipCountDownBtn
extends DynamicButton
implements c {
    private int[] a;
    private int b;
    private int t;

    public DynamicSkipCountDownBtn(Context context, DynamicRootView dynamicRootView, h h2) {
        super(context, dynamicRootView, h2);
        dynamicRootView.setTimeOutListener(this);
    }

    private void a() {
        int n2 = (int)e.a(this.k, this.l.e());
        int n3 = this.l.a();
        this.b = (this.h - n2) / 2 - n3;
        this.t = 0;
    }

    @Override
    public void a(CharSequence charSequence, boolean bl, int n2, boolean bl2) {
        String string2 = s.a(d.a(), "tt_reward_screen_skip_tx");
        if (n2 == 0) {
            this.o.setVisibility(0);
            TextView textView = (TextView)this.o;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("| ");
            stringBuilder.append(string2);
            textView.setText((CharSequence)stringBuilder.toString());
            this.o.measure(-2, -2);
            int[] arrn = new int[]{1 + this.o.getMeasuredWidth(), this.o.getMeasuredHeight()};
            this.a = arrn;
            View view = this.o;
            int[] arrn2 = this.a;
            view.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(arrn2[0], arrn2[1]));
            ((TextView)this.o).setGravity(17);
            ((TextView)this.o).setIncludeFontPadding(false);
            this.a();
            this.o.setPadding(this.l.c(), this.b, this.l.d(), this.t);
        }
        this.requestLayout();
    }

    @Override
    public void f() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.g, this.h);
        layoutParams.gravity = 8388629;
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams.setMarginStart(layoutParams.leftMargin);
            layoutParams.setMarginEnd(layoutParams.rightMargin);
        }
        this.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
    }

    @Override
    public boolean i() {
        super.i();
        ((TextView)this.o).setText((CharSequence)"");
        return true;
    }

    protected void onMeasure(int n2, int n3) {
        super.onMeasure(n2, n3);
        if (TextUtils.isEmpty((CharSequence)((TextView)this.o).getText())) {
            this.setMeasuredDimension(0, this.h);
            return;
        }
        this.setMeasuredDimension(this.g, this.h);
    }
}

