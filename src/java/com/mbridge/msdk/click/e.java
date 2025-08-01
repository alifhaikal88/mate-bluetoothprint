/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.out.Campaign
 *  com.mbridge.msdk.out.NativeListener
 *  com.mbridge.msdk.out.NativeListener$NativeTrackingListener
 *  com.mbridge.msdk.scheme.applet.AppletSchemeCallBack
 *  java.lang.Exception
 *  java.lang.String
 */
package com.mbridge.msdk.click;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.scheme.applet.AppletSchemeCallBack;
import com.mbridge.msdk.scheme.applet.AppletsModel;

public final class e
extends AppletSchemeCallBack {
    private final NativeListener.NativeTrackingListener a;
    private final CampaignEx b;
    private final AppletsModel c;
    private final a d;

    public e(NativeListener.NativeTrackingListener nativeTrackingListener, CampaignEx campaignEx, AppletsModel appletsModel, a a2) {
        this.a = nativeTrackingListener;
        this.b = campaignEx;
        this.c = appletsModel;
        this.d = a2;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    protected final void onRequestFailed(int var1_1, String var2_2, String var3_3) {
        var4_4 = this.b;
        if (var4_4 == null) return;
        if (this.c == null) {
            return;
        }
        var6_5 = this.a;
        if (var6_5 == null) ** GOTO lbl15
        try {
            var6_5.onFinishRedirection((Campaign)var4_4, var4_4.getClickURL());
            ** GOTO lbl15
        }
        catch (Exception var9_6) {
            if (MBridgeConstans.DEBUG) {
                aa.d("DefaultAppletSchemeCallBack", var9_6.getMessage());
            }
lbl15: // 5 sources:
            this.c.setUserClick(false);
            this.c.setRequestingFinish();
            this.b.setClickURL(var3_3);
            var7_7 = this.d;
            if (var7_7 == null) return;
            try {
                var7_7.a(this.b);
                return;
            }
            catch (Exception var8_8) {
                try {
                    if (MBridgeConstans.DEBUG == false) return;
                    aa.d("DefaultAppletSchemeCallBack", var8_8.getMessage());
                    return;
                }
                catch (Exception var5_9) {
                    if (MBridgeConstans.DEBUG == false) return;
                    aa.d("DefaultAppletSchemeCallBack", var5_9.getMessage());
                }
            }
        }
    }

    protected final void onRequestStart() {
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    protected final void onRequestSuccess(String var1_1) {
        var2_2 = this.b;
        if (var2_2 == null) return;
        if (this.c == null) {
            return;
        }
        var4_3 = this.a;
        if (var4_3 == null) ** GOTO lbl15
        try {
            var4_3.onFinishRedirection((Campaign)var2_2, var2_2.getClickURL());
            ** GOTO lbl15
        }
        catch (Exception var7_4) {
            if (MBridgeConstans.DEBUG) {
                aa.d("DefaultAppletSchemeCallBack", var7_4.getMessage());
            }
lbl15: // 5 sources:
            this.c.setUserClick(false);
            this.c.setRequestingFinish();
            this.b.setDeepLinkUrl(var1_1);
            var5_5 = this.d;
            if (var5_5 == null) return;
            try {
                var5_5.a(this.b);
                return;
            }
            catch (Exception var6_6) {
                try {
                    if (MBridgeConstans.DEBUG == false) return;
                    aa.d("DefaultAppletSchemeCallBack", var6_6.getMessage());
                    return;
                }
                catch (Exception var3_7) {
                    if (MBridgeConstans.DEBUG == false) return;
                    aa.d("DefaultAppletSchemeCallBack", var3_7.getMessage());
                }
            }
        }
    }
}

