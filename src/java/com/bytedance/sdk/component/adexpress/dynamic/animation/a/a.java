/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.ObjectAnimator
 *  android.view.View
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package com.bytedance.sdk.component.adexpress.dynamic.animation.a;

import android.animation.ObjectAnimator;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.animation.a.d;
import java.util.ArrayList;
import java.util.List;

public class a
extends d {
    public a(View view, com.bytedance.sdk.component.adexpress.dynamic.b.a a2) {
        super(view, a2);
    }

    @Override
    List<ObjectAnimator> a() {
        float f2 = (float)this.b.r() / 100.0f;
        float f3 = (float)this.b.s() / 100.0f;
        if ("reverse".equals((Object)this.b.p()) && this.b.n() <= 0.0) {
            float f4 = f3;
            f3 = f2;
            f2 = f4;
        }
        this.c.setAlpha(f2);
        ObjectAnimator objectAnimator = ObjectAnimator.ofFloat((Object)this.c, (String)"alpha", (float[])new float[]{f2, f3}).setDuration((long)((int)(1000.0 * this.b.j())));
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)this.a(objectAnimator));
        return arrayList;
    }
}

