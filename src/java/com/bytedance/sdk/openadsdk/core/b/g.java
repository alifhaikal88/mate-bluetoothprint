/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.SparseArray
 *  android.view.MotionEvent
 *  android.view.View
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.core.b;

import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.b.c;
import com.bytedance.sdk.openadsdk.core.g.a;
import com.bytedance.sdk.openadsdk.utils.i;

public abstract class g
extends c {
    private final String a;
    private final a b;
    private c c;

    public g(String string, a a2) {
        this(string, a2, null);
    }

    public g(String string, a a2, c c2) {
        this.a = string;
        this.b = a2;
        this.c = c2;
    }

    public abstract void a();

    @Override
    protected void a(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, boolean bl) {
        c c2;
        a a2 = this.b;
        if (a2 != null) {
            a2.e(this.a);
        }
        if (view != null) {
            if (view.getId() == i.c) {
                view.setTag(570425345, (Object)"VAST_TITLE");
            } else if (view.getId() == i.g) {
                view.setTag(570425345, (Object)"VAST_DESCRIPTION");
            } else {
                view.setTag(570425345, (Object)this.a);
            }
        }
        if ((c2 = this.c) != null) {
            c2.x = this.x;
            this.c.y = this.y;
            this.c.z = this.z;
            this.c.A = this.z;
            this.c.B = this.z;
            this.c.a(view, f2, f3, f4, f5, sparseArray, bl);
        }
        this.a();
    }

    public void a(c c2) {
        this.c = c2;
    }

    @Override
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return super.onTouch(view, motionEvent);
    }
}

