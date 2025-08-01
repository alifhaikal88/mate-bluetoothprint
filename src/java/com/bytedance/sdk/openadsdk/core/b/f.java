/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.SparseArray
 *  android.view.MotionEvent
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.System
 */
package com.bytedance.sdk.openadsdk.core.b;

import android.util.SparseArray;
import android.view.MotionEvent;
import com.bytedance.sdk.openadsdk.core.b.c;
import com.bytedance.sdk.openadsdk.core.o;

public class f {
    public static int j = 8;
    private static float m;
    private static float n;
    private static float o;
    private static float p;
    private static long q;
    public float a = -1.0f;
    public float b = -1.0f;
    public float c = -1.0f;
    public float d = -1.0f;
    public long e = -1L;
    public long f = -1L;
    public int g = -1;
    public int h = -1024;
    public int i = -1;
    public boolean k = true;
    public SparseArray<c.a> l = new SparseArray();
    private int r = 0;
    private int s = 0;

    static {
        if (o.a() != null) {
            j = o.b();
        }
        m = 0.0f;
        n = 0.0f;
        o = 0.0f;
        p = 0.0f;
        q = 0L;
    }

    public void a(MotionEvent motionEvent) {
        int n2;
        this.h = motionEvent.getDeviceId();
        this.g = motionEvent.getToolType(0);
        this.i = motionEvent.getSource();
        int n3 = motionEvent.getActionMasked();
        int n4 = 1;
        if (n3 != 0) {
            if (n3 != n4) {
                if (n3 != 2) {
                    n2 = n3 != 3 ? -1 : 4;
                } else {
                    int n5;
                    float f2;
                    m = motionEvent.getX();
                    n = motionEvent.getY();
                    if (System.currentTimeMillis() - q <= 200L || !((f2 = (o += Math.abs((float)(motionEvent.getX() - m)))) > (float)(n5 = j)) && !((p += Math.abs((float)(motionEvent.getY() - n))) > (float)n5)) {
                        n4 = 2;
                    }
                    this.c = motionEvent.getRawX();
                    this.d = motionEvent.getRawY();
                    if (Math.abs((float)(this.c - (float)this.r)) >= (float)j || Math.abs((float)(this.d - (float)this.s)) >= (float)j) {
                        this.k = false;
                    }
                    n2 = n4;
                }
            } else {
                this.c = motionEvent.getRawX();
                this.d = motionEvent.getRawY();
                this.f = System.currentTimeMillis();
                if (Math.abs((float)(this.c - (float)this.r)) >= (float)j || Math.abs((float)(this.d - (float)this.s)) >= (float)j) {
                    this.k = false;
                }
                n2 = 3;
            }
        } else {
            this.r = (int)motionEvent.getRawX();
            this.s = (int)motionEvent.getRawY();
            this.a = motionEvent.getRawX();
            this.b = motionEvent.getRawY();
            this.e = System.currentTimeMillis();
            this.g = motionEvent.getToolType(0);
            this.h = motionEvent.getDeviceId();
            this.i = motionEvent.getSource();
            q = System.currentTimeMillis();
            this.k = n4;
            n2 = 0;
        }
        SparseArray<c.a> sparseArray = this.l;
        int n6 = motionEvent.getActionMasked();
        c.a a2 = new c.a(n2, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis());
        sparseArray.put(n6, (Object)a2);
    }
}

