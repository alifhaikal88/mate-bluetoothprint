/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.Color
 *  android.graphics.drawable.ColorDrawable
 *  android.graphics.drawable.Drawable
 *  android.text.TextUtils
 *  android.util.AttributeSet
 *  android.util.DisplayMetrics
 *  android.util.TypedValue
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  android.widget.TextView
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.mediation.ads;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.applovin.impl.mediation.ads.MaxAdViewImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.b;
import com.applovin.impl.sdk.utils.q;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;

public class MaxAdView
extends RelativeLayout {
    private MaxAdViewImpl a;
    private View b;
    private int c;

    public MaxAdView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaxAdView(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
        String string2 = b.a(context, attributeSet, "http://schemas.applovin.com/android/1.0", "adUnitId");
        String string3 = b.a(context, attributeSet, "http://schemas.applovin.com/android/1.0", "adFormat");
        MaxAdFormat maxAdFormat = StringUtils.isValidString(string3) ? MaxAdFormat.formatFromString(string3) : b.a(context);
        MaxAdFormat maxAdFormat2 = maxAdFormat;
        int n3 = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 49);
        if (string2 != null) {
            if (!TextUtils.isEmpty((CharSequence)string2)) {
                this.a(string2, maxAdFormat2, n3, AppLovinSdk.getInstance(context), context);
                return;
            }
            throw new IllegalArgumentException("Empty ad unit ID specified");
        }
        throw new IllegalArgumentException("No ad unit ID specified");
    }

    public MaxAdView(String string2, Context context) {
        this(string2, AppLovinSdk.getInstance(context), context);
    }

    public MaxAdView(String string2, MaxAdFormat maxAdFormat, Context context) {
        this(string2, maxAdFormat, AppLovinSdk.getInstance(context), context);
    }

    public MaxAdView(String string2, MaxAdFormat maxAdFormat, AppLovinSdk appLovinSdk, Context context) {
        super(context.getApplicationContext());
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MaxAdView(adUnitId=");
        stringBuilder.append(string2);
        stringBuilder.append(", adFormat=");
        stringBuilder.append((Object)maxAdFormat);
        stringBuilder.append(", sdk=");
        stringBuilder.append((Object)appLovinSdk);
        stringBuilder.append(")");
        a.logApiCall("MaxAdView", stringBuilder.toString());
        this.a(string2, maxAdFormat, 49, appLovinSdk, context);
    }

    public MaxAdView(String string2, AppLovinSdk appLovinSdk, Context context) {
        this(string2, b.a(context), appLovinSdk, context);
    }

    private void a(MaxAdFormat maxAdFormat, Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int n2 = maxAdFormat == MaxAdFormat.MREC ? (int)TypedValue.applyDimension((int)1, (float)maxAdFormat.getSize().getWidth(), (DisplayMetrics)displayMetrics) : displayMetrics.widthPixels;
        int n3 = (int)TypedValue.applyDimension((int)1, (float)maxAdFormat.getSize().getHeight(), (DisplayMetrics)displayMetrics);
        TextView textView = new TextView(context);
        textView.setBackgroundColor(Color.rgb((int)220, (int)220, (int)220));
        textView.setTextColor(-16777216);
        textView.setText((CharSequence)"AppLovin MAX Ad");
        textView.setGravity(17);
        this.addView((View)textView, n2, n3);
    }

    private void a(String string2, MaxAdFormat maxAdFormat, int n2, AppLovinSdk appLovinSdk, Context context) {
        if (!this.isInEditMode()) {
            MaxAdViewImpl maxAdViewImpl;
            this.b = new View(context.getApplicationContext());
            this.b.setBackgroundColor(0);
            this.addView(this.b);
            this.b.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-1, -1));
            this.c = this.getVisibility();
            this.a = maxAdViewImpl = new MaxAdViewImpl(string2.trim(), maxAdFormat, this, this.b, appLovinSdk.coreSdk, context);
            this.setGravity(n2);
            if (this.getBackground() instanceof ColorDrawable) {
                this.setBackgroundColor(((ColorDrawable)this.getBackground()).getColor());
            }
            super.setBackgroundColor(0);
            return;
        }
        this.a(maxAdFormat, context);
    }

    public void destroy() {
        this.a.destroy();
    }

    public MaxAdFormat getAdFormat() {
        return this.a.getAdFormat();
    }

    public String getAdUnitId() {
        return this.a.getAdUnitId();
    }

    public String getPlacement() {
        return this.a.getPlacement();
    }

    public void loadAd() {
        this.a.loadAd();
    }

    protected void onWindowVisibilityChanged(int n2) {
        super.onWindowVisibilityChanged(n2);
        MaxAdViewImpl maxAdViewImpl = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onWindowVisibilityChanged(visibility=");
        stringBuilder.append(n2);
        stringBuilder.append(")");
        maxAdViewImpl.logApiCall(stringBuilder.toString());
        if (this.a != null && q.a(this.c, n2)) {
            this.a.onWindowVisibilityChanged(n2);
        }
        this.c = n2;
    }

    public void setAdReviewListener(MaxAdReviewListener maxAdReviewListener) {
        MaxAdViewImpl maxAdViewImpl = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setAdReviewListener(listener=");
        stringBuilder.append((Object)maxAdReviewListener);
        stringBuilder.append(")");
        maxAdViewImpl.logApiCall(stringBuilder.toString());
        this.a.setAdReviewListener(maxAdReviewListener);
    }

    public void setAlpha(float f2) {
        MaxAdViewImpl maxAdViewImpl = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setAlpha(alpha=");
        stringBuilder.append(f2);
        stringBuilder.append(")");
        maxAdViewImpl.logApiCall(stringBuilder.toString());
        View view = this.b;
        if (view != null) {
            view.setAlpha(f2);
        }
    }

    public void setBackgroundColor(int n2) {
        View view;
        MaxAdViewImpl maxAdViewImpl = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setBackgroundColor(color=");
        stringBuilder.append(n2);
        stringBuilder.append(")");
        maxAdViewImpl.logApiCall(stringBuilder.toString());
        MaxAdViewImpl maxAdViewImpl2 = this.a;
        if (maxAdViewImpl2 != null) {
            maxAdViewImpl2.setPublisherBackgroundColor(n2);
        }
        if ((view = this.b) != null) {
            view.setBackgroundColor(n2);
        }
    }

    public void setCustomData(String string2) {
        MaxAdViewImpl maxAdViewImpl = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setCustomData(value=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        maxAdViewImpl.logApiCall(stringBuilder.toString());
        this.a.setCustomData(string2);
    }

    public void setExtraParameter(String string2, String string3) {
        MaxAdViewImpl maxAdViewImpl = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setExtraParameter(key=");
        stringBuilder.append(string2);
        stringBuilder.append(", value=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        maxAdViewImpl.logApiCall(stringBuilder.toString());
        this.a.setExtraParameter(string2, string3);
    }

    public void setListener(MaxAdViewAdListener maxAdViewAdListener) {
        MaxAdViewImpl maxAdViewImpl = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setListener(listener=");
        stringBuilder.append((Object)maxAdViewAdListener);
        stringBuilder.append(")");
        maxAdViewImpl.logApiCall(stringBuilder.toString());
        this.a.setListener(maxAdViewAdListener);
    }

    public void setLocalExtraParameter(String string2, Object object) {
        MaxAdViewImpl maxAdViewImpl = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setLocalExtraParameter(key=");
        stringBuilder.append(string2);
        stringBuilder.append(", value=");
        stringBuilder.append(object);
        stringBuilder.append(")");
        maxAdViewImpl.logApiCall(stringBuilder.toString());
        this.a.setLocalExtraParameter(string2, object);
    }

    public void setPlacement(String string2) {
        this.a.setPlacement(string2);
    }

    public void setRevenueListener(MaxAdRevenueListener maxAdRevenueListener) {
        MaxAdViewImpl maxAdViewImpl = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setRevenueListener(listener=");
        stringBuilder.append((Object)maxAdRevenueListener);
        stringBuilder.append(")");
        maxAdViewImpl.logApiCall(stringBuilder.toString());
        this.a.setRevenueListener(maxAdRevenueListener);
    }

    public void startAutoRefresh() {
        this.a.startAutoRefresh();
    }

    public void stopAutoRefresh() {
        this.a.stopAutoRefresh();
    }

    public String toString() {
        MaxAdViewImpl maxAdViewImpl = this.a;
        if (maxAdViewImpl != null) {
            return maxAdViewImpl.toString();
        }
        return "MaxAdView";
    }
}

