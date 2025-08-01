/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewParent
 *  android.widget.FrameLayout
 *  com.bytedance.sdk.component.adexpress.b.k
 *  com.bytedance.sdk.component.adexpress.b.m
 *  com.bytedance.sdk.component.adexpress.b.n
 *  com.bytedance.sdk.component.adexpress.dynamic.a.b
 *  com.bytedance.sdk.component.adexpress.dynamic.b.e
 *  com.bytedance.sdk.component.adexpress.dynamic.b.f
 *  com.bytedance.sdk.component.adexpress.dynamic.b.h
 *  com.bytedance.sdk.component.adexpress.dynamic.d.a
 *  com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicUnKnowView
 *  com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 */
package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.b.k;
import com.bytedance.sdk.component.adexpress.b.m;
import com.bytedance.sdk.component.adexpress.b.n;
import com.bytedance.sdk.component.adexpress.dynamic.b;
import com.bytedance.sdk.component.adexpress.dynamic.b.f;
import com.bytedance.sdk.component.adexpress.dynamic.b.h;
import com.bytedance.sdk.component.adexpress.dynamic.c;
import com.bytedance.sdk.component.adexpress.dynamic.d;
import com.bytedance.sdk.component.adexpress.dynamic.d.a;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicUnKnowView;
import com.bytedance.sdk.component.adexpress.dynamic.e;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class DynamicRootView
extends FrameLayout
implements d,
com.bytedance.sdk.component.adexpress.theme.a {
    protected final n a;
    boolean b;
    public View c;
    private k d;
    private DynamicBaseWidget e;
    private a f;
    private ThemeStatusBroadcastReceiver g;
    private b h;
    private ViewGroup i = null;
    private int j = 0;
    private List<c> k = new ArrayList();
    private e l;
    private int m = 0;
    private int n = 0;
    private m o;
    private Context p;
    private String q;
    private Map<Integer, String> r;

    public DynamicRootView(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean bl, m m2, a a2) {
        n n2;
        super(context);
        this.p = context;
        this.a = n2 = new n();
        n2.a(2);
        this.f = a2;
        a2.a((View)this);
        this.g = themeStatusBroadcastReceiver;
        themeStatusBroadcastReceiver.a((com.bytedance.sdk.component.adexpress.theme.a)this);
        this.b = bl;
        this.o = m2;
    }

    private void a(ViewGroup viewGroup, h h2) {
        if (viewGroup == null) {
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup)viewGroup.getParent();
        if (viewGroup2 != null && h2.v()) {
            viewGroup2.setClipChildren(false);
            viewGroup2.setClipToPadding(false);
            ViewGroup viewGroup3 = (ViewGroup)viewGroup2.getParent();
            if (viewGroup3 != null) {
                viewGroup3.setClipChildren(false);
                viewGroup3.setClipToPadding(false);
            }
        }
    }

    private void a(h h2) {
        com.bytedance.sdk.component.adexpress.dynamic.b.e e2 = h2.j();
        if (e2 == null) {
            return;
        }
        f f2 = e2.e();
        if (f2 == null) {
            return;
        }
        this.a.b(f2.aC());
    }

    public DynamicBaseWidget a(h h2, ViewGroup viewGroup, int n2) {
        if (h2 == null) {
            return null;
        }
        List list = h2.k();
        DynamicBaseWidget dynamicBaseWidget = com.bytedance.sdk.component.adexpress.dynamic.a.b.a((Context)this.p, (DynamicRootView)this, (h)h2);
        if (dynamicBaseWidget instanceof DynamicUnKnowView) {
            int n3 = n2 == 3 ? 128 : 118;
            this.a(n3);
            return null;
        }
        this.a(h2);
        dynamicBaseWidget.c();
        if (viewGroup != null) {
            viewGroup.addView((View)dynamicBaseWidget);
            this.a(viewGroup, h2);
        }
        if (list != null) {
            if (list.size() <= 0) {
                return null;
            }
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                this.a((h)iterator.next(), (ViewGroup)dynamicBaseWidget, n2);
            }
            return dynamicBaseWidget;
        }
        return null;
    }

    public void a(double d2, double d3, double d4, double d5, float f2) {
        this.a.c(d2);
        this.a.d(d3);
        this.a.e(d4);
        this.a.f(d5);
        this.a.a(f2);
        this.a.b(f2);
        this.a.c(f2);
        this.a.d(f2);
    }

    public void a(int n2) {
        this.a.a(false);
        this.a.b(n2);
        this.d.a(this.a);
    }

    public void a(h h2, int n2) {
        this.e = this.a(h2, (ViewGroup)this, n2);
        this.a.a(true);
        this.a.a((double)this.e.e);
        this.a.b((double)this.e.f);
        this.a.a(this.c);
        this.d.a(this.a);
    }

    @Override
    public void a(CharSequence charSequence, int n2, int n3, boolean bl) {
        for (int i2 = 0; i2 < this.k.size(); ++i2) {
            if (this.k.get(i2) == null) continue;
            c c2 = (c)this.k.get(i2);
            int n4 = 1;
            if (n2 != n4) {
                n4 = 0;
            }
            c2.a(charSequence, (boolean)n4, n3, bl);
        }
    }

    @Override
    public void b(int n2) {
        DynamicBaseWidget dynamicBaseWidget = this.e;
        if (dynamicBaseWidget == null) {
            return;
        }
        dynamicBaseWidget.a(n2);
    }

    @Override
    public void f() {
        try {
            this.l.a();
        }
        catch (Exception exception) {}
    }

    public String getBgColor() {
        return this.q;
    }

    public Map<Integer, String> getBgMaterialCenterCalcColor() {
        return this.r;
    }

    public a getDynamicClickListener() {
        return this.f;
    }

    public int getLogoUnionHeight() {
        return this.m;
    }

    public k getRenderListener() {
        return this.d;
    }

    public m getRenderRequest() {
        return this.o;
    }

    public int getScoreCountWithIcon() {
        return this.n;
    }

    public ViewGroup getTimeOut() {
        return this.i;
    }

    public List<c> getTimeOutListener() {
        return this.k;
    }

    public int getTimedown() {
        return this.j;
    }

    public void setBgColor(String string2) {
        this.q = string2;
    }

    public void setBgMaterialCenterCalcColor(Map<Integer, String> map) {
        this.r = map;
    }

    public void setDislikeView(View view) {
        this.f.b(view);
    }

    public void setLogoUnionHeight(int n2) {
        this.m = n2;
    }

    public void setMuteListener(b b2) {
        this.h = b2;
    }

    public void setRenderListener(k k2) {
        this.d = k2;
        this.f.a(k2);
    }

    public void setScoreCountWithIcon(int n2) {
        this.n = n2;
    }

    @Override
    public void setSoundMute(boolean bl) {
        b b2 = this.h;
        if (b2 != null) {
            b2.setSoundMute(bl);
        }
    }

    public void setTimeOut(ViewGroup viewGroup) {
        this.i = viewGroup;
    }

    public void setTimeOutListener(c c2) {
        this.k.add((Object)c2);
    }

    @Override
    public void setTimeUpdate(int n2) {
        this.l.setTimeUpdate(n2);
    }

    public void setTimedown(int n2) {
        this.j = n2;
    }

    public void setVideoListener(e e2) {
        this.l = e2;
    }
}

