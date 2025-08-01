/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.util.AttributeSet
 *  android.view.MotionEvent
 *  android.view.View
 *  com.mbridge.msdk.dycreator.baseview.MBTextView
 *  com.mbridge.msdk.dycreator.binding.response.SplashResData
 *  com.mbridge.msdk.dycreator.bus.EventBus
 *  com.mbridge.msdk.dycreator.listener.action.EAction
 *  com.mbridge.msdk.f.a.a
 *  com.mbridge.msdk.f.a.b
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.mbridge.msdk.dycreator.baseview.MBTextView;
import com.mbridge.msdk.dycreator.binding.response.SplashResData;
import com.mbridge.msdk.dycreator.bus.EventBus;
import com.mbridge.msdk.dycreator.listener.action.EAction;
import com.mbridge.msdk.f.a.a;
import com.mbridge.msdk.f.a.b;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

public class MBCountDownView
extends MBTextView {
    private b a;
    private MBCountDownView b = this;

    public MBCountDownView(Context context) {
        super(context);
    }

    public MBCountDownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MBCountDownView(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.viewOnTouch((String)"com.mintegral.msdk", (View)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public void initView(final String string, final String string2, int n2) {
        this.a = new b().b((long)(n2 * 1000)).a(1000L).a(new a(){

            public void onFinish() {
                MBCountDownView.this.a.b();
                SplashResData splashResData = new SplashResData();
                splashResData.seteAction(EAction.CLOSE);
                EventBus.getDefault().post((Object)splashResData);
            }

            public void onTick(long l2) {
                if (string2.startsWith("zh")) {
                    MBCountDownView mBCountDownView = MBCountDownView.this.b;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(l2 / 1000L);
                    stringBuilder.append("s");
                    stringBuilder.append(string);
                    mBCountDownView.setText((CharSequence)stringBuilder.toString());
                    return;
                }
                MBCountDownView mBCountDownView = MBCountDownView.this.b;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append((Object)MBCountDownView.this.b);
                stringBuilder.append(" ");
                stringBuilder.append(l2 / 1000L);
                stringBuilder.append("s");
                mBCountDownView.setText((CharSequence)stringBuilder.toString());
            }
        });
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        b b2 = this.a;
        if (b2 != null) {
            b2.a();
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b b2 = this.a;
        if (b2 != null) {
            b2.b();
        }
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

}

