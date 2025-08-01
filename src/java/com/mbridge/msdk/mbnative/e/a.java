/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.os.Handler
 *  android.os.Looper
 *  android.view.View
 *  com.mbridge.msdk.mbnative.controller.b
 *  com.mbridge.msdk.out.Campaign
 *  com.mbridge.msdk.out.NativeListener
 *  com.mbridge.msdk.out.NativeListener$NativeTrackingListener
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.List
 *  java.util.Map
 */
package com.mbridge.msdk.mbnative.e;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.y;
import com.mbridge.msdk.mbnative.controller.NativeController;
import com.mbridge.msdk.mbnative.controller.b;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.NativeListener;
import java.util.List;
import java.util.Map;

public class a {
    private NativeController a;
    private Handler b = new Handler(Looper.getMainLooper());
    private com.mbridge.msdk.mbnative.c.a c;
    private NativeListener.NativeTrackingListener d;

    public a() {
    }

    public a(com.mbridge.msdk.mbnative.c.a a2, NativeListener.NativeTrackingListener nativeTrackingListener) {
        this.c = a2;
        this.d = nativeTrackingListener;
    }

    private void a(int n2, String string) {
        if (this.a != null) {
            com.mbridge.msdk.mbnative.c.a a2 = this.c;
            if (a2 != null && a2.b()) {
                if (af.b()) {
                    this.f();
                    return;
                }
                this.b.post(new Runnable(){

                    public final void run() {
                        a.this.f();
                    }
                });
                return;
            }
            com.mbridge.msdk.mbnative.c.a a3 = this.c;
            if (a3 != null) {
                a3.c();
            }
            this.a.a(n2, string);
        }
    }

    private void f() {
        this.c.onAdLoadError("current request is loading");
        this.c.c();
    }

    public static void preload(Map<String, Object> map, int n2) {
        aa.b("NativeProvider", "native provider preload");
        new b().a(map, n2);
    }

    public final void a() {
        this.a(0, "");
    }

    public final void a(Context context, Resources resources, Map<String, Object> map) {
        this.a = new NativeController(this.c, this.d, map, context);
    }

    public final void a(View view, Campaign campaign) {
        aa.b("NativeProvider", "native provider registerView");
        NativeController nativeController = this.a;
        if (nativeController == null) {
            return;
        }
        nativeController.a(campaign, view);
    }

    public final void a(View view, List<View> list, Campaign campaign) {
        NativeController nativeController = this.a;
        if (nativeController == null) {
            return;
        }
        nativeController.a(campaign, view, list);
    }

    public final void a(com.mbridge.msdk.mbnative.c.a a2) {
        this.c = a2;
    }

    public final void a(NativeListener.NativeTrackingListener nativeTrackingListener) {
        this.d = nativeTrackingListener;
    }

    public final void a(String string) {
        this.a(0, string);
    }

    public final void b() {
        this.a(1, "");
    }

    public final void b(View view, Campaign campaign) {
        aa.b("NativeProvider", "native provider unregisterView");
        NativeController nativeController = this.a;
        if (nativeController == null) {
            return;
        }
        nativeController.b(campaign, view);
    }

    public final void b(View view, List<View> list, Campaign campaign) {
        aa.b("NativeProvider", "native provider unregisterView");
        NativeController nativeController = this.a;
        if (nativeController == null) {
            return;
        }
        nativeController.b(campaign, view, list);
    }

    public final void c() {
        try {
            y.a();
            return;
        }
        catch (Exception exception) {
            aa.d("NativeProvider", "clear cache failed");
            return;
        }
    }

    public final void d() {
        try {
            this.a.a();
            return;
        }
        catch (Exception exception) {
            aa.d("NativeProvider", "release failed");
            return;
        }
    }

    public final String e() {
        NativeController nativeController = this.a;
        if (nativeController != null) {
            return nativeController.b();
        }
        return "";
    }

}

