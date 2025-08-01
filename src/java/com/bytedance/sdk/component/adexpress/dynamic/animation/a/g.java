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
import java.util.ArrayList;
import java.util.List;

public class g
extends d {
    public g(View view, com.bytedance.sdk.component.adexpress.dynamic.b.a a2) {
        super(view, a2);
    }

    @Override
    List<ObjectAnimator> a() {
        ObjectAnimator objectAnimator = ObjectAnimator.ofFloat((Object)this.c, (String)"rippleValue", (float[])new float[]{0.0f, 1.0f}).setDuration((long)((int)(1000.0 * this.b.j())));
        ((ViewGroup)this.c.getParent()).setClipChildren(false);
        ((ViewGroup)this.c.getParent().getParent()).setClipChildren(false);
        ((ViewGroup)this.c.getParent().getParent().getParent()).setClipChildren(false);
        this.c.setTag(a.e, (Object)this.b.h());
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)this.a(objectAnimator));
        return arrayList;
    }
}

