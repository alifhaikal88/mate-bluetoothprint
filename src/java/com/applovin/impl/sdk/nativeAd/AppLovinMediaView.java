/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.drawable.Drawable
 *  android.net.Uri
 *  android.os.StrictMode
 *  android.os.StrictMode$ThreadPolicy
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.widget.FrameLayout
 *  android.widget.ImageView
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$id
 *  com.applovin.sdk.R$layout
 *  java.lang.Boolean
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.impl.sdk.nativeAd;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.StrictMode;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.applovin.impl.c.a;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.l;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.R;

public class AppLovinMediaView
extends FrameLayout {
    protected final ImageView imageView;
    protected final y logger;
    protected final o sdk;

    public AppLovinMediaView(AppLovinNativeAdImpl appLovinNativeAdImpl, o o2, Context context) {
        ImageView imageView;
        super(context);
        this.setBackgroundColor(-16777216);
        this.sdk = o2;
        this.logger = o2.F();
        LayoutInflater.from((Context)context).inflate(R.layout.applovin_native_ad_media_view, (ViewGroup)this, true);
        Uri uri = appLovinNativeAdImpl.getMainImageUri();
        a a2 = appLovinNativeAdImpl.getVastAd();
        Uri uri2 = a2 != null ? a2.h() : null;
        if (uri == null && uri2 == null) {
            throw new IllegalStateException("AppLovin native ad missing image AND video resources");
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.allowThreadDiskReads();
        this.setOnClickListener((View.OnClickListener)appLovinNativeAdImpl);
        this.imageView = imageView = (ImageView)this.findViewById(R.id.image_view);
        if (uri != null) {
            if (((Boolean)o2.a(b.gS)).booleanValue()) {
                l.a(imageView, uri, o2);
            } else {
                imageView.setImageURI(uri);
            }
        }
        StrictMode.setThreadPolicy((StrictMode.ThreadPolicy)threadPolicy);
    }

    public void destroy() {
        this.setOnClickListener(null);
        this.removeAllViews();
    }

    public float getAspectRatio() {
        Drawable drawable;
        ImageView imageView = this.imageView;
        if (imageView != null && (drawable = imageView.getDrawable()) != null) {
            return (float)drawable.getIntrinsicWidth() / (float)drawable.getIntrinsicHeight();
        }
        return 0.0f;
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }
}

