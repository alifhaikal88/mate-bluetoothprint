/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.LocaleList
 *  com.pgl.ssdk.ces.d
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Locale
 */
package com.pgl.ssdk;

import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import com.pgl.ssdk.a;
import com.pgl.ssdk.ces.d;
import com.pgl.ssdk.j;
import com.pgl.ssdk.l;
import java.util.Locale;

public class i
extends l {
    private Context p = null;

    public i(Context context, String string) {
        super(context, null);
        this.p = context;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(j.a());
        stringBuilder.append("/ssdk/v2/r");
        stringBuilder.append(this.b());
        this.b = stringBuilder.toString();
    }

    public String b() {
        String string = String.valueOf((int)a.a(this.p));
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("?os=0&ver=1.0.0.1-rc.6&mode=1");
        stringBuilder.append("&app_ver=");
        stringBuilder.append(string);
        String string2 = stringBuilder.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(string2);
        stringBuilder2.append("&region=");
        Locale locale = Build.VERSION.SDK_INT >= 24 ? LocaleList.getDefault().get(0) : Locale.getDefault();
        stringBuilder2.append(locale.getLanguage());
        String string3 = stringBuilder2.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(string3);
        stringBuilder3.append("&did=");
        stringBuilder3.append(d.b());
        String string4 = stringBuilder3.toString();
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append(string4);
        stringBuilder4.append("&aid=");
        stringBuilder4.append(d.a());
        return stringBuilder4.toString();
    }
}

