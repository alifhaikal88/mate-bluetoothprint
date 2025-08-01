/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.mbridge.msdk.interstitial.c.a
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 */
package com.mbridge.msdk.out;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.interstitial.c.a;
import com.mbridge.msdk.out.InterstitialListener;
import java.util.Map;

public class MBInterstitialHandler {
    private a mController;
    private String unitId;

    public MBInterstitialHandler(Context context, Map<String, Object> map) {
        if (this.mController == null) {
            this.mController = new a();
        }
        if (map != null && map.containsKey((Object)"unit_id")) {
            String string;
            String string2;
            this.unitId = string = (String)map.get((Object)"unit_id");
            if (!TextUtils.isEmpty((CharSequence)string) && !TextUtils.isEmpty((CharSequence)(string2 = af.g(string)))) {
                af.a(string, string2);
            }
        }
        this.mController.a(context, map);
        if (b.d().g() == null && context != null) {
            b.d().b(context);
        }
    }

    public String getRequestId() {
        a a2 = this.mController;
        if (a2 != null) {
            return a2.b();
        }
        return "";
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void preload() {
        a a2 = this.mController;
        if (a2 == null) return;
        try {
            a2.a();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void setInterstitialListener(InterstitialListener interstitialListener) {
        a a2 = this.mController;
        if (a2 == null) return;
        try {
            a2.a(interstitialListener);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void show() {
        try {
            this.mController.c();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }
}

