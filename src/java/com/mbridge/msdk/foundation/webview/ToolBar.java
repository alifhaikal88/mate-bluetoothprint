/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.content.res.Resources$NotFoundException
 *  android.graphics.drawable.Drawable
 *  android.util.AttributeSet
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.ImageView
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.foundation.webview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.tools.af;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

public class ToolBar
extends LinearLayout {
    public ToolBar(Context context) {
        super(context);
        this.a();
    }

    public ToolBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void a() {
        this.setOrientation(0);
        try {
            var10_1 = af.b(this.getContext(), 10.0f);
            this.setPadding(0, var10_1, 0, var10_1);
            ** GOTO lbl-1000
        }
        catch (Exception v0) {
            try lbl-1000: // 2 sources:
            {
                var9_2 = (ImageView)this.b();
                var9_2.setTag((Object)"backward");
                var9_2.setImageDrawable(this.getResources().getDrawable(this.getResources().getIdentifier("mbridge_cm_backward", "drawable", b.d().b())));
                this.addView((View)var9_2);
                ** GOTO lbl-1000
            }
            catch (Resources.NotFoundException v1) {
                try lbl-1000: // 2 sources:
                {
                    var8_3 = (ImageView)this.b();
                    var8_3.setTag((Object)"forward");
                    var8_3.setImageDrawable(this.getResources().getDrawable(this.getResources().getIdentifier("mbridge_cm_forward", "drawable", b.d().b())));
                    this.addView((View)var8_3);
                    ** GOTO lbl-1000
                }
                catch (Resources.NotFoundException v2) {
                    try lbl-1000: // 2 sources:
                    {
                        var7_4 = (ImageView)this.b();
                        var7_4.setTag((Object)"refresh");
                        var7_4.setImageDrawable(this.getResources().getDrawable(this.getResources().getIdentifier("mbridge_cm_refresh", "drawable", b.d().b())));
                        this.addView((View)var7_4);
                        ** GOTO lbl-1000
                    }
                    catch (Resources.NotFoundException v3) {
                        try lbl-1000: // 2 sources:
                        {
                            var6_5 = (ImageView)this.b();
                            var6_5.setTag((Object)"exits");
                            var6_5.setImageDrawable(this.getResources().getDrawable(this.getResources().getIdentifier("mbridge_cm_exits", "drawable", b.d().b())));
                            this.addView((View)var6_5);
                            return;
                        }
                        catch (Resources.NotFoundException v4) {}
                    }
                }
            }
        }
    }

    private View b() {
        ImageView imageView = new ImageView(this.getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.weight = 1.0f;
        imageView.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        imageView.setClickable(true);
        return imageView;
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.viewOnTouch((String)"com.mintegral.msdk", (View)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public View getItem(String string) {
        return this.findViewWithTag((Object)string);
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void setOnItemClickListener(View.OnClickListener onClickListener) {
        int n2 = this.getChildCount();
        for (int i2 = 0; i2 < n2; ++i2) {
            this.getChildAt(i2).setOnClickListener(onClickListener);
        }
    }
}

