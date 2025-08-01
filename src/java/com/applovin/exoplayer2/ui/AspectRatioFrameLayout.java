/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.content.res.Resources$Theme
 *  android.content.res.TypedArray
 *  android.util.AttributeSet
 *  android.view.View
 *  android.view.View$MeasureSpec
 *  android.widget.FrameLayout
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$styleable
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 */
package com.applovin.exoplayer2.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.applovin.sdk.R;

public final class AspectRatioFrameLayout
extends FrameLayout {
    private final b a;
    private a b;
    private float c;
    private int d = 0;

    public AspectRatioFrameLayout(Context context) {
        this(context, null);
    }

    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (attributeSet != null) {
            TypedArray typedArray = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.AppLovinAspectRatioFrameLayout, 0, 0);
            try {
                this.d = typedArray.getInt(R.styleable.AppLovinAspectRatioFrameLayout_al_resize_mode, 0);
            }
            finally {
                typedArray.recycle();
            }
        }
        this.a = new b();
    }

    public int getResizeMode() {
        return this.d;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    protected void onMeasure(int var1_1, int var2_2) {
        block7 : {
            block4 : {
                block5 : {
                    block6 : {
                        block8 : {
                            super.onMeasure(var1_1, var2_2);
                            if (this.c <= 0.0f) {
                                return;
                            }
                            var3_3 = this.getMeasuredWidth();
                            var5_5 = var3_3;
                            var7_7 = var5_5 / (var6_6 = (float)(var4_4 = this.getMeasuredHeight()));
                            var8_8 = this.c / var7_7 - 1.0f;
                            if (Math.abs((float)var8_8) <= 0.01f) {
                                this.a.a(this.c, var7_7, false);
                                return;
                            }
                            var9_9 = this.d;
                            if (var9_9 == 0) break block4;
                            if (var9_9 == 1) break block5;
                            if (var9_9 == 2) break block6;
                            if (var9_9 != 4) break block7;
                            if (!(var8_8 > 0.0f)) break block8;
                            var10_10 = this.c;
                            ** GOTO lbl34
                        }
                        var11_11 = this.c;
                        ** GOTO lbl31
                    }
                    var10_10 = this.c;
                    ** GOTO lbl34
                }
                var11_11 = this.c;
                ** GOTO lbl31
            }
            if (var8_8 > 0.0f) {
                var11_11 = this.c;
lbl31: // 3 sources:
                var4_4 = (int)(var5_5 / var11_11);
            } else {
                var10_10 = this.c;
lbl34: // 3 sources:
                var3_3 = (int)(var6_6 * var10_10);
            }
        }
        this.a.a(this.c, var7_7, true);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int)var3_3, (int)1073741824), View.MeasureSpec.makeMeasureSpec((int)var4_4, (int)1073741824));
    }

    public void setAspectRatio(float f2) {
        if (this.c != f2) {
            this.c = f2;
            this.requestLayout();
        }
    }

    public void setAspectRatioListener(a a2) {
        this.b = a2;
    }

    public void setResizeMode(int n2) {
        if (this.d != n2) {
            this.d = n2;
            this.requestLayout();
        }
    }

    public static interface a {
        public void a(float var1, float var2, boolean var3);
    }

    private final class b
    implements Runnable {
        private float b;
        private float c;
        private boolean d;
        private boolean e;

        private b() {
        }

        public void a(float f2, float f3, boolean bl) {
            this.b = f2;
            this.c = f3;
            this.d = bl;
            if (!this.e) {
                this.e = true;
                AspectRatioFrameLayout.this.post((Runnable)this);
            }
        }

        public void run() {
            this.e = false;
            if (AspectRatioFrameLayout.this.b == null) {
                return;
            }
            AspectRatioFrameLayout.this.b.a(this.b, this.c, this.d);
        }
    }

}

