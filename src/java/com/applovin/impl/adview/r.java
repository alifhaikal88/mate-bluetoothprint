/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.applovin.impl.adview.j
 *  com.applovin.impl.adview.j$a
 */
package com.applovin.impl.adview;

import android.content.Context;
import com.applovin.impl.adview.j;

public final class r
extends j {
    public r(Context context) {
        super(context);
    }

    public void a(int n2) {
        this.setViewScale((float)n2 / 30.0f);
    }

    public j.a getStyle() {
        return j.a.c;
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }
}

