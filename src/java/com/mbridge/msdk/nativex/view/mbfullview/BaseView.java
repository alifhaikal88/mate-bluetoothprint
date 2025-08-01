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
 *  android.widget.FrameLayout
 *  android.widget.ImageView
 *  android.widget.LinearLayout
 *  android.widget.ProgressBar
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  android.widget.TextView
 *  com.mbridge.msdk.foundation.tools.t
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.nativex.view.mbfullview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.tools.t;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

public class BaseView
extends RelativeLayout {
    protected RelativeLayout a;
    protected RelativeLayout b;
    protected RelativeLayout c;
    protected ImageView d;
    protected TextView e;
    protected ProgressBar f;
    protected FrameLayout g;
    protected LinearLayout h;
    protected RelativeLayout i;
    public a style;

    public BaseView(Context context) {
        super(context);
        int n2 = t.a((Context)this.getContext(), (String)"mbridge_nativex_fullbasescreen", (String)"layout");
        View view = LayoutInflater.from((Context)this.getContext()).inflate(n2, (ViewGroup)this);
        this.i = (RelativeLayout)view;
        if (view != null) {
            this.a = (RelativeLayout)view.findViewById(t.a((Context)this.getContext(), (String)"mbridge_full_rl_playcontainer", (String)"id"));
            this.b = (RelativeLayout)view.findViewById(t.a((Context)this.getContext(), (String)"mbridge_full_player_parent", (String)"id"));
            this.c = (RelativeLayout)view.findViewById(t.a((Context)this.getContext(), (String)"mbridge_full_rl_close", (String)"id"));
            this.d = (ImageView)view.findViewById(t.a((Context)this.getContext(), (String)"mbridge_full_iv_close", (String)"id"));
            this.e = (TextView)view.findViewById(t.a((Context)this.getContext(), (String)"mbridge_full_tv_install", (String)"id"));
            this.f = (ProgressBar)view.findViewById(t.a((Context)this.getContext(), (String)"mbridge_full_pb_loading", (String)"id"));
            this.g = (FrameLayout)view.findViewById(t.a((Context)this.getContext(), (String)"mbridge_full_animation_content", (String)"id"));
            this.h = (LinearLayout)view.findViewById(t.a((Context)this.getContext(), (String)"mbridge_full_animation_player", (String)"id"));
            view.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-1, -1));
        }
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.viewOnTouch((String)"com.mintegral.msdk", (View)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public RelativeLayout getMBridgeFullClose() {
        return this.c;
    }

    public ImageView getMBridgeFullIvClose() {
        return this.d;
    }

    public ProgressBar getMBridgeFullPb() {
        return this.f;
    }

    public RelativeLayout getMBridgeFullPlayContainer() {
        return this.a;
    }

    public RelativeLayout getMBridgeFullPlayerParent() {
        return this.b;
    }

    public TextView getMBridgeFullTvInstall() {
        return this.e;
    }

    public a getStytle() {
        return this.style;
    }

    public FrameLayout getmAnimationContent() {
        return this.g;
    }

    public LinearLayout getmAnimationPlayer() {
        return this.h;
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void setStytle(a a2) {
        this.style = a2;
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        private static final /* synthetic */ a[] c;

        static {
            a a2;
            a a3;
            a = a3 = new a();
            b = a2 = new a();
            c = new a[]{a3, a2};
        }

        public static a valueOf(String string) {
            return (a)Enum.valueOf(a.class, (String)string);
        }

        public static a[] values() {
            return (a[])c.clone();
        }
    }

}

