/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewParent
 *  android.widget.RelativeLayout
 *  java.lang.String
 */
package com.unity3d.services.banners.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.unity3d.services.banners.bridge.BannerBridge;
import com.unity3d.services.banners.view.ScarBannerContainer$$ExternalSyntheticLambda0;
import com.unity3d.services.core.misc.Utilities;

public class ScarBannerContainer
extends RelativeLayout {
    private String _bannerAdId;

    public ScarBannerContainer(Context context, String string2) {
        super(context);
        this._bannerAdId = string2;
    }

    static /* synthetic */ void lambda$destroy$0(ScarBannerContainer scarBannerContainer) {
        scarBannerContainer.removeAllViews();
        ViewParent viewParent = scarBannerContainer.getParent();
        if (viewParent instanceof ViewGroup) {
            ((ViewGroup)viewParent).removeView((View)scarBannerContainer);
        }
    }

    public void destroy() {
        Utilities.runOnUiThread(new ScarBannerContainer$$ExternalSyntheticLambda0(this));
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        BannerBridge.didAttachScarBanner(this._bannerAdId);
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        BannerBridge.didDetachScarBanner(this._bannerAdId);
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }
}

