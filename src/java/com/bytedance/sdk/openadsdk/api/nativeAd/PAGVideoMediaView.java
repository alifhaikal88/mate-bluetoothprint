/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  com.bykv.vk.openvk.component.video.api.d.c
 *  com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
 *  com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
 *  com.bytedance.sdk.openadsdk.apiImpl.feed.a
 *  com.bytedance.sdk.openadsdk.core.b.a
 *  com.bytedance.sdk.openadsdk.core.b.a$a
 *  com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
 *  com.bytedance.sdk.openadsdk.utils.c
 *  java.lang.Object
 */
package com.bytedance.sdk.openadsdk.api.nativeAd;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener;
import com.bytedance.sdk.openadsdk.apiImpl.feed.a;
import com.bytedance.sdk.openadsdk.core.b.a;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;

public class PAGVideoMediaView
extends PAGMediaView
implements a.a {
    private NativeVideoTsView b;
    private final a c;
    private q d;

    public PAGVideoMediaView(Context context, View view, a a2) {
        super(context);
        this.a(view);
        this.c = a2;
    }

    private void a() {
        NativeVideoTsView nativeVideoTsView = this.b;
        if (nativeVideoTsView != null) {
            nativeVideoTsView.n();
        }
    }

    private void a(View view) {
        if (view instanceof NativeVideoTsView) {
            NativeVideoTsView nativeVideoTsView;
            this.b = nativeVideoTsView = (NativeVideoTsView)view;
            this.addView((View)nativeVideoTsView, -1, -1);
        }
    }

    private boolean b() {
        NativeVideoTsView nativeVideoTsView = this.b;
        if (nativeVideoTsView != null) {
            return nativeVideoTsView.l();
        }
        return false;
    }

    public void close() {
        NativeVideoTsView nativeVideoTsView = this.b;
        if (nativeVideoTsView != null) {
            nativeVideoTsView.o();
        }
    }

    public long getVideoProgress() {
        NativeVideoTsView nativeVideoTsView = this.b;
        if (nativeVideoTsView != null && nativeVideoTsView.getNativeVideoController() != null) {
            return this.b.getNativeVideoController().e();
        }
        return 0L;
    }

    public void handleInterruptVideo() {
        if (!this.b()) {
            this.a();
        }
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.sdk.openadsdk.utils.c.a((ViewGroup)this, (q)this.d);
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void setMaterialMeta(q q2) {
        this.d = q2;
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        if (onClickListener instanceof com.bytedance.sdk.openadsdk.core.b.a) {
            ((com.bytedance.sdk.openadsdk.core.b.a)onClickListener).a((a.a)this);
        }
    }

    public void setVideoAdListener(final PAGVideoAdListener pAGVideoAdListener) {
        a a2 = this.c;
        if (a2 == null) {
            return;
        }
        a2.a(new PAGVideoAdListener(){

            public void onVideoAdComplete() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdComplete();
                }
            }

            public void onVideoAdPaused() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPaused();
                }
            }

            public void onVideoAdPlay() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPlay();
                }
            }

            public void onVideoError() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoError();
                }
            }
        });
    }

}

