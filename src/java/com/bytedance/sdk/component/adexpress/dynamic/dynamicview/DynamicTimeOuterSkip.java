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
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.b.m;
import com.bytedance.sdk.component.adexpress.d;
import com.bytedance.sdk.component.adexpress.dynamic.b.e;
import com.bytedance.sdk.component.adexpress.dynamic.b.h;
import com.bytedance.sdk.component.adexpress.dynamic.c;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicButton;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.utils.s;

public class DynamicTimeOuterSkip
extends DynamicButton
implements c {
    private boolean a;

    public DynamicTimeOuterSkip(Context context, DynamicRootView dynamicRootView, h h2) {
        super(context, dynamicRootView, h2);
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() != null) {
            this.a = dynamicRootView.getRenderRequest().m();
        }
    }

    private String a(boolean bl) {
        String string = s.a(d.a(), "tt_reward_screen_skip_tx");
        if ("skip-with-time-skip-btn".equals((Object)this.m.j().b())) {
            if (d.b() && this.a) {
                string = "X";
            }
            if (bl) {
                return string;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("| ");
            stringBuilder.append(string);
            string = stringBuilder.toString();
        }
        return string;
    }

    @Override
    public void a(CharSequence charSequence, boolean bl, int n2, boolean bl2) {
        if (bl) {
            ((TextView)this.o).setText((CharSequence)this.a(bl2));
            this.setVisibility(0);
            return;
        }
        if (bl2) {
            ((TextView)this.o).setText((CharSequence)this.a(bl2));
        }
        int n3 = bl2 ? 0 : 8;
        this.setVisibility(n3);
    }

    public void f() {
        if (TextUtils.equals((CharSequence)"skip-with-time-skip-btn", (CharSequence)this.m.j().b())) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.g, this.h);
            layoutParams.gravity = 8388629;
            this.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
            if (Build.VERSION.SDK_INT >= 17) {
                this.o.setTextAlignment(1);
            }
            ((TextView)this.o).setGravity(17);
        } else {
            super.f();
        }
        if (!"skip-with-time-skip-btn".equals((Object)this.m.j().b()) && Build.VERSION.SDK_INT >= 17) {
            this.o.setTextAlignment(1);
            ((TextView)this.o).setGravity(17);
        }
        this.setVisibility(8);
    }

    @Override
    public boolean i() {
        super.i();
        if (TextUtils.equals((CharSequence)this.m.j().b(), (CharSequence)"skip-with-time-skip-btn")) {
            ((TextView)this.o).setText((CharSequence)"");
        }
        return true;
    }

    protected void onMeasure(int n2, int n3) {
        super.onMeasure(n2, n3);
        if (TextUtils.isEmpty((CharSequence)((TextView)this.o).getText())) {
            this.setMeasuredDimension(0, this.h);
        }
    }
}

