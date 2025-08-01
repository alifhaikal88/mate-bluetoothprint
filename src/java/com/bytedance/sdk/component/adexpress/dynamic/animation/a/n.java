/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.ObjectAnimator
 *  android.content.Context
 *  android.view.View
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package com.bytedance.sdk.component.adexpress.dynamic.animation.a;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.c.b;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.dynamic.animation.a.d;
import com.bytedance.sdk.component.adexpress.dynamic.b.a;
import java.util.ArrayList;
import java.util.List;

public class n
extends d {
    public n(View view, a a2) {
        super(view, a2);
    }

    @Override
    List<ObjectAnimator> a() {
        float f2;
        float f3 = e.a(com.bytedance.sdk.component.adexpress.d.a(), this.b.f());
        float f4 = e.a(com.bytedance.sdk.component.adexpress.d.a(), this.b.g());
        boolean bl = "reverse".equals((Object)this.b.p());
        float f5 = 0.0f;
        if (bl) {
            f5 = f3;
            f2 = f4;
            f3 = 0.0f;
            f4 = 0.0f;
        } else {
            f2 = 0.0f;
        }
        if (b.a(this.c.getContext())) {
            f3 = -f3;
            f5 = -f5;
        }
        this.c.setTranslationX(f3);
        this.c.setTranslationY(f4);
        ObjectAnimator objectAnimator = ObjectAnimator.ofFloat((Object)this.c, (String)"translationX", (float[])new float[]{f3, f5}).setDuration((long)((int)(1000.0 * this.b.j())));
        ObjectAnimator objectAnimator2 = ObjectAnimator.ofFloat((Object)this.c, (String)"translationY", (float[])new float[]{f4, f2}).setDuration((long)((int)(1000.0 * this.b.j())));
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)this.a(objectAnimator));
        arrayList.add((Object)this.a(objectAnimator2));
        return arrayList;
    }
}

