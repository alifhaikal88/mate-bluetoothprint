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
import com.bytedance.sdk.component.adexpress.dynamic.a;
import com.bytedance.sdk.component.adexpress.dynamic.animation.a.d;
import java.util.ArrayList;
import java.util.List;

public class k
extends d {
    public k(View view, com.bytedance.sdk.component.adexpress.dynamic.b.a a2) {
        super(view, a2);
    }

    @Override
    List<ObjectAnimator> a() {
        boolean bl;
        boolean bl2;
        this.c.setTag(a.b, (Object)this.b.d());
        if (this.c != null && b.a(this.c.getContext())) {
            bl2 = true;
            bl = false;
        } else {
            bl2 = false;
            bl = true;
        }
        View view = this.c;
        float[] arrf = new float[]{(float)bl2, (float)bl};
        ObjectAnimator objectAnimator = ObjectAnimator.ofFloat((Object)view, (String)"shineValue", (float[])arrf).setDuration((long)((int)(1000.0 * this.b.j())));
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)this.a(objectAnimator));
        return arrayList;
    }
}

