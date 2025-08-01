/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Color
 *  android.graphics.drawable.Drawable
 *  android.graphics.drawable.GradientDrawable
 *  android.util.AttributeSet
 *  android.view.MotionEvent
 *  android.view.View
 *  com.mbridge.msdk.dycreator.baseview.MBTextView
 *  com.mbridge.msdk.widget.FeedBackButton
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.String
 */
package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.mbridge.msdk.dycreator.baseview.MBTextView;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.t;
import com.mbridge.msdk.widget.FeedBackButton;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

public class MBFeedBack
extends MBTextView {
    public static String FEEDBACK_BTN_BACKGROUND_COLOR_STR = "#60000000";

    public MBFeedBack(Context context) {
        super(context);
        this.a();
    }

    public MBFeedBack(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a();
    }

    public MBFeedBack(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
        this.a();
    }

    private void a() {
        this.setText(t.a(this.getContext(), "mbridge_cm_feedback_btn_text", "string"));
        Context context = this.getContext();
        int n2 = af.b(context, 13.0f);
        this.setPadding(n2, 0, n2, 0);
        this.setTextIsSelectable(false);
        this.setGravity(17);
        this.setBackgroundColor(Color.parseColor((String)FEEDBACK_BTN_BACKGROUND_COLOR_STR));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius((float)af.b(context, 20.0f));
        gradientDrawable.setColor(Color.parseColor((String)FeedBackButton.FEEDBACK_BTN_BACKGROUND_COLOR_STR));
        this.setBackground((Drawable)gradientDrawable);
        this.setTextColor(-1);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.viewOnTouch((String)"com.mintegral.msdk", (View)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }
}

