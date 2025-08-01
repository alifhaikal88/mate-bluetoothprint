/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.bytedance.sdk.component.adexpress.c
 *  com.bytedance.sdk.openadsdk.apiImpl.feed.a
 */
package com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.c;
import com.bytedance.sdk.openadsdk.apiImpl.feed.a;
import com.bytedance.sdk.openadsdk.core.model.m;
import com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;

public class PAGFeedExpressBackupView
extends BackupView {
    private NativeExpressView a;
    private a m;

    public PAGFeedExpressBackupView(Context context) {
        super(context);
    }

    @Override
    protected void a(View view, int n2, m m2) {
        NativeExpressView nativeExpressView = this.a;
        if (nativeExpressView != null) {
            nativeExpressView.a(view, n2, m2);
        }
    }

    public void a(NativeExpressView nativeExpressView) {
        this.a = nativeExpressView;
        nativeExpressView.addView((View)this, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
    }

    @Override
    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void setExtraFuncationHelper(a a2) {
        this.m = a2;
    }
}

