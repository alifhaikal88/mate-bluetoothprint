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
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.mbridge.msdk.dycreator.a.b
 *  com.mbridge.msdk.dycreator.a.c
 *  com.mbridge.msdk.dycreator.baseview.cusview.MBridgeFramLayout
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.same.report.s
 *  com.mbridge.msdk.foundation.same.report.s$a
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.Boolean
 *  java.lang.Exception
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 */
package com.mbridge.msdk.dycreator.baseview.extview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.mbridge.msdk.dycreator.a.b;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeFramLayout;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.e.a;
import com.mbridge.msdk.dycreator.e.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.s;
import com.mbridge.msdk.foundation.tools.aa;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.HashMap;
import java.util.Map;

public class MBExtFrameLayout
extends MBridgeFramLayout
implements InterBase {
    private Map<String, String> a;
    private Map<String, Boolean> b;
    private String c = "";

    public MBExtFrameLayout(Context context) {
        super(context);
    }

    public MBExtFrameLayout(Context context, AttributeSet attributeSet) {
        super(context);
        try {
            this.a = c.a(context, attributeSet);
            a.a((View)this, attributeSet);
            this.setLayoutParams((ViewGroup.LayoutParams)this.generateLayoutParams(attributeSet));
            c.a(this.a, (View)this);
            return;
        }
        catch (Exception exception) {
            aa.d((String)"MBExtFrameLayout", (String)exception.getMessage());
            return;
        }
    }

    public MBExtFrameLayout(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.viewOnTouch((String)"com.mintegral.msdk", (View)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        FrameLayout.LayoutParams layoutParams = this.generateDefaultLayoutParams();
        HashMap hashMap = b.a().b();
        int n2 = attributeSet.getAttributeCount();
        block10 : for (int i2 = 0; i2 < n2; ++i2) {
            com.mbridge.msdk.dycreator.a.c c2 = (com.mbridge.msdk.dycreator.a.c)hashMap.get((Object)attributeSet.getAttributeName(i2));
            if (c2 == null) continue;
            switch (1.a[c2.ordinal()]) {
                default: {
                    continue block10;
                }
                case 8: {
                    layoutParams.bottomMargin = b.a().b(attributeSet.getAttributeValue(i2));
                    continue block10;
                }
                case 7: {
                    layoutParams.topMargin = b.a().b(attributeSet.getAttributeValue(i2));
                    continue block10;
                }
                case 6: {
                    layoutParams.rightMargin = b.a().b(attributeSet.getAttributeValue(i2));
                    continue block10;
                }
                case 5: {
                    layoutParams.leftMargin = b.a().b(attributeSet.getAttributeValue(i2));
                    continue block10;
                }
                case 4: {
                    int n3 = b.a().b(attributeSet.getAttributeValue(i2));
                    layoutParams.setMargins(n3, n3, n3, n3);
                    continue block10;
                }
                case 3: {
                    layoutParams.gravity = b.a().c(attributeSet.getAttributeValue(i2));
                    continue block10;
                }
                case 2: {
                    String string = attributeSet.getAttributeValue(i2);
                    if (!string.startsWith("f") && !string.startsWith("m")) {
                        if (string.startsWith("w")) {
                            layoutParams.width = -2;
                            continue block10;
                        }
                        layoutParams.height = b.a().b(string);
                        continue block10;
                    }
                    layoutParams.width = -1;
                    continue block10;
                }
                case 1: {
                    String string = attributeSet.getAttributeValue(i2);
                    if (!string.startsWith("f") && !string.startsWith("m")) {
                        if (string.startsWith("w")) {
                            layoutParams.width = -2;
                            continue block10;
                        }
                        layoutParams.width = b.a().b(string);
                        continue block10;
                    }
                    layoutParams.width = -1;
                }
            }
        }
        return layoutParams;
    }

    @Override
    public String getActionDes() {
        Map<String, String> map = this.a;
        if (map != null && map.containsKey((Object)"mbridgeAction")) {
            return (String)this.a.get((Object)"mbridgeAction");
        }
        return "";
    }

    @Override
    public String getBindDataDes() {
        Map<String, String> map = this.a;
        if (map != null && map.containsKey((Object)"mbridgeData")) {
            return (String)this.a.get((Object)"mbridgeData");
        }
        return "";
    }

    @Override
    public String getEffectDes() {
        Map<String, String> map = this.a;
        if (map != null && map.containsKey((Object)"mbridgeEffect")) {
            return (String)this.a.get((Object)"mbridgeEffect");
        }
        return "";
    }

    @Override
    public String getReportDes() {
        Map<String, String> map = this.a;
        if (map != null && map.containsKey((Object)"mbridgeReport")) {
            return (String)this.a.get((Object)"mbridgeReport");
        }
        return "";
    }

    @Override
    public String getStrategyDes() {
        Map<String, String> map = this.a;
        if (map != null && map.containsKey((Object)"mbridgeStrategy")) {
            return (String)this.a.get((Object)"mbridgeStrategy");
        }
        return "";
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Map<String, Boolean> map = this.b;
        if (map != null && map.containsKey((Object)"mbridgeAttached") && ((Boolean)this.b.get((Object)"mbridgeAttached")).booleanValue()) {
            new s.a("mbridgeAttached").a().a(this.c);
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Map<String, Boolean> map = this.b;
        if (map != null && map.containsKey((Object)"mbridgeDetached") && ((Boolean)this.b.get((Object)"mbridgeDetached")).booleanValue()) {
            new s.a("mbridgeDetached").a().a(this.c);
        }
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
        this.b = c.a(string);
        if (campaignEx != null) {
            this.c = campaignEx.getCampaignUnitId();
        }
    }

}

