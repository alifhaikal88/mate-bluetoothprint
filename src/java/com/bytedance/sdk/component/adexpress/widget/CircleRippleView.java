/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Canvas
 *  android.graphics.Color
 *  android.graphics.LinearGradient
 *  android.graphics.Paint
 *  android.graphics.Paint$Style
 *  android.graphics.Shader
 *  android.graphics.Shader$TileMode
 *  android.util.AttributeSet
 *  android.view.View
 *  android.view.View$MeasureSpec
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

public class CircleRippleView
extends View {
    private int a = -1;
    private int b = -65536;
    private float c = 18.0f;
    private int d = 3;
    private float e = 50.0f;
    private int f = 2;
    private boolean g = false;
    private List<Integer> h = new ArrayList();
    private List<Integer> i = new ArrayList();
    private Paint j;
    private Paint k;
    private float l;
    private float m;
    private int n = 24;

    public CircleRippleView(Context context) {
        this(context, null);
    }

    public CircleRippleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public CircleRippleView(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
        this.c();
    }

    private void c() {
        Paint paint;
        Paint paint2;
        this.j = paint2 = new Paint();
        paint2.setAntiAlias(true);
        this.j.setStrokeWidth((float)this.n);
        this.h.add((Object)255);
        this.i.add((Object)0);
        this.k = paint = new Paint();
        paint.setAntiAlias(true);
        this.k.setColor(Color.parseColor((String)"#0FFFFFFF"));
        this.k.setStyle(Paint.Style.FILL);
    }

    public void a() {
        this.g = true;
        this.invalidate();
    }

    public void b() {
        this.g = false;
        this.i.clear();
        this.h.clear();
        this.h.add((Object)255);
        this.i.add((Object)0);
        this.invalidate();
    }

    public void invalidate() {
        if (this.hasWindowFocus()) {
            super.invalidate();
        }
    }

    public void onDraw(Canvas canvas) {
        int n2;
        Paint paint = this.j;
        LinearGradient linearGradient = new LinearGradient(this.l, 0.0f, this.m, (float)this.getMeasuredHeight(), -1, 16777215, Shader.TileMode.CLAMP);
        paint.setShader((Shader)linearGradient);
        int n3 = 0;
        do {
            int n4 = this.h.size();
            n2 = 1;
            if (n3 >= n4) break;
            Integer n5 = (Integer)this.h.get(n3);
            this.j.setAlpha(n5.intValue());
            Integer n6 = (Integer)this.i.get(n3);
            if (this.c + (float)n6.intValue() < this.e) {
                canvas.drawCircle(this.l, this.m, this.c + (float)n6.intValue(), this.j);
            }
            if (n5 > 0 && (float)n6.intValue() < this.e) {
                List<Integer> list = this.h;
                if (n5 - this.f > 0) {
                    n2 = n5 - 3 * this.f;
                }
                list.set(n3, (Object)n2);
                this.i.set(n3, (Object)(n6 + this.f));
            }
            ++n3;
        } while (true);
        List<Integer> list = this.i;
        if ((float)((Integer)list.get(list.size() - n2)).intValue() >= this.e / (float)this.d) {
            this.h.add((Object)255);
            this.i.add((Object)0);
        }
        if (this.i.size() >= 3) {
            this.i.remove(0);
            this.h.remove(0);
        }
        this.j.setAlpha(255);
        this.j.setColor(this.b);
        canvas.drawCircle(this.l, this.m, this.c, this.k);
        if (this.g) {
            this.invalidate();
        }
    }

    protected void onMeasure(int n2, int n3) {
        super.onMeasure(n2, n3);
        int n4 = View.MeasureSpec.getSize((int)n2);
        int n5 = View.MeasureSpec.getSize((int)n3);
        this.setMeasuredDimension(Math.min((int)n4, (int)n5), Math.min((int)n4, (int)n5));
    }

    protected void onSizeChanged(int n2, int n3, int n4, int n5) {
        float f2;
        float f3;
        super.onSizeChanged(n2, n3, n4, n5);
        this.l = f2 = (float)n2 / 2.0f;
        this.m = (float)n3 / 2.0f;
        this.e = f3 = f2 - (float)this.n / 2.0f;
        this.c = f3 / 4.0f;
    }

    public void onWindowFocusChanged(boolean bl) {
        super.onWindowFocusChanged(bl);
        if (bl) {
            this.invalidate();
        }
    }

    public void setColor(int n2) {
        this.a = n2;
    }

    public void setCoreColor(int n2) {
        this.b = n2;
    }

    public void setCoreRadius(int n2) {
        this.c = n2;
    }

    public void setDiffuseSpeed(int n2) {
        this.f = n2;
    }

    public void setDiffuseWidth(int n2) {
        this.d = n2;
    }

    public void setMaxWidth(int n2) {
        this.e = n2;
    }
}

