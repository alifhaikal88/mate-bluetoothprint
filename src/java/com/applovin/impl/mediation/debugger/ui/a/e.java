/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Dialog
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.drawable.Drawable
 *  android.os.Bundle
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.ImageButton
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.applovin.sdk.AppLovinSdkUtils$Size
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$drawable
 *  java.lang.Object
 */
package com.applovin.impl.mediation.debugger.ui.a;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.R;

public class e
extends Dialog {
    private ViewGroup a;
    private AppLovinSdkUtils.Size b;
    private Activity c;
    private RelativeLayout d;

    public e(ViewGroup viewGroup, AppLovinSdkUtils.Size size, Activity activity) {
        super((Context)activity, 16973840);
        this.a = viewGroup;
        this.b = size;
        this.c = activity;
        this.requestWindowFeature(1);
    }

    public void dismiss() {
        this.d.removeView((View)this.a);
        super.dismiss();
    }

    protected void onCreate(Bundle bundle) {
        RelativeLayout relativeLayout;
        super.onCreate(bundle);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(AppLovinSdkUtils.dpToPx((Context)this.c, (int)this.b.getWidth()), AppLovinSdkUtils.dpToPx((Context)this.c, (int)this.b.getHeight()));
        layoutParams.addRule(13);
        this.a.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        int n2 = AppLovinSdkUtils.dpToPx((Context)this.c, (int)60);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(n2, n2);
        layoutParams2.addRule(14);
        layoutParams2.addRule(12);
        ImageButton imageButton = new ImageButton((Context)this.c);
        imageButton.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        imageButton.setImageDrawable(this.c.getResources().getDrawable(R.drawable.applovin_ic_x_mark));
        imageButton.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageButton.setColorFilter(-1);
        imageButton.setBackground(null);
        imageButton.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                e.this.dismiss();
            }
        });
        this.d = relativeLayout = new RelativeLayout((Context)this.c);
        relativeLayout.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-1, -1));
        this.d.setBackgroundColor(Integer.MIN_VALUE);
        this.d.addView((View)imageButton);
        this.d.addView((View)this.a);
        this.d.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                e.this.dismiss();
            }
        });
        this.setContentView((View)this.d);
    }

}

