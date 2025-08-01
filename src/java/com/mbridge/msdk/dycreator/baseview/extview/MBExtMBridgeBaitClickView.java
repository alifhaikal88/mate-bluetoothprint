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
 *  com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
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
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.e.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.HashMap;
import java.util.Map;

public class MBExtMBridgeBaitClickView
extends MBridgeBaitClickView
implements InterBase {
    private Map<String, String> a;

    public MBExtMBridgeBaitClickView(Context context) {
        super(context);
    }

    public MBExtMBridgeBaitClickView(Context context, AttributeSet attributeSet) {
        super(context);
        try {
            this.a = c.a(context, attributeSet);
            this.setAttributeSet(attributeSet);
            this.setLayoutParams((ViewGroup.LayoutParams)this.generateLayoutParams(attributeSet));
            c.a(this.a, (View)this);
            return;
        }
        catch (Exception exception) {
            aa.d("MBExtMBridgeBaitClickView", exception.getMessage());
            return;
        }
    }

    public MBExtMBridgeBaitClickView(Context context, AttributeSet attributeSet, int n2) {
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
                case 29: {
                    if (!attributeSet.getAttributeBooleanValue(i2, false)) continue block26;
                    layoutParams.addRule(21, -1);
                    continue block26;
                }
                case 28: {
                    if (!attributeSet.getAttributeBooleanValue(i2, false)) continue block26;
                    layoutParams.addRule(13, -1);
                    continue block26;
                }
                case 27: {
                    String string = attributeSet.getAttributeValue(i2);
                    if (!string.startsWith("@+id")) continue block26;
                    layoutParams.addRule(8, string.substring(5).hashCode());
                    continue block26;
                }
                case 26: {
                    String string = attributeSet.getAttributeValue(i2);
                    if (!string.startsWith("@+id")) continue block26;
                    layoutParams.addRule(7, string.substring(5).hashCode());
                    continue block26;
                }
                case 25: {
                    String string = attributeSet.getAttributeValue(i2);
                    if (!string.startsWith("@+id")) continue block26;
                    layoutParams.addRule(5, string.substring(5).hashCode());
                    continue block26;
                }
                case 24: {
                    String string = attributeSet.getAttributeValue(i2);
                    if (!string.startsWith("@+id")) continue block26;
                    layoutParams.addRule(6, string.substring(5).hashCode());
                    continue block26;
                }
                case 23: {
                    if (!attributeSet.getAttributeBooleanValue(i2, false)) continue block26;
                    layoutParams.addRule(9, -1);
                    continue block26;
                }
                case 22: {
                    if (!attributeSet.getAttributeBooleanValue(i2, false)) continue block26;
                    layoutParams.addRule(11, -1);
                    continue block26;
                }
                case 21: {
                    layoutParams.bottomMargin = b.a().b(attributeSet.getAttributeValue(i2));
                    continue block26;
                }
                case 20: {
                    layoutParams.topMargin = b.a().b(attributeSet.getAttributeValue(i2));
                    continue block26;
                }
                case 19: {
                    layoutParams.rightMargin = b.a().b(attributeSet.getAttributeValue(i2));
                    continue block26;
                }
                case 18: {
                    layoutParams.leftMargin = b.a().b(attributeSet.getAttributeValue(i2));
                    continue block26;
                }
                case 17: {
                    int n3 = b.a().b(attributeSet.getAttributeValue(i2));
                    layoutParams.setMargins(n3, n3, n3, n3);
                    continue block26;
                }
                case 16: {
                    String string = attributeSet.getAttributeValue(i2);
                    if (!string.startsWith("@+id")) continue block26;
                    layoutParams.addRule(17, string.substring(5).hashCode());
                    continue block26;
                }
                case 15: {
                    String string = attributeSet.getAttributeValue(i2);
                    if (!string.startsWith("@+id")) continue block26;
                    layoutParams.addRule(1, string.substring(5).hashCode());
                    continue block26;
                }
                case 14: {
                    String string = attributeSet.getAttributeValue(i2);
                    if (!string.startsWith("@+id")) continue block26;
                    layoutParams.addRule(0, string.substring(5).hashCode());
                    continue block26;
                }
                case 13: {
                    String string = attributeSet.getAttributeValue(i2);
                    if (!string.startsWith("@+id")) continue block26;
                    layoutParams.addRule(2, string.substring(5).hashCode());
                    continue block26;
                }
                case 12: {
                    String string = attributeSet.getAttributeValue(i2);
                    if (!string.startsWith("@+id")) continue block26;
                    layoutParams.addRule(3, string.substring(5).hashCode());
                    continue block26;
                }
                case 11: {
                    if (!attributeSet.getAttributeBooleanValue(i2, false)) continue block26;
                    layoutParams.addRule(15, -1);
                    continue block26;
                }
                case 10: {
                    if (!attributeSet.getAttributeBooleanValue(i2, false)) continue block26;
                    layoutParams.addRule(10, -1);
                    continue block26;
                }
                case 9: {
                    if (!attributeSet.getAttributeBooleanValue(i2, false)) continue block26;
                    layoutParams.addRule(12, -1);
                    continue block26;
                }
                case 8: {
                    if (!attributeSet.getAttributeBooleanValue(i2, false)) continue block26;
                    layoutParams.addRule(14, -1);
                    continue block26;
                }
                case 7: {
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
                case 6: {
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
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl199 : IINC : trying to set 1 previously set to 0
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

    @Override
    public void setDynamicReport(String string, CampaignEx campaignEx) {
    }

}

