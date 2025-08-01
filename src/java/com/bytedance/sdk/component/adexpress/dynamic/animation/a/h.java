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
import com.bytedance.sdk.component.adexpress.dynamic.b.a;
import java.util.ArrayList;
import java.util.List;

public class h
extends d {
    public h(View view, a a2) {
        super(view, a2);
    }

    @Override
    List<ObjectAnimator> a() {
        ObjectAnimator objectAnimator = ObjectAnimator.ofFloat((Object)this.c, (String)"rotation", (float[])new float[]{0.0f, 360.0f}).setDuration((long)((int)(1000.0 * this.b.j())));
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)this.a(objectAnimator));
        return arrayList;
    }
}

