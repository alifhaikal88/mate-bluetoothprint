/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.Bitmap
 *  android.graphics.Bitmap$Config
 *  android.graphics.BitmapFactory
 *  android.graphics.Canvas
 *  android.graphics.Paint
 *  android.graphics.PorterDuff
 *  android.graphics.PorterDuff$Mode
 *  android.graphics.PorterDuffXfermode
 *  android.graphics.Rect
 *  android.graphics.RectF
 *  android.graphics.Xfermode
 *  android.util.AttributeSet
 *  android.view.View
 *  java.lang.Object
 *  java.util.ArrayList
 *  java.util.List
 */
package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.util.AttributeSet;
import android.view.View;
import com.bytedance.sdk.component.utils.s;
import java.util.ArrayList;
import java.util.List;

public class WriggleGuideView
extends View {
    private int a = 0;
    private int b = 0;
    private Bitmap c;
    private Bitmap d;
    private Paint e;
    private int f = 0;
    private final List<Object> g;
    private boolean h;
    private boolean i;
    private a j;

    public WriggleGuideView(Context context) {
        this(context, null);
    }

    public WriggleGuideView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public WriggleGuideView(Context context, AttributeSet attributeSet, int n2) {
        ArrayList arrayList;
        super(context, attributeSet, n2);
        this.g = arrayList = new ArrayList();
        this.h = true;
        this.i = false;
        this.setLayerType(1, null);
        this.e = new Paint();
        this.e = new Paint(1);
        arrayList.clear();
    }

    private Bitmap a(int n2, int n3) {
        Bitmap bitmap = Bitmap.createBitmap((int)n2, (int)n3, (Bitmap.Config)Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        Bitmap bitmap2 = BitmapFactory.decodeResource((Resources)this.getContext().getResources(), (int)s.d(this.getContext(), "tt_wriggle_union"));
        if (bitmap2 != null) {
            canvas.drawBitmap(bitmap2, null, new RectF(0.0f, 0.0f, (float)n2, (float)n3), this.e);
        }
        return bitmap;
    }

    private Bitmap b(int n2, int n3) {
        Bitmap bitmap = Bitmap.createBitmap((int)n2, (int)n3, (Bitmap.Config)Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        Paint paint = new Paint(1);
        Bitmap bitmap2 = BitmapFactory.decodeResource((Resources)this.getContext().getResources(), (int)s.d(this.getContext(), "tt_wriggle_union_white"));
        if (bitmap2 != null) {
            canvas.drawBitmap(bitmap2, null, new RectF(0.0f, 0.0f, (float)n2, (float)n3), paint);
        }
        return bitmap;
    }

    private Bitmap c(int n2, int n3) {
        Bitmap bitmap = Bitmap.createBitmap((int)n2, (int)n3, (Bitmap.Config)Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        Paint paint = new Paint(1);
        paint.setColor(-1);
        canvas.drawCircle((float)(n2 / 2), 10.0f, (float)this.f, paint);
        return bitmap;
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.j != null) {
            this.j = null;
        }
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.h) {
            int n2;
            this.a = this.getWidth();
            this.b = n2 = this.getHeight();
            this.c = this.a(this.a, n2);
            this.d = this.b(this.a, this.b);
            this.h = false;
        }
        canvas.drawBitmap(this.c, 0.0f, 0.0f, this.e);
        int n3 = canvas.saveLayer(0.0f, 0.0f, (float)this.getWidth(), (float)this.getHeight(), null, 31);
        canvas.drawBitmap(this.d, 0.0f, 0.0f, this.e);
        this.e.setXfermode((Xfermode)new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(this.c(this.a, this.b), 0.0f, 0.0f, this.e);
        this.e.setXfermode(null);
        canvas.restoreToCount(n3);
        if (this.i) {
            this.f = 5 + this.f;
            this.invalidate();
            if (this.f >= this.a) {
                a a2 = this.j;
                if (a2 != null) {
                    a2.a();
                }
                this.i = false;
            }
        }
    }

    public static interface a {
        public void a();
    }

}

