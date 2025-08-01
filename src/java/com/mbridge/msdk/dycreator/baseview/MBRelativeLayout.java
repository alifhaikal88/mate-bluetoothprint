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
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  com.mbridge.msdk.dycreator.a.b
 *  com.mbridge.msdk.dycreator.a.c
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.same.report.s
 *  com.mbridge.msdk.foundation.same.report.s$a
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.Boolean
 *  java.lang.Exception
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 */
package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.mbridge.msdk.dycreator.a.b;
import com.mbridge.msdk.dycreator.baseview.MBLinearLayout;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.e.a;
import com.mbridge.msdk.dycreator.e.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.s;
import com.mbridge.msdk.foundation.tools.aa;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.HashMap;
import java.util.Map;

public class MBRelativeLayout
extends RelativeLayout
implements InterBase {
    private float a;
    private float b;
    private Map<String, String> c;
    private Map<String, Boolean> d;
    private String e = "";

    public MBRelativeLayout(Context context) {
        super(context);
    }

    public MBRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context);
        try {
            this.c = c.a(context, attributeSet);
            a.a((View)this, attributeSet);
            this.setLayoutParams((ViewGroup.LayoutParams)this.generateLayoutParams(attributeSet));
            c.a(this.c, (View)this);
            return;
        }
        catch (Exception exception) {
            aa.d("MBRelativeLayouts", exception.getMessage());
            return;
        }
    }

    public MBRelativeLayout(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.viewOnTouch((String)"com.mintegral.msdk", (View)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public RelativeLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(0, 0);
        HashMap hashMap = b.a().b();
        int n2 = attributeSet.getAttributeCount();
        block26 : for (int i2 = 0; i2 < n2; ++i2) {
            com.mbridge.msdk.dycreator.a.c c2 = (com.mbridge.msdk.dycreator.a.c)hashMap.get((Object)attributeSet.getAttributeName(i2));
            if (c2 == null) continue;
            switch (1.a[c2.ordinal()]) {
                default: {
                    continue block26;
                }
                case 24: {
                    if (!attributeSet.getAttributeBooleanValue(i2, false)) continue block26;
                    layoutParams.addRule(21, -1);
                    continue block26;
                }
                case 23: {
                    if (!attributeSet.getAttributeBooleanValue(i2, false)) continue block26;
                    layoutParams.addRule(13, -1);
                    continue block26;
                }
                case 22: {
                    String string = attributeSet.getAttributeValue(i2);
                    if (!string.startsWith("@+id")) continue block26;
                    layoutParams.addRule(8, string.substring(5).hashCode());
                    continue block26;
                }
                case 21: {
                    String string = attributeSet.getAttributeValue(i2);
                    if (!string.startsWith("@+id")) continue block26;
                    layoutParams.addRule(7, string.substring(5).hashCode());
                    continue block26;
                }
                case 20: {
                    String string = attributeSet.getAttributeValue(i2);
                    if (!string.startsWith("@+id")) continue block26;
                    layoutParams.addRule(5, string.substring(5).hashCode());
                    continue block26;
                }
                case 19: {
                    String string = attributeSet.getAttributeValue(i2);
                    if (!string.startsWith("@+id")) continue block26;
                    layoutParams.addRule(6, string.substring(5).hashCode());
                    continue block26;
                }
                case 18: {
                    if (!attributeSet.getAttributeBooleanValue(i2, false)) continue block26;
                    layoutParams.addRule(9, -1);
                    continue block26;
                }
                case 17: {
                    if (!attributeSet.getAttributeBooleanValue(i2, false)) continue block26;
                    layoutParams.addRule(11, -1);
                    continue block26;
                }
                case 16: {
                    layoutParams.bottomMargin = b.a().b(attributeSet.getAttributeValue(i2));
                    continue block26;
                }
                case 15: {
                    layoutParams.topMargin = b.a().b(attributeSet.getAttributeValue(i2));
                    continue block26;
                }
                case 14: {
                    layoutParams.rightMargin = b.a().b(attributeSet.getAttributeValue(i2));
                    continue block26;
                }
                case 13: {
                    layoutParams.leftMargin = b.a().b(attributeSet.getAttributeValue(i2));
                    continue block26;
                }
                case 12: {
                    int n3 = b.a().b(attributeSet.getAttributeValue(i2));
                    layoutParams.setMargins(n3, n3, n3, n3);
                    continue block26;
                }
                case 11: {
                    String string = attributeSet.getAttributeValue(i2);
                    if (!string.startsWith("@+id")) continue block26;
                    layoutParams.addRule(17, string.substring(5).hashCode());
                    continue block26;
                }
                case 10: {
                    String string = attributeSet.getAttributeValue(i2);
                    if (!string.startsWith("@+id")) continue block26;
                    layoutParams.addRule(1, string.substring(5).hashCode());
                    continue block26;
                }
                case 9: {
                    String string = attributeSet.getAttributeValue(i2);
                    if (!string.startsWith("@+id")) continue block26;
                    layoutParams.addRule(0, string.substring(5).hashCode());
                    continue block26;
                }
                case 8: {
                    String string = attributeSet.getAttributeValue(i2);
                    if (!string.startsWith("@+id")) continue block26;
                    layoutParams.addRule(2, string.substring(5).hashCode());
                    continue block26;
                }
                case 7: {
                    String string = attributeSet.getAttributeValue(i2);
                    if (!string.startsWith("@+id")) continue block26;
                    layoutParams.addRule(3, string.substring(5).hashCode());
                    continue block26;
                }
                case 6: {
                    if (!attributeSet.getAttributeBooleanValue(i2, false)) continue block26;
                    layoutParams.addRule(15, -1);
                    continue block26;
                }
                case 5: {
                    if (!attributeSet.getAttributeBooleanValue(i2, false)) continue block26;
                    layoutParams.addRule(10, -1);
                    continue block26;
                }
                case 4: {
                    if (!attributeSet.getAttributeBooleanValue(i2, false)) continue block26;
                    layoutParams.addRule(12, -1);
                    continue block26;
                }
                case 3: {
                    if (!attributeSet.getAttributeBooleanValue(i2, false)) continue block26;
                    layoutParams.addRule(14, -1);
                    continue block26;
                }
                case 2: {
                    String string = attributeSet.getAttributeValue(i2);
                    if (!string.startsWith("fill") && !string.startsWith("match")) {
                        if (string.startsWith("wrap")) {
                            layoutParams.height = -2;
                            continue block26;
                        }
                        layoutParams.height = b.a().b(string);
                        continue block26;
                    }
                    layoutParams.height = -1;
                    continue block26;
                }
                case 1: {
                    String string = attributeSet.getAttributeValue(i2);
                    if (!string.startsWith("fill") && !string.startsWith("match")) {
                        if (string.startsWith("w")) {
                            layoutParams.width = -2;
                            continue block26;
                        }
                        layoutParams.width = b.a().b(string);
                        continue block26;
                    }
                    layoutParams.width = -1;
                }
            }
        }
        return layoutParams;
    }

    @Override
    public String getActionDes() {
        Map<String, String> map = this.c;
        if (map != null && map.containsKey((Object)"mbridgeAction")) {
            return (String)this.c.get((Object)"mbridgeAction");
        }
        return "";
    }

    @Override
    public String getBindDataDes() {
        Map<String, String> map = this.c;
        if (map != null && map.containsKey((Object)"mbridgeData")) {
            return (String)this.c.get((Object)"mbridgeData");
        }
        return "";
    }

    @Override
    public String getEffectDes() {
        Map<String, String> map = this.c;
        if (map != null && map.containsKey((Object)"mbridgeEffect")) {
            return (String)this.c.get((Object)"mbridgeEffect");
        }
        return "";
    }

    @Override
    public String getReportDes() {
        Map<String, String> map = this.c;
        if (map != null && map.containsKey((Object)"mbridgeReport")) {
            return (String)this.c.get((Object)"mbridgeReport");
        }
        return "";
    }

    @Override
    public String getStrategyDes() {
        Map<String, String> map = this.c;
        if (map != null && map.containsKey((Object)"mbridgeStrategy")) {
            return (String)this.c.get((Object)"mbridgeStrategy");
        }
        return "";
    }

    public float getxInScreen() {
        return this.a;
    }

    public float getyInScreen() {
        return this.b;
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Map<String, Boolean> map = this.d;
        if (map != null && map.containsKey((Object)"mbridgeAttached") && ((Boolean)this.d.get((Object)"mbridgeAttached")).booleanValue()) {
            new s.a("mbridgeAttached").a().a(this.e);
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Map<String, Boolean> map = this.d;
        if (map != null && map.containsKey((Object)"mbridgeDetached") && ((Boolean)this.d.get((Object)"mbridgeDetached")).booleanValue()) {
            new s.a("mbridgeDetached").a().a(this.e);
        }
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.a = motionEvent.getRawX();
        this.b = motionEvent.getRawY();
        return super.onInterceptTouchEvent(motionEvent);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void onLayout(boolean bl, int n2, int n3, int n4, int n5) {
        int n6 = 0;
        do {
            block5 : {
                MBLinearLayout mBLinearLayout;
                block6 : {
                    block4 : {
                        try {
                            if (n6 >= this.getChildCount()) break block4;
                            View view = this.getChildAt(n6);
                            (RelativeLayout.LayoutParams)view.getLayoutParams();
                            if (!(view instanceof MBLinearLayout)) break block5;
                            mBLinearLayout = (MBLinearLayout)view;
                            break block6;
                        }
                        catch (Exception exception) {
                            aa.d("MBRelativeLayouts", exception.getMessage());
                        }
                    }
                    super.onLayout(bl, n2, n3, n4, n5);
                    return;
                }
                for (int n7 = 0; n7 < mBLinearLayout.getChildCount(); ++n7) {
                    (LinearLayout.LayoutParams)mBLinearLayout.getChildAt(n7).getLayoutParams();
                }
            }
            ++n6;
        } while (true);
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    @Override
    public void setDynamicReport(String string, CampaignEx campaignEx) {
        this.d = c.a(string);
        if (campaignEx != null) {
            this.e = campaignEx.getCampaignUnitId();
        }
    }

}

