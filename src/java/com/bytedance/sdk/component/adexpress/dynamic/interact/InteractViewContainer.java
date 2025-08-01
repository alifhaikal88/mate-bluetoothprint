/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Color
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnTouchListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.LinearLayout
 *  com.bytedance.sdk.component.adexpress.d
 *  com.bytedance.sdk.component.adexpress.dynamic.b.g
 *  com.bytedance.sdk.component.adexpress.dynamic.d.a
 *  com.bytedance.sdk.component.adexpress.dynamic.interact.a.a
 *  com.bytedance.sdk.component.adexpress.dynamic.interact.a.b
 *  com.bytedance.sdk.component.adexpress.dynamic.interact.a.c
 *  com.bytedance.sdk.component.adexpress.dynamic.interact.a.d
 *  com.bytedance.sdk.component.adexpress.dynamic.interact.a.e
 *  com.bytedance.sdk.component.adexpress.dynamic.interact.a.f
 *  com.bytedance.sdk.component.adexpress.dynamic.interact.f
 *  com.bytedance.sdk.component.adexpress.dynamic.interact.g
 *  com.bytedance.sdk.component.adexpress.dynamic.interact.h
 *  com.bytedance.sdk.component.adexpress.widget.CircleLongPressView
 *  com.bytedance.sdk.component.adexpress.widget.ShakeClickView
 *  com.bytedance.sdk.component.adexpress.widget.WriggleGuideAnimationView
 *  com.bytedance.sdk.component.utils.l
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.adexpress.d;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.interact.a.a;
import com.bytedance.sdk.component.adexpress.dynamic.interact.a.b;
import com.bytedance.sdk.component.adexpress.dynamic.interact.a.c;
import com.bytedance.sdk.component.adexpress.dynamic.interact.a.e;
import com.bytedance.sdk.component.adexpress.dynamic.interact.a.f;
import com.bytedance.sdk.component.adexpress.dynamic.interact.g;
import com.bytedance.sdk.component.adexpress.dynamic.interact.h;
import com.bytedance.sdk.component.adexpress.widget.CircleLongPressView;
import com.bytedance.sdk.component.adexpress.widget.ClickSlideUpShakeView;
import com.bytedance.sdk.component.adexpress.widget.DynamicBrushMaskView;
import com.bytedance.sdk.component.adexpress.widget.RippleView;
import com.bytedance.sdk.component.adexpress.widget.ShakeAnimationView;
import com.bytedance.sdk.component.adexpress.widget.ShakeClickView;
import com.bytedance.sdk.component.adexpress.widget.WriggleGuideAnimationView;
import com.bytedance.sdk.component.utils.l;

public class InteractViewContainer
extends FrameLayout
implements g {
    private Context a;
    private DynamicBaseWidget b;
    private com.bytedance.sdk.component.adexpress.dynamic.b.g c;
    private View d;
    private com.bytedance.sdk.component.adexpress.dynamic.interact.f e;
    private String f;
    private RippleView g;
    private View.OnTouchListener h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private DynamicBrushMaskView n;

    public InteractViewContainer(Context context, DynamicBaseWidget dynamicBaseWidget, com.bytedance.sdk.component.adexpress.dynamic.b.g g2) {
        super(context);
        this.a = context;
        this.b = dynamicBaseWidget;
        this.c = g2;
        this.f();
    }

    public InteractViewContainer(Context context, DynamicBaseWidget dynamicBaseWidget, com.bytedance.sdk.component.adexpress.dynamic.b.g g2, int n2, int n3, int n4, int n5) {
        super(context);
        this.a = context;
        this.b = dynamicBaseWidget;
        this.c = g2;
        this.j = n2;
        this.k = n3;
        this.l = n4;
        this.m = n5;
        this.f();
    }

    private void a(ViewGroup viewGroup) {
        if (this.d == null) {
            return;
        }
        String string2 = this.f;
        string2.hashCode();
        int n2 = -1;
        switch (string2.hashCode()) {
            default: {
                break;
            }
            case 1607: {
                if (!string2.equals((Object)"29")) break;
                n2 = 18;
                break;
            }
            case 1602: {
                if (!string2.equals((Object)"24")) break;
                n2 = 17;
                break;
            }
            case 1600: {
                if (!string2.equals((Object)"22")) break;
                n2 = 16;
                break;
            }
            case 1598: {
                if (!string2.equals((Object)"20")) break;
                n2 = 15;
                break;
            }
            case 1575: {
                if (!string2.equals((Object)"18")) break;
                n2 = 14;
                break;
            }
            case 1574: {
                if (!string2.equals((Object)"17")) break;
                n2 = 13;
                break;
            }
            case 1573: {
                if (!string2.equals((Object)"16")) break;
                n2 = 12;
                break;
            }
            case 1571: {
                if (!string2.equals((Object)"14")) break;
                n2 = 11;
                break;
            }
            case 1570: {
                if (!string2.equals((Object)"13")) break;
                n2 = 10;
                break;
            }
            case 1569: {
                if (!string2.equals((Object)"12")) break;
                n2 = 9;
                break;
            }
            case 1568: {
                if (!string2.equals((Object)"11")) break;
                n2 = 8;
                break;
            }
            case 1567: {
                if (!string2.equals((Object)"10")) break;
                n2 = 7;
                break;
            }
            case 57: {
                if (!string2.equals((Object)"9")) break;
                n2 = 6;
                break;
            }
            case 56: {
                if (!string2.equals((Object)"8")) break;
                n2 = 5;
                break;
            }
            case 55: {
                if (!string2.equals((Object)"7")) break;
                n2 = 4;
                break;
            }
            case 54: {
                if (!string2.equals((Object)"6")) break;
                n2 = 3;
                break;
            }
            case 53: {
                if (!string2.equals((Object)"5")) break;
                n2 = 2;
                break;
            }
            case 50: {
                if (!string2.equals((Object)"2")) break;
                n2 = 1;
                break;
            }
            case 48: {
                if (!string2.equals((Object)"0")) break;
                n2 = 0;
            }
        }
        switch (n2) {
            default: {
                break;
            }
            case 18: {
                View view = this.d;
                if (view != null && view instanceof ClickSlideUpShakeView && ((ClickSlideUpShakeView)view).getShakeView() != null) {
                    ((ClickSlideUpShakeView)this.d).getShakeView().setTag((Object)2);
                }
                this.h = new com.bytedance.sdk.component.adexpress.dynamic.interact.a.d((g)this, this.i);
                break;
            }
            case 16: {
                if (d.b()) {
                    this.h = new com.bytedance.sdk.component.adexpress.dynamic.interact.a.d((g)this, this.i);
                    break;
                }
                this.h = new f((g)this, this.i, viewGroup);
                break;
            }
            case 15: {
                this.h = new a((g)this, this.i, viewGroup);
                break;
            }
            case 14: {
                View view = this.d;
                if (view != null && view instanceof WriggleGuideAnimationView && ((WriggleGuideAnimationView)view).getWriggleLayout() != null) {
                    ((WriggleGuideAnimationView)this.d).getWriggleLayout().setTag((Object)2);
                }
                this.d.setTag((Object)2);
                break;
            }
            case 12: {
                View view = this.d;
                if (view != null && view instanceof ShakeAnimationView && ((ShakeAnimationView)view).getShakeLayout() != null) {
                    ((ShakeAnimationView)this.d).getShakeLayout().setTag((Object)2);
                }
                this.d.setTag((Object)2);
                break;
            }
            case 11: {
                this.h = new b(this, (g)this);
                break;
            }
            case 9: {
                this.h = new c((g)this);
                break;
            }
            case 7: 
            case 10: 
            case 17: {
                this.h = new com.bytedance.sdk.component.adexpress.dynamic.interact.a.d((g)this, this.i);
                break;
            }
            case 6: 
            case 13: {
                this.d.setTag((Object)2);
                break;
            }
            case 5: 
            case 8: {
                this.b.setClipChildren(false);
                this.b.setClipChildren(false);
                ViewGroup viewGroup2 = (ViewGroup)this.b.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.setClipChildren(false);
                    viewGroup2.setClipToPadding(false);
                }
                this.h = new e((g)this);
                break;
            }
            case 3: {
                if (!this.c.V() || TextUtils.isEmpty((CharSequence)this.c.W())) {
                    this.setBackgroundColor(Color.parseColor((String)"#80000000"));
                }
                this.h = new e((g)this);
                break;
            }
            case 2: {
                if (this.c.V() && !TextUtils.isEmpty((CharSequence)this.c.W())) {
                    this.setBackgroundColor(com.bytedance.sdk.component.adexpress.dynamic.b.g.a((String)this.c.W()));
                } else {
                    this.setBackgroundColor(Color.parseColor((String)"#80000000"));
                }
                this.h = new c((g)this);
                break;
            }
            case 1: 
            case 4: {
                this.setBackgroundColor(Color.parseColor((String)"#80000000"));
                this.h = new b(this, (g)this);
                break;
            }
            case 0: {
                this.h = new com.bytedance.sdk.component.adexpress.dynamic.interact.a.d((g)this, this.i);
                this.setBackgroundColor(Color.parseColor((String)"#80000000"));
            }
        }
        View.OnTouchListener onTouchListener = this.h;
        if (onTouchListener != null) {
            this.setOnTouchListener(onTouchListener);
        }
        if (this.g()) {
            this.setOnClickListener((View.OnClickListener)this.b.getDynamicClickListener());
        }
    }

    private void f() {
        com.bytedance.sdk.component.adexpress.dynamic.interact.f f2;
        this.setBackgroundColor(0);
        this.setClipChildren(false);
        this.setClipToPadding(false);
        this.f = this.c.K();
        this.i = this.c.M();
        this.e = f2 = h.a((Context)this.a, (DynamicBaseWidget)this.b, (com.bytedance.sdk.component.adexpress.dynamic.b.g)this.c, (int)this.j, (int)this.k, (int)this.l, (int)this.m);
        if (f2 != null) {
            this.d = f2.d();
            if (TextUtils.equals((CharSequence)this.f, (CharSequence)"6")) {
                this.g = this.c.V() && !TextUtils.isEmpty((CharSequence)this.c.W()) ? new RippleView(this.a, com.bytedance.sdk.component.adexpress.dynamic.b.g.a((String)this.c.W())) : new RippleView(this.a, Color.parseColor((String)"#99000000"));
                FrameLayout frameLayout = new FrameLayout(this.a);
                frameLayout.addView((View)this.g, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
                frameLayout.setClipChildren(true);
                this.addView((View)frameLayout, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
                this.post(new Runnable(){

                    public void run() {
                        InteractViewContainer.this.g.b();
                    }
                });
            }
            if (TextUtils.equals((CharSequence)this.f, (CharSequence)"20")) {
                this.n = (DynamicBrushMaskView)this.e.d();
            }
            this.addView((View)this.e.d());
            this.a(this.e.d());
            this.setVisibility(0);
        }
    }

    private boolean g() {
        if (this.c.U()) {
            return false;
        }
        if (TextUtils.equals((CharSequence)"9", (CharSequence)this.f)) {
            return false;
        }
        if (TextUtils.equals((CharSequence)"16", (CharSequence)this.f)) {
            return false;
        }
        if (TextUtils.equals((CharSequence)"17", (CharSequence)this.f)) {
            return false;
        }
        if (TextUtils.equals((CharSequence)"18", (CharSequence)this.f)) {
            return false;
        }
        if (TextUtils.equals((CharSequence)"20", (CharSequence)this.f)) {
            return false;
        }
        if (TextUtils.equals((CharSequence)"29", (CharSequence)this.f)) {
            return false;
        }
        return !TextUtils.equals((CharSequence)"10", (CharSequence)this.f);
    }

    private void h() {
        if (this.h != null) {
            this.setOnClickListener((View.OnClickListener)this.b.getDynamicClickListener());
            this.performClick();
            this.setVisibility(8);
        }
    }

    public void a() {
        if (TextUtils.equals((CharSequence)this.f, (CharSequence)"6")) {
            RippleView rippleView = this.g;
            if (rippleView != null) {
                rippleView.c();
                this.postDelayed(new Runnable(){

                    public void run() {
                        InteractViewContainer.this.h();
                    }
                }, 300L);
                return;
            }
        } else if (TextUtils.equals((CharSequence)this.f, (CharSequence)"20")) {
            DynamicBrushMaskView dynamicBrushMaskView = this.n;
            if (dynamicBrushMaskView != null) {
                dynamicBrushMaskView.b();
                this.postDelayed(new Runnable(){

                    public void run() {
                        InteractViewContainer.this.h();
                    }
                }, 400L);
                return;
            }
        } else {
            this.h();
        }
    }

    public void b() {
        com.bytedance.sdk.component.adexpress.dynamic.interact.f f2 = this.e;
        if (f2 != null) {
            f2.a();
        }
    }

    public void c() {
        com.bytedance.sdk.component.adexpress.dynamic.interact.f f2 = this.e;
        if (f2 != null) {
            f2.b();
        }
    }

    public void d() {
        View view;
        if (this.d == null) {
            return;
        }
        if (TextUtils.equals((CharSequence)this.f, (CharSequence)"2") && (view = this.d) instanceof CircleLongPressView) {
            ((CircleLongPressView)view).c();
        }
    }

    public void e() {
        View view;
        if (this.d == null) {
            return;
        }
        if (TextUtils.equals((CharSequence)this.f, (CharSequence)"2") && (view = this.d) instanceof CircleLongPressView) {
            ((CircleLongPressView)view).d();
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.sdk.component.adexpress.dynamic.interact.f f2 = this.e;
        if (f2 == null) return;
        try {
            f2.b();
            return;
        }
        catch (Exception exception) {
            l.d((String)exception.getMessage());
        }
    }

}

