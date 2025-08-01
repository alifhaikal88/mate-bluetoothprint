/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.Color
 *  android.util.AttributeSet
 *  android.util.DisplayMetrics
 *  android.util.TypedValue
 *  android.view.View
 *  android.widget.RelativeLayout
 *  android.widget.TextView
 *  com.applovin.sdk.AppLovinSdk
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.adview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.impl.adview.b;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;

public class AppLovinAdView
extends RelativeLayout {
    public static final String NAMESPACE = "http://schemas.applovin.com/android/1.0";
    private b a;

    public AppLovinAdView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppLovinAdView(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
        this.a(null, null, null, context, attributeSet);
    }

    public AppLovinAdView(AppLovinAdSize appLovinAdSize, Context context) {
        this(appLovinAdSize, null, context);
    }

    public AppLovinAdView(AppLovinAdSize appLovinAdSize, String string2, Context context) {
        super(context);
        this.a(appLovinAdSize, string2, null, context, null);
    }

    public AppLovinAdView(AppLovinSdk appLovinSdk, AppLovinAdSize appLovinAdSize, Context context) {
        this(appLovinSdk, appLovinAdSize, null, context);
    }

    public AppLovinAdView(AppLovinSdk appLovinSdk, AppLovinAdSize appLovinAdSize, String string2, Context context) {
        super(context.getApplicationContext());
        this.a(appLovinAdSize, string2, appLovinSdk, context, null);
    }

    private void a(AttributeSet attributeSet, Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int n2 = displayMetrics.widthPixels;
        int n3 = (int)TypedValue.applyDimension((int)1, (float)50.0f, (DisplayMetrics)displayMetrics);
        TextView textView = new TextView(context);
        textView.setBackgroundColor(Color.rgb((int)220, (int)220, (int)220));
        textView.setTextColor(-16777216);
        textView.setText((CharSequence)"AppLovin Ad");
        textView.setGravity(17);
        this.addView((View)textView, n2, n3);
    }

    private void a(AppLovinAdSize appLovinAdSize, String string2, AppLovinSdk appLovinSdk, Context context, AttributeSet attributeSet) {
        if (!this.isInEditMode()) {
            b b2;
            this.a = b2 = new b();
            b2.a(this, context, appLovinAdSize, string2, appLovinSdk, attributeSet);
            return;
        }
        this.a(attributeSet, context);
    }

    public void destroy() {
        b b2 = this.a;
        if (b2 != null) {
            b2.f();
        }
    }

    public b getController() {
        return this.a;
    }

    public AppLovinAdSize getSize() {
        b b2 = this.a;
        if (b2 != null) {
            return b2.b();
        }
        return null;
    }

    public String getZoneId() {
        b b2 = this.a;
        if (b2 != null) {
            return b2.c();
        }
        return null;
    }

    public void loadNextAd() {
        b b2 = this.a;
        if (b2 != null) {
            b2.a();
            return;
        }
        y.g("AppLovinSdk", "Unable to load next ad: AppLovinAdView is not initialized.");
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        b b2 = this.a;
        if (b2 != null) {
            b2.i();
        }
    }

    protected void onDetachedFromWindow() {
        b b2 = this.a;
        if (b2 != null) {
            b2.j();
        }
        super.onDetachedFromWindow();
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void pause() {
        b b2 = this.a;
        if (b2 != null) {
            b2.d();
        }
    }

    public void renderAd(AppLovinAd appLovinAd) {
        b b2 = this.a;
        if (b2 != null) {
            b2.a(appLovinAd);
        }
    }

    public void resume() {
        b b2 = this.a;
        if (b2 != null) {
            b2.e();
        }
    }

    public void setAdClickListener(AppLovinAdClickListener appLovinAdClickListener) {
        b b2 = this.a;
        if (b2 != null) {
            b2.a(appLovinAdClickListener);
        }
    }

    public void setAdDisplayListener(AppLovinAdDisplayListener appLovinAdDisplayListener) {
        b b2 = this.a;
        if (b2 != null) {
            b2.a(appLovinAdDisplayListener);
        }
    }

    public void setAdLoadListener(AppLovinAdLoadListener appLovinAdLoadListener) {
        b b2 = this.a;
        if (b2 != null) {
            b2.a(appLovinAdLoadListener);
        }
    }

    public void setAdViewEventListener(AppLovinAdViewEventListener appLovinAdViewEventListener) {
        b b2 = this.a;
        if (b2 != null) {
            b2.a(appLovinAdViewEventListener);
        }
    }

    public void setExtraInfo(String string2, Object object) {
        if (string2 != null) {
            b b2 = this.a;
            if (b2 != null) {
                b2.a(string2, object);
            }
            return;
        }
        throw new IllegalArgumentException("No key specified");
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppLovinAdView{zoneId='");
        stringBuilder.append(this.getZoneId());
        stringBuilder.append("\", size=");
        stringBuilder.append((Object)this.getSize());
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

