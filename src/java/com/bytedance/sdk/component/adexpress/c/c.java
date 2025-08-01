/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.adexpress.d
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.c;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.d;

public class c {
    public static boolean a(String string) {
        return d.b() && (TextUtils.equals((CharSequence)string, (CharSequence)"embeded_ad") || TextUtils.equals((CharSequence)string, (CharSequence)"banner_ad"));
    }
}

