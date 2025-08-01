/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  android.view.View
 *  android.widget.TextView
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.layout.TTDynamicHandShake;
import com.bytedance.sdk.component.adexpress.widget.ShakeAnimationView;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.s;

public class ShakeClickView
extends ShakeAnimationView {
    private TextView a;

    public ShakeClickView(Context context, View view, int n2, int n3, int n4) {
        super(context, view, n2, n3, n4);
    }

    @Override
    protected void a(Context context, View view) {
        this.addView(view);
        if (view instanceof TTDynamicHandShake) {
            this.a = ((TTDynamicHandShake)view).getTvButText();
        }
    }

    @Override
    public void setShakeText(String string2) {
        if (this.a == null) {
            return;
        }
        if (TextUtils.isEmpty((CharSequence)string2)) {
            try {
                int n2 = s.b(this.a.getContext(), "tt_splash_default_click_shake");
                this.a.setText(n2);
                return;
            }
            catch (Exception exception) {
                l.e("shakeClickView", exception.getMessage());
                return;
            }
        }
        this.a.setText((CharSequence)string2);
    }
}

