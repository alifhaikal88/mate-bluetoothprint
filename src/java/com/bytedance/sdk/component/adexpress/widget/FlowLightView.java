/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.Bitmap
 *  android.graphics.BitmapFactory
 *  android.graphics.Canvas
 *  android.graphics.Color
 *  android.graphics.LinearGradient
 *  android.graphics.Paint
 *  android.graphics.PorterDuff
 *  android.graphics.PorterDuff$Mode
 *  android.graphics.PorterDuffXfermode
 *  android.graphics.Rect
 *  android.graphics.Shader
 *  android.graphics.Shader$TileMode
 *  android.graphics.Xfermode
 *  android.view.View
 *  com.bytedance.sdk.component.utils.s
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 */
package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Xfermode;
import android.view.View;
import com.bytedance.sdk.component.utils.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class FlowLightView
extends View {
    Rect a;
    Rect b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int[] i;
    private Bitmap j;
    private Paint k;
    private Xfermode l;
    private PorterDuff.Mode m = PorterDuff.Mode.DST_IN;
    private LinearGradient n;
    private final List<a> o = new ArrayList();

    public FlowLightView(Context context) {
        super(context);
        this.a();
    }

    private void a() {
        int n2;
        this.c = s.d((Context)this.getContext(), (String)"tt_splash_unlock_image_arrow");
        this.d = Color.parseColor((String)"#00ffffff");
        this.e = Color.parseColor((String)"#ffffffff");
        this.f = n2 = Color.parseColor((String)"#00ffffff");
        this.g = 10;
        this.h = 40;
        int[] arrn = new int[]{this.d, this.e, n2};
        this.i = arrn;
        this.setLayerType(1, null);
        this.k = new Paint(1);
        this.j = BitmapFactory.decodeResource((Resources)this.getResources(), (int)this.c);
        this.l = new PorterDuffXfermode(this.m);
    }

    public void a(int n2) {
        this.o.add((Object)new a(n2));
        this.postInvalidate();
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawBitmap(this.j, this.a, this.b, this.k);
        canvas.save();
        Iterator iterator = this.o.iterator();
        while (iterator.hasNext()) {
            LinearGradient linearGradient;
            a a2 = (a)iterator.next();
            this.n = linearGradient = new LinearGradient((float)a2.b, 0.0f, (float)(a2.b + this.h), (float)this.g, this.i, null, Shader.TileMode.CLAMP);
            this.k.setColor(-1);
            this.k.setShader((Shader)this.n);
            canvas.drawRect(0.0f, 0.0f, (float)this.getWidth(), (float)this.getHeight(), this.k);
            this.k.setShader(null);
            a2.a();
            if (a2.b <= this.getWidth()) continue;
            iterator.remove();
        }
        this.k.setXfermode(this.l);
        canvas.drawBitmap(this.j, this.a, this.b, this.k);
        this.k.setXfermode(null);
        canvas.restore();
        this.invalidate();
    }

    protected void onSizeChanged(int n2, int n3, int n4, int n5) {
        super.onSizeChanged(n2, n3, n4, n5);
        if (this.j == null) {
            return;
        }
        this.a = new Rect(0, 0, this.j.getWidth(), this.j.getHeight());
        this.b = new Rect(0, 0, this.getWidth(), this.getHeight());
    }

    public static class a {
        private final int a;
        private int b;

        public a(int n2) {
            this.a = n2;
            this.b = 0;
        }

        public void a() {
            this.b += this.a;
        }
    }

}

