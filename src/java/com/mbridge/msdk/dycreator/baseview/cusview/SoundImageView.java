/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.util.AttributeSet
 *  android.view.MotionEvent
 *  android.view.View
 *  android.widget.ImageView
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.String
 */
package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.mbridge.msdk.foundation.tools.t;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

public class SoundImageView
extends ImageView {
    private boolean a = true;

    public SoundImageView(Context context) {
        super(context);
    }

    public SoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SoundImageView(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.viewOnTouch((String)"com.mintegral.msdk", (View)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean getStatus() {
        return this.a;
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void setSoundStatus(boolean bl) {
        this.a = bl;
        if (bl) {
            this.setImageResource(t.a(this.getContext(), "mbridge_reward_sound_open", "drawable"));
            return;
        }
        this.setImageResource(t.a(this.getContext(), "mbridge_reward_sound_close", "drawable"));
    }
}

