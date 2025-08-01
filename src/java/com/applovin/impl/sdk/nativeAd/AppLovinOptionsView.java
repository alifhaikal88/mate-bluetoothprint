/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.net.Uri
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$drawable
 */
package com.applovin.impl.sdk.nativeAd;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.u;
import com.applovin.sdk.R;

public class AppLovinOptionsView
extends FrameLayout
implements View.OnClickListener {
    private final Uri privacyDestinationUri;
    private final o sdk;

    public AppLovinOptionsView(AppLovinNativeAdImpl appLovinNativeAdImpl, o o2, Context context) {
        super(context);
        this.sdk = o2;
        this.privacyDestinationUri = appLovinNativeAdImpl.getPrivacyDestinationUri();
        ImageView imageView = new ImageView(this.getContext());
        imageView.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        Uri uri = appLovinNativeAdImpl.getPrivacyIconUri();
        if (uri != null) {
            imageView.setImageURI(uri);
        } else {
            imageView.setImageResource(R.drawable.applovin_ic_privacy_icon_layered_list);
        }
        this.addView((View)imageView);
        this.setOnClickListener((View.OnClickListener)this);
    }

    public void destroy() {
        this.setOnClickListener(null);
        this.removeAllViews();
    }

    public void onClick(View view) {
        u.a(this.privacyDestinationUri, o.au(), this.sdk);
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }
}

