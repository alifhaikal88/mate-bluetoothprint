/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.Animator
 *  android.animation.Animator$AnimatorListener
 *  android.animation.ObjectAnimator
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.widget.ImageView
 *  com.bytedance.sdk.component.adexpress.dynamic.animation.a.d
 *  com.bytedance.sdk.component.adexpress.dynamic.b.a
 *  com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package com.bytedance.sdk.component.adexpress.dynamic.animation.a;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.dynamic.animation.a.d;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import java.util.ArrayList;
import java.util.List;

public class i
extends d {
    private a d;
    private float e;
    private float f;

    public i(View view, com.bytedance.sdk.component.adexpress.dynamic.b.a a2) {
        super(view, a2);
    }

    List<ObjectAnimator> a() {
        int n2;
        String string;
        if (this.c instanceof ImageView && this.c.getParent() instanceof DynamicBaseWidget) {
            this.c = (View)this.c.getParent();
        }
        this.c.setAlpha(0.0f);
        ObjectAnimator objectAnimator = ObjectAnimator.ofFloat((Object)this.c, (String)"alpha", (float[])new float[]{0.0f, 1.0f}).setDuration((long)((int)(1000.0 * this.b.j())));
        this.d = new a(this.c);
        final int n3 = this.c.getLayoutParams().height;
        this.e = n3;
        this.f = this.c.getLayoutParams().width;
        if (!"left".equals((Object)this.b.a()) && !"right".equals((Object)this.b.a())) {
            string = "height";
            n2 = n3;
        } else {
            n2 = (int)this.f;
            string = "width";
        }
        ObjectAnimator objectAnimator2 = ObjectAnimator.ofInt((Object)this.d, (String)string, (int[])new int[]{0, n2}).setDuration((long)((int)(1000.0 * this.b.j())));
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)this.a(objectAnimator));
        arrayList.add((Object)this.a(objectAnimator2));
        ((ObjectAnimator)arrayList.get(0)).addListener(new Animator.AnimatorListener(){

            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationEnd(Animator animator) {
                i.this.d.a(n3);
            }

            public void onAnimationEnd(Animator animator, boolean bl) {
            }

            public void onAnimationRepeat(Animator animator) {
            }

            public void onAnimationStart(Animator animator) {
            }

            public void onAnimationStart(Animator animator, boolean bl) {
            }
        });
        return arrayList;
    }

    private class a {
        private View b;

        public a(View view) {
            this.b = view;
        }

        public void a(int n2) {
            if ("top".equals((Object)i.this.b.a())) {
                if (i.this.c instanceof ViewGroup) {
                    for (int i2 = 0; i2 < ((ViewGroup)i.this.c).getChildCount(); ++i2) {
                        ((ViewGroup)i.this.c).getChildAt(i2).setTranslationY((float)n2 - i.this.e);
                    }
                }
                i.this.c.setTranslationY(i.this.e - (float)n2);
                return;
            }
            ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
            layoutParams.height = n2;
            this.b.setLayoutParams(layoutParams);
            this.b.requestLayout();
        }
    }

}

