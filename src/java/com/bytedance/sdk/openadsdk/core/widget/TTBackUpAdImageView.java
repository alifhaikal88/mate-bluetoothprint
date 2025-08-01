/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  com.bytedance.sdk.component.utils.s
 *  com.bytedance.sdk.openadsdk.core.customview.PAGImageView
 *  com.bytedance.sdk.openadsdk.utils.ad
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.utils.ad;

public class TTBackUpAdImageView
extends PAGImageView {
    public TTBackUpAdImageView(Context context) {
        super(context);
        this.a();
    }

    private void a() {
        this.setId(520093739);
        this.setImageResource(s.d((Context)this.getContext(), (String)"tt_ad_logo_new"));
        this.setPadding(ad.b((Context)this.getContext(), (float)1.0f), ad.b((Context)this.getContext(), (float)1.0f), ad.b((Context)this.getContext(), (float)1.0f), ad.b((Context)this.getContext(), (float)1.0f));
        this.setScaleType(ImageView.ScaleType.FIT_XY);
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        layoutParams.width = ad.b((Context)this.getContext(), (float)28.0f);
        layoutParams.height = ad.b((Context)this.getContext(), (float)13.0f);
        super.setLayoutParams(layoutParams);
    }
}

