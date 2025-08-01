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
 *  java.lang.System
 */
package com.bytedance.sdk.component.adexpress.dynamic.interact.a;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.d;
import com.bytedance.sdk.component.adexpress.dynamic.interact.InteractViewContainer;
import com.bytedance.sdk.component.adexpress.dynamic.interact.g;

public class b
implements View.OnTouchListener {
    private float a;
    private float b;
    private long c;
    private boolean d;
    private InteractViewContainer e;
    private g f;

    public b(InteractViewContainer interactViewContainer, g g2) {
        this.e = interactViewContainer;
        this.f = g2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int n2 = motionEvent.getAction();
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 2) {
                    return true;
                }
                float f2 = motionEvent.getX();
                float f3 = motionEvent.getY();
                if (!(Math.abs((float)(f2 - this.a)) >= e.a(d.a(), 10.0f)) && !(Math.abs((float)(f3 - this.b)) >= e.a(d.a(), 10.0f))) return true;
                this.d = true;
                this.e.e();
                return true;
            }
            if (this.d) {
                return false;
            }
            if (System.currentTimeMillis() - this.c >= 1500L) {
                g g2 = this.f;
                if (g2 == null) return true;
                g2.a();
                return true;
            }
            this.e.e();
            return true;
        }
        this.c = System.currentTimeMillis();
        this.a = motionEvent.getX();
        this.b = motionEvent.getY();
        this.e.d();
        return true;
    }
}

