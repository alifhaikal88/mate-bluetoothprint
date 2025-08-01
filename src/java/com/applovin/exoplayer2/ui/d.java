/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.ValueAnimator
 *  android.animation.ValueAnimator$AnimatorUpdateListener
 *  android.content.Context
 *  android.content.res.Resources
 *  android.content.res.Resources$Theme
 *  android.content.res.TypedArray
 *  android.graphics.Canvas
 *  android.graphics.Paint
 *  android.graphics.Point
 *  android.graphics.Rect
 *  android.graphics.drawable.Drawable
 *  android.os.Bundle
 *  android.util.AttributeSet
 *  android.util.DisplayMetrics
 *  android.view.KeyEvent
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$MeasureSpec
 *  android.view.ViewParent
 *  android.view.accessibility.AccessibilityEvent
 *  android.view.accessibility.AccessibilityNodeInfo
 *  android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction
 *  com.applovin.exoplayer2.l.a
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.ui.d$
 *  com.applovin.exoplayer2.ui.d$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.ui.d$$ExternalSyntheticLambda1
 *  com.applovin.exoplayer2.ui.k
 *  com.applovin.exoplayer2.ui.k$a
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$styleable
 *  java.lang.Appendable
 *  java.lang.CharSequence
 *  java.lang.Float
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Collections
 *  java.util.Formatter
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Locale
 *  java.util.concurrent.CopyOnWriteArraySet
 */
package com.applovin.exoplayer2.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.ui.d$;
import com.applovin.exoplayer2.ui.k;
import com.applovin.sdk.R;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class d
extends View
implements k {
    private int A;
    private long B;
    private int C;
    private Rect D;
    private ValueAnimator E;
    private float F;
    private boolean G;
    private boolean H;
    private long I;
    private long J;
    private long K;
    private long L;
    private int M;
    private long[] N;
    private boolean[] O;
    private final Rect a = new Rect();
    private final Rect b = new Rect();
    private final Rect c = new Rect();
    private final Rect d = new Rect();
    private final Paint e;
    private final Paint f;
    private final Paint g;
    private final Paint h;
    private final Paint i;
    private final Paint j;
    private final Drawable k;
    private final int l;
    private final int m;
    private final int n;
    private final int o;
    private final int p;
    private final int q;
    private final int r;
    private final int s;
    private final int t;
    private final StringBuilder u;
    private final Formatter v;
    private final Runnable w;
    private final CopyOnWriteArraySet<k.a> x;
    private final Point y;
    private final float z;

    public static /* synthetic */ void $r8$lambda$-tFJtyFKQq-4YJ7WoVq53WQG7fA(d d2) {
        d2.c();
    }

    public static /* synthetic */ void $r8$lambda$XHeA0Qmw-ylf3fEvr5Y9E69Wg9g(d d2, ValueAnimator valueAnimator) {
        d2.a(valueAnimator);
    }

    public d(Context context, AttributeSet attributeSet, int n2, AttributeSet attributeSet2) {
        this(context, attributeSet, n2, attributeSet2, 0);
    }

    public d(Context context, AttributeSet attributeSet, int n2, AttributeSet attributeSet2, int n3) {
        StringBuilder stringBuilder;
        ValueAnimator valueAnimator;
        Paint paint;
        float f2;
        Paint paint2;
        Paint paint3;
        Paint paint4;
        Paint paint5;
        Paint paint6;
        super(context, attributeSet, n2);
        this.e = paint6 = new Paint();
        this.f = paint3 = new Paint();
        this.g = paint = new Paint();
        this.h = paint2 = new Paint();
        this.i = paint4 = new Paint();
        this.j = paint5 = new Paint();
        paint5.setAntiAlias(true);
        this.x = new CopyOnWriteArraySet();
        this.y = new Point();
        this.z = f2 = context.getResources().getDisplayMetrics().density;
        this.t = d.a(f2, -50);
        int n4 = d.a(f2, 4);
        int n5 = d.a(f2, 26);
        int n6 = d.a(f2, 4);
        int n7 = d.a(f2, 12);
        int n8 = d.a(f2, 0);
        int n9 = d.a(f2, 16);
        if (attributeSet2 != null) {
            TypedArray typedArray = context.getTheme().obtainStyledAttributes(attributeSet2, R.styleable.AppLovinDefaultTimeBar, n2, n3);
            try {
                Drawable drawable2;
                this.k = drawable2 = typedArray.getDrawable(R.styleable.AppLovinDefaultTimeBar_al_scrubber_drawable);
                if (drawable2 != null) {
                    this.a(drawable2);
                    n5 = Math.max((int)drawable2.getMinimumHeight(), (int)n5);
                }
                this.l = typedArray.getDimensionPixelSize(R.styleable.AppLovinDefaultTimeBar_al_bar_height, n4);
                this.m = typedArray.getDimensionPixelSize(R.styleable.AppLovinDefaultTimeBar_al_touch_target_height, n5);
                this.n = typedArray.getInt(R.styleable.AppLovinDefaultTimeBar_al_bar_gravity, 0);
                this.o = typedArray.getDimensionPixelSize(R.styleable.AppLovinDefaultTimeBar_al_ad_marker_width, n6);
                this.p = typedArray.getDimensionPixelSize(R.styleable.AppLovinDefaultTimeBar_al_scrubber_enabled_size, n7);
                this.q = typedArray.getDimensionPixelSize(R.styleable.AppLovinDefaultTimeBar_al_scrubber_disabled_size, n8);
                this.r = typedArray.getDimensionPixelSize(R.styleable.AppLovinDefaultTimeBar_al_scrubber_dragged_size, n9);
                int n10 = typedArray.getInt(R.styleable.AppLovinDefaultTimeBar_al_played_color, -1);
                int n11 = typedArray.getInt(R.styleable.AppLovinDefaultTimeBar_al_scrubber_color, -1);
                int n12 = typedArray.getInt(R.styleable.AppLovinDefaultTimeBar_al_buffered_color, -855638017);
                int n13 = typedArray.getInt(R.styleable.AppLovinDefaultTimeBar_al_unplayed_color, 872415231);
                int n14 = typedArray.getInt(R.styleable.AppLovinDefaultTimeBar_al_ad_marker_color, -1291845888);
                int n15 = typedArray.getInt(R.styleable.AppLovinDefaultTimeBar_al_played_ad_marker_color, 872414976);
                paint6.setColor(n10);
                paint5.setColor(n11);
                paint3.setColor(n12);
                paint.setColor(n13);
                paint2.setColor(n14);
                paint4.setColor(n15);
            }
            finally {
                typedArray.recycle();
            }
        } else {
            this.l = n4;
            this.m = n5;
            this.n = 0;
            this.o = n6;
            this.p = n7;
            this.q = n8;
            this.r = n9;
            paint6.setColor(-1);
            paint5.setColor(-1);
            paint3.setColor(-855638017);
            paint.setColor(872415231);
            paint2.setColor(-1291845888);
            paint4.setColor(872414976);
            this.k = null;
        }
        this.u = stringBuilder = new StringBuilder();
        this.v = new Formatter((Appendable)stringBuilder, Locale.getDefault());
        this.w = new $ExternalSyntheticLambda1(this);
        Drawable drawable3 = this.k;
        this.s = drawable3 != null ? (1 + drawable3.getMinimumWidth()) / 2 : (1 + Math.max((int)this.q, (int)Math.max((int)this.p, (int)this.r))) / 2;
        this.F = 1.0f;
        this.E = valueAnimator = new ValueAnimator();
        valueAnimator.addUpdateListener((ValueAnimator.AnimatorUpdateListener)new $ExternalSyntheticLambda0(this));
        this.J = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.A = 20;
        this.setFocusable(true);
        if (this.getImportantForAccessibility() == 0) {
            this.setImportantForAccessibility(1);
        }
    }

    private static int a(float f2, int n2) {
        return (int)(0.5f + f2 * (float)n2);
    }

    private Point a(MotionEvent motionEvent) {
        this.y.set((int)motionEvent.getX(), (int)motionEvent.getY());
        return this.y;
    }

    private void a() {
        this.c.set(this.b);
        this.d.set(this.b);
        long l2 = this.H ? this.I : this.K;
        if (this.J > 0L) {
            int n2 = (int)((long)this.b.width() * this.L / this.J);
            this.c.right = Math.min((int)(n2 + this.b.left), (int)this.b.right);
            int n3 = (int)(l2 * (long)this.b.width() / this.J);
            this.d.right = Math.min((int)(n3 + this.b.left), (int)this.b.right);
        } else {
            this.c.right = this.b.left;
            this.d.right = this.b.left;
        }
        this.invalidate(this.a);
    }

    private void a(float f2) {
        this.d.right = ai.a((int)((int)f2), (int)this.b.left, (int)this.b.right);
    }

    private void a(int n2, int n3) {
        Rect rect;
        Rect rect2 = this.D;
        if (rect2 != null && rect2.width() == n2 && this.D.height() == n3) {
            return;
        }
        this.D = rect = new Rect(0, 0, n2, n3);
        this.setSystemGestureExclusionRects(Collections.singletonList((Object)rect));
    }

    private void a(long l2) {
        this.I = l2;
        this.H = true;
        this.setPressed(true);
        ViewParent viewParent = this.getParent();
        if (viewParent != null) {
            viewParent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator iterator = this.x.iterator();
        while (iterator.hasNext()) {
            ((k.a)iterator.next()).a((k)this, l2);
        }
    }

    private /* synthetic */ void a(ValueAnimator valueAnimator) {
        this.F = ((Float)valueAnimator.getAnimatedValue()).floatValue();
        this.invalidate(this.a);
    }

    private void a(Canvas canvas) {
        int n2;
        int n3 = this.b.height();
        int n4 = this.b.centerY() - n3 / 2;
        int n5 = n3 + n4;
        if (this.J <= 0L) {
            canvas.drawRect((float)this.b.left, (float)n4, (float)this.b.right, (float)n5, this.g);
            return;
        }
        int n6 = this.c.left;
        int n7 = this.c.right;
        int n8 = Math.max((int)Math.max((int)this.b.left, (int)n7), (int)this.d.right);
        if (n8 < this.b.right) {
            canvas.drawRect((float)n8, (float)n4, (float)this.b.right, (float)n5, this.g);
        }
        if (n7 > (n2 = Math.max((int)n6, (int)this.d.right))) {
            canvas.drawRect((float)n2, (float)n4, (float)n7, (float)n5, this.f);
        }
        if (this.d.width() > 0) {
            canvas.drawRect((float)this.d.left, (float)n4, (float)this.d.right, (float)n5, this.e);
        }
        if (this.M == 0) {
            return;
        }
        long[] arrl = (long[])a.b((Object)this.N);
        boolean[] arrbl = (boolean[])a.b((Object)this.O);
        int n9 = this.o / 2;
        for (int i2 = 0; i2 < this.M; ++i2) {
            int n10 = (int)(ai.a((long)arrl[i2], (long)0L, (long)this.J) * (long)this.b.width() / this.J) - n9;
            int n11 = this.b.left + Math.min((int)(this.b.width() - this.o), (int)Math.max((int)0, (int)n10));
            Paint paint = arrbl[i2] ? this.i : this.h;
            Paint paint2 = paint;
            canvas.drawRect((float)n11, (float)n4, (float)(n11 + this.o), (float)n5, paint2);
        }
    }

    private void a(boolean bl) {
        this.removeCallbacks(this.w);
        this.H = false;
        this.setPressed(false);
        ViewParent viewParent = this.getParent();
        if (viewParent != null) {
            viewParent.requestDisallowInterceptTouchEvent(false);
        }
        this.invalidate();
        Iterator iterator = this.x.iterator();
        while (iterator.hasNext()) {
            ((k.a)iterator.next()).a((k)this, this.I, bl);
        }
    }

    private boolean a(float f2, float f3) {
        return this.a.contains((int)f2, (int)f3);
    }

    private boolean a(Drawable drawable2) {
        return ai.a >= 23 && d.a(drawable2, this.getLayoutDirection());
    }

    private static boolean a(Drawable drawable2, int n2) {
        return ai.a >= 23 && drawable2.setLayoutDirection(n2);
    }

    private static int b(float f2, int n2) {
        return (int)((float)n2 / f2);
    }

    private void b() {
        Drawable drawable2 = this.k;
        if (drawable2 != null && drawable2.isStateful() && this.k.setState(this.getDrawableState())) {
            this.invalidate();
        }
    }

    private void b(long l2) {
        if (this.I == l2) {
            return;
        }
        this.I = l2;
        Iterator iterator = this.x.iterator();
        while (iterator.hasNext()) {
            ((k.a)iterator.next()).b((k)this, l2);
        }
    }

    private void b(Canvas canvas) {
        if (this.J <= 0L) {
            return;
        }
        int n2 = ai.a((int)this.d.right, (int)this.d.left, (int)this.b.right);
        int n3 = this.d.centerY();
        Drawable drawable2 = this.k;
        if (drawable2 == null) {
            int n4 = !this.H && !this.isFocused() ? (this.isEnabled() ? this.p : this.q) : this.r;
            int n5 = (int)((float)n4 * this.F / 2.0f);
            canvas.drawCircle((float)n2, (float)n3, (float)n5, this.j);
            return;
        }
        int n6 = (int)((float)drawable2.getIntrinsicWidth() * this.F);
        int n7 = (int)((float)this.k.getIntrinsicHeight() * this.F);
        Drawable drawable3 = this.k;
        int n8 = n6 / 2;
        int n9 = n2 - n8;
        int n10 = n7 / 2;
        drawable3.setBounds(n9, n3 - n10, n2 + n8, n3 + n10);
        this.k.draw(canvas);
    }

    private /* synthetic */ void c() {
        this.a(false);
    }

    private boolean c(long l2) {
        long l3 = this.J;
        if (l3 <= 0L) {
            return false;
        }
        long l4 = this.H ? this.I : this.K;
        long l5 = l4;
        long l6 = ai.a((long)(l5 + l2), (long)0L, (long)l3);
        if (l6 == l5) {
            return false;
        }
        if (!this.H) {
            this.a(l6);
        } else {
            this.b(l6);
        }
        this.a();
        return true;
    }

    private long getPositionIncrement() {
        long l2 = this.B;
        if (l2 == -9223372036854775807L) {
            long l3 = this.J;
            if (l3 == -9223372036854775807L) {
                return 0L;
            }
            l2 = l3 / (long)this.A;
        }
        return l2;
    }

    private String getProgressText() {
        return ai.a((StringBuilder)this.u, (Formatter)this.v, (long)this.K);
    }

    private long getScrubberPosition() {
        if (this.b.width() > 0 && this.J != -9223372036854775807L) {
            return (long)this.d.width() * this.J / (long)this.b.width();
        }
        return 0L;
    }

    public void a(k.a a2) {
        a.b((Object)a2);
        this.x.add((Object)a2);
    }

    public void a(long[] arrl, boolean[] arrbl, int n2) {
        boolean bl = n2 == 0 || arrl != null && arrbl != null;
        a.a((boolean)bl);
        this.M = n2;
        this.N = arrl;
        this.O = arrbl;
        this.a();
    }

    protected void drawableStateChanged() {
        super.drawableStateChanged();
        this.b();
    }

    public long getPreferredUpdateDelay() {
        long l2;
        int n2 = d.b(this.z, this.b.width());
        if (n2 != 0 && (l2 = this.J) != 0L && l2 != -9223372036854775807L) {
            return l2 / (long)n2;
        }
        return Long.MAX_VALUE;
    }

    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable2 = this.k;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
    }

    public void onDraw(Canvas canvas) {
        canvas.save();
        this.a(canvas);
        this.b(canvas);
        canvas.restore();
    }

    protected void onFocusChanged(boolean bl, int n2, Rect rect) {
        super.onFocusChanged(bl, n2, rect);
        if (this.H && !bl) {
            this.a(false);
        }
    }

    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add((Object)this.getProgressText());
        }
        accessibilityEvent.setClassName((CharSequence)"android.widget.SeekBar");
    }

    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName((CharSequence)"android.widget.SeekBar");
        accessibilityNodeInfo.setContentDescription((CharSequence)this.getProgressText());
        if (this.J <= 0L) {
            return;
        }
        if (ai.a >= 21) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
            return;
        }
        accessibilityNodeInfo.addAction(4096);
        accessibilityNodeInfo.addAction(8192);
    }

    /*
     * Enabled aggressive block sorting
     */
    public boolean onKeyDown(int n2, KeyEvent keyEvent) {
        if (!this.isEnabled()) return super.onKeyDown(n2, keyEvent);
        long l2 = this.getPositionIncrement();
        if (n2 != 66) {
            switch (n2) {
                default: {
                    return super.onKeyDown(n2, keyEvent);
                }
                case 21: {
                    l2 = -l2;
                }
                case 22: {
                    if (!this.c(l2)) return super.onKeyDown(n2, keyEvent);
                    this.removeCallbacks(this.w);
                    this.postDelayed(this.w, 1000L);
                    return true;
                }
                case 23: 
            }
        }
        if (!this.H) return super.onKeyDown(n2, keyEvent);
        this.a(false);
        return true;
    }

    protected void onLayout(boolean bl, int n2, int n3, int n4, int n5) {
        int n6;
        int n7;
        int n8 = n4 - n2;
        int n9 = n5 - n3;
        int n10 = this.getPaddingLeft();
        int n11 = n8 - this.getPaddingRight();
        int n12 = this.G ? 0 : this.s;
        if (this.n == 1) {
            n6 = n9 - this.getPaddingBottom() - this.m;
            int n13 = n9 - this.getPaddingBottom();
            int n14 = this.l;
            n7 = n13 - n14 - Math.max((int)(n12 - n14 / 2), (int)0);
        } else {
            n6 = (n9 - this.m) / 2;
            n7 = (n9 - this.l) / 2;
        }
        this.a.set(n10, n6, n11, n6 + this.m);
        this.b.set(n12 + this.a.left, n7, this.a.right - n12, n7 + this.l);
        if (ai.a >= 29) {
            this.a(n8, n9);
        }
        this.a();
    }

    protected void onMeasure(int n2, int n3) {
        int n4 = View.MeasureSpec.getMode((int)n3);
        int n5 = View.MeasureSpec.getSize((int)n3);
        if (n4 == 0) {
            n5 = this.m;
        } else if (n4 != 1073741824) {
            n5 = Math.min((int)this.m, (int)n5);
        }
        this.setMeasuredDimension(View.MeasureSpec.getSize((int)n2), n5);
        this.b();
    }

    public void onRtlPropertiesChanged(int n2) {
        Drawable drawable2 = this.k;
        if (drawable2 != null && d.a(drawable2, n2)) {
            this.invalidate();
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.isEnabled()) return false;
        if (this.J <= 0L) {
            return false;
        }
        Point point = this.a(motionEvent);
        int n2 = point.x;
        int n3 = point.y;
        int n4 = motionEvent.getAction();
        if (n4 != 0) {
            if (n4 != 1) {
                if (n4 != 2) {
                    if (n4 != 3) {
                        return false;
                    }
                } else {
                    if (!this.H) return false;
                    if (n3 < this.t) {
                        int n5 = this.C;
                        this.a((float)(n5 + (n2 - n5) / 3));
                    } else {
                        this.C = n2;
                        this.a((float)n2);
                    }
                    this.b(this.getScrubberPosition());
                    this.a();
                    this.invalidate();
                    return true;
                }
            }
            if (!this.H) return false;
            int n6 = motionEvent.getAction();
            boolean bl = false;
            if (n6 == 3) {
                bl = true;
            }
            this.a(bl);
            return true;
        }
        float f2 = n2;
        if (!this.a(f2, (float)n3)) return false;
        this.a(f2);
        this.a(this.getScrubberPosition());
        this.a();
        this.invalidate();
        return true;
    }

    public boolean performAccessibilityAction(int n2, Bundle bundle) {
        block10 : {
            block9 : {
                block8 : {
                    if (super.performAccessibilityAction(n2, bundle)) {
                        return true;
                    }
                    if (this.J <= 0L) {
                        return false;
                    }
                    if (n2 != 8192) break block8;
                    if (this.c(-this.getPositionIncrement())) {
                        this.a(false);
                    }
                    break block9;
                }
                if (n2 != 4096) break block10;
                if (this.c(this.getPositionIncrement())) {
                    this.a(false);
                }
            }
            this.sendAccessibilityEvent(4);
            return true;
        }
        return false;
    }

    public void setAdMarkerColor(int n2) {
        this.h.setColor(n2);
        this.invalidate(this.a);
    }

    public void setBufferedColor(int n2) {
        this.f.setColor(n2);
        this.invalidate(this.a);
    }

    public void setBufferedPosition(long l2) {
        if (this.L == l2) {
            return;
        }
        this.L = l2;
        this.a();
    }

    public void setDuration(long l2) {
        if (this.J == l2) {
            return;
        }
        this.J = l2;
        if (this.H && l2 == -9223372036854775807L) {
            this.a(true);
        }
        this.a();
    }

    public void setEnabled(boolean bl) {
        super.setEnabled(bl);
        if (this.H && !bl) {
            this.a(true);
        }
    }

    public void setKeyCountIncrement(int n2) {
        boolean bl = n2 > 0;
        a.a((boolean)bl);
        this.A = n2;
        this.B = -9223372036854775807L;
    }

    public void setKeyTimeIncrement(long l2) {
        boolean bl = l2 > 0L;
        a.a((boolean)bl);
        this.A = -1;
        this.B = l2;
    }

    public void setPlayedAdMarkerColor(int n2) {
        this.i.setColor(n2);
        this.invalidate(this.a);
    }

    public void setPlayedColor(int n2) {
        this.e.setColor(n2);
        this.invalidate(this.a);
    }

    public void setPosition(long l2) {
        if (this.K == l2) {
            return;
        }
        this.K = l2;
        this.setContentDescription((CharSequence)this.getProgressText());
        this.a();
    }

    public void setScrubberColor(int n2) {
        this.j.setColor(n2);
        this.invalidate(this.a);
    }

    public void setUnplayedColor(int n2) {
        this.g.setColor(n2);
        this.invalidate(this.a);
    }
}

