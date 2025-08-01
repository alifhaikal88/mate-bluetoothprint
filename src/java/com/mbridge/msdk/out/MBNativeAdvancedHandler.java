/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.text.TextUtils
 *  android.view.ViewGroup
 *  com.mbridge.msdk.advanced.b.c
 *  com.mbridge.msdk.advanced.view.MBOutNativeAdvancedViewGroup
 *  com.mbridge.msdk.out.MBMultiStateEnum
 *  java.lang.CharSequence
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.mbridge.msdk.out;

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.mbridge.msdk.advanced.b.c;
import com.mbridge.msdk.advanced.view.MBOutNativeAdvancedViewGroup;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.out.MBMultiStateEnum;
import com.mbridge.msdk.out.NativeAdvancedAdListener;
import org.json.JSONObject;

public class MBNativeAdvancedHandler {
    private c nativeAdvancedProvider;
    private String unitId;

    public MBNativeAdvancedHandler(Activity activity, String string, String string2) {
        this.unitId = string2;
        String string3 = af.g(string2);
        if (!TextUtils.isEmpty((CharSequence)string3)) {
            af.a(string2, string3);
        }
        this.nativeAdvancedProvider = new c(string, string2, activity);
    }

    public void autoLoopPlay(int n2) {
        c c2 = this.nativeAdvancedProvider;
        if (c2 != null) {
            c2.c(n2);
        }
    }

    public ViewGroup getAdViewGroup() {
        c c2 = this.nativeAdvancedProvider;
        if (c2 != null) {
            return c2.b();
        }
        return null;
    }

    public String getRequestId() {
        c c2 = this.nativeAdvancedProvider;
        if (c2 != null) {
            return c2.d();
        }
        return "";
    }

    public boolean isReady() {
        return this.isReady("");
    }

    public boolean isReady(String string) {
        c c2 = this.nativeAdvancedProvider;
        if (c2 != null) {
            return c2.c(string);
        }
        return false;
    }

    public void load() {
        c c2 = this.nativeAdvancedProvider;
        if (c2 != null) {
            c2.b("");
        }
    }

    public void loadByToken(String string) {
        c c2 = this.nativeAdvancedProvider;
        if (c2 != null) {
            c2.a(string);
        }
    }

    public void onPause() {
        c c2 = this.nativeAdvancedProvider;
        if (c2 != null) {
            c2.e(3);
        }
    }

    public void onResume() {
        c c2 = this.nativeAdvancedProvider;
        if (c2 != null) {
            c2.d(3);
        }
    }

    public void release() {
        c c2 = this.nativeAdvancedProvider;
        if (c2 != null) {
            c2.e();
        }
    }

    public void setAdListener(NativeAdvancedAdListener nativeAdvancedAdListener) {
        c c2 = this.nativeAdvancedProvider;
        if (c2 != null) {
            c2.a(nativeAdvancedAdListener);
        }
    }

    public void setCloseButtonState(MBMultiStateEnum mBMultiStateEnum) {
        int n2;
        int n3 = 1.$SwitchMap$com$mbridge$msdk$out$MBMultiStateEnum[mBMultiStateEnum.ordinal()];
        if (n3 != (n2 = 1)) {
            if (n3 != 2) {
                n2 = -1;
            }
        } else {
            n2 = 0;
        }
        this.nativeAdvancedProvider.a(n2);
    }

    public void setNativeViewSize(int n2, int n3) {
        this.nativeAdvancedProvider.a(n3, n2);
    }

    public void setPlayMuteState(int n2) {
        c c2 = this.nativeAdvancedProvider;
        if (c2 != null) {
            c2.b(n2);
        }
    }

    public void setViewElementStyle(JSONObject jSONObject) {
        c c2 = this.nativeAdvancedProvider;
        if (c2 != null) {
            c2.a(jSONObject);
        }
    }

}

