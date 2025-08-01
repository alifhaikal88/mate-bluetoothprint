/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.Button
 *  com.bytedance.sdk.component.utils.s
 *  com.bytedance.sdk.openadsdk.utils.ad
 *  com.bytedance.sdk.openadsdk.utils.i
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.Button;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;

public class LandingPageBrowserDownloadButton
extends Button {
    public LandingPageBrowserDownloadButton(Context context) {
        super(context);
        this.a();
    }

    private void a() {
        this.setId(i.am);
        Context context = this.getContext();
        this.setLayoutParams(new ViewGroup.LayoutParams(-1, ad.b((Context)context, (float)48.0f)));
        this.setBackgroundResource(s.d((Context)context, (String)"tt_browser_download_selector"));
        this.setText(s.b((Context)context, (String)"tt_video_download_apk"));
        this.setTextColor(-1);
        this.setTextSize(2, 16.0f);
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }
}

