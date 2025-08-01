/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.LayoutInflater
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.ImageView
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  android.widget.TextView
 *  com.mbridge.msdk.nativex.view.mbfullview.StarLevelLayoutView
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.mbridge.msdk.nativex.view.mbfullview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.tools.t;
import com.mbridge.msdk.nativex.view.mbfullview.BaseView;
import com.mbridge.msdk.nativex.view.mbfullview.StarLevelLayoutView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

public class MBridgeTopFullView
extends BaseView {
    public static final String INTERFACE_RESULT;
    protected ImageView j;
    protected TextView k;
    protected TextView l;
    protected StarLevelLayoutView m;

    static {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(MBridgeTopFullView.class.getName());
        stringBuilder.append("WithResault");
        INTERFACE_RESULT = stringBuilder.toString();
    }

    public MBridgeTopFullView(Context context) {
        super(context);
        int n2 = t.a(this.getContext(), "mbridge_nativex_fullscreen_top", "layout");
        View view = LayoutInflater.from((Context)this.getContext()).inflate(n2, (ViewGroup)this.i);
        if (view != null) {
            this.j = (ImageView)view.findViewById(t.a(this.getContext(), "mbridge_full_tv_display_icon", "id"));
            this.k = (TextView)view.findViewById(t.a(this.getContext(), "mbridge_full_tv_display_title", "id"));
            this.l = (TextView)view.findViewById(t.a(this.getContext(), "mbridge_full_tv_display_description", "id"));
            this.m = (StarLevelLayoutView)view.findViewById(t.a(this.getContext(), "mbridge_full_tv_feeds_star", "id"));
            this.l.setTextColor(-7829368);
            view.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-1, -1));
            this.updateLayoutParams();
        }
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.viewOnTouch((String)"com.mintegral.msdk", (View)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public TextView getMBridgeFullViewDisplayDscription() {
        return this.l;
    }

    public ImageView getMBridgeFullViewDisplayIcon() {
        return this.j;
    }

    public TextView getMBridgeFullViewDisplayTitle() {
        return this.k;
    }

    public StarLevelLayoutView getStarLevelLayoutView() {
        return this.m;
    }

    @Override
    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void updateLayoutParams() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(10);
        this.a.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(10);
        this.b.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
    }
}

