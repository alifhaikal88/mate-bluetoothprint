/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Canvas
 *  android.graphics.Paint
 *  android.graphics.Paint$Style
 *  android.graphics.Path
 *  android.graphics.Path$Direction
 *  android.graphics.PorterDuff
 *  android.graphics.PorterDuff$Mode
 *  android.graphics.PorterDuffXfermode
 *  android.graphics.RectF
 *  android.graphics.Xfermode
 *  android.util.AttributeSet
 *  android.view.MotionEvent
 *  android.view.View
 *  android.widget.ImageView
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.Exception
 *  java.lang.String
 */
package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.mbridge.msdk.foundation.tools.aa;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

public class MBridgeImageView
extends ImageView {
    private Xfermode a = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private float[] k = new float[8];
    private float[] l = new float[8];
    private RectF m = new RectF();
    private RectF n = new RectF();
    private boolean o;
    private boolean p;
    private Path q = new Path();
    private Paint r = new Paint();

    public MBridgeImageView(Context context) {
        this(context, null);
    }

    public MBridgeImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MBridgeImageView(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.viewOnTouch((String)"com.mintegral.msdk", (View)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void onDraw(Canvas canvas) {
        Path path;
        if (canvas == null) {
            return;
        }
        canvas.saveLayer(this.m, null, 31);
        int n2 = this.b;
        int n3 = this.i;
        float f2 = 1.0f * (float)(n2 - n3 * 2) / (float)n2;
        int n4 = this.c;
        canvas.scale(f2, 1.0f * (float)(n4 - n3 * 2) / (float)n4, (float)n2 / 2.0f, (float)n4 / 2.0f);
        super.onDraw(canvas);
        Paint paint = this.r;
        if (paint != null) {
            paint.reset();
            this.r.setAntiAlias(true);
            this.r.setStyle(Paint.Style.FILL);
            this.r.setXfermode(this.a);
        }
        if ((path = this.q) != null) {
            path.reset();
            this.q.addRoundRect(this.m, this.l, Path.Direction.CCW);
        }
        canvas.drawPath(this.q, this.r);
        Paint paint2 = this.r;
        if (paint2 != null) {
            paint2.setXfermode(null);
        }
        canvas.restore();
        if (!this.o) return;
        int n5 = this.i;
        int n6 = this.j;
        RectF rectF = this.n;
        float[] arrf = this.k;
        try {
            Path path2;
            Paint paint3;
            Path path3 = this.q;
            if (path3 != null) {
                path3.reset();
            }
            if ((paint3 = this.r) != null) {
                paint3.setStrokeWidth((float)n5);
                this.r.setColor(n6);
                this.r.setStyle(Paint.Style.STROKE);
            }
            if ((path2 = this.q) != null) {
                path2.addRoundRect(rectF, arrf, Path.Direction.CCW);
            }
            if (canvas == null) return;
            canvas.drawPath(this.q, this.r);
            return;
        }
        catch (Exception exception) {
            try {
                exception.printStackTrace();
                return;
            }
            catch (Exception exception2) {
                aa.a((String)"MBridgeImageView", (String)exception2.getMessage());
            }
        }
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    protected void onSizeChanged(int var1_1, int var2_2, int var3_3, int var4_4) {
        block13 : {
            block14 : {
                block15 : {
                    super.onSizeChanged(var1_1, var2_2, var3_3, var4_4);
                    this.b = var1_1;
                    this.c = var2_2;
                    if (!this.p) ** GOTO lbl10
                    if (this.k == null) break block13;
                    var14_5 = this.l;
                    if (var14_5 == null) break block13;
                    break block15;
lbl10: // 1 sources:
                    if (this.k == null) break block13;
                    var8_19 = this.l;
                    if (var8_19 == null) break block13;
                    break block14;
                }
                for (var15_6 = 0; var15_6 < (var16_7 = 2); ++var15_6) {
                    var17_8 = this.k;
                    var18_9 = this.e;
                    var17_8[var15_6] = var18_9;
                    this.l[var15_6] = (float)var18_9 - (float)this.i / 2.0f;
                }
                while (var16_7 < (var19_10 = 4)) {
                    var20_11 = this.k;
                    var21_12 = this.f;
                    var20_11[var16_7] = var21_12;
                    this.l[var16_7] = (float)var21_12 - (float)this.i / 2.0f;
                    ++var16_7;
                }
                while (var19_10 < (var22_13 = 6)) {
                    var23_14 = this.k;
                    var24_15 = this.g;
                    var23_14[var19_10] = var24_15;
                    this.l[var19_10] = (float)var24_15 - (float)this.i / 2.0f;
                    ++var19_10;
                }
                while (var22_13 < 8) {
                    try {
                        var25_16 = this.k;
                        var26_17 = this.h;
                        var25_16[var22_13] = var26_17;
                        this.l[var22_13] = (float)var26_17 - (float)this.i / 2.0f;
                        ++var22_13;
                    }
                    catch (Exception var13_18) {
                        var13_18.printStackTrace();
                        break block13;
                    }
                }
                break block13;
            }
            try {
                for (var9_20 = 0; var9_20 < (var11_21 = this.k).length; ++var9_20) {
                    var12_22 = this.d;
                    var11_21[var9_20] = var12_22;
                    this.l[var9_20] = (float)var12_22 - (float)this.i / 2.0f;
                }
            }
            catch (Exception var10_23) {
                var10_23.printStackTrace();
            }
        }
        if ((var5_24 = this.n) != null) {
            var7_25 = this.i;
            var5_24.set((float)var7_25 / 2.0f, (float)var7_25 / 2.0f, (float)this.b - (float)var7_25 / 2.0f, (float)this.c - (float)var7_25 / 2.0f);
        }
        if ((var6_26 = this.m) == null) return;
        var6_26.set(0.0f, 0.0f, (float)this.b, (float)this.c);
    }

    public void setBorder(int n2, int n3, int n4) {
        this.o = true;
        this.i = n3;
        this.j = n4;
        this.d = n2;
    }

    public void setCornerRadius(int n2) {
        this.d = n2;
    }

    public void setCustomBorder(int n2, int n3, int n4, int n5, int n6, int n7) {
        this.o = true;
        this.p = true;
        this.i = n6;
        this.j = n7;
        this.e = n2;
        this.g = n4;
        this.f = n3;
        this.h = n5;
    }
}

