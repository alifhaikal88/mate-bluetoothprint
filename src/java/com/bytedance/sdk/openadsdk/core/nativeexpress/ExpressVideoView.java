/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.widget.ImageView
 *  android.widget.RelativeLayout
 *  com.bykv.vk.openvk.component.video.api.d.b
 *  com.bykv.vk.openvk.component.video.api.d.c
 *  com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bykv.vk.openvk.component.video.api.d.b;
import com.bytedance.sdk.openadsdk.b.g;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.p;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.k.c;
import com.bytedance.sdk.openadsdk.utils.ad;

public class ExpressVideoView
extends NativeVideoTsView
implements View.OnClickListener {
    private boolean p = false;

    public ExpressVideoView(Context context, q q2, String string, g g2) {
        super(context, q2, false, string, false, false, g2);
        this.setOnClickListener((View.OnClickListener)this);
        this.setNeedNativeVideoPlayBtnVisible(false);
    }

    private void q() {
        ad.a((View)this.g, 0);
        ad.a((View)this.h, 0);
        ad.a((View)this.j, 8);
    }

    private void r() {
        this.g();
        if (this.g != null) {
            if (this.g.getVisibility() == 0) {
                return;
            }
            c.a().a(this.a.K().j(), this.a.K().c(), this.a.K().b(), this.h, this.a);
        }
        this.q();
    }

    protected void a(boolean bl) {
    }

    protected void b() {
        if (!this.e || !p.b(this.l)) {
            this.d = false;
        }
        super.b();
    }

    protected void c() {
        if (this.p) {
            super.c();
        }
    }

    public void d() {
        if (this.j != null) {
            ad.a((View)this.j, 8);
        }
    }

    protected void e() {
        this.g();
        ad.a((View)this.g, 0);
    }

    public void onClick(View view) {
        if (this.i != null && this.i.getVisibility() == 0) {
            ad.e((View)this.g);
        }
        this.c();
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void onWindowFocusChanged(boolean bl) {
        if (this.i != null && this.i.getVisibility() == 0) {
            this.r();
            return;
        }
        super.onWindowFocusChanged(bl);
    }

    protected void onWindowVisibilityChanged(int n2) {
        if (this.i != null && this.i.getVisibility() == 0) {
            this.r();
            return;
        }
        super.onWindowVisibilityChanged(n2);
    }

    public void setCanInterruptVideoPlay(boolean bl) {
        this.p = bl;
    }

    public void setShouldCheckNetChange(boolean bl) {
        if (this.b != null) {
            this.b.e(bl);
        }
    }

    public void setShowAdInteractionView(boolean bl) {
        b b2;
        if (this.b != null && (b2 = this.b.m()) != null) {
            b2.a(bl);
        }
    }
}

