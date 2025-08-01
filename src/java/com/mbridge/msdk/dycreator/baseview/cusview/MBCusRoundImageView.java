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
 *  android.text.TextUtils
 *  android.util.AttributeSet
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.ImageView
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  com.mbridge.msdk.dycreator.a.b
 *  com.mbridge.msdk.dycreator.a.c
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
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
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.mbridge.msdk.dycreator.a.b;
import com.mbridge.msdk.dycreator.a.c;
import com.mbridge.msdk.foundation.tools.aa;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.HashMap;

public class MBCusRoundImageView
extends ImageView {
    private int a;
    private int b;
    private int c;
    private int d;
    private Xfermode e = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private float[] o = new float[8];
    private float[] p = new float[8];
    private RectF q = new RectF();
    private RectF r = new RectF();
    private boolean s;
    private boolean t;
    private Path u = new Path();
    private Paint v = new Paint();

    public MBCusRoundImageView(Context context) {
        this(context, null);
    }

    public MBCusRoundImageView(Context context, AttributeSet attributeSet) {
        this(context, null, 0);
        try {
            this.setAttributeSet(attributeSet);
            this.setLayoutParams(this.generateLayoutParams(context, attributeSet));
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    public MBCusRoundImageView(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.viewOnTouch((String)"com.mintegral.msdk", (View)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public ViewGroup.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        HashMap hashMap = b.a().c();
        int n2 = attributeSet.getAttributeCount();
        for (int i2 = 0; i2 < n2; ++i2) {
            c c2 = (c)hashMap.get((Object)attributeSet.getAttributeName(i2));
            if (c2 == null) continue;
            int n3 = 1.a[c2.ordinal()];
            if (n3 != 6) {
                if (n3 != 13) {
                    if (n3 != 14) continue;
                    String string2 = attributeSet.getAttributeValue(i2);
                    if (!string2.startsWith("f") && !string2.startsWith("m")) {
                        if (string2.startsWith("wrap")) {
                            layoutParams.height = -2;
                            continue;
                        }
                        layoutParams.height = b.a().b(string2);
                        continue;
                    }
                    layoutParams.height = -1;
                    continue;
                }
                String string3 = attributeSet.getAttributeValue(i2);
                if (!string3.startsWith("f") && !string3.startsWith("m")) {
                    if (string3.startsWith("wrap")) {
                        layoutParams.width = -2;
                        continue;
                    }
                    layoutParams.width = b.a().b(string3);
                    continue;
                }
                layoutParams.width = -1;
                continue;
            }
            String string4 = attributeSet.getAttributeValue(i2);
            if (TextUtils.isEmpty((CharSequence)string4)) continue;
            if (string4.equals((Object)"invisible")) {
                this.setVisibility(4);
                continue;
            }
            if (!string4.equalsIgnoreCase("gone")) continue;
            this.setVisibility(8);
        }
        return layoutParams;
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
        canvas.saveLayer(this.q, null, 31);
        int n2 = this.f;
        int n3 = this.m;
        float f2 = 1.0f * (float)(n2 - n3 * 2) / (float)n2;
        int n4 = this.g;
        canvas.scale(f2, 1.0f * (float)(n4 - n3 * 2) / (float)n4, (float)n2 / 2.0f, (float)n4 / 2.0f);
        super.onDraw(canvas);
        Paint paint = this.v;
        if (paint != null) {
            paint.reset();
            this.v.setAntiAlias(true);
            this.v.setStyle(Paint.Style.FILL);
            this.v.setXfermode(this.e);
        }
        if ((path = this.u) != null) {
            path.reset();
            this.u.addRoundRect(this.q, this.p, Path.Direction.CCW);
        }
        canvas.drawPath(this.u, this.v);
        Paint paint2 = this.v;
        if (paint2 != null) {
            paint2.setXfermode(null);
        }
        canvas.restore();
        if (!this.s) return;
        int n5 = this.m;
        int n6 = this.n;
        RectF rectF = this.r;
        float[] arrf = this.o;
        try {
            Path path2;
            Paint paint3;
            Path path3 = this.u;
            if (path3 != null) {
                path3.reset();
            }
            if ((paint3 = this.v) != null) {
                paint3.setStrokeWidth((float)n5);
                this.v.setColor(n6);
                this.v.setStyle(Paint.Style.STROKE);
            }
            if ((path2 = this.u) != null) {
                path2.addRoundRect(rectF, arrf, Path.Direction.CCW);
            }
            if (canvas == null) return;
            canvas.drawPath(this.u, this.v);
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
     * Exception decompiling
     */
    protected void onSizeChanged(int var1_1, int var2_2, int var3_3, int var4_4) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 5[TRYBLOCK]
        // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Exception decompiling
     */
    public void setAttributeSet(AttributeSet var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl347 : IINC : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public void setBorder(int n2, int n3, int n4) {
        this.s = true;
        this.m = n3;
        this.n = n4;
        this.h = n2;
    }

    public void setCornerRadius(int n2) {
        this.h = n2;
    }

    public void setCustomBorder(int n2, int n3, int n4, int n5, int n6, int n7) {
        this.s = true;
        this.t = true;
        this.m = n6;
        this.n = n7;
        this.i = n2;
        this.k = n4;
        this.j = n3;
        this.l = n5;
    }

}

