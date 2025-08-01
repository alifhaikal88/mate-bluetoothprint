/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnTouchListener
 *  java.lang.Math
 *  java.lang.Object
 */
package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.ad;

public class d {
    private final a a;
    private final boolean b = false;
    private boolean c = false;
    private float d;
    private float e;
    private int f;
    private int g;
    private boolean h = true;
    private boolean i = false;
    private final View.OnTouchListener j = new View.OnTouchListener(){

        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (d.this.a.w()) {
                return true ^ d.this.c;
            }
            float f2 = motionEvent.getX();
            float f3 = motionEvent.getY();
            int n2 = motionEvent.getAction();
            if (n2 != 0) {
                if (n2 != 1) {
                    if (n2 == 3) {
                        d.this.k = false;
                    }
                } else {
                    if (Math.abs((float)(f2 - (float)d.this.f)) > 20.0f || Math.abs((float)(f3 - (float)d.this.g)) > 20.0f) {
                        d.this.h = false;
                    }
                    d.this.h = true;
                    d.this.i = false;
                    d.this.d = 0.0f;
                    d.this.e = 0.0f;
                    d.this.f = 0;
                    if (d.this.a != null) {
                        d.this.a.a(view, d.this.h);
                    }
                    d.this.k = false;
                }
            } else {
                d d2 = d.this;
                d2.k = d2.a(motionEvent);
                d.this.d = f2;
                d.this.e = f3;
                d.this.f = (int)f2;
                d.this.g = (int)f3;
                d.this.h = true;
                if (d.this.a != null && d.this.c) {
                    d.this.a.a(view, true);
                }
            }
            return true ^ d.this.c;
        }
    };
    private boolean k;

    public d(a a2) {
        this.a = a2;
    }

    private boolean a(MotionEvent motionEvent) {
        boolean bl;
        block2 : {
            block3 : {
                float f2;
                int n2 = motionEvent.getActionMasked();
                bl = false;
                if (n2 != 0) break block2;
                int n3 = ad.c(o.a().getApplicationContext());
                int n4 = ad.d(o.a().getApplicationContext());
                float f3 = motionEvent.getRawX();
                float f4 = motionEvent.getRawY();
                float f5 = n3;
                if (f3 <= f5 * 0.01f || f3 >= f5 * 0.99f || f4 <= 0.01f * (f2 = (float)n4)) break block3;
                float f6 = f4 FCMPL f2 * 0.99f;
                bl = false;
                if (f6 < 0) break block2;
            }
            bl = true;
        }
        return bl;
    }

    public void a(View view) {
        if (view != null) {
            view.setOnTouchListener(this.j);
        }
    }

    public void a(boolean bl) {
        this.c = bl;
    }

    public static interface a {
        public void a(View var1, boolean var2);

        public boolean w();
    }

}

