/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.core.bannerexpress;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressView;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.multipro.b.a;
import com.bytedance.sdk.openadsdk.utils.ad;

public class BannerExpressVideoView
extends BannerExpressView {
    public BannerExpressVideoView(Context context, q q2, AdSlot adSlot) {
        super(context, q2, adSlot);
    }

    @Override
    protected void a() {
        this.b = new NativeExpressVideoView(this.a, this.d, this.e, this.i);
        this.addView((View)this.b, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override
    public void a(q q2, AdSlot adSlot) {
        this.c = new NativeExpressVideoView(this.a, q2, adSlot, this.i);
        this.c.setExpressInteractionListener(new PAGBannerAdWrapperListener(){

            @Override
            public void onAdClicked(View view, int n2) {
                if (BannerExpressVideoView.this.f != null) {
                    BannerExpressVideoView.this.f.onAdClicked((View)BannerExpressVideoView.this, n2);
                }
            }

            @Override
            public void onAdDismissed() {
            }

            @Override
            public void onAdShow(View view, int n2) {
            }

            @Override
            public void onRenderFail(View view, String string, int n2) {
            }

            @Override
            public void onRenderSuccess(View view, float f2, float f3) {
                BannerExpressVideoView.this.a(f2, f3);
                BannerExpressVideoView.this.e();
            }
        });
        ad.a((View)this.c, 8);
        this.addView((View)this.c, new ViewGroup.LayoutParams(-1, -1));
    }

    public a getVideoModel() {
        if (this.b != null) {
            return ((NativeExpressVideoView)this.b).getVideoModel();
        }
        return null;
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

