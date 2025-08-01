/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.view.View
 *  android.widget.FrameLayout
 *  com.ironsource.mediationsdk.logger.IronLog
 *  java.lang.Deprecated
 *  java.lang.Object
 *  java.lang.String
 */
package com.ironsource.mediationsdk;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.l;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.sdk.BannerListener;
import com.ironsource.mediationsdk.sdk.LevelPlayBannerListener;

public class IronSourceBannerLayout
extends FrameLayout {
    ISBannerSize a;
    String b;
    Activity c;
    private View d;
    private boolean e = false;
    private boolean f = false;
    private a g;

    public IronSourceBannerLayout(Activity activity, ISBannerSize iSBannerSize) {
        super((Context)activity);
        this.c = activity;
        if (iSBannerSize == null) {
            iSBannerSize = ISBannerSize.BANNER;
        }
        this.a = iSBannerSize;
    }

    protected final void a() {
        this.e = true;
        this.c = null;
        this.a = null;
        this.b = null;
        this.d = null;
        this.g = null;
        this.removeBannerListener();
    }

    public Activity getActivity() {
        return this.c;
    }

    public BannerListener getBannerListener() {
        return l.a().a;
    }

    public LevelPlayBannerListener getLevelPlayBannerListener() {
        return l.a().b;
    }

    public String getPlacementName() {
        return this.b;
    }

    public ISBannerSize getSize() {
        return this.a;
    }

    public a getWindowFocusChangedListener() {
        return this.g;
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

    public void onWindowFocusChanged(boolean bl) {
        super.onWindowFocusChanged(bl);
    }

    public void removeBannerListener() {
        IronLog.API.info();
        l.a().a = null;
        l.a().b = null;
    }

    public void setBannerListener(BannerListener bannerListener) {
        IronLog.API.info();
        l.a().a = bannerListener;
    }

    public void setLevelPlayBannerListener(LevelPlayBannerListener levelPlayBannerListener) {
        IronLog.API.info();
        l.a().b = levelPlayBannerListener;
    }

    public void setPlacementName(String string) {
        this.b = string;
    }

    public void setWindowFocusChangedListener(a a2) {
        this.g = a2;
    }

    @Deprecated
    public static interface a
    extends com.ironsource.sdk.j.a {
    }

}

