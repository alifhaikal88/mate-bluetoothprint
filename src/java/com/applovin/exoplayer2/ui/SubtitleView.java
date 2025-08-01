/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.util.AttributeSet
 *  android.view.View
 *  android.view.accessibility.CaptioningManager
 *  android.view.accessibility.CaptioningManager$CaptionStyle
 *  android.widget.FrameLayout
 *  com.applovin.exoplayer2.ab
 *  com.applovin.exoplayer2.ac
 *  com.applovin.exoplayer2.ak
 *  com.applovin.exoplayer2.am
 *  com.applovin.exoplayer2.an
 *  com.applovin.exoplayer2.an$a
 *  com.applovin.exoplayer2.an$b
 *  com.applovin.exoplayer2.an$c
 *  com.applovin.exoplayer2.an$d
 *  com.applovin.exoplayer2.an$e
 *  com.applovin.exoplayer2.ba
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.List
 */
package com.applovin.exoplayer2.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import com.applovin.exoplayer2.ab;
import com.applovin.exoplayer2.ac;
import com.applovin.exoplayer2.ak;
import com.applovin.exoplayer2.am;
import com.applovin.exoplayer2.an;
import com.applovin.exoplayer2.an$b$-CC;
import com.applovin.exoplayer2.an$d$-CC;
import com.applovin.exoplayer2.ba;
import com.applovin.exoplayer2.h.ad;
import com.applovin.exoplayer2.i.a;
import com.applovin.exoplayer2.j.h;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.o;
import com.applovin.exoplayer2.ui.b;
import com.applovin.exoplayer2.ui.c;
import com.applovin.exoplayer2.ui.j;
import com.applovin.exoplayer2.ui.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class SubtitleView
extends FrameLayout
implements an.d {
    private List<com.applovin.exoplayer2.i.a> a = Collections.emptyList();
    private c b = c.a;
    private int c = 0;
    private float d = 0.0533f;
    private float e = 0.08f;
    private boolean f = true;
    private boolean g = true;
    private int h;
    private a i;
    private View j;

    public SubtitleView(Context context) {
        this(context, null);
    }

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b b2 = new b(context);
        this.i = b2;
        this.j = b2;
        this.addView((View)b2);
        this.h = 1;
    }

    private com.applovin.exoplayer2.i.a a(com.applovin.exoplayer2.i.a a2) {
        a.a a3 = a2.a();
        if (!this.f) {
            j.a(a3);
        } else if (!this.g) {
            j.b(a3);
        }
        return a3.e();
    }

    private void a(int n2, float f2) {
        this.c = n2;
        this.d = f2;
        this.e();
    }

    private void e() {
        this.i.a(this.getCuesWithStylingPreferencesApplied(), this.b, this.d, this.c, this.e);
    }

    private List<com.applovin.exoplayer2.i.a> getCuesWithStylingPreferencesApplied() {
        if (this.f && this.g) {
            return this.a;
        }
        ArrayList arrayList = new ArrayList(this.a.size());
        for (int i2 = 0; i2 < this.a.size(); ++i2) {
            arrayList.add((Object)this.a((com.applovin.exoplayer2.i.a)this.a.get(i2)));
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        int n2 = ai.a;
        float f2 = 1.0f;
        if (n2 >= 19) {
            if (this.isInEditMode()) {
                return f2;
            }
            CaptioningManager captioningManager = (CaptioningManager)this.getContext().getSystemService("captioning");
            if (captioningManager != null && captioningManager.isEnabled()) {
                f2 = captioningManager.getFontScale();
            }
        }
        return f2;
    }

    private c getUserCaptionStyle() {
        if (ai.a >= 19 && !this.isInEditMode()) {
            CaptioningManager captioningManager = (CaptioningManager)this.getContext().getSystemService("captioning");
            if (captioningManager != null && captioningManager.isEnabled()) {
                return c.a(captioningManager.getUserStyle());
            }
            return c.a;
        }
        return c.a;
    }

    private <T extends View> void setView(T t2) {
        this.removeView(this.j);
        View view = this.j;
        if (view instanceof l) {
            ((l)view).a();
        }
        this.j = t2;
        this.i = (a)t2;
        this.addView(t2);
    }

    public /* synthetic */ void a() {
        an$d$-CC.$default$a(this);
    }

    public /* synthetic */ void a(float f2) {
        an$d$-CC.$default$a((an.d)this, f2);
    }

    public void a(float f2, boolean bl) {
        this.a((int)bl, f2);
    }

    public /* synthetic */ void a(int n2, int n3) {
        an$d$-CC.$default$a((an.d)this, n2, n3);
    }

    public /* synthetic */ void a(int n2, boolean bl) {
        an$d$-CC.$default$a((an.d)this, n2, bl);
    }

    public /* synthetic */ void a(ab ab2, int n2) {
        an$d$-CC.$default$a((an.d)this, ab2, n2);
    }

    public /* synthetic */ void a(ac ac2) {
        an$d$-CC.$default$a((an.d)this, ac2);
    }

    public /* synthetic */ void a(ak ak2) {
        an$d$-CC.$default$a((an.d)this, ak2);
    }

    public /* synthetic */ void a(am am2) {
        an$d$-CC.$default$a((an.d)this, am2);
    }

    public /* synthetic */ void a(an.a a2) {
        an$d$-CC.$default$a((an.d)this, a2);
    }

    public /* synthetic */ void a(an.e e2, an.e e3, int n2) {
        an$d$-CC.$default$a(this, e2, e3, n2);
    }

    public /* synthetic */ void a(an an2, an.c c2) {
        an$d$-CC.$default$a((an.d)this, an2, c2);
    }

    public /* synthetic */ void a(ba ba2, int n2) {
        an$d$-CC.$default$a((an.d)this, ba2, n2);
    }

    public /* synthetic */ void a(com.applovin.exoplayer2.g.a a2) {
        an$d$-CC.$default$a((an.d)this, a2);
    }

    public /* synthetic */ void a(ad ad2, h h2) {
        an$d$-CC.$default$a((an.d)this, ad2, h2);
    }

    public /* synthetic */ void a(com.applovin.exoplayer2.m.o o2) {
        an$d$-CC.$default$a((an.d)this, o2);
    }

    public /* synthetic */ void a(o o2) {
        an$d$-CC.$default$a((an.d)this, o2);
    }

    public void a(List<com.applovin.exoplayer2.i.a> list) {
        this.setCues(list);
    }

    public /* synthetic */ void a(boolean bl, int n2) {
        an$b$-CC.$default$a((an.b)this, bl, n2);
    }

    public /* synthetic */ void a_(boolean bl) {
        an$d$-CC.$default$a_(this, bl);
    }

    public /* synthetic */ void b() {
        an$b$-CC.$default$b((an.b)this);
    }

    public /* synthetic */ void b(int n2) {
        an$d$-CC.$default$b((an.d)this, n2);
    }

    public /* synthetic */ void b(ak ak2) {
        an$d$-CC.$default$b((an.d)this, ak2);
    }

    public /* synthetic */ void b(boolean bl, int n2) {
        an$d$-CC.$default$b(this, bl, n2);
    }

    public /* synthetic */ void b_(boolean bl) {
        an$d$-CC.$default$b_(this, bl);
    }

    public void c() {
        this.setFractionalTextSize(0.0533f * this.getUserCaptionFontScale());
    }

    public /* synthetic */ void c(int n2) {
        an$d$-CC.$default$c(this, n2);
    }

    public /* synthetic */ void c(boolean bl) {
        an$b$-CC.$default$c((an.b)this, bl);
    }

    public void d() {
        this.setStyle(this.getUserCaptionStyle());
    }

    public /* synthetic */ void d(int n2) {
        an$d$-CC.$default$d((an.d)this, n2);
    }

    public /* synthetic */ void d(boolean bl) {
        an$d$-CC.$default$d((an.d)this, bl);
    }

    public /* synthetic */ void e(int n2) {
        an$b$-CC.$default$e((an.b)this, n2);
    }

    public /* synthetic */ void e(boolean bl) {
        an$d$-CC.$default$e(this, bl);
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void setApplyEmbeddedFontSizes(boolean bl) {
        this.g = bl;
        this.e();
    }

    public void setApplyEmbeddedStyles(boolean bl) {
        this.f = bl;
        this.e();
    }

    public void setBottomPaddingFraction(float f2) {
        this.e = f2;
        this.e();
    }

    public void setCues(List<com.applovin.exoplayer2.i.a> list) {
        if (list == null) {
            list = Collections.emptyList();
        }
        this.a = list;
        this.e();
    }

    public void setFractionalTextSize(float f2) {
        this.a(f2, false);
    }

    public void setStyle(c c2) {
        this.b = c2;
        this.e();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void setViewType(int n2) {
        if (this.h == n2) {
            return;
        }
        if (n2 != 1) {
            if (n2 != 2) throw new IllegalArgumentException();
            this.setView(new l(this.getContext()));
        } else {
            this.setView(new b(this.getContext()));
        }
        this.h = n2;
    }

    static interface a {
        public void a(List<com.applovin.exoplayer2.i.a> var1, c var2, float var3, int var4, float var5);
    }

}

