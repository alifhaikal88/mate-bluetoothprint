/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.drawable.Drawable
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.EditText
 *  com.bytedance.sdk.openadsdk.core.customview.a
 */
package com.bytedance.sdk.openadsdk.core.customview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.ViewGroup;
import android.widget.EditText;
import com.bytedance.sdk.openadsdk.core.customview.a;

public class PAGEditText
extends EditText {
    public PAGEditText(Context context) {
        super(context);
        this.a();
    }

    private void a() {
        if (Build.VERSION.SDK_INT >= 17) {
            this.setTextDirection(5);
        }
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (Build.VERSION.SDK_INT >= 17) {
            super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
            return;
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    public void setCompoundDrawablesWithIntrinsicBounds(int n2, int n3, int n4, int n5) {
        if (Build.VERSION.SDK_INT >= 17) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(n2, n3, n4, n5);
            return;
        }
        super.setCompoundDrawablesWithIntrinsicBounds(n2, n3, n4, n5);
    }

    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (Build.VERSION.SDK_INT >= 17) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    public void setGravity(int n2) {
        super.setGravity(a.a((int)n2));
    }

    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        a.a((ViewGroup.LayoutParams)layoutParams);
        super.setLayoutParams(layoutParams);
    }

    public void setPadding(int n2, int n3, int n4, int n5) {
        super.setPaddingRelative(n2, n3, n4, n5);
    }
}

