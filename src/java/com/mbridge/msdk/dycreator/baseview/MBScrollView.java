/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.graphics.BitmapFactory
 *  android.graphics.drawable.BitmapDrawable
 *  android.graphics.drawable.Drawable
 *  android.text.TextUtils
 *  android.util.AttributeSet
 *  android.util.Log
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ScrollView
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.same.report.s
 *  com.mbridge.msdk.foundation.same.report.s$a
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.io.File
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashMap
 *  java.util.Map
 */
package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import com.mbridge.msdk.dycreator.a.b;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.e.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.s;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class MBScrollView
extends ScrollView
implements InterBase {
    private Map<String, String> a;
    private Map<String, Boolean> b;
    private String c = "";

    public MBScrollView(Context context, AttributeSet attributeSet) {
        super(context);
        this.a = c.a(context, attributeSet);
        this.setAttributeSet(attributeSet);
        this.setLayoutParams((ViewGroup.LayoutParams)this.generateLayoutParams(attributeSet));
        c.a(this.a, (View)this);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.viewOnTouch((String)"com.mintegral.msdk", (View)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        FrameLayout.LayoutParams layoutParams = this.generateDefaultLayoutParams();
        HashMap<String, com.mbridge.msdk.dycreator.a.c> hashMap = b.a().c();
        int n2 = attributeSet.getAttributeCount();
        for (int i2 = 0; i2 < n2; ++i2) {
            com.mbridge.msdk.dycreator.a.c c2 = (com.mbridge.msdk.dycreator.a.c)((Object)hashMap.get((Object)attributeSet.getAttributeName(i2)));
            if (c2 != null) {
                Log.e((String)"MBscrollviewparam", (String)c2.toString());
            }
            if (c2 == null) continue;
            int n3 = 1.a[c2.ordinal()];
            if (n3 != 4) {
                if (n3 != 5) {
                    if (n3 != 6) continue;
                    layoutParams.bottomMargin = b.a().b(attributeSet.getAttributeValue(i2));
                    continue;
                }
                String string2 = attributeSet.getAttributeValue(i2);
                if (TextUtils.isEmpty((CharSequence)string2)) continue;
                if (string2.equals((Object)"invisible")) {
                    this.setVisibility(4);
                    continue;
                }
                if (!string2.equalsIgnoreCase("gone")) continue;
                this.setVisibility(8);
                continue;
            }
            this.setHorizontalFadingEdgeEnabled(attributeSet.getAttributeBooleanValue(i2, false));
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

    public void setAttributeSet(AttributeSet attributeSet) {
        HashMap<String, com.mbridge.msdk.dycreator.a.c> hashMap = b.a().c();
        int n2 = attributeSet.getAttributeCount();
        for (int i2 = 0; i2 < n2; ++i2) {
            com.mbridge.msdk.dycreator.a.c c2 = (com.mbridge.msdk.dycreator.a.c)((Object)hashMap.get((Object)attributeSet.getAttributeName(i2)));
            if (c2 == null) continue;
            int n3 = 1.a[c2.ordinal()];
            if (n3 != 1) {
                if (n3 != 2) {
                    if (n3 != 3) continue;
                    this.setContentDescription((CharSequence)attributeSet.getAttributeValue(i2));
                    continue;
                }
                String string2 = attributeSet.getAttributeValue(i2);
                if (string2.startsWith("#")) {
                    this.setBackgroundColor(b.a().a(attributeSet.getAttributeValue(i2)));
                    continue;
                }
                if (string2.startsWith("@drawable/")) {
                    string2 = string2.substring(10);
                }
                String string3 = this.getContext().getFilesDir().toString();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string3);
                stringBuilder.append("/");
                stringBuilder.append(string2);
                stringBuilder.append(".png");
                this.setBackgroundDrawable((Drawable)new BitmapDrawable(BitmapFactory.decodeFile((String)stringBuilder.toString())));
                continue;
            }
            String string4 = attributeSet.getAttributeValue(i2);
            if (!string4.startsWith("@+id/")) continue;
            this.setId(string4.substring(5).hashCode());
        }
    }

    @Override
    public void setDynamicReport(String string2, CampaignEx campaignEx) {
        this.b = c.a(string2);
        if (campaignEx != null) {
            this.c = campaignEx.getCampaignUnitId();
        }
    }

}

