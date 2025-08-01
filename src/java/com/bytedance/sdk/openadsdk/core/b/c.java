/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Point
 *  android.util.SparseArray
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnTouchListener
 *  android.view.ViewGroup
 *  android.view.ViewParent
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.System
 */
package com.bytedance.sdk.openadsdk.core.b;

import android.graphics.Point;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.sdk.openadsdk.core.b.b;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.settings.k;

public abstract class c
implements View.OnClickListener,
View.OnTouchListener {
    protected static int C = 8;
    private static float a;
    private static float b;
    private static float c;
    private static float d;
    private static long e;
    protected int A = -1024;
    protected int B = -1;
    protected boolean D = true;
    protected View E;
    public SparseArray<a> F = new SparseArray();
    private int f = 0;
    private int g = 0;
    protected float t = -1.0f;
    protected float u = -1.0f;
    protected float v = -1.0f;
    protected float w = -1.0f;
    protected long x = -1L;
    protected long y = -1L;
    protected int z = -1;

    static {
        if (o.a() != null) {
            C = o.b();
        }
        a = 0.0f;
        b = 0.0f;
        c = 0.0f;
        d = 0.0f;
        e = 0L;
    }

    private boolean a(View view, Point point) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup)view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); ++i2) {
                View view2 = viewGroup.getChildAt(i2);
                if (b.c(view2)) {
                    int[] arrn = new int[2];
                    view2.getLocationOnScreen(arrn);
                    boolean bl = view.isShown();
                    boolean bl2 = false;
                    if (bl) {
                        int n2 = point.x;
                        int n3 = arrn[0];
                        bl2 = false;
                        if (n2 >= n3) {
                            int n4 = point.x;
                            int n5 = arrn[0] + view2.getWidth();
                            bl2 = false;
                            if (n4 <= n5) {
                                int n6 = point.y;
                                int n7 = arrn[1];
                                bl2 = false;
                                if (n6 >= n7) {
                                    int n8 = point.y;
                                    int n9 = arrn[1] + view2.getHeight();
                                    bl2 = false;
                                    if (n8 <= n9) {
                                        bl2 = true;
                                    }
                                }
                            }
                        }
                    }
                    return bl2;
                }
                if (!this.a(view2, point)) continue;
                return true;
            }
        }
        return false;
    }

    protected abstract void a(View var1, float var2, float var3, float var4, float var5, SparseArray<a> var6, boolean var7);

    public boolean g() {
        return this.D;
    }

    public void onClick(View view) {
        if (!k.a()) {
            return;
        }
        this.a(view, this.t, this.u, this.v, this.w, this.F, this.D);
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        int n2;
        this.A = motionEvent.getDeviceId();
        this.z = motionEvent.getToolType(0);
        this.B = motionEvent.getSource();
        int n3 = motionEvent.getActionMasked();
        if (n3 != 0) {
            if (n3 != 1) {
                if (n3 != 2) {
                    n2 = n3 != 3 ? -1 : 4;
                } else {
                    float f2;
                    int n4;
                    a = motionEvent.getX();
                    b = motionEvent.getY();
                    int n5 = System.currentTimeMillis() - e > 200L && ((f2 = (c += Math.abs((float)(motionEvent.getX() - a)))) > (float)(n4 = C) || (d += Math.abs((float)(motionEvent.getY() - b))) > (float)n4) ? 1 : 2;
                    this.v = motionEvent.getRawX();
                    this.w = motionEvent.getRawY();
                    if (Math.abs((float)(this.v - (float)this.f)) >= (float)C || Math.abs((float)(this.w - (float)this.g)) >= (float)C) {
                        this.D = false;
                    }
                    n2 = n5;
                }
            } else {
                this.v = motionEvent.getRawX();
                this.w = motionEvent.getRawY();
                this.y = System.currentTimeMillis();
                if (Math.abs((float)(this.v - (float)this.f)) >= (float)C || Math.abs((float)(this.w - (float)this.g)) >= (float)C) {
                    this.D = false;
                }
                Point point = new Point((int)this.v, (int)this.w);
                if (view != null && !b.c(view) && this.a((View)view.getParent(), point)) {
                    return true;
                }
                n2 = 3;
            }
        } else {
            this.f = (int)motionEvent.getRawX();
            this.g = (int)motionEvent.getRawY();
            this.t = motionEvent.getRawX();
            this.u = motionEvent.getRawY();
            this.x = System.currentTimeMillis();
            this.z = motionEvent.getToolType(0);
            this.A = motionEvent.getDeviceId();
            this.B = motionEvent.getSource();
            e = System.currentTimeMillis();
            this.D = true;
            this.E = view;
            n2 = 0;
        }
        SparseArray<a> sparseArray = this.F;
        int n6 = motionEvent.getActionMasked();
        a a2 = new a(n2, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis());
        sparseArray.put(n6, (Object)a2);
        return false;
    }

    public static class a {
        public int a = -1;
        public double b = -1.0;
        public double c = -1.0;
        public long d = -1L;

        public a(int n2, double d2, double d3, long l2) {
            this.a = n2;
            this.b = d2;
            this.c = d3;
            this.d = l2;
        }
    }

}

