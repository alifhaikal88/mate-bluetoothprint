/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.LinearLayout
 *  android.widget.TextView
 *  com.bytedance.sdk.component.adexpress.c.e
 *  com.bytedance.sdk.component.adexpress.dynamic.b.g
 *  com.bytedance.sdk.component.adexpress.dynamic.d.a
 *  com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
 *  com.bytedance.sdk.component.adexpress.dynamic.interact.f
 *  com.bytedance.sdk.component.adexpress.layout.TTHandWriggleGuide
 *  com.bytedance.sdk.component.adexpress.widget.WriggleGuideAnimationView
 *  com.bytedance.sdk.component.adexpress.widget.WriggleGuideAnimationView$a
 *  com.bytedance.sdk.component.adexpress.widget.WriggleGuideView
 *  com.bytedance.sdk.component.utils.s
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.dynamic.b.g;
import com.bytedance.sdk.component.adexpress.dynamic.d.a;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.interact.f;
import com.bytedance.sdk.component.adexpress.layout.TTHandWriggleGuide;
import com.bytedance.sdk.component.adexpress.widget.WriggleGuideAnimationView;
import com.bytedance.sdk.component.adexpress.widget.WriggleGuideView;
import com.bytedance.sdk.component.utils.s;

public class q
implements f<WriggleGuideAnimationView> {
    private WriggleGuideAnimationView a;
    private Context b;
    private DynamicBaseWidget c;
    private g d;
    private String e;
    private int f;

    public q(Context context, DynamicBaseWidget dynamicBaseWidget, g g2, String string, int n2) {
        this.b = context;
        this.c = dynamicBaseWidget;
        this.d = g2;
        this.e = string;
        this.f = n2;
        this.e();
    }

    private void e() {
        int n2 = this.d.N();
        if ("18".equals((Object)this.e)) {
            WriggleGuideAnimationView wriggleGuideAnimationView;
            this.a = wriggleGuideAnimationView = new WriggleGuideAnimationView(this.b, (View)new TTHandWriggleGuide(this.b), this.f);
            if (wriggleGuideAnimationView.getWriggleLayout() != null) {
                this.a.getWriggleLayout().setOnClickListener((View.OnClickListener)this.c.getDynamicClickListener());
            }
            if (this.a.getTopTextView() != null) {
                this.a.getTopTextView().setText(s.b((Context)this.b, (String)"tt_splash_wriggle_top_text_style_17"));
            }
        } else {
            this.a = new WriggleGuideAnimationView(this.b, (View)new TTHandWriggleGuide(this.b), this.f);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        this.a.setTranslationY((float)(-((int)e.a((Context)this.b, (float)n2))));
        this.a.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        this.a.setShakeText(this.d.R());
        this.a.setClipChildren(false);
        final WriggleGuideView wriggleGuideView = this.a.getWriggleProgressIv();
        this.a.setOnShakeViewListener(new WriggleGuideAnimationView.a(){});
    }

    public void a() {
        this.a.a();
    }

    public void b() {
        this.a.clearAnimation();
    }

    public WriggleGuideAnimationView c() {
        return this.a;
    }

    public /* synthetic */ ViewGroup d() {
        return this.c();
    }

}

