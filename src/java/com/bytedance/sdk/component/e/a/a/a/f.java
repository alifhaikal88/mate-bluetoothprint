/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  android.util.Base64
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.e.a.a.a;

import android.text.TextUtils;
import android.util.Base64;

public class f {
    public static String a(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return "";
        }
        return Base64.encodeToString((byte[])string.getBytes(), (int)10);
    }

    public static String b(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return "";
        }
        return new String(Base64.decode((String)string, (int)10));
    }
}

