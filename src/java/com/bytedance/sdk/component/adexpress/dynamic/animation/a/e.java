/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.ObjectAnimator
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package com.bytedance.sdk.component.adexpress.dynamic.animation.a;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.dynamic.animation.a.d;
import com.bytedance.sdk.component.adexpress.dynamic.b.a;
import java.util.ArrayList;
import java.util.List;

public class e
extends d {
    public e(View view, a a2) {
        super(view, a2);
    }

    @Override
    List<ObjectAnimator> a() {
        int n2 = this.c.getLayoutParams().width;
        View view = this.c;
        float f2 = n2;
        view.setTranslationX(f2);
        ObjectAnimator objectAnimator = ObjectAnimator.ofFloat((Object)this.c, (String)"translationX", (float[])new float[]{f2, 0.0f}).setDuration((long)((int)(1000.0 * this.b.j())));
        ObjectAnimator objectAnimator2 = ObjectAnimator.ofFloat((Object)this.c, (String)"alpha", (float[])new float[]{0.0f, 1.0f}).setDuration((long)((int)(1000.0 * this.b.j())));
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)this.a(objectAnimator));
        arrayList.add((Object)this.a(objectAnimator2));
        return arrayList;
    }
}

