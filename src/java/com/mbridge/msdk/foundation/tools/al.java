/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.text.TextUtils
 *  android.webkit.URLUtil
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.net.URL
 *  java.util.Set
 */
package com.mbridge.msdk.foundation.tools;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import java.net.URL;
import java.util.Set;

public final class al {
    public static String a(String string) {
        try {
            if (!TextUtils.isEmpty((CharSequence)string) && URLUtil.isValidUrl((String)string)) {
                string = new URL(string).getPath();
            }
            return string;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return "";
        }
    }

    public static String a(String string, String string2) {
        try {
            if (!TextUtils.isEmpty((CharSequence)string) && URLUtil.isValidUrl((String)string)) {
                string = Uri.parse((String)string).getQueryParameter(string2);
            }
            return string;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return "";
        }
    }

    public static int b(String string) {
        try {
            if (!TextUtils.isEmpty((CharSequence)string) && URLUtil.isValidUrl((String)string)) {
                int n2 = Uri.parse((String)string).getQueryParameterNames().size();
                return n2;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return 0;
    }
}

