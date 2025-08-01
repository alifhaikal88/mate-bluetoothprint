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

public class d {
    public static boolean a(String string) {
        return TextUtils.equals((CharSequence)string, (CharSequence)"fullscreen_interstitial_ad") || TextUtils.equals((CharSequence)string, (CharSequence)"rewarded_video");
        {
        }
    }

    public static boolean b(String string) {
        return com.bytedance.sdk.component.adexpress.d.b() && d.a(string);
    }
}

