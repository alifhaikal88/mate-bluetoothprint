/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.util.AttributeSet
 *  android.view.SurfaceHolder
 *  android.widget.VideoView
 */
package com.applovin.impl.adview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.widget.VideoView;

public class AppLovinVideoView
extends VideoView {
    public AppLovinVideoView(Context context) {
        super(context, null, 0);
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void setVideoSize(int n2, int n3) {
        this.getHolder().setFixedSize(n2, n3);
        this.requestLayout();
        this.invalidate();
    }
}

