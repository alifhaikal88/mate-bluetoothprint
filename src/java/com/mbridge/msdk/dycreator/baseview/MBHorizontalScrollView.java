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
 *  android.widget.HorizontalScrollView
 *  com.mbridge.msdk.dycreator.a.b
 *  com.mbridge.msdk.dycreator.a.c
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
package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import com.mbridge.msdk.dycreator.a.b;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.e.a;
import com.mbridge.msdk.dycreator.e.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.s;
import com.mbridge.msdk.foundation.tools.aa;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.HashMap;
import java.util.Map;

public class MBHorizontalScrollView
extends HorizontalScrollView
implements InterBase {
    private Map<String, String> a;
    private Map<String, Boolean> b;
    private String c = "";

    public MBHorizontalScrollView(Context context) {
        super(context);
    }

    public MBHorizontalScrollView(Context context, AttributeSet attributeSet) {
        super(context);
        try {
            this.a = c.a(context, attributeSet);
            a.a((View)this, attributeSet);
            this.setLayoutParams((ViewGroup.LayoutParams)this.generateLayoutParams(attributeSet));
            c.a(this.a, (View)this);
            return;
        }
        catch (Exception exception) {
            aa.d((String)"MBHorizontalScrollView", (String)exception.getMessage());
            return;
        }
    }

    public MBHorizontalScrollView(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.viewOnTouch((String)"com.mintegral.msdk", (View)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, 0);
        HashMap hashMap = b.a().b();
        layoutParams.width = -2;
        layoutParams.height = -2;
        int n2 = attributeSet.getAttributeCount();
        for (int i2 = 0; i2 < n2; ++i2) {
            com.mbridge.msdk.dycreator.a.c c2 = (com.mbridge.msdk.dycreator.a.c)hashMap.get((Object)attributeSet.getAttributeName(i2));
            if (c2 == null) continue;
            int n3 = 1.a[c2.ordinal()];
            if (n3 != 1) {
                if (n3 != 2) {
                    if (n3 != 3) {
                        if (n3 != 4) {
                            if (n3 != 5) continue;
                            int n4 = b.a().b(attributeSet.getAttributeValue(i2));
                            layoutParams.setMargins(n4, n4, n4, n4);
                            continue;
                        }
                        layoutParams.leftMargin = b.a().b(attributeSet.getAttributeValue(i2));
                        continue;
                    }
                    layoutParams.gravity = b.a().c(attributeSet.getAttributeValue(i2));
                    continue;
                }
                String string = attributeSet.getAttributeValue(i2);
                if (!string.startsWith("f") && !string.startsWith("m")) {
                    if (string.startsWith("w")) {
                        layoutParams.width = -2;
                        continue;
                    }
                    layoutParams.height = b.a().b(string);
                    continue;
                }
                layoutParams.width = -1;
                continue;
            }
            String string = attributeSet.getAttributeValue(i2);
            if (!string.startsWith("f") && !string.startsWith("m")) {
                if (string.startsWith("w")) {
                    layoutParams.width = -2;
                    continue;
                }
                layoutParams.width = b.a().b(string);
                continue;
            }
            layoutParams.width = -1;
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

