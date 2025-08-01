/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.ObjectAnimator
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewParent
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package com.bytedance.sdk.component.adexpress.dynamic.animation.a;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.sdk.component.adexpress.dynamic.a;
import com.bytedance.sdk.component.adexpress.dynamic.animation.a.d;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import java.util.ArrayList;
import java.util.List;

public class j
extends d {
    public j(View view, com.bytedance.sdk.component.adexpress.dynamic.b.a a2) {
        super(view, a2);
        ViewGroup viewGroup = (ViewGroup)view.getParent();
        if (viewGroup != null) {
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            ViewGroup viewGroup2 = (ViewGroup)viewGroup.getParent();
            if (viewGroup2 != null && viewGroup2 instanceof DynamicBaseWidget) {
                viewGroup2.setClipChildren(false);
                viewGroup2.setClipToPadding(false);
                ViewGroup viewGroup3 = (ViewGroup)viewGroup2.getParent();
                if (viewGroup3 != null && viewGroup3 instanceof DynamicBaseWidget) {
                    viewGroup3.setClipChildren(false);
                    viewGroup3.setClipToPadding(false);
                }
            }
        }
    }

    @Override
    List<ObjectAnimator> a() {
        float f2;
        float f3 = (float)this.b.k();
        float f4 = (float)this.b.l();
        String string = this.b.p();
        boolean bl = "reverse".equals((Object)string);
        float f5 = 1.0f;
        if (!bl && !"alternate-reverse".equals((Object)string)) {
            f5 = f3;
            f2 = f4;
            f3 = 1.0f;
            f4 = 1.0f;
        } else {
            f2 = 1.0f;
        }
        this.c.setTag(a.d, (Object)this.b.b());
        ObjectAnimator objectAnimator = ObjectAnimator.ofFloat((Object)this.c, (String)"scaleX", (float[])new float[]{f3, f5}).setDuration((long)((int)(1000.0 * this.b.j())));
        ObjectAnimator objectAnimator2 = ObjectAnimator.ofFloat((Object)this.c, (String)"scaleY", (float[])new float[]{f4, f2}).setDuration((long)((int)(1000.0 * this.b.j())));
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)this.a(objectAnimator));
        arrayList.add((Object)this.a(objectAnimator2));
        return arrayList;
    }
}

