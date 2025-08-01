/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewGroup$MarginLayoutParams
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.component.reward.a;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.dynamic.d;
import com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.component.reward.a.a;
import com.bytedance.sdk.openadsdk.component.reward.top.TopProxyLayout;
import com.bytedance.sdk.openadsdk.component.reward.top.b;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;

public class j {
    TopProxyLayout a;
    d b;
    private final Activity c;
    private final a d;
    private boolean e = false;

    public j(a a2) {
        this.c = a2.V;
        this.d = a2;
    }

    public void a() {
        TopProxyLayout topProxyLayout;
        if (this.e) {
            return;
        }
        this.e = true;
        this.a = topProxyLayout = (TopProxyLayout)this.c.findViewById(i.bj);
        if (topProxyLayout != null) {
            topProxyLayout.a(this.d.f, this.d.a);
            if (this.d.a.at()) {
                this.a(false);
                return;
            }
            this.a(this.d.a.an());
        }
    }

    public void a(int n2) {
        TopProxyLayout topProxyLayout = this.a;
        if (topProxyLayout != null && topProxyLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams)this.a.getLayoutParams()).topMargin = n2 - ad.b((Context)this.c, 20.0f);
        }
    }

    public void a(d d2) {
        this.b = d2;
    }

    public void a(b b2) {
        TopProxyLayout topProxyLayout = this.a;
        if (topProxyLayout != null) {
            topProxyLayout.setListener(b2);
        }
    }

    public void a(CharSequence charSequence) {
        TopProxyLayout topProxyLayout = this.a;
        if (topProxyLayout != null) {
            topProxyLayout.setSkipText(charSequence);
        }
    }

    public void a(String string, CharSequence charSequence) {
        TopProxyLayout topProxyLayout = this.a;
        if (topProxyLayout != null) {
            topProxyLayout.a(String.valueOf((Object)string), charSequence);
        }
    }

    public void a(boolean bl) {
        TopProxyLayout topProxyLayout = this.a;
        if (topProxyLayout != null) {
            topProxyLayout.setShowDislike(bl);
        }
    }

    public void b() {
        TopProxyLayout topProxyLayout = this.a;
        if (topProxyLayout != null) {
            topProxyLayout.d();
        }
    }

    public void b(int n2) {
        TopProxyLayout topProxyLayout = this.a;
        if (topProxyLayout != null && topProxyLayout.getITopLayout() != null) {
            if (n2 == 0) {
                return;
            }
            View view = this.a.getITopLayout().findViewById(520093713);
            if (view != null && view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams && view.getWidth() > 0 && view.getVisibility() == 0) {
                int[] arrn = new int[2];
                view.getLocationOnScreen(arrn);
                int n3 = n2 - (arrn[0] + view.getWidth());
                if (n3 < ad.b((Context)this.c, 16.0f)) {
                    ((ViewGroup.MarginLayoutParams)view.getLayoutParams()).rightMargin += ad.b((Context)this.c, 16.0f) - n3;
                    view.requestLayout();
                }
            }
        }
    }

    public void b(boolean bl) {
        d d2;
        TopProxyLayout topProxyLayout = this.a;
        if (topProxyLayout != null) {
            topProxyLayout.setSoundMute(bl);
        }
        if ((d2 = this.b) != null) {
            d2.setSoundMute(bl);
        }
    }

    public void c() {
        TopProxyLayout topProxyLayout = this.a;
        if (topProxyLayout != null) {
            topProxyLayout.e();
        }
    }

    public void c(boolean bl) {
        TopProxyLayout topProxyLayout = this.a;
        if (topProxyLayout != null) {
            topProxyLayout.setShowSound(bl);
        }
    }

    public void d() {
        TopProxyLayout topProxyLayout = this.a;
        if (topProxyLayout != null) {
            topProxyLayout.a();
        }
    }

    public void d(boolean bl) {
        TopProxyLayout topProxyLayout = this.a;
        if (topProxyLayout != null) {
            topProxyLayout.setShowSkip(bl);
        }
    }

    public void e() {
        TopProxyLayout topProxyLayout = this.a;
        if (topProxyLayout != null) {
            topProxyLayout.b();
        }
    }

    public void e(boolean bl) {
        TopProxyLayout topProxyLayout = this.a;
        if (topProxyLayout != null) {
            topProxyLayout.setSkipEnable(bl);
        }
    }

    public void f() {
        TopProxyLayout topProxyLayout = this.a;
        if (topProxyLayout != null) {
            topProxyLayout.c();
        }
    }
}

