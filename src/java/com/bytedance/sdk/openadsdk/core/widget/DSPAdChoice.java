/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  android.widget.ImageView
 */
package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.k.c;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;

public class DSPAdChoice
extends PAGImageView {
    public DSPAdChoice(Context context) {
        super(context);
        this.a();
    }

    private void a() {
        this.setVisibility(8);
        this.setId(i.bh);
    }

    public void a(int n2, q q2) {
        if (q2.at() || q2.av() && q2.h()) {
            ad.a((View)this, 0);
            c.a().a((int)ad.a(this.getContext(), n2, true), (ImageView)this, q2);
        }
    }

    @Override
    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }
}

