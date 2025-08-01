/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.content.res.TypedArray
 *  android.graphics.Bitmap
 *  android.graphics.Canvas
 *  android.graphics.Color
 *  android.graphics.Paint
 *  android.graphics.Paint$Join
 *  android.graphics.Paint$Style
 *  android.graphics.Rect
 *  android.graphics.Typeface
 *  android.text.Layout
 *  android.text.Layout$Alignment
 *  android.text.SpannableStringBuilder
 *  android.text.StaticLayout
 *  android.text.TextPaint
 *  android.text.TextUtils
 *  android.text.style.AbsoluteSizeSpan
 *  android.text.style.BackgroundColorSpan
 *  android.text.style.ForegroundColorSpan
 *  android.util.AttributeSet
 *  android.util.DisplayMetrics
 *  com.applovin.exoplayer2.l.a
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.q
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.exoplayer2.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.ui.c;

final class i {
    private int A;
    private int B;
    private int C;
    private int D;
    private StaticLayout E;
    private StaticLayout F;
    private int G;
    private int H;
    private int I;
    private Rect J;
    private final float a;
    private final float b;
    private final float c;
    private final float d;
    private final float e;
    private final TextPaint f;
    private final Paint g;
    private final Paint h;
    private CharSequence i;
    private Layout.Alignment j;
    private Bitmap k;
    private float l;
    private int m;
    private int n;
    private float o;
    private int p;
    private float q;
    private float r;
    private int s;
    private int t;
    private int u;
    private int v;
    private int w;
    private float x;
    private float y;
    private float z;

    public i(Context context) {
        Paint paint;
        TextPaint textPaint;
        Paint paint2;
        float f2;
        TypedArray typedArray = context.obtainStyledAttributes(null, new int[]{16843287, 16843288}, 0, 0);
        this.e = typedArray.getDimensionPixelSize(0, 0);
        this.d = typedArray.getFloat(1, 1.0f);
        typedArray.recycle();
        this.a = f2 = (float)Math.round((float)(2.0f * (float)context.getResources().getDisplayMetrics().densityDpi / 160.0f));
        this.b = f2;
        this.c = f2;
        this.f = textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        this.g = paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.h = paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private void a() {
        block25 : {
            block24 : {
                block20 : {
                    block23 : {
                        block22 : {
                            block21 : {
                                var1_1 = this.i;
                                var2_2 = var1_1 instanceof SpannableStringBuilder != false ? (SpannableStringBuilder)var1_1 : new SpannableStringBuilder(this.i);
                                var3_3 = this.C - this.A;
                                var4_4 = this.D - this.B;
                                this.f.setTextSize(this.x);
                                var5_5 = (int)(0.5f + 0.125f * this.x);
                                var6_6 = var5_5 * 2;
                                var7_7 = var3_3 - var6_6;
                                var8_8 = this.q;
                                if (var8_8 != -3.4028235E38f) {
                                    var7_7 = (int)(var8_8 * (float)var7_7);
                                }
                                if ((var9_9 = var7_7) <= 0) {
                                    q.c((String)"SubtitlePainter", (String)"Skipped drawing subtitle cue (insufficient space)");
                                    return;
                                }
                                if (this.y > 0.0f) {
                                    var2_2.setSpan((Object)new AbsoluteSizeSpan((int)this.y), 0, var2_2.length(), 16711680);
                                }
                                var10_10 = new SpannableStringBuilder((CharSequence)var2_2);
                                if (this.w == 1) {
                                    var47_11 = (ForegroundColorSpan[])var10_10.getSpans(0, var10_10.length(), ForegroundColorSpan.class);
                                    var48_12 = var47_11.length;
                                    for (var49_13 = 0; var49_13 < var48_12; ++var49_13) {
                                        var10_10.removeSpan((Object)var47_11[var49_13]);
                                    }
                                }
                                if (Color.alpha((int)this.t) > 0) {
                                    var46_14 = this.w;
                                    if (var46_14 != 0 && var46_14 != 2) {
                                        var10_10.setSpan((Object)new BackgroundColorSpan(this.t), 0, var10_10.length(), 16711680);
                                    } else {
                                        var2_2.setSpan((Object)new BackgroundColorSpan(this.t), 0, var2_2.length(), 16711680);
                                    }
                                }
                                if ((var11_15 = this.j) == null) {
                                    var11_15 = Layout.Alignment.ALIGN_CENTER;
                                }
                                var12_16 = var11_15;
                                var13_17 = this.f;
                                var14_18 = this.d;
                                var15_19 = this.e;
                                this.E = var16_20 = new StaticLayout((CharSequence)var2_2, var13_17, var9_9, var12_16, var14_18, var15_19, true);
                                var17_21 = var16_20.getHeight();
                                var18_22 = this.E.getLineCount();
                                var19_23 = 0;
                                for (var20_24 = 0; var20_24 < var18_22; ++var20_24) {
                                    var19_23 = Math.max((int)((int)Math.ceil((double)this.E.getLineWidth(var20_24))), (int)var19_23);
                                }
                                if (this.q == -3.4028235E38f || var19_23 >= var9_9) {
                                    var9_9 = var19_23;
                                }
                                var21_25 = var9_9 + var6_6;
                                var22_26 = this.o;
                                if (var22_26 != -3.4028235E38f) {
                                    var42_27 = Math.round((float)(var22_26 * (float)var3_3));
                                    var43_28 = this.A;
                                    var44_29 = var42_27 + var43_28;
                                    var45_30 = this.p;
                                    var23_31 = 1;
                                    if (var45_30 != var23_31) {
                                        var24_32 = 2;
                                        if (var45_30 == var24_32) {
                                            var44_29 -= var21_25;
                                        }
                                    } else {
                                        var24_32 = 2;
                                        var44_29 = (var44_29 * 2 - var21_25) / var24_32;
                                    }
                                    var25_33 = Math.max((int)var44_29, (int)var43_28);
                                    var26_34 = Math.min((int)(var21_25 + var25_33), (int)this.C);
                                } else {
                                    var23_31 = 1;
                                    var24_32 = 2;
                                    var25_33 = (var3_3 - var21_25) / var24_32 + this.A;
                                    var26_34 = var25_33 + var21_25;
                                }
                                var27_35 = var26_34 - var25_33;
                                if (var27_35 <= 0) {
                                    q.c((String)"SubtitlePainter", (String)"Skipped drawing subtitle cue (invalid horizontal positioning)");
                                    return;
                                }
                                var28_36 = this.l;
                                if (var28_36 == -3.4028235E38f) break block20;
                                if (this.m != 0) break block21;
                                var29_37 = Math.round((float)(var28_36 * (float)var4_4)) + this.B;
                                var41_38 = this.n;
                                if (var41_38 == var24_32) ** GOTO lbl87
                                if (var41_38 == var23_31) {
                                    var29_37 = (var29_37 * 2 - var17_21) / var24_32;
                                }
                                break block22;
                            }
                            var36_39 = this.E.getLineBottom(0) - this.E.getLineTop(0);
                            var37_40 = this.l;
                            if (var37_40 >= 0.0f) {
                                var29_37 = Math.round((float)(var37_40 * (float)var36_39)) + this.B;
                            } else {
                                var29_37 = Math.round((float)((var37_40 + 1.0f) * (float)var36_39)) + this.D;
lbl87: // 2 sources:
                                var29_37 -= var17_21;
                            }
                        }
                        if ((var38_41 = var29_37 + var17_21) <= (var39_42 = this.D)) break block23;
                        var29_37 = var39_42 - var17_21;
                        break block24;
                    }
                    var40_43 = this.B;
                    if (var29_37 >= var40_43) break block24;
                    var30_44 = var40_43;
                    break block25;
                }
                var29_37 = this.D - var17_21 - (int)((float)var4_4 * this.z);
            }
            var30_44 = var29_37;
        }
        var31_45 = this.f;
        var32_46 = this.d;
        var33_47 = this.e;
        this.E = var34_48 = new StaticLayout((CharSequence)var2_2, var31_45, var27_35, var12_16, var32_46, var33_47, true);
        this.F = var35_49 = new StaticLayout((CharSequence)var10_10, this.f, var27_35, var12_16, this.d, this.e, true);
        this.G = var25_33;
        this.H = var30_44;
        this.I = var5_5;
    }

    private void a(Canvas canvas) {
        StaticLayout staticLayout = this.E;
        StaticLayout staticLayout2 = this.F;
        if (staticLayout != null) {
            int n2;
            int n3;
            if (staticLayout2 == null) {
                return;
            }
            int n4 = canvas.save();
            canvas.translate((float)this.G, (float)this.H);
            if (Color.alpha((int)this.u) > 0) {
                this.g.setColor(this.u);
                canvas.drawRect((float)(-this.I), 0.0f, (float)(staticLayout.getWidth() + this.I), (float)staticLayout.getHeight(), this.g);
            }
            if ((n2 = this.w) == (n3 = 1)) {
                this.f.setStrokeJoin(Paint.Join.ROUND);
                this.f.setStrokeWidth(this.a);
                this.f.setColor(this.v);
                this.f.setStyle(Paint.Style.FILL_AND_STROKE);
                staticLayout2.draw(canvas);
            } else if (n2 == 2) {
                TextPaint textPaint = this.f;
                float f2 = this.b;
                float f3 = this.c;
                textPaint.setShadowLayer(f2, f3, f3, this.v);
            } else if (n2 == 3 || n2 == 4) {
                if (n2 != 3) {
                    n3 = 0;
                }
                int n5 = -1;
                int n6 = n3 != 0 ? -1 : this.v;
                if (n3 != 0) {
                    n5 = this.v;
                }
                float f4 = this.b / 2.0f;
                this.f.setColor(this.s);
                this.f.setStyle(Paint.Style.FILL);
                TextPaint textPaint = this.f;
                float f5 = this.b;
                float f6 = -f4;
                textPaint.setShadowLayer(f5, f6, f6, n6);
                staticLayout2.draw(canvas);
                this.f.setShadowLayer(this.b, f4, f4, n5);
            }
            this.f.setColor(this.s);
            this.f.setStyle(Paint.Style.FILL);
            staticLayout.draw(canvas);
            this.f.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            canvas.restoreToCount(n4);
        }
    }

    private void a(Canvas canvas, boolean bl) {
        if (bl) {
            this.a(canvas);
            return;
        }
        a.b((Object)this.J);
        a.b((Object)this.k);
        this.b(canvas);
    }

    private static boolean a(CharSequence charSequence, CharSequence charSequence2) {
        return charSequence == charSequence2 || charSequence != null && charSequence.equals((Object)charSequence2);
        {
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private void b() {
        int n2;
        int n3;
        int n4;
        float f2;
        block9 : {
            float f3;
            block8 : {
                int n5;
                block7 : {
                    float f4;
                    block6 : {
                        float f5;
                        block5 : {
                            int n6;
                            block4 : {
                                Bitmap bitmap = this.k;
                                int n7 = this.C;
                                int n8 = this.A;
                                int n9 = n7 - n8;
                                int n10 = this.D;
                                int n11 = this.B;
                                int n12 = n10 - n11;
                                float f6 = n8;
                                float f7 = n9;
                                f4 = f6 + f7 * this.o;
                                float f8 = n11;
                                float f9 = n12;
                                f2 = f8 + f9 * this.l;
                                n4 = Math.round((float)(f7 * this.q));
                                float f10 = this.r;
                                n2 = f10 != -3.4028235E38f ? Math.round((float)(f9 * f10)) : Math.round((float)((float)n4 * ((float)bitmap.getHeight() / (float)bitmap.getWidth())));
                                n6 = this.p;
                                if (n6 != 2) break block4;
                                f5 = n4;
                                break block5;
                            }
                            if (n6 != 1) break block6;
                            f5 = n4 / 2;
                        }
                        f4 -= f5;
                    }
                    n3 = Math.round((float)f4);
                    n5 = this.n;
                    if (n5 != 2) break block7;
                    f3 = n2;
                    break block8;
                }
                if (n5 != 1) break block9;
                f3 = n2 / 2;
            }
            f2 -= f3;
        }
        int n13 = Math.round((float)f2);
        this.J = new Rect(n3, n13, n4 + n3, n2 + n13);
    }

    private void b(Canvas canvas) {
        canvas.drawBitmap(this.k, null, this.J, this.h);
    }

    public void a(com.applovin.exoplayer2.i.a a2, c c2, float f2, float f3, float f4, Canvas canvas, int n2, int n3, int n4, int n5) {
        boolean bl = a2.e == null;
        int n6 = -16777216;
        if (bl) {
            if (TextUtils.isEmpty((CharSequence)a2.b)) {
                return;
            }
            n6 = a2.m ? a2.n : c2.d;
        }
        if (i.a(this.i, a2.b) && ai.a((Object)this.j, (Object)a2.c) && this.k == a2.e && this.l == a2.f && this.m == a2.g && ai.a((Object)this.n, (Object)a2.h) && this.o == a2.i && ai.a((Object)this.p, (Object)a2.j) && this.q == a2.k && this.r == a2.l && this.s == c2.b && this.t == c2.c && this.u == n6 && this.w == c2.e && this.v == c2.f && ai.a((Object)this.f.getTypeface(), (Object)c2.g) && this.x == f2 && this.y == f3 && this.z == f4 && this.A == n2 && this.B == n3 && this.C == n4 && this.D == n5) {
            this.a(canvas, bl);
            return;
        }
        this.i = a2.b;
        this.j = a2.c;
        this.k = a2.e;
        this.l = a2.f;
        this.m = a2.g;
        this.n = a2.h;
        this.o = a2.i;
        this.p = a2.j;
        this.q = a2.k;
        this.r = a2.l;
        this.s = c2.b;
        this.t = c2.c;
        this.u = n6;
        this.w = c2.e;
        this.v = c2.f;
        this.f.setTypeface(c2.g);
        this.x = f2;
        this.y = f3;
        this.z = f4;
        this.A = n2;
        this.B = n3;
        this.C = n4;
        this.D = n5;
        if (bl) {
            a.b((Object)this.i);
            this.a();
        } else {
            a.b((Object)this.k);
            this.b();
        }
        this.a(canvas, bl);
    }
}

