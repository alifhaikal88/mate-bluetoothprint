/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.RectF
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnTouchListener
 *  android.view.ViewGroup
 *  com.bytedance.sdk.component.adexpress.dynamic.interact.g
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.ref.SoftReference
 */
package com.bytedance.sdk.component.adexpress.dynamic.interact.a;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.dynamic.interact.g;
import com.bytedance.sdk.component.utils.l;
import java.lang.ref.SoftReference;

public class a
implements View.OnTouchListener {
    private static int c = 10;
    private float a;
    private float b;
    private g d;
    private int e = c;
    private RectF f = new RectF();
    private long g = 0L;
    private final int h = 200;
    private final int i = 3;
    private SoftReference<ViewGroup> j = new SoftReference(null);

    public a(g g2, int n2, final ViewGroup viewGroup) {
        this.d = g2;
        if (n2 > 0) {
            this.e = n2;
        }
        if (viewGroup != null) {
            viewGroup.post(new Runnable(){

                public void run() {
                    a.this.j = new SoftReference((Object)viewGroup);
                }
            });
        }
    }

    private RectF a(View view) {
        if (view == null) {
            return new RectF();
        }
        int[] arrn = new int[2];
        view.getLocationOnScreen(arrn);
        return new RectF((float)arrn[0], (float)arrn[1], (float)(arrn[0] + view.getWidth()), (float)(arrn[1] + view.getHeight()));
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        int n2 = motionEvent.getAction();
        if (n2 != 0) {
            if (n2 != 1) {
                return true;
            }
            RectF rectF = this.f;
            if (rectF != null && !rectF.contains(this.a, this.b)) {
                return false;
            }
            float f2 = motionEvent.getRawX();
            float f3 = motionEvent.getRawY();
            float f4 = Math.abs((float)(f2 - this.a));
            float f5 = Math.abs((float)(f3 - this.b));
            int n3 = this.e;
            if (!(f4 < (float)n3) && !(f5 < (float)n3)) {
                g g2 = this.d;
                if (g2 != null) {
                    g2.a();
                    return true;
                }
            } else {
                g g3;
                long l2 = System.currentTimeMillis() - this.g;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("d:");
                stringBuilder.append(l2);
                stringBuilder.append(" a:");
                stringBuilder.append(f4);
                stringBuilder.append(" b:");
                stringBuilder.append(f5);
                l.b("limittouch", stringBuilder.toString());
                if ((l2 < 200L || f4 < 3.0f && f5 < 3.0f) && (g3 = this.d) != null) {
                    g3.a();
                    return true;
                }
            }
        } else {
            this.f = this.a((View)this.j.get());
            this.a = motionEvent.getRawX();
            this.b = motionEvent.getRawY();
            this.g = System.currentTimeMillis();
        }
        return true;
    }

}

