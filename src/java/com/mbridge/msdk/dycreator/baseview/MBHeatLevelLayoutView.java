/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.Color
 *  android.graphics.Typeface
 *  android.graphics.drawable.Drawable
 *  android.util.AttributeSet
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.TextView
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.foundation.tools.t
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.mbridge.msdk.dycreator.baseview.MBLinearLayout;
import com.mbridge.msdk.dycreator.e.c;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.t;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

public class MBHeatLevelLayoutView
extends MBLinearLayout {
    public MBHeatLevelLayoutView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.viewOnTouch((String)"com.mintegral.msdk", (View)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void setHeatCount(int n2) {
        try {
            this.removeAllViews();
            double d2 = c.a(n2, 10000.0, 2);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, c.a(this.getContext(), 30.0f));
            layoutParams.setMargins(15, 0, 0, 0);
            TextView textView = new TextView(this.getContext());
            textView.setTypeface(Typeface.defaultFromStyle((int)1));
            textView.setGravity(17);
            textView.setTextColor(Color.parseColor((String)"#FF000000"));
            textView.setTextSize(10.0f);
            Drawable drawable2 = this.getResources().getDrawable(t.a((Context)this.getContext(), (String)"mbridge_reward_user", (String)"drawable"));
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
            }
            textView.setCompoundDrawables(null, null, drawable2, null);
            String string2 = b.d().b();
            int n3 = this.getResources().getIdentifier("mbridge_reward_heat_count_unit", "string", string2);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(d2);
            stringBuilder.append(this.getResources().getString(n3));
            textView.setText((CharSequence)stringBuilder.toString());
            this.addView((View)textView, (ViewGroup.LayoutParams)layoutParams);
            return;
        }
        catch (Exception exception) {
            aa.d((String)"MBHeatLevelLayoutView", (String)exception.getMessage());
            return;
        }
    }
}

