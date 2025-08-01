/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Dialog
 *  android.content.Context
 *  android.graphics.Color
 *  android.graphics.drawable.Drawable
 *  android.os.Bundle
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  com.bytedance.sdk.openadsdk.core.customview.PAGButton
 *  com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout
 *  com.bytedance.sdk.openadsdk.core.customview.PAGTextView
 *  com.bytedance.sdk.openadsdk.core.o
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.core.widget;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.core.customview.PAGButton;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.ad;

public class a
extends Dialog {
    public a a;
    private PAGImageView b;
    private PAGTextView c;
    private PAGTextView d;
    private PAGButton e;
    private PAGButton f;
    private View g;
    private final Context h;
    private String i;
    private String j;
    private String k;
    private String l;
    private int m = -1;
    private boolean n = false;

    public a(Context context) {
        super(context, s.f(context, "tt_custom_dialog"));
        this.h = context;
    }

    private int a(float f2) {
        return ad.b(this.getContext(), f2);
    }

    private View a(Context context) {
        PAGButton pAGButton;
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        pAGRelativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        pAGLinearLayout.setMinimumWidth(this.a(260.0f));
        pAGLinearLayout.setPadding(0, this.a(32.0f), 0, 0);
        pAGLinearLayout.setBackground(s.c(context, "tt_custom_dialog_bg"));
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        this.c = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        layoutParams2.leftMargin = this.a(16.0f);
        layoutParams2.rightMargin = this.a(16.0f);
        layoutParams2.bottomMargin = this.a(16.0f);
        this.c.setGravity(17);
        this.c.setVisibility(0);
        this.c.setTextColor(Color.parseColor((String)"#333333"));
        this.c.setTextSize(18.0f);
        this.c.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        this.b = new PAGImageView(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        layoutParams3.leftMargin = this.a(16.0f);
        layoutParams3.rightMargin = this.a(16.0f);
        layoutParams3.bottomMargin = this.a(10.0f);
        this.b.setMaxHeight(this.a(150.0f));
        this.b.setMaxWidth(this.a(150.0f));
        this.b.setVisibility(0);
        this.b.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        this.d = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.leftMargin = this.a(20.0f);
        layoutParams4.rightMargin = this.a(20.0f);
        this.d.setGravity(17);
        this.d.setLineSpacing((float)this.a(3.0f), 1.2f);
        this.d.setTextSize(18.0f);
        this.d.setTextColor(Color.parseColor((String)"#000000"));
        this.d.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
        View view = new View(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, 1);
        layoutParams5.topMargin = this.a(32.0f);
        view.setBackgroundColor(Color.parseColor((String)"#E4E4E4"));
        view.setLayoutParams((ViewGroup.LayoutParams)layoutParams5);
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(context);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
        pAGLinearLayout2.setOrientation(0);
        pAGLinearLayout2.setLayoutParams((ViewGroup.LayoutParams)layoutParams6);
        this.e = pAGButton = new PAGButton(context);
        pAGButton.setId(520093718);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(0, -2);
        layoutParams7.leftMargin = this.a(10.0f);
        layoutParams7.weight = 1.0f;
        this.e.setPadding(0, this.a(16.0f), 0, this.a(16.0f));
        this.e.setBackground(null);
        this.e.setGravity(17);
        this.e.setSingleLine(true);
        this.e.setTextColor(Color.parseColor((String)"#999999"));
        this.e.setTextSize(16.0f);
        this.e.setLayoutParams((ViewGroup.LayoutParams)layoutParams7);
        this.g = new View(context);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(1, -1);
        this.g.setBackgroundColor(Color.parseColor((String)"#E4E4E4"));
        this.g.setLayoutParams((ViewGroup.LayoutParams)layoutParams8);
        this.f = new PAGButton(context);
        this.e.setId(520093719);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(0, -2);
        layoutParams9.rightMargin = this.a(10.0f);
        layoutParams9.weight = 1.0f;
        this.f.setPadding(0, this.a(16.0f), 0, this.a(16.0f));
        this.f.setBackground(null);
        this.f.setGravity(17);
        this.f.setSingleLine(true);
        this.f.setTextColor(Color.parseColor((String)"#38ADFF"));
        this.f.setTextSize(16.0f);
        this.f.setLayoutParams((ViewGroup.LayoutParams)layoutParams9);
        pAGRelativeLayout.addView((View)pAGLinearLayout);
        pAGLinearLayout.addView((View)this.c);
        pAGLinearLayout.addView((View)this.b);
        pAGLinearLayout.addView((View)this.d);
        pAGLinearLayout.addView(view);
        pAGLinearLayout.addView((View)pAGLinearLayout2);
        pAGLinearLayout2.addView((View)this.e);
        pAGLinearLayout2.addView(this.g);
        pAGLinearLayout2.addView((View)this.f);
        return (View)pAGRelativeLayout;
    }

    private void a() {
        this.f.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                if (a.this.a != null) {
                    a.this.a.a();
                }
            }
        });
        this.e.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                if (a.this.a != null) {
                    a.this.a.b();
                }
            }
        });
    }

    private void b() {
        String string;
        PAGButton pAGButton;
        String string2;
        PAGButton pAGButton2;
        if (!TextUtils.isEmpty((CharSequence)this.j)) {
            this.c.setText((CharSequence)this.j);
            this.c.setVisibility(0);
        } else {
            this.c.setVisibility(8);
        }
        if (!TextUtils.isEmpty((CharSequence)this.i)) {
            this.d.setText((CharSequence)this.i);
        }
        if (!TextUtils.isEmpty((CharSequence)this.k)) {
            pAGButton = this.f;
            string = this.k;
        } else {
            pAGButton = this.f;
            string = s.a(o.a(), "tt_postive_txt");
        }
        pAGButton.setText((CharSequence)string);
        if (!TextUtils.isEmpty((CharSequence)this.l)) {
            pAGButton2 = this.e;
            string2 = this.l;
        } else {
            pAGButton2 = this.e;
            string2 = s.a(o.a(), "tt_negtive_txt");
        }
        pAGButton2.setText((CharSequence)string2);
        int n2 = this.m;
        if (n2 != -1) {
            this.b.setImageResource(n2);
            this.b.setVisibility(0);
        } else {
            this.b.setVisibility(8);
        }
        if (this.n) {
            this.g.setVisibility(8);
            this.e.setVisibility(8);
            return;
        }
        this.e.setVisibility(0);
        this.g.setVisibility(0);
    }

    public a a(a a2) {
        this.a = a2;
        return this;
    }

    public a a(String string) {
        this.i = string;
        return this;
    }

    public a b(String string) {
        this.k = string;
        return this;
    }

    public a c(String string) {
        this.l = string;
        return this;
    }

    public void onBackPressed() {
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.setContentView(this.a(this.h));
        this.setCanceledOnTouchOutside(false);
        this.b();
        this.a();
    }

    public void show() {
        super.show();
        this.b();
    }

    public static interface a {
        public void a();

        public void b();
    }

}

