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
 *  com.mbridge.msdk.dycreator.a.b
 *  com.mbridge.msdk.dycreator.a.c
 *  com.mbridge.msdk.dycreator.baseview.inter.InterBase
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
import android.widget.LinearLayout;
import com.mbridge.msdk.dycreator.a.b;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.e.a;
import com.mbridge.msdk.dycreator.e.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.s;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.playercommon.PlayerView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.HashMap;
import java.util.Map;

public class MBPlayerView
extends PlayerView
implements InterBase {
    private float a;
    private float b;
    private Map<String, String> c;
    private Map<String, Boolean> d;
    private String e = "";

    public MBPlayerView(Context context) {
        super(context);
    }

    public MBPlayerView(Context context, AttributeSet attributeSet) {
        super(context);
        try {
            this.c = c.a(context, attributeSet);
            a.a((View)this, attributeSet);
            this.setLayoutParams((ViewGroup.LayoutParams)this.generateLayoutParams(attributeSet));
            c.a(this.c, (View)this);
            return;
        }
        catch (Exception exception) {
            aa.d((String)"MBLinearLayout", (String)exception.getMessage());
            return;
        }
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.viewOnTouch((String)"com.mintegral.msdk", (View)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public LinearLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, 0);
        HashMap hashMap = b.a().b();
        int n2 = attributeSet.getAttributeCount();
        block14 : for (int i2 = 0; i2 < n2; ++i2) {
            com.mbridge.msdk.dycreator.a.c c2 = (com.mbridge.msdk.dycreator.a.c)hashMap.get((Object)attributeSet.getAttributeName(i2));
            if (c2 == null) continue;
            switch (1.a[c2.ordinal()]) {
                default: {
                    continue block14;
                }
                case 12: {
                    layoutParams.gravity = b.a().c(attributeSet.getAttributeValue(i2));
                    continue block14;
                }
                case 11: {
                    layoutParams.bottomMargin = b.a().b(attributeSet.getAttributeValue(i2));
                    continue block14;
                }
                case 10: {
                    layoutParams.topMargin = b.a().b(attributeSet.getAttributeValue(i2));
                    continue block14;
                }
                case 9: {
                    layoutParams.rightMargin = b.a().b(attributeSet.getAttributeValue(i2));
                    continue block14;
                }
                case 8: {
                    layoutParams.leftMargin = b.a().b(attributeSet.getAttributeValue(i2));
                    continue block14;
                }
                case 7: {
                    int n3;
                    layoutParams.bottomMargin = n3 = b.a().b(attributeSet.getAttributeValue(i2));
                    layoutParams.leftMargin = n3;
                    layoutParams.rightMargin = n3;
                    layoutParams.topMargin = n3;
                    continue block14;
                }
                case 6: {
                    this.setGravity(b.a().c(attributeSet.getAttributeValue(i2)));
                    continue block14;
                }
                case 5: {
                    layoutParams.weight = attributeSet.getAttributeFloatValue(i2, 0.0f);
                    continue block14;
                }
                case 4: {
                    layoutParams.gravity = 16;
                    continue block14;
                }
                case 3: {
                    layoutParams.gravity = 1;
                    continue block14;
                }
                case 2: {
                    String string2 = attributeSet.getAttributeValue(i2);
                    if (!string2.startsWith("f") && !string2.startsWith("m")) {
                        if (string2.startsWith("wrap")) {
                            layoutParams.height = -2;
                            continue block14;
                        }
                        layoutParams.height = b.a().b(string2);
                        continue block14;
                    }
                    layoutParams.height = -1;
                    continue block14;
                }
                case 1: {
                    String string3 = attributeSet.getAttributeValue(i2);
                    if (!string3.startsWith("f") && !string3.startsWith("m")) {
                        if (string3.startsWith("wrap")) {
                            layoutParams.width = -2;
                            continue block14;
                        }
                        layoutParams.width = b.a().b(string3);
                        continue block14;
                    }
                    layoutParams.width = -1;
                }
            }
        }
        return layoutParams;
    }

    public String getActionDes() {
        Map<String, String> map = this.c;
        if (map != null && map.containsKey((Object)"mbridgeAction")) {
            return (String)this.c.get((Object)"mbridgeAction");
        }
        return "";
    }

    public String getBindDataDes() {
        Map<String, String> map = this.c;
        if (map != null && map.containsKey((Object)"mbridgeData")) {
            return (String)this.c.get((Object)"mbridgeData");
        }
        return "";
    }

    public String getEffectDes() {
        Map<String, String> map = this.c;
        if (map != null && map.containsKey((Object)"mbridgeEffect")) {
            return (String)this.c.get((Object)"mbridgeEffect");
        }
        return "";
    }

    public String getReportDes() {
        Map<String, String> map = this.c;
        if (map != null && map.containsKey((Object)"mbridgeReport")) {
            return (String)this.c.get((Object)"mbridgeReport");
        }
        return "";
    }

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

    @Override
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.a = motionEvent.getRawX();
        this.b = motionEvent.getRawY();
        return super.onInterceptTouchEvent(motionEvent);
    }

    protected void onLayout(boolean bl, int n2, int n3, int n4, int n5) {
        super.onLayout(bl, n2, n3, n4, n5);
    }

    @Override
    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void setDynamicReport(String string2, CampaignEx campaignEx) {
        this.d = c.a(string2);
        if (campaignEx != null) {
            this.e = campaignEx.getCampaignUnitId();
        }
    }

}

