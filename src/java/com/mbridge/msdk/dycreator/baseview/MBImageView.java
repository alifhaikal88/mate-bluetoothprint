/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  android.util.AttributeSet
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.ImageView
 *  com.mbridge.msdk.dycreator.a.b
 *  com.mbridge.msdk.dycreator.a.c
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.same.report.s
 *  com.mbridge.msdk.foundation.same.report.s$a
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 */
package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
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

public class MBImageView
extends ImageView
implements InterBase {
    private Map<String, Boolean> a;
    private String b = "";
    private Map<String, String> c;

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public MBImageView(Context var1_1, AttributeSet var2_2) {
        super(var1_1);
        if (var1_1 == null || var2_2 == null) ** GOTO lbl6
        try {
            this.c = c.a(var1_1, var2_2);
lbl6: // 2 sources:
            a.a((View)this, var2_2);
            this.setLayoutParams(this.generateLayoutParams(var1_1, var2_2));
            c.a(this.c, (View)this);
            return;
        }
        catch (Exception var3_3) {
            aa.d("MBImageView", var3_3.getMessage());
            return;
        }
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.viewOnTouch((String)"com.mintegral.msdk", (View)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public ViewGroup.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        HashMap hashMap = b.a().c();
        int n2 = attributeSet.getAttributeCount();
        for (int i2 = 0; i2 < n2; ++i2) {
            com.mbridge.msdk.dycreator.a.c c2 = (com.mbridge.msdk.dycreator.a.c)hashMap.get((Object)attributeSet.getAttributeName(i2));
            if (c2 == null) continue;
            int n3 = 1.a[c2.ordinal()];
            if (n3 != 1) {
                if (n3 != 2) {
                    String string;
                    if (n3 != 3 || TextUtils.isEmpty((CharSequence)(string = attributeSet.getAttributeValue(i2)))) continue;
                    if (string.equals((Object)"invisible")) {
                        this.setVisibility(4);
                        continue;
                    }
                    if (!string.equalsIgnoreCase("gone")) continue;
                    this.setVisibility(8);
                    continue;
                }
                String string = attributeSet.getAttributeValue(i2);
                if (!string.startsWith("f") && !string.startsWith("m")) {
                    if (string.startsWith("wrap")) {
                        layoutParams.height = -2;
                        continue;
                    }
                    layoutParams.height = b.a().b(string);
                    continue;
                }
                layoutParams.height = -1;
                continue;
            }
            String string = attributeSet.getAttributeValue(i2);
            if (!string.startsWith("f") && !string.startsWith("m")) {
                if (string.startsWith("wrap")) {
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

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Map<String, Boolean> map = this.a;
        if (map != null && map.containsKey((Object)"mbridgeAttached") && ((Boolean)this.a.get((Object)"mbridgeAttached")).booleanValue()) {
            new s.a("mbridgeAttached").a().a(this.b);
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Map<String, Boolean> map = this.a;
        if (map != null && map.containsKey((Object)"mbridgeDetached") && ((Boolean)this.a.get((Object)"mbridgeDetached")).booleanValue()) {
            new s.a("mbridgeDetached").a().a(this.b);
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
        this.a = c.a(string);
        if (campaignEx != null) {
            this.b = campaignEx.getCampaignUnitId();
        }
    }

}

