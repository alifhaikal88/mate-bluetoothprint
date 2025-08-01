/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.ViewGroup
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  com.mbridge.msdk.out.MBSplashLoadListener
 *  com.mbridge.msdk.out.MBSplashShowListener
 *  com.mbridge.msdk.splash.d.c
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.mbridge.msdk.out;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.out.BaseExtraInterfaceForHandler;
import com.mbridge.msdk.out.MBSplashLoadListener;
import com.mbridge.msdk.out.MBSplashShowListener;
import com.mbridge.msdk.out.ZoomOutTypeEnum;
import com.mbridge.msdk.splash.d.c;
import org.json.JSONObject;

public class MBSplashHandler
implements BaseExtraInterfaceForHandler {
    private static final String TAG = "MBSplashHandler";
    private static boolean canSkip = true;
    private static int defCountDownS = 5;
    private static int logoSizeH = 0;
    private static int logoSizeW = 0;
    private static int orientation = 1;
    private c splashProvider;
    private String unitId;

    public MBSplashHandler(String string, String string2) {
        this(string, string2, canSkip, defCountDownS);
    }

    public MBSplashHandler(String string, String string2, boolean bl, int n2) {
        this(string, string2, bl, n2, orientation, logoSizeH, logoSizeW);
    }

    public MBSplashHandler(String string, String string2, boolean bl, int n2, int n3, int n4, int n5) {
        c c2;
        String string3 = af.g(string2);
        if (!TextUtils.isEmpty((CharSequence)string3)) {
            af.a(string2, string3);
        }
        this.unitId = string2;
        this.splashProvider = c2 = new c(string, string2);
        c2.b(bl);
        this.splashProvider.b(n2);
        this.splashProvider.a(n3);
        this.splashProvider.a(n4, n5);
    }

    public void allowClickSplash(boolean bl) {
        c c2 = this.splashProvider;
        if (c2 != null) {
            c2.d(bl);
        }
    }

    public ViewGroup createZoomOutByType(ZoomOutTypeEnum zoomOutTypeEnum) {
        c c2 = this.splashProvider;
        if (c2 != null) {
            return c2.a(zoomOutTypeEnum);
        }
        return null;
    }

    public String getRequestId() {
        c c2 = this.splashProvider;
        if (c2 != null) {
            return c2.e();
        }
        return "";
    }

    public boolean isReady() {
        return this.isReady("");
    }

    public boolean isReady(String string) {
        c c2 = this.splashProvider;
        if (c2 != null) {
            return c2.c(string);
        }
        return false;
    }

    public void loadAndShow(Activity activity) {
        c c2 = this.splashProvider;
        if (c2 != null) {
            c2.b("", activity);
        }
    }

    public void loadAndShow(ViewGroup viewGroup) {
        c c2 = this.splashProvider;
        if (c2 != null) {
            c2.b("", viewGroup);
        }
    }

    public void loadAndShowByToken(String string, Activity activity) {
        c c2 = this.splashProvider;
        if (c2 != null) {
            c2.a(string, activity);
        }
    }

    public void loadAndShowByToken(String string, ViewGroup viewGroup) {
        c c2 = this.splashProvider;
        if (c2 != null) {
            c2.a(string, viewGroup);
        }
    }

    public void onDestroy() {
        c c2 = this.splashProvider;
        if (c2 != null) {
            c2.j();
        }
    }

    public void onPause() {
        c c2 = this.splashProvider;
        if (c2 != null) {
            c2.i();
        }
    }

    public void onResume() {
        c c2 = this.splashProvider;
        if (c2 != null) {
            c2.h();
        }
    }

    public void preLoad() {
        c c2 = this.splashProvider;
        if (c2 != null) {
            c2.b("");
        }
    }

    public void preLoadByToken(String string) {
        c c2 = this.splashProvider;
        if (c2 != null) {
            c2.a(string);
        }
    }

    public void setDevCloseView(ViewGroup viewGroup) {
        c c2 = this.splashProvider;
        if (c2 != null) {
            c2.a(viewGroup);
        }
    }

    @Override
    public void setExtraInfo(JSONObject jSONObject) {
        b.d().a(this.unitId, jSONObject);
    }

    public void setLoadTimeOut(long l2) {
        c c2 = this.splashProvider;
        if (c2 != null) {
            c2.a(l2);
        }
    }

    public void setLogoView(View view, int n2, int n3) {
        if (this.splashProvider != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(n2, n3);
            this.splashProvider.a(view, layoutParams);
        }
    }

    public void setNotchScreenParameter(int n2, int n3, int n4, int n5) {
        c c2 = this.splashProvider;
        if (c2 != null) {
            c2.a(n2, n4, n3, n5);
        }
    }

    public void setOrientation(int n2) {
        c c2 = this.splashProvider;
        if (c2 != null) {
            c2.a(n2);
        }
    }

    public void setSplashLoadListener(MBSplashLoadListener mBSplashLoadListener) {
        c c2 = this.splashProvider;
        if (c2 != null) {
            c2.a(mBSplashLoadListener);
        }
    }

    public void setSplashShowListener(MBSplashShowListener mBSplashShowListener) {
        c c2 = this.splashProvider;
        if (c2 != null) {
            c2.a(mBSplashShowListener);
        }
    }

    public void setSupportZoomOut(boolean bl) {
        c c2 = this.splashProvider;
        if (c2 != null) {
            c2.c(bl);
        }
    }

    public void show(Activity activity) {
        c c2 = this.splashProvider;
        if (c2 != null) {
            c2.d("", activity);
        }
    }

    public void show(Activity activity, String string) {
        c c2 = this.splashProvider;
        if (c2 != null) {
            c2.c(string, activity);
        }
    }

    public void show(ViewGroup viewGroup) {
        c c2 = this.splashProvider;
        if (c2 != null) {
            c2.d("", viewGroup);
        }
    }

    public void show(ViewGroup viewGroup, String string) {
        c c2 = this.splashProvider;
        if (c2 != null) {
            c2.c(string, viewGroup);
        }
    }

    public void zoomOutAttacked() {
        c c2 = this.splashProvider;
        if (c2 != null) {
            c2.f();
        }
    }

    public void zoomOutPlayFinish() {
        c c2 = this.splashProvider;
        if (c2 != null) {
            c2.g();
        }
    }
}

