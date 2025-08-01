/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnTouchListener
 *  com.bytedance.sdk.component.adexpress.d
 *  com.bytedance.sdk.component.adexpress.dynamic.interact.g
 *  java.lang.Math
 *  java.lang.Object
 */
package com.bytedance.sdk.component.adexpress.dynamic.interact.a;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.d;
import com.bytedance.sdk.component.adexpress.dynamic.interact.g;

public class c
implements View.OnTouchListener {
    private float a;
    private float b;
    private boolean c;
    private g d;
    private int e = 5;

    public c(g g2) {
        this(g2, 5);
    }

    public c(g g2, int n2) {
        this.d = g2;
        if (n2 > 0) {
            this.e = n2;
        }
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        int n2 = motionEvent.getAction();
        if (n2 != 0) {
            if (n2 != 1) {
                float f2;
                if (n2 != 2) {
                    return true;
                }
                this.b = f2 = motionEvent.getX();
                if (Math.abs((float)(f2 - this.a)) > 10.0f) {
                    this.c = true;
                    return true;
                }
            } else {
                g g2;
                if (!this.c) {
                    return false;
                }
                int n3 = e.b(d.a(), Math.abs((float)(this.b - this.a)));
                if (this.b > this.a && n3 > this.e && (g2 = this.d) != null) {
                    g2.a();
                    return true;
                }
            }
        } else {
            this.a = motionEvent.getX();
        }
        return true;
    }
}

