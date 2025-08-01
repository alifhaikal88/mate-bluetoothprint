/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.util.AttributeSet
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.ImageView
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.Exception
 *  java.lang.String
 */
package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.mbridge.msdk.dycreator.baseview.MBLinearLayout;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.t;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

public class MBStarLevelLayoutView
extends MBLinearLayout {
    public MBStarLevelLayoutView(Context context, AttributeSet attributeSet) {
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
    public void setRating(int n2) {
        block5 : {
            try {
                this.removeAllViews();
                if (n2 != 0) break block5;
                n2 = 5;
            }
            catch (Exception exception) {
                aa.d((String)"MBStarLevelLayoutView", (String)exception.getMessage());
                return;
            }
        }
        for (int i2 = 0; i2 < 5; ++i2) {
            ImageView imageView = new ImageView(this.getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            if (i2 < n2) {
                imageView.setImageResource(t.a(b.d().g(), "mbridge_download_message_dialog_star_sel", "drawable"));
            } else {
                imageView.setImageResource(t.a(b.d().g(), "mbridge_download_message_dilaog_star_nor", "drawable"));
            }
            this.addView((View)imageView, (ViewGroup.LayoutParams)layoutParams);
        }
    }
}

