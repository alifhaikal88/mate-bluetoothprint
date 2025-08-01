/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.graphics.Canvas
 *  android.graphics.drawable.Drawable
 *  android.graphics.drawable.GradientDrawable
 *  android.graphics.drawable.GradientDrawable$Orientation
 *  android.graphics.drawable.LayerDrawable
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnTouchListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.bytedance.sdk.component.adexpress.c.e
 *  com.bytedance.sdk.component.adexpress.d
 *  com.bytedance.sdk.component.adexpress.dynamic.animation.a.b
 *  com.bytedance.sdk.component.adexpress.dynamic.b.e
 *  com.bytedance.sdk.component.adexpress.dynamic.b.f
 *  com.bytedance.sdk.component.adexpress.dynamic.b.g
 *  com.bytedance.sdk.component.adexpress.dynamic.b.h
 *  com.bytedance.sdk.component.adexpress.dynamic.d.a
 *  com.bytedance.sdk.component.adexpress.dynamic.dynamicview.a
 *  com.bytedance.sdk.component.adexpress.dynamic.dynamicview.b
 *  com.bytedance.sdk.component.adexpress.dynamic.dynamicview.d
 *  com.bytedance.sdk.component.adexpress.dynamic.dynamicview.e
 *  com.bytedance.sdk.component.utils.s
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Float
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.d;
import com.bytedance.sdk.component.adexpress.dynamic.a;
import com.bytedance.sdk.component.adexpress.dynamic.b.f;
import com.bytedance.sdk.component.adexpress.dynamic.b.g;
import com.bytedance.sdk.component.adexpress.dynamic.b.h;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.b;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.e;
import com.bytedance.sdk.component.utils.s;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class DynamicBaseWidget
extends FrameLayout
implements com.bytedance.sdk.component.adexpress.dynamic.animation.view.b,
com.bytedance.sdk.component.adexpress.dynamic.dynamicview.d,
e {
    private static final View.OnTouchListener u = new View.OnTouchListener(){

        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    };
    private static final View.OnClickListener v = new View.OnClickListener(){

        public void onClick(View view) {
        }
    };
    private float a;
    private float b;
    protected float c;
    protected float d;
    protected float e;
    protected float f;
    protected int g;
    protected int h;
    protected int i;
    protected int j;
    protected Context k;
    protected g l;
    protected h m;
    protected DynamicRootView n;
    protected View o;
    protected boolean p;
    protected com.bytedance.sdk.component.adexpress.dynamic.animation.a.b q;
    com.bytedance.sdk.component.adexpress.dynamic.animation.view.a r;
    private float s;
    private float t;

    public DynamicBaseWidget(Context context, DynamicRootView dynamicRootView, h h2) {
        g g2;
        super(context);
        this.k = context;
        this.n = dynamicRootView;
        this.m = h2;
        this.c = h2.f();
        this.d = h2.g();
        this.e = h2.h();
        this.f = h2.i();
        this.i = (int)com.bytedance.sdk.component.adexpress.c.e.a((Context)this.k, (float)this.c);
        this.j = (int)com.bytedance.sdk.component.adexpress.c.e.a((Context)this.k, (float)this.d);
        this.g = (int)com.bytedance.sdk.component.adexpress.c.e.a((Context)this.k, (float)this.e);
        this.h = (int)com.bytedance.sdk.component.adexpress.c.e.a((Context)this.k, (float)this.f);
        this.l = g2 = new g(h2.j());
        if (g2.r() > 0) {
            this.g += 2 * this.l.r();
            this.h += 2 * this.l.r();
            this.i -= this.l.r();
            this.j -= this.l.r();
            List list = h2.k();
            if (list != null) {
                for (h h3 : list) {
                    h3.c(h3.f() + (float)com.bytedance.sdk.component.adexpress.c.e.b((Context)this.k, (float)this.l.r()));
                    h3.d(h3.g() + (float)com.bytedance.sdk.component.adexpress.c.e.b((Context)this.k, (float)this.l.r()));
                    h3.a((float)com.bytedance.sdk.component.adexpress.c.e.b((Context)this.k, (float)this.l.r()));
                    h3.b((float)com.bytedance.sdk.component.adexpress.c.e.b((Context)this.k, (float)this.l.r()));
                }
            }
        }
        boolean bl = this.l.n() > 0.0;
        this.p = bl;
        this.r = new com.bytedance.sdk.component.adexpress.dynamic.animation.view.a();
    }

    private Drawable[] a(List<String> list) {
        Drawable[] arrdrawable = new Drawable[list.size()];
        for (int i2 = 0; i2 < list.size(); ++i2) {
            String string2 = (String)list.get(i2);
            if (!string2.contains((CharSequence)"linear-gradient")) continue;
            String[] arrstring = string2.substring(1 + string2.indexOf("("), -1 + string2.length()).split(", ");
            int n2 = -1 + arrstring.length;
            int[] arrn = new int[n2];
            int n3 = 0;
            while (n3 < n2) {
                int n4 = n3 + 1;
                arrn[n3] = g.a((String)arrstring[n4].substring(0, 7));
                n3 = n4;
            }
            GradientDrawable gradientDrawable = this.a(this.a(arrstring[0]), arrn);
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(com.bytedance.sdk.component.adexpress.c.e.a((Context)this.k, (float)this.l.o()));
            arrdrawable[-1 + list.size() - i2] = gradientDrawable;
        }
        return arrdrawable;
    }

    private List<String> b(String string2) {
        ArrayList arrayList = new ArrayList();
        int n2 = 0;
        boolean bl = false;
        int n3 = 0;
        for (int i2 = 0; i2 < string2.length(); ++i2) {
            if (string2.charAt(i2) == '(') {
                ++n2;
                bl = true;
                continue;
            }
            if (string2.charAt(i2) != ')' || --n2 != 0 || !bl) continue;
            int n4 = i2 + 1;
            arrayList.add((Object)string2.substring(n3, n4));
            n3 = n4;
            bl = false;
        }
        return arrayList;
    }

    /*
     * Exception decompiling
     */
    protected Drawable a(boolean var1, String var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl156.3 : FAKE_TRY : trying to set 0 previously set to 1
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

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    protected GradientDrawable.Orientation a(String string2) {
        int n2;
        block6 : {
            try {
                n2 = (int)Float.parseFloat((String)string2.substring(0, -3 + string2.length()));
                if (n2 > 90) break block6;
            }
            catch (Exception exception) {
                return GradientDrawable.Orientation.LEFT_RIGHT;
            }
            return GradientDrawable.Orientation.LEFT_RIGHT;
        }
        if (n2 <= 180) {
            return GradientDrawable.Orientation.TOP_BOTTOM;
        }
        if (n2 > 270) return GradientDrawable.Orientation.BOTTOM_TOP;
        return GradientDrawable.Orientation.RIGHT_LEFT;
    }

    protected GradientDrawable a(GradientDrawable.Orientation orientation, int[] arrn) {
        if (arrn != null && arrn.length != 0) {
            if (arrn.length == 1) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(arrn[0]);
                return gradientDrawable;
            }
            return new GradientDrawable(orientation, arrn);
        }
        return new GradientDrawable();
    }

    protected b a(Bitmap bitmap) {
        return new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.a(bitmap, null);
    }

    public void a(int n2) {
        g g2 = this.l;
        if (g2 == null) {
            return;
        }
        if (!g2.a(n2)) {
            return;
        }
        this.i();
        int n3 = this.getChildCount();
        for (int i2 = 0; i2 < n3; ++i2) {
            View view = this.getChildAt(i2);
            if (view == null || !(this.getChildAt(i2) instanceof DynamicBaseWidget)) continue;
            ((DynamicBaseWidget)view).a(n2);
        }
    }

    protected void a(View view) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", (double)this.m.h());
            jSONObject.put("height", (double)this.m.i());
            if (d.b()) {
                view.setTag(a.t, (Object)this.l.G());
                view.setTag(a.u, (Object)this.m.j().b());
                view.setTag(a.v, (Object)this.m.c());
                view.setTag(a.w, (Object)jSONObject.toString());
                return;
            }
            view.setTag(s.e((Context)this.getContext(), (String)"tt_id_click_tag"), (Object)this.l.G());
            view.setTag(s.e((Context)this.getContext(), (String)"tt_id_click_area_type"), (Object)this.m.j().b());
            view.setTag(s.e((Context)this.getContext(), (String)"tt_id_click_area_id"), (Object)this.m.c());
            view.setTag(s.e((Context)this.getContext(), (String)"tt_id_area_rect_info"), (Object)jSONObject.toString());
            return;
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
            return;
        }
    }

    public void b() {
        com.bytedance.sdk.component.adexpress.dynamic.animation.a.b b2 = this.q;
        if (b2 != null) {
            b2.b();
        }
    }

    protected void b(View view) {
        h h2 = this.m;
        if (h2 == null) {
            return;
        }
        f f2 = h2.j().e();
        if (f2 != null) {
            view.setTag(s.e((Context)this.getContext(), (String)"tt_id_open_landing_page"), (Object)f2.aC());
        }
    }

    public boolean c() {
        this.i();
        this.f();
        this.d();
        return true;
    }

    protected boolean d() {
        View.OnTouchListener onTouchListener;
        View.OnClickListener onClickListener;
        Object object = this.o;
        if (object == null) {
            object = this;
        }
        if (this.e()) {
            onTouchListener = (View.OnTouchListener)this.getDynamicClickListener();
            onClickListener = (View.OnClickListener)this.getDynamicClickListener();
        } else {
            onTouchListener = u;
            onClickListener = v;
        }
        if (onTouchListener != null && onClickListener != null) {
            object.setOnTouchListener(onTouchListener);
            object.setOnClickListener(onClickListener);
        }
        this.a((View)object);
        this.b((View)object);
        return true;
    }

    public boolean e() {
        g g2 = this.l;
        return g2 != null && g2.x() != 0;
        {
        }
    }

    public void f() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.g, this.h);
        layoutParams.topMargin = this.j;
        layoutParams.leftMargin = this.i;
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams.setMarginStart(layoutParams.leftMargin);
            layoutParams.setMarginEnd(layoutParams.rightMargin);
        }
        this.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
    }

    public void g() {
        com.bytedance.sdk.component.adexpress.dynamic.animation.a.b b2;
        if (this.h()) {
            return;
        }
        Object object = this.o;
        if (object == null) {
            object = this;
        }
        this.q = b2 = new com.bytedance.sdk.component.adexpress.dynamic.animation.a.b(object, this.m.j().e().ar());
        b2.a();
    }

    protected Drawable getBackgroundDrawable() {
        return this.a(false, "");
    }

    public boolean getBeginInvisibleAndShow() {
        return this.p;
    }

    public int getClickArea() {
        return this.l.x();
    }

    protected GradientDrawable getDrawable() {
        return new GradientDrawable();
    }

    public com.bytedance.sdk.component.adexpress.dynamic.d.a getDynamicClickListener() {
        return this.n.getDynamicClickListener();
    }

    public int getDynamicHeight() {
        return this.h;
    }

    public f getDynamicLayoutBrickValue() {
        h h2 = this.m;
        if (h2 == null) {
            return null;
        }
        com.bytedance.sdk.component.adexpress.dynamic.b.e e2 = h2.j();
        if (e2 == null) {
            return null;
        }
        return e2.e();
    }

    public int getDynamicWidth() {
        return this.g;
    }

    public String getImageObjectFit() {
        return this.l.S();
    }

    @Override
    public float getMarqueeValue() {
        return this.s;
    }

    protected Drawable getMutilBackgroundDrawable() {
        try {
            LayerDrawable layerDrawable = new LayerDrawable(this.a(this.b(this.l.F().replaceAll("/\\*.*\\*/", ""))));
            return layerDrawable;
        }
        catch (Exception exception) {
            return null;
        }
    }

    @Override
    public float getRippleValue() {
        return this.a;
    }

    @Override
    public float getShineValue() {
        return this.b;
    }

    public float getStretchValue() {
        return this.t;
    }

    protected boolean h() {
        h h2 = this.m;
        return h2 == null || h2.j() == null || this.m.j().e() == null || this.m.j().e().ar() == null;
        {
        }
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.g();
    }

    protected void onDetachedFromWindow() {
        this.b();
        super.onDetachedFromWindow();
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.r.a(canvas, this, (View)this);
    }

    protected void onSizeChanged(int n2, int n3, int n4, int n5) {
        super.onSizeChanged(n2, n3, n4, n5);
        com.bytedance.sdk.component.adexpress.dynamic.animation.view.a a2 = this.r;
        Object object = this.o;
        if (object == null) {
            object = this;
        }
        a2.a((View)object, n2, n3);
    }

    public void setMarqueeValue(float f2) {
        this.s = f2;
        this.postInvalidate();
    }

    public void setRippleValue(float f2) {
        this.a = f2;
        this.postInvalidate();
    }

    public void setShineValue(float f2) {
        this.b = f2;
        this.postInvalidate();
    }

    public void setShouldInvisible(boolean bl) {
        this.p = bl;
    }

    public void setStretchValue(float f2) {
        this.t = f2;
        this.r.a((View)this, f2);
    }

}

