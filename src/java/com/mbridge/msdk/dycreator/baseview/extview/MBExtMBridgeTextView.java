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
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  com.mbridge.msdk.dycreator.a.b
 *  com.mbridge.msdk.dycreator.a.c
 *  com.mbridge.msdk.dycreator.baseview.cusview.MBridgeTextView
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
package com.mbridge.msdk.dycreator.baseview.extview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.mbridge.msdk.dycreator.a.b;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeTextView;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.e.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.s;
import com.mbridge.msdk.foundation.tools.aa;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.HashMap;
import java.util.Map;

public class MBExtMBridgeTextView
extends MBridgeTextView
implements InterBase {
    private Map<String, String> a;
    private Map<String, Boolean> b;
    private String c = "";

    public MBExtMBridgeTextView(Context context) {
        super(context);
    }

    public MBExtMBridgeTextView(Context context, AttributeSet attributeSet) {
        super(context);
        try {
            this.a = c.a(context, attributeSet);
            this.setAttributeSet(attributeSet);
            this.setLayoutParams(this.generateLayoutParams(attributeSet));
            c.a(this.a, (View)this);
            return;
        }
        catch (Exception exception) {
            aa.d((String)"MBExtMBridgeTextView", (String)exception.getMessage());
            return;
        }
    }

    public MBExtMBridgeTextView(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.viewOnTouch((String)"com.mintegral.msdk", (View)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        HashMap hashMap = b.a().b();
        int n2 = attributeSet.getAttributeCount();
        for (int i2 = 0; i2 < n2; ++i2) {
            com.mbridge.msdk.dycreator.a.c c2 = (com.mbridge.msdk.dycreator.a.c)hashMap.get((Object)attributeSet.getAttributeName(i2));
            if (c2 == null) continue;
            int n3 = 1.a[c2.ordinal()];
            if (n3 != 27) {
                if (n3 != 28) continue;
                String string2 = attributeSet.getAttributeValue(i2);
                if (!string2.startsWith("f") && !string2.startsWith("m")) {
                    if (string2.startsWith("wrap")) {
                        layoutParams.height = -2;
                        continue;
                    }
                    layoutParams.height = b.a().b(string2);
                    continue;
                }
                layoutParams.height = -1;
                continue;
            }
            String string3 = attributeSet.getAttributeValue(i2);
            if (!string3.startsWith("f") && !string3.startsWith("m")) {
                if (string3.startsWith("wrap")) {
                    layoutParams.width = -2;
                    continue;
                }
                layoutParams.width = b.a().b(string3);
                continue;
            }
            layoutParams.width = -1;
        }
        return layoutParams;
    }

    public String getActionDes() {
        Map<String, String> map = this.a;
        if (map != null && map.containsKey((Object)"mbridgeAction")) {
            return (String)this.a.get((Object)"mbridgeAction");
        }
        return "";
    }

    public String getBindDataDes() {
        Map<String, String> map = this.a;
        if (map != null && map.containsKey((Object)"mbridgeData")) {
            return (String)this.a.get((Object)"mbridgeData");
        }
        return "";
    }

    public String getEffectDes() {
        Map<String, String> map = this.a;
        if (map != null && map.containsKey((Object)"mbridgeEffect")) {
            return (String)this.a.get((Object)"mbridgeEffect");
        }
        return "";
    }

    public String getReportDes() {
        Map<String, String> map = this.a;
        if (map != null && map.containsKey((Object)"mbridgeReport")) {
            return (String)this.a.get((Object)"mbridgeReport");
        }
        return "";
    }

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

    /*
     * Exception decompiling
     */
    public void setAttributeSet(AttributeSet var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl547 : IINC : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public void setDynamicReport(String string2, CampaignEx campaignEx) {
        this.b = c.a(string2);
        if (campaignEx != null) {
            this.c = campaignEx.getCampaignUnitId();
        }
    }

}

