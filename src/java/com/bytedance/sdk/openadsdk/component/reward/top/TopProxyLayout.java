/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Canvas
 *  android.util.AttributeSet
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  java.lang.CharSequence
 */
package com.bytedance.sdk.openadsdk.component.reward.top;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2;
import com.bytedance.sdk.openadsdk.component.reward.top.a;
import com.bytedance.sdk.openadsdk.component.reward.top.b;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.utils.i;

public class TopProxyLayout
extends View
implements a<TopProxyLayout> {
    private a<TopProxyLayout> a;

    public TopProxyLayout(Context context) {
        this(context, null);
    }

    public TopProxyLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TopProxyLayout(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
        this.setVisibility(8);
        this.setWillNotDraw(true);
    }

    private void a(View view, ViewGroup viewGroup) {
        int n2 = viewGroup.indexOfChild((View)this);
        viewGroup.removeViewInLayout((View)this);
        ViewGroup.LayoutParams layoutParams = this.getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, n2, layoutParams);
        } else {
            viewGroup.addView(view, n2);
        }
        if (view != null) {
            view.setId(i.bs);
        }
    }

    public TopProxyLayout a(boolean bl, q q2) {
        TopLayoutDislike2 topLayoutDislike2 = new TopLayoutDislike2(this.getContext()).a(bl, q2);
        this.a = topLayoutDislike2;
        ViewParent viewParent = this.getParent();
        if (viewParent != null && viewParent instanceof ViewGroup) {
            this.a((View)topLayoutDislike2, (ViewGroup)viewParent);
        }
        return this;
    }

    @Override
    public void a() {
        a<TopProxyLayout> a2 = this.a;
        if (a2 != null) {
            a2.a();
        }
    }

    @Override
    public void a(CharSequence charSequence, CharSequence charSequence2) {
        a<TopProxyLayout> a2 = this.a;
        if (a2 != null) {
            a2.a(charSequence, charSequence2);
        }
    }

    @Override
    public void b() {
        a<TopProxyLayout> a2 = this.a;
        if (a2 != null) {
            a2.b();
        }
    }

    @Override
    public void c() {
        a<TopProxyLayout> a2 = this.a;
        if (a2 != null) {
            a2.c();
        }
    }

    @Override
    public void d() {
        a<TopProxyLayout> a2 = this.a;
        if (a2 != null) {
            a2.d();
        }
    }

    protected void dispatchDraw(Canvas canvas) {
    }

    public void draw(Canvas canvas) {
    }

    @Override
    public void e() {
        a<TopProxyLayout> a2 = this.a;
        if (a2 != null) {
            a2.e();
        }
    }

    public View getITopLayout() {
        a<TopProxyLayout> a2 = this.a;
        if (!(a2 instanceof View)) {
            return null;
        }
        return (View)a2;
    }

    protected void onMeasure(int n2, int n3) {
        this.setMeasuredDimension(0, 0);
    }

    @Override
    public void setListener(b b2) {
        a<TopProxyLayout> a2 = this.a;
        if (a2 != null) {
            a2.setListener(b2);
        }
    }

    @Override
    public void setShowDislike(boolean bl) {
        a<TopProxyLayout> a2 = this.a;
        if (a2 != null) {
            a2.setShowDislike(bl);
        }
    }

    @Override
    public void setShowSkip(boolean bl) {
        a<TopProxyLayout> a2 = this.a;
        if (a2 != null) {
            a2.setShowSkip(bl);
        }
    }

    @Override
    public void setShowSound(boolean bl) {
        a<TopProxyLayout> a2 = this.a;
        if (a2 != null) {
            a2.setShowSound(bl);
        }
    }

    @Override
    public void setSkipEnable(boolean bl) {
        a<TopProxyLayout> a2 = this.a;
        if (a2 != null) {
            a2.setSkipEnable(bl);
        }
    }

    @Override
    public void setSkipText(CharSequence charSequence) {
        a<TopProxyLayout> a2 = this.a;
        if (a2 != null) {
            a2.setSkipText(charSequence);
        }
    }

    @Override
    public void setSoundMute(boolean bl) {
        a<TopProxyLayout> a2 = this.a;
        if (a2 != null) {
            a2.setSoundMute(bl);
        }
    }
}

