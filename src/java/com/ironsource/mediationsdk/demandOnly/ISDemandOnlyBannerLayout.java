/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.ironsource.mediationsdk.ISBannerSize
 *  com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerListener
 *  com.ironsource.mediationsdk.logger.IronLog
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.ironsource.mediationsdk.demandOnly;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerListener;
import com.ironsource.mediationsdk.demandOnly.a;
import com.ironsource.mediationsdk.logger.IronLog;

public class ISDemandOnlyBannerLayout
extends FrameLayout {
    View a;
    ISBannerSize b;
    String c;
    Activity d;
    boolean e = false;
    private a f;

    public ISDemandOnlyBannerLayout(Activity activity, ISBannerSize iSBannerSize) {
        super((Context)activity);
        this.d = activity;
        if (iSBannerSize == null) {
            iSBannerSize = ISBannerSize.BANNER;
        }
        this.b = iSBannerSize;
        this.f = new a();
    }

    public Activity getActivity() {
        return this.d;
    }

    public ISDemandOnlyBannerListener getBannerDemandOnlyListener() {
        return (ISDemandOnlyBannerListener)this.f.a();
    }

    public View getBannerView() {
        return this.a;
    }

    public a getListener() {
        return this.f;
    }

    public String getPlacementName() {
        return this.c;
    }

    public ISBannerSize getSize() {
        return this.b;
    }

    public boolean isDestroyed() {
        return this.e;
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void removeBannerListener() {
        IronLog.API.info();
        this.f.a(null);
    }

    public void setBannerDemandOnlyListener(ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
        IronLog.API.info();
        this.f.a((Object)iSDemandOnlyBannerListener);
    }

    public void setPlacementName(String string2) {
        this.c = string2;
    }

}

