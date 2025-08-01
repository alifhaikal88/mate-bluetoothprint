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
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.dynamic.animation.a.d;
import com.bytedance.sdk.component.adexpress.dynamic.b.a;
import java.util.ArrayList;
import java.util.List;

public class o
extends d {
    public o(View view, a a2) {
        super(view, a2);
    }

    @Override
    List<ObjectAnimator> a() {
        View view = this.c;
        float[] arrf = new float[]{0.0f, e.a(com.bytedance.sdk.component.adexpress.d.a(), 20.0f), 0.0f, -e.a(com.bytedance.sdk.component.adexpress.d.a(), 20.0f), 0.0f};
        ObjectAnimator objectAnimator = ObjectAnimator.ofFloat((Object)view, (String)"translationX", (float[])arrf).setDuration((long)((int)(1000.0 * this.b.j())));
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)this.a(objectAnimator));
        return arrayList;
    }
}

