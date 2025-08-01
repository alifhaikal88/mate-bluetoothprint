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
package com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.apiImpl.feed.c;
import com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.PAGFeedExpressBackupView;
import com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.a;
import com.bytedance.sdk.openadsdk.apiImpl.feed.h;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.f;
import com.bytedance.sdk.openadsdk.utils.ad;

public class b
extends h {
    protected final Context h;
    protected AdSlot i;
    protected NativeExpressView j;
    protected String k = "embeded_ad";
    private boolean l = false;

    public b(Context context, q q2, AdSlot adSlot) {
        super(context, q2, 5, true);
        this.b.h(1);
        this.d.a(this);
        this.h = context;
        this.i = adSlot;
        this.a();
        this.b();
    }

    private void a(float f2, float f3) {
        int n2 = ad.b(this.h, f2);
        int n3 = ad.b(this.h, f3);
        ViewGroup.LayoutParams layoutParams = this.j.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(n2, n3);
        }
        layoutParams.width = n2;
        layoutParams.height = n3;
        this.j.setLayoutParams(layoutParams);
    }

    private void b() {
        NativeExpressView nativeExpressView = this.j;
        if (nativeExpressView != null) {
            nativeExpressView.setBackupListener(new com.bytedance.sdk.component.adexpress.b.c(){

                @Override
                public boolean a(ViewGroup viewGroup, int n2) {
                    PAGFeedExpressBackupView pAGFeedExpressBackupView = new PAGFeedExpressBackupView(b.this.j.getContext());
                    pAGFeedExpressBackupView.setExtraFuncationHelper(b.this.d);
                    pAGFeedExpressBackupView.a(b.this.j);
                    return true;
                }
            });
        }
    }

    protected void a() {
        this.j = new NativeExpressView(this.h, this.b, this.i, this.k);
        this.c();
    }

    public void a(boolean bl) {
        this.l = bl;
    }

    protected void c() {
        NativeExpressView nativeExpressView = this.j;
        if (nativeExpressView != null) {
            nativeExpressView.setExpressInteractionListener(new PAGBannerAdWrapperListener(){

                @Override
                public void onAdClicked(View view, int n2) {
                }

                @Override
                public void onAdDismissed() {
                }

                @Override
                public void onAdShow(View view, int n2) {
                }

                @Override
                public void onRenderFail(View view, String string2, int n2) {
                }

                @Override
                public void onRenderSuccess(View view, float f2, float f3) {
                    if (b.this.j.n()) {
                        com.bytedance.sdk.openadsdk.apiImpl.feed.b b2 = new com.bytedance.sdk.openadsdk.apiImpl.feed.b(b.this.h, b.this.b, 5, b.this.i, b.this.d, b.this.a);
                        b b3 = b.this;
                        if (b3 instanceof a) {
                            b2.a(((NativeExpressVideoView)b3.d()).getVideoAdListener());
                        }
                        b.this.d.a(b.this.j.getClickCreativeListener());
                        PAGMediaView pAGMediaView = b.this.d.i();
                        if (pAGMediaView == null) {
                            pAGMediaView = new PAGMediaView(b.this.h);
                        }
                        b.this.j.addView((View)pAGMediaView);
                        return;
                    }
                    b.this.a(f2, f3);
                    if (b.this.l) {
                        b.this.j.i();
                    }
                }
            });
        }
    }

    public NativeExpressView d() {
        return this.j;
    }

    public void e() {
        NativeExpressView nativeExpressView = this.j;
        if (nativeExpressView != null) {
            nativeExpressView.j();
        }
    }

}

