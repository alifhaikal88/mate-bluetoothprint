/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnTouchListener
 *  com.bytedance.sdk.component.adexpress.dynamic.interact.g
 *  java.lang.Math
 *  java.lang.Object
 */
package com.bytedance.sdk.component.adexpress.dynamic.interact.a;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.interact.g;

public class e
implements View.OnTouchListener {
    private static int c = 10;
    private float a;
    private float b;
    private boolean d;
    private g e;

    public e(g g2) {
        this.e = g2;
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
                    if (n2 != 3) {
                        return true;
                    }
                    this.d = false;
                    return true;
                }
                float f2 = motionEvent.getX();
                float f3 = motionEvent.getY();
                if (!(Math.abs((float)(f2 - this.a)) >= (float)c) && !(Math.abs((float)(f3 - this.b)) >= (float)c)) return true;
                this.d = true;
                return true;
            }
            if (this.d) {
                this.d = false;
                return false;
            }
            float f4 = motionEvent.getX();
            float f5 = motionEvent.getY();
            if (!(Math.abs((float)(f4 - this.a)) >= (float)c) && !(Math.abs((float)(f5 - this.b)) >= (float)c)) {
                g g2 = this.e;
                if (g2 == null) return true;
                g2.a();
                return true;
            }
            this.d = false;
            return true;
        }
        this.a = motionEvent.getX();
        this.b = motionEvent.getY();
        return true;
    }
}

