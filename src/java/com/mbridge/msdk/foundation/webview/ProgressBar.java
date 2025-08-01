/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.Bitmap
 *  android.graphics.Canvas
 *  android.graphics.Rect
 *  android.graphics.drawable.Drawable
 *  android.os.Handler
 *  android.os.Looper
 *  android.util.AttributeSet
 *  android.view.MotionEvent
 *  android.view.View
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.Double
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.System
 */
package com.mbridge.msdk.foundation.webview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.webview.c;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

public class ProgressBar
extends View
implements c {
    Runnable a = new Runnable(){

        public final void run() {
            ProgressBar.this.invalidate();
        }
    };
    private Rect b = new Rect();
    private float c;
    private float d = 0.95f;
    private long e;
    private float f;
    private boolean g;
    private float h;
    private float i;
    private float j;
    private long k;
    private int l;
    private int m;
    private int n;
    private int o;
    private long p = 25L;
    private Drawable q;
    private Drawable r;
    private Drawable s;
    private Drawable t;
    private boolean u = false;
    private c.a v;
    private Handler w = new Handler(Looper.getMainLooper());
    private boolean x;
    private boolean y = false;

    public ProgressBar(Context context) {
        super(context);
        this.setWillNotDraw(false);
    }

    public ProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.setWillNotDraw(false);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.viewOnTouch((String)"com.mintegral.msdk", (View)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public void draw(Canvas var1_1) {
        block20 : {
            block21 : {
                block18 : {
                    block22 : {
                        block19 : {
                            if (!this.u) {
                                this.u = true;
                            }
                            var2_2 = System.currentTimeMillis();
                            var4_3 = this.y != false ? 0L : var2_2 - this.e;
                            this.f = var6_4 = Math.abs((float)((float)var4_3 / 1000.0f));
                            this.e = var2_2;
                            this.k = var7_5 = var4_3 + this.k;
                            var9_6 = this.g;
                            var10_7 = 0.4f;
                            if (var9_6) break block18;
                            if (var7_5 >= 2000L) ** GOTO lbl-1000
                            if (this.n != 1) break block19;
                            if (!this.x) break block20;
                            break block21;
                        }
                        if (this.m != 1) break block22;
                        if (!this.x) ** GOTO lbl-1000
                        break block20;
                    }
                    if (this.x) lbl-1000: // 2 sources:
                    {
                        var10_7 = 0.2f;
                    } else lbl-1000: // 2 sources:
                    {
                        var10_7 = 0.05f;
                    }
                    break block20;
                }
                if (!this.x) break block20;
            }
            var10_7 = 1.0f;
        }
        this.j = var10_7;
        this.i = var11_8 = this.i + var10_7 * var6_4;
        if (!var9_6 && var11_8 > (var31_9 = this.d)) {
            this.i = var31_9;
        }
        this.b.right = (int)(this.i * this.c);
        this.w.removeCallbacksAndMessages(null);
        this.w.postDelayed(this.a, this.p);
        super.draw(var1_1);
        var13_10 = this.f;
        if (this.g) {
            var24_11 = this.h;
            var25_12 = this.c;
            var26_13 = (int)(255.0f * (1.0f - var24_11 / (var25_12 * 0.5f)));
            if (var26_13 < 0) {
                var26_13 = 0;
            }
            if (var24_11 > var25_12 * 0.5f) {
                this.setVisible(false);
            }
            if ((var27_14 = this.r) != null) {
                var27_14.setAlpha(var26_13);
            }
            if ((var28_15 = this.s) != null) {
                var28_15.setAlpha(var26_13);
            }
            if ((var29_16 = this.q) != null) {
                var29_16.setAlpha(var26_13);
            }
            var1_1.save();
            var1_1.translate(this.h, 0.0f);
        }
        if (this.r != null && this.q != null) {
            var22_17 = (int)((float)this.b.width() - 0.05f * (float)this.q.getIntrinsicWidth());
            var23_18 = this.r;
            var23_18.setBounds(0, 0, var22_17, var23_18.getIntrinsicHeight());
            this.r.draw(var1_1);
        }
        if (this.g && (var18_19 = this.s) != null && this.q != null) {
            var19_20 = var18_19.getIntrinsicWidth();
            var20_21 = this.s;
            var20_21.setBounds(0, 0, var19_20, var20_21.getIntrinsicHeight());
            var1_1.save();
            var1_1.translate((float)(-var19_20), 0.0f);
            this.s.draw(var1_1);
            var1_1.restore();
        }
        if (this.q != null) {
            var1_1.save();
            var1_1.translate((float)(this.b.width() - this.getWidth()), 0.0f);
            this.q.draw(var1_1);
            var1_1.restore();
        }
        if (!this.g && Math.abs((float)(this.i - this.d)) < 1.0E-5f && (var14_22 = this.t) != null) {
            this.l = var15_23 = (int)((float)this.l + var13_10 * 0.2f * this.c);
            if (var15_23 + var14_22.getIntrinsicWidth() >= this.b.width()) {
                this.l = -this.t.getIntrinsicWidth();
            }
            var1_1.save();
            var1_1.translate((float)this.l, 0.0f);
            this.t.draw(var1_1);
            var1_1.restore();
        }
        if (this.g == false) return;
        var1_1.restore();
    }

    public Bitmap getDrawingCache(boolean bl) {
        return null;
    }

    public float getProgress() {
        return this.i;
    }

    public void initResource(boolean bl) {
        Drawable drawable;
        Drawable drawable2;
        if (!(bl || this.t == null && this.q == null && this.r == null && this.s == null)) {
            return;
        }
        this.t = drawable2 = this.getResources().getDrawable(this.getResources().getIdentifier("mbridge_cm_highlight", "drawable", b.d().b()));
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), this.t.getIntrinsicHeight());
        }
        this.q = drawable = this.getResources().getDrawable(this.getResources().getIdentifier("mbridge_cm_head", "drawable", b.d().b()));
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), this.q.getIntrinsicHeight());
        }
        this.r = this.getResources().getDrawable(this.getResources().getIdentifier("mbridge_cm_tail", "drawable", b.d().b()));
        this.s = this.getResources().getDrawable(this.getResources().getIdentifier("mbridge_cm_end_animation", "drawable", b.d().b()));
    }

    protected void onLayout(boolean bl, int n2, int n3, int n4, int n5) {
        super.onLayout(bl, n2, n3, n4, n5);
    }

    protected void onMeasure(int n2, int n3) {
        super.onMeasure(n2, n3);
    }

    protected void onSizeChanged(int n2, int n3, int n4, int n5) {
        super.onSizeChanged(n2, n3, n4, n5);
        this.c = this.getMeasuredWidth();
    }

    public void onThemeChange() {
        if (this.u) {
            this.initResource(true);
        }
    }

    public void onWindowFocusChanged(boolean bl) {
        Drawable drawable;
        super.onWindowFocusChanged(bl);
        Drawable drawable2 = this.t;
        if (drawable2 != null) {
            double d2 = drawable2.getIntrinsicWidth();
            Double.isNaN((double)d2);
            drawable2.setBounds(0, 0, (int)(d2 * 1.5), this.getHeight());
        }
        if ((drawable = this.q) != null) {
            drawable.setBounds(0, 0, this.getWidth(), this.getHeight());
        }
    }

    public void setPaused(boolean bl) {
        this.y = bl;
        if (!bl) {
            this.e = System.currentTimeMillis();
        }
    }

    public void setProgress(float f2, boolean bl) {
        if (bl && f2 >= 1.0f) {
            this.startEndAnimation();
        }
    }

    public void setProgressBarListener(c.a a2) {
        this.v = a2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void setProgressState(int n2) {
        if (n2 != 5) {
            if (n2 != 6) {
                if (n2 != 7) {
                    if (n2 != 8) {
                        return;
                    }
                    this.o = 1;
                    if (this.n != 1) return;
                    this.startEndAnimation();
                    return;
                }
                this.startEndAnimation();
                return;
            }
            this.n = 1;
            if (this.o == 1) {
                this.startEndAnimation();
            }
            this.k = 0L;
            return;
        }
        this.m = 1;
        this.n = 0;
        this.o = 0;
        this.k = 0L;
    }

    public void setVisibility(int n2) {
        super.setVisibility(n2);
        if (n2 == 0) {
            c.a a2 = this.v;
            if (a2 != null) {
                a2.a(true);
                return;
            }
        } else {
            c.a a3 = this.v;
            if (a3 != null) {
                a3.a(false);
            }
        }
    }

    public void setVisible(boolean bl) {
        if (bl) {
            Drawable drawable;
            Drawable drawable2;
            this.x = true;
            this.e = System.currentTimeMillis();
            this.f = 0.0f;
            this.k = 0L;
            this.g = false;
            this.h = 0.0f;
            this.i = 0.0f;
            this.c = this.getMeasuredWidth();
            this.y = false;
            this.m = 0;
            this.n = 0;
            this.o = 0;
            Drawable drawable3 = this.t;
            this.l = drawable3 != null ? -drawable3.getIntrinsicWidth() : 0;
            Drawable drawable4 = this.r;
            if (drawable4 != null) {
                drawable4.setAlpha(255);
            }
            if ((drawable2 = this.s) != null) {
                drawable2.setAlpha(255);
            }
            if ((drawable = this.q) != null) {
                drawable.setAlpha(255);
            }
            this.setVisibility(0);
            this.invalidate();
            return;
        }
        this.setVisibility(4);
    }

    public void startEndAnimation() {
        if (!this.g) {
            this.g = true;
            this.h = 0.0f;
        }
    }

}

