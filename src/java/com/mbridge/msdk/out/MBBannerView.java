/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  android.util.AttributeSet
 *  android.view.MotionEvent
 *  android.view.View
 *  android.widget.RelativeLayout
 *  com.mbridge.msdk.foundation.same.report.m
 *  com.mbridge.msdk.out.BannerSize
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.mbridge.msdk.out;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.mbbanner.common.d.a;
import com.mbridge.msdk.out.BannerAdListener;
import com.mbridge.msdk.out.BannerSize;
import com.mbridge.msdk.out.BaseExtraInterfaceForHandler;
import com.mbridge.msdk.out.MBridgeIds;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public class MBBannerView
extends RelativeLayout
implements BaseExtraInterfaceForHandler {
    private String bidToken;
    private com.mbridge.msdk.mbbanner.a.a controller;
    private boolean hadAttached = false;
    private boolean isVisible = false;
    private BannerAdListener mBannerAdListener;
    private MBridgeIds mBridgeIds;
    private String unitId;

    public MBBannerView(Context context) {
        this(context, null);
    }

    public MBBannerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MBBannerView(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
        b.d().a(context);
    }

    private void delayedNotify() {
        this.postDelayed(new Runnable(){

            public void run() {
                if (MBBannerView.this.controller != null && !com.mbridge.msdk.foundation.c.b.c) {
                    MBBannerView.this.controller.c(true);
                }
            }
        }, 200L);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String reportLoadEvent(String string) {
        String string2 = "";
        try {
            if (!TextUtils.isEmpty((CharSequence)string)) {
                String[] arrstring = string.split("_");
                if (arrstring != null && arrstring.length >= 3) {
                    string = arrstring[2];
                }
            } else {
                string = SameMD5.getMD5(af.c());
            }
            string2 = string;
            this.mBridgeIds.setLocalRequestId(string2);
            a.a("2000123", this.unitId, string2, "hb_banner_load", 296);
            return string2;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return string2;
        }
    }

    private void updateAttachedState(boolean bl) {
        this.hadAttached = bl;
        com.mbridge.msdk.mbbanner.a.a a2 = this.controller;
        if (a2 != null) {
            a2.b(bl);
        }
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.viewOnTouch((String)"com.mintegral.msdk", (View)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public String getRequestId() {
        com.mbridge.msdk.mbbanner.a.a a2 = this.controller;
        if (a2 != null) {
            return a2.a();
        }
        return "";
    }

    public void init(BannerSize bannerSize, String string, String string2) {
        com.mbridge.msdk.mbbanner.a.a a2;
        this.unitId = string2;
        this.mBridgeIds = new MBridgeIds(string, string2);
        String string3 = af.g(string2);
        if (!TextUtils.isEmpty((CharSequence)string3)) {
            af.a(string2, string3);
        }
        this.controller = a2 = new com.mbridge.msdk.mbbanner.a.a(this, bannerSize, string, string2);
        a2.c(this.isVisible);
        this.controller.b(this.hadAttached);
    }

    /*
     * Exception decompiling
     */
    public void load() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl16.1 : ALOAD_0 : trying to set 1 previously set to 0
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

    public void loadFromBid(String string) {
        this.bidToken = string;
        String string2 = this.reportLoadEvent(string);
        if (this.controller != null) {
            if (!TextUtils.isEmpty((CharSequence)string)) {
                this.controller.b(this.hadAttached);
                this.controller.a(0);
                this.controller.a(string, string2);
                return;
            }
            BannerAdListener bannerAdListener = this.mBannerAdListener;
            if (bannerAdListener != null) {
                bannerAdListener.onLoadFailed(this.mBridgeIds, "banner token is null or empty\uff0cplease check it");
                return;
            }
        } else {
            BannerAdListener bannerAdListener = this.mBannerAdListener;
            if (bannerAdListener != null) {
                bannerAdListener.onLoadFailed(this.mBridgeIds, "banner controler init error\uff0cplease check it");
            }
        }
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.updateAttachedState(true);
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.updateAttachedState(false);
        try {
            m.a().a("2000151", this.mBridgeIds, (Map)new HashMap());
        }
        catch (Exception exception) {}
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void onPause() {
        if (this.controller != null && TextUtils.isEmpty((CharSequence)this.bidToken)) {
            this.controller.d();
        }
    }

    public void onResume() {
        if (this.controller != null && TextUtils.isEmpty((CharSequence)this.bidToken) && !com.mbridge.msdk.foundation.c.b.c) {
            this.controller.e();
        }
    }

    protected void onSizeChanged(int n2, int n3, int n4, int n5) {
        super.onSizeChanged(n2, n3, n4, n5);
        com.mbridge.msdk.mbbanner.a.a a2 = this.controller;
        if (a2 != null) {
            a2.a(n2, n3, n4, n5);
        }
    }

    protected void onVisibilityChanged(View view, int n2) {
        super.onVisibilityChanged(view, n2);
        boolean bl = n2 == 0;
        this.isVisible = bl;
        if (this.controller != null) {
            if (n2 == 0) {
                this.delayedNotify();
                return;
            }
            if (com.mbridge.msdk.foundation.c.b.c) {
                return;
            }
            this.controller.c(false);
        }
    }

    protected void onWindowVisibilityChanged(int n2) {
        super.onWindowVisibilityChanged(n2);
        boolean bl = n2 == 0;
        this.isVisible = bl;
        if (this.controller != null) {
            if (n2 == 0) {
                this.delayedNotify();
                return;
            }
            if (com.mbridge.msdk.foundation.c.b.c) {
                return;
            }
            this.controller.c(false);
        }
    }

    public void release() {
        com.mbridge.msdk.mbbanner.a.a a2;
        if (this.mBannerAdListener != null) {
            this.mBannerAdListener = null;
        }
        if ((a2 = this.controller) != null) {
            a2.a((BannerAdListener)null);
            this.controller.b();
        }
        b.d().a(this.unitId);
        this.removeAllViews();
    }

    public void setAllowShowCloseBtn(boolean bl) {
        com.mbridge.msdk.mbbanner.a.a a2 = this.controller;
        if (a2 != null) {
            a2.a(bl);
        }
    }

    public void setBannerAdListener(BannerAdListener bannerAdListener) {
        this.mBannerAdListener = bannerAdListener;
        com.mbridge.msdk.mbbanner.a.a a2 = this.controller;
        if (a2 != null) {
            a2.a(bannerAdListener);
        }
    }

    @Override
    public void setExtraInfo(JSONObject jSONObject) {
        b.d().a(this.unitId, jSONObject);
    }

    public void setRefreshTime(int n2) {
        com.mbridge.msdk.mbbanner.a.a a2 = this.controller;
        if (a2 != null && n2 >= 0) {
            a2.a(n2);
        }
    }

    public void updateBannerSize(BannerSize bannerSize) {
        com.mbridge.msdk.mbbanner.a.a a2 = this.controller;
        if (a2 != null) {
            a2.a(bannerSize);
        }
    }

}

