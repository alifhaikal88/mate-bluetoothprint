/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.bytedance.sdk.openadsdk.InitConfig
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.api.init;

import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.api.f.c;
import com.bytedance.sdk.component.f.d.b;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.InitConfig;
import com.bytedance.sdk.openadsdk.core.u;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.utils.ac;

public final class PAGConfig
implements InitConfig {
    private static String l;
    private String a;
    private boolean b;
    private int c;
    private int d = -1;
    private int e = -1;
    private int f = -1;
    private int g = 0;
    private boolean h;
    private boolean i;
    private String j;
    private String k;

    private void a(int n2) {
        this.c = n2;
    }

    private void a(String string) {
        this.k = string;
    }

    private void a(boolean bl) {
        this.b = bl;
    }

    private void b(int n2) {
        if (n2 < -1 || n2 > 1) {
            n2 = -1;
        }
        this.d = n2;
    }

    private void b(String string) {
        this.a = string;
    }

    private void b(boolean bl) {
        this.h = bl;
    }

    private void c(int n2) {
        if (n2 < -1 || n2 > 1) {
            n2 = -1;
        }
        this.e = n2;
    }

    private void c(String string) {
        this.j = string;
    }

    private void c(boolean bl) {
        this.i = bl;
        com.bykv.vk.openvk.component.video.api.c.a(bl);
    }

    private void d(int n2) {
        if (n2 < -1 || n2 > 1) {
            n2 = -1;
        }
        this.f = n2;
    }

    public static void debugLog(boolean bl) {
        if (v.a() != null) {
            if (bl) {
                v.a().e(1);
                v.a().a();
                c.a();
                return;
            }
            v.a().e(0);
            b.a(b.a.d);
            l.c();
            c.b();
        }
    }

    private void e(int n2) {
        this.g = n2;
    }

    public static int getChildDirected() {
        if (!ac.i("getCoppa")) {
            return -1;
        }
        return v.a().b();
    }

    public static int getDoNotSell() {
        if (!ac.i("getCCPA")) {
            return -1;
        }
        return v.a().f();
    }

    public static int getGDPRConsent() {
        if (!ac.i("getGdpr")) {
            return -1;
        }
        int n2 = v.a().c();
        if (n2 == 1) {
            return 0;
        }
        if (n2 == 0) {
            return 1;
        }
        return n2;
    }

    public static void setAppIconId(int n2) {
        if (v.a() != null) {
            v.a().f(n2);
        }
    }

    public static void setChildDirected(int n2) {
        if (!ac.i("setCoppa")) {
            return;
        }
        if (n2 < -1 || n2 > 1) {
            n2 = -1;
        }
        v.a().b(n2);
    }

    public static void setDoNotSell(int n2) {
        if (!ac.i("setCCPA")) {
            return;
        }
        if (n2 < -1 || n2 > 1) {
            n2 = -1;
        }
        v.a().d(n2);
    }

    public static void setGDPRConsent(int n2) {
        ac.i("setGdpr");
        if (n2 < -1 || n2 > 1) {
            n2 = -1;
        }
        v.a().c(n2);
    }

    public static void setPackageName(String string) {
        l = string;
    }

    public static void setUserData(String string) {
        if (v.a() != null) {
            v.a().b(string);
        }
    }

    public int getAppIconId() {
        return this.c;
    }

    public String getAppId() {
        return this.a;
    }

    public int getCcpa() {
        return this.f;
    }

    public int getCoppa() {
        return this.d;
    }

    public String getData() {
        return this.k;
    }

    public boolean getDebugLog() {
        return this.b;
    }

    public int getGdpr() {
        return this.e;
    }

    public String getPackageName() {
        if (TextUtils.isEmpty((CharSequence)this.j)) {
            return l;
        }
        return this.j;
    }

    public int getTitleBarTheme() {
        return this.g;
    }

    public boolean isSupportMultiProcess() {
        return this.i;
    }

    public boolean isUseTextureView() {
        return this.h;
    }

    public static class Builder {
        private String a;
        private boolean b;
        private int c;
        private int d = -1;
        private int e = -1;
        private int f = -1;
        private int g = 0;
        private boolean h = true;
        private boolean i = false;
        private String[] j;
        private String k;
        private String l;

        public Builder appIcon(int n2) {
            this.c = n2;
            return this;
        }

        public Builder appId(String string) {
            this.a = string;
            return this;
        }

        public PAGConfig build() {
            PAGConfig pAGConfig = new PAGConfig();
            pAGConfig.b(this.a);
            pAGConfig.b(this.d);
            pAGConfig.a(this.c);
            pAGConfig.e(this.g);
            pAGConfig.b(this.h);
            pAGConfig.c(this.i);
            pAGConfig.c(this.e);
            pAGConfig.d(this.f);
            pAGConfig.a(this.b);
            pAGConfig.c(this.k);
            pAGConfig.a(this.l);
            return pAGConfig;
        }

        public Builder debugLog(boolean bl) {
            this.b = bl;
            return this;
        }

        public /* varargs */ Builder needClearTaskReset(String ... arrstring) {
            this.j = arrstring;
            return this;
        }

        public Builder setChildDirected(int n2) {
            this.d = n2;
            return this;
        }

        public Builder setDoNotSell(int n2) {
            this.f = n2;
            return this;
        }

        public Builder setGDPRConsent(int n2) {
            this.e = n2;
            return this;
        }

        public Builder setPackageName(String string) {
            this.k = string;
            return this;
        }

        public Builder setUserData(String string) {
            this.l = string;
            return this;
        }

        public Builder supportMultiProcess(boolean bl) {
            this.i = bl;
            return this;
        }

        public Builder titleBarTheme(int n2) {
            this.g = n2;
            return this;
        }

        public Builder useTextureView(boolean bl) {
            this.h = bl;
            return this;
        }
    }

}

