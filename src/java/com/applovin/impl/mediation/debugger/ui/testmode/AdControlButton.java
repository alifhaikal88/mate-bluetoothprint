/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.ColorStateList
 *  android.graphics.drawable.Drawable
 *  android.graphics.drawable.GradientDrawable
 *  android.util.AttributeSet
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.Button
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.RelativeLayout
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$color
 *  java.lang.CharSequence
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.impl.mediation.debugger.ui.testmode;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.applovin.impl.sdk.utils.g;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.R;

public class AdControlButton
extends RelativeLayout
implements View.OnClickListener {
    private final GradientDrawable a;
    private final Button b;
    private final com.applovin.impl.adview.a c;
    private b d;
    private MaxAdFormat e;
    private a f;

    public AdControlButton(Context context) {
        this(context, null, 0);
    }

    public AdControlButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AdControlButton(Context context, AttributeSet attributeSet, int n2) {
        com.applovin.impl.adview.a a2;
        Button button;
        GradientDrawable gradientDrawable;
        super(context, attributeSet, n2);
        this.a = gradientDrawable = new GradientDrawable();
        this.b = button = new Button(this.getContext());
        this.c = a2 = new com.applovin.impl.adview.a(this.getContext(), 20, 16842873);
        this.d = b.a;
        this.setBackgroundColor(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.addView((View)frameLayout, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1, 17));
        button.setOnClickListener((View.OnClickListener)this);
        frameLayout.addView((View)button, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1, 17));
        gradientDrawable.setCornerRadius(20.0f);
        button.setBackground((Drawable)gradientDrawable);
        this.a();
        a2.setColor(-1);
        this.addView((View)a2, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1, 17));
        this.a(b.a);
    }

    private void a() {
        int[][] arrarrn = new int[][]{{16842919}, new int[0]};
        int[] arrn = new int[]{g.a(R.color.applovin_sdk_highlightTextColor, this.getContext()), -1};
        ColorStateList colorStateList = new ColorStateList((int[][])arrarrn, arrn);
        this.b.setTextColor(colorStateList);
    }

    private void a(b b2) {
        if (b.b == b2) {
            this.setEnabled(false);
            this.c.a();
        } else {
            this.setEnabled(true);
            this.c.b();
        }
        this.b.setText((CharSequence)this.b(b2));
        this.a.setColor(this.c(b2));
    }

    private String b(b b2) {
        if (b.a == b2) {
            return "Load";
        }
        if (b.b == b2) {
            return "";
        }
        return "Show";
    }

    private int c(b b2) {
        if (b.a == b2) {
            return g.a(R.color.applovin_sdk_brand_color, this.getContext());
        }
        if (b.b == b2) {
            return g.a(R.color.applovin_sdk_brand_color, this.getContext());
        }
        return g.a(R.color.applovin_sdk_adControlbutton_brightBlueColor, this.getContext());
    }

    public b getControlState() {
        return this.d;
    }

    public MaxAdFormat getFormat() {
        return this.e;
    }

    public void onClick(View view) {
        a a2 = this.f;
        if (a2 != null) {
            a2.onClick(this);
        }
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void setControlState(b b2) {
        if (this.d != b2) {
            this.a(b2);
        }
        this.d = b2;
    }

    public void setFormat(MaxAdFormat maxAdFormat) {
        this.e = maxAdFormat;
    }

    public void setOnClickListener(a a2) {
        this.f = a2;
    }

    public static interface a {
        public void onClick(AdControlButton var1);
    }

    public static final class b
    extends Enum<b> {
        public static final /* enum */ b a;
        public static final /* enum */ b b;
        public static final /* enum */ b c;
        private static final /* synthetic */ b[] d;

        static {
            b b2;
            b b3;
            b b4;
            a = b3 = new b();
            b = b4 = new b();
            c = b2 = new b();
            d = new b[]{b3, b4, b2};
        }

        public static b valueOf(String string2) {
            return (b)Enum.valueOf(b.class, (String)string2);
        }

        public static b[] values() {
            return (b[])d.clone();
        }
    }

}

