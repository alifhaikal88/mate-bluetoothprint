/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.ObjectAnimator
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewParent
 *  android.widget.ImageView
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
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.dynamic.animation.a.d;
import com.bytedance.sdk.component.adexpress.dynamic.b.a;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicImageView;
import java.util.ArrayList;
import java.util.List;

public class l
extends d {
    public l(View view, a a2) {
        super(view, a2);
    }

    @Override
    List<ObjectAnimator> a() {
        if (this.c instanceof ImageView && this.c.getParent() instanceof DynamicImageView) {
            this.c = (View)this.c.getParent();
            ((ViewGroup)this.c).setClipChildren(true);
            ((ViewGroup)this.c.getParent()).setClipChildren(true);
        }
        ObjectAnimator objectAnimator = ObjectAnimator.ofFloat((Object)this.c, (String)"stretchValue", (float[])new float[]{0.0f, 1.0f}).setDuration((long)((int)(1000.0 * this.b.j())));
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)this.a(objectAnimator));
        return arrayList;
    }
}

