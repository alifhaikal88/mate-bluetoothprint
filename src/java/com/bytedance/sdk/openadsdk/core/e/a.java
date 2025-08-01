/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Looper
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.openadsdk.core.h
 *  com.bytedance.sdk.openadsdk.core.j
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  com.pgl.ssdk.ces.out.PglSSConfig
 *  com.pgl.ssdk.ces.out.PglSSConfig$Builder
 *  com.pgl.ssdk.ces.out.PglSSManager
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Map
 */
package com.bytedance.sdk.openadsdk.core.e;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.j;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.pgl.ssdk.ces.out.PglSSManager;
import java.util.HashMap;
import java.util.Map;

class a {
    private PglSSManager a;
    private volatile boolean b;
    private volatile boolean c = true;

    public a() {
        this.a();
    }

    private boolean d() {
        if (!this.b && this.c) {
            this.a();
        }
        return this.b;
    }

    private void e() {
        if (this.a == null) {
            this.a = PglSSManager.getInstance();
        }
    }

    private Class f() {
        Class class_ = null;
        try {
            class_ = Class.forName((String)"com.pgl.ssdk.ces.out.PglSSManager");
            this.c = true;
            l.c((String)"mssdk", (String)"class found");
            return class_;
        }
        catch (Throwable throwable) {
            l.c((String)"mssdk", (String)"class not found ");
            this.c = false;
            return class_;
        }
    }

    public Map<String, String> a(String string, byte[] arrby) {
        Map map;
        if (this.d() && (map = this.a.getFeatureHash(string, arrby)) != null) {
            return map;
        }
        return new HashMap();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a() {
        a a2 = this;
        synchronized (a2) {
            boolean bl = this.b;
            if (!bl) {
                Context context;
                String string;
                block9 : {
                    boolean bl2;
                    context = o.a();
                    string = h.b().d();
                    if (TextUtils.isEmpty((CharSequence)string)) {
                        string = h.a((String)"app_id", (long)Long.MAX_VALUE);
                    }
                    if (!(bl2 = TextUtils.isEmpty((CharSequence)string))) break block9;
                    return;
                }
                try {
                    String string2 = j.a((Context)context);
                    PglSSManager.init((Context)context, (PglSSConfig)PglSSConfig.builder().setAppId(string).setOVRegionType(0).build());
                    this.e();
                    PglSSManager pglSSManager = this.a;
                    if (pglSSManager != null) {
                        pglSSManager.setDeviceId(string2);
                    }
                    l.c((String)"mssdk", (String)"init: success");
                    this.b = true;
                }
                catch (Throwable throwable) {
                    l.c((String)"mssdk", (String)"init: fail");
                    l.b((String)"MSSdkImpl", (String)"appid is empty, initialization failed! or without the mssdk module", (Throwable)throwable);
                    this.f();
                    this.b = false;
                }
            }
            return;
        }
    }

    public void a(final String string) {
        if (!this.d()) {
            return;
        }
        this.e();
        if (this.a != null) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                aa.b((com.bytedance.sdk.component.g.h)new com.bytedance.sdk.component.g.h("updateDid"){

                    public void run() {
                        if (a.this.a != null) {
                            a.this.a.setDeviceId(string);
                        }
                    }
                });
                return;
            }
            this.a.setDeviceId(string);
        }
    }

    public void b(String string) {
        if (!this.d()) {
            return;
        }
        this.e();
        PglSSManager pglSSManager = this.a;
        if (pglSSManager != null) {
            pglSSManager.reportNow(string);
        }
    }

    public boolean b() {
        return this.b;
    }

    public String c() {
        if (!this.d()) {
            return "";
        }
        this.e();
        PglSSManager pglSSManager = this.a;
        if (pglSSManager != null) {
            return pglSSManager.getToken();
        }
        return "";
    }

}

