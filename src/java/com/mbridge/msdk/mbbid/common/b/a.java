/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.mbridge.msdk.mbbid.common.b;

import android.content.Context;
import android.os.Build;
import com.mbridge.msdk.c.c;
import com.mbridge.msdk.c.d;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.same.net.g.e;
import com.mbridge.msdk.foundation.same.net.g.f;
import com.mbridge.msdk.foundation.tools.w;

public final class a
extends f {
    public a(Context context) {
        super(context);
    }

    @Override
    public final void addExtraParams(String string, com.mbridge.msdk.foundation.same.net.g.d d2) {
        super.addExtraParams(string, d2);
        if (d.a().b(b.d().h()) == null) {
            d.a().b();
        }
        d2.a("platform", "1");
        d2.a("os_version", Build.VERSION.RELEASE);
        d2.a("package_name", w.o(this.mContext));
        d2.a("app_version_name", w.j(this.mContext));
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(w.i(this.mContext));
        stringBuilder.append("");
        d2.a("app_version_code", stringBuilder.toString());
        d2.a("model", w.i());
        d2.a("brand", w.k());
        d2.a("gaid", "");
        d2.a("gaid2", w.c());
        int n2 = w.r(this.mContext);
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(n2);
        stringBuilder2.append("");
        d2.a("network_type", stringBuilder2.toString());
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(w.a(this.mContext, n2));
        stringBuilder3.append("");
        d2.a("network_str", stringBuilder3.toString());
        d2.a("language", w.g(this.mContext));
        d2.a("timezone", w.m());
        d2.a("useragent", w.l());
        d2.a("sdk_version", "MAL_16.5.41");
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append(w.l(this.mContext));
        stringBuilder4.append("x");
        stringBuilder4.append(w.m(this.mContext));
        d2.a("screen_size", stringBuilder4.toString());
        e.a(d2, this.mContext);
        e.a(d2);
        e.b(d2);
        e.c(d2);
    }
}

