/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.drawable.Drawable
 *  android.view.View
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.impl.adview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.applovin.impl.adview.p;

public class v
extends View {
    private final p a;
    private boolean b;

    public v(p p2, Context context) {
        super(context);
        this.a = p2;
        this.setClickable(false);
        this.setFocusable(false);
    }

    public void a() {
        this.a(null);
    }

    public void a(a a2) {
        if (this.b) {
            if (a2 != null) {
                a2.a();
            }
            return;
        }
        Drawable drawable2 = this.a.a();
        if (drawable2 == null) {
            if (a2 != null) {
                a2.b();
            }
            return;
        }
        this.setBackground(drawable2);
        this.b = true;
        if (a2 != null) {
            a2.a();
        }
    }

    public boolean b() {
        return this.b;
    }

    public String getIdentifier() {
        return this.a.b();
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    static interface a {
        public void a();

        public void b();
    }

}

