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
import com.bytedance.sdk.component.adexpress.dynamic.a;
import com.bytedance.sdk.component.adexpress.dynamic.animation.a.d;
import java.util.ArrayList;
import java.util.List;

public class f
extends d {
    public f(View view, com.bytedance.sdk.component.adexpress.dynamic.b.a a2) {
        super(view, a2);
    }

    @Override
    List<ObjectAnimator> a() {
        this.c.setTag(a.c, (Object)this.b.c());
        ObjectAnimator objectAnimator = ObjectAnimator.ofFloat((Object)this.c, (String)"marqueeValue", (float[])new float[]{0.0f, 1.0f}).setDuration((long)((int)(1000.0 * this.b.j())));
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)this.a(objectAnimator));
        return arrayList;
    }
}

