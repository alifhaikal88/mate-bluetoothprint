/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 */
package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.model.f;
import java.util.List;

public class d {
    public static String a(String string) {
        if (!l.d()) {
            return string;
        }
        if (TextUtils.isEmpty((CharSequence)string)) {
            return string;
        }
        f f2 = new f(h.b().l());
        StringBuilder stringBuilder = new StringBuilder(string);
        for (String string2 : f2.b()) {
            if (!stringBuilder.toString().contains((CharSequence)string2)) continue;
            if (stringBuilder.toString().contains((CharSequence)"?")) {
                stringBuilder.append("&");
                stringBuilder.append(f2.a());
                continue;
            }
            stringBuilder.append("?");
            stringBuilder.append(f2.a());
        }
        return stringBuilder.toString();
    }
}

