/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuffer
 *  java.lang.StringBuilder
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.regex.Pattern
 */
package com.mbridge.msdk.mbsignalcommon.windvane;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.mbsignalcommon.windvane.e;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

public final class j {
    private static final String[] a = new String[]{"wv_hybrid:", "mraid:", "ssp:", "mvb_hybrid:"};
    private static final Pattern b = Pattern.compile((String)"hybrid://(.+?):(.+?)/(.+?)(\\?(.*?))?");
    private static final Pattern c = Pattern.compile((String)"mraid://(.+?):(.+?)/(.+?)(\\?(.*?))?");
    private static final Pattern d = Pattern.compile((String)"ssp://(.+?):(.+?)/(.+?)(\\?(.*?))?");
    private static final Pattern e = Pattern.compile((String)"mv://(.+?):(.+?)/(.+?)(\\?(.*?))?");
    private static Map<String, String> f = new HashMap();

    static {
        for (e e2 : e.values()) {
            f.put((Object)e2.a(), (Object)e2.b());
        }
    }

    public static boolean a(String string) {
        String[] arrstring = a;
        int n2 = arrstring.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!arrstring[i2].equals((Object)string)) continue;
            return true;
        }
        return false;
    }

    public static Pattern b(String string) {
        if ("wv_hybrid:".equals((Object)string)) {
            return e;
        }
        if ("mraid:".equals((Object)string)) {
            return c;
        }
        if ("ssp:".equals((Object)string)) {
            return d;
        }
        if ("mvb_hybrid:".equals((Object)string)) {
            return e;
        }
        return null;
    }

    public static String c(String string) {
        char[] arrc = new char[]{'\'', '\\'};
        StringBuffer stringBuffer = new StringBuffer(1000);
        stringBuffer.setLength(0);
        for (int i2 = 0; i2 < string.length(); ++i2) {
            int n2;
            char c2;
            block5 : {
                c2 = string.charAt(i2);
                n2 = 1;
                if (c2 > '\u00ff') {
                    stringBuffer.append("\\u");
                    String string2 = Integer.toHexString((int)(c2 >>> 8)).toUpperCase();
                    if (string2.length() == n2) {
                        stringBuffer.append("0");
                    }
                    stringBuffer.append(string2);
                    String string3 = Integer.toHexString((int)(c2 & 255)).toUpperCase();
                    if (string3.length() == n2) {
                        stringBuffer.append("0");
                    }
                    stringBuffer.append(string3);
                    continue;
                }
                for (int i3 = 0; i3 < 2; ++i3) {
                    if (arrc[i3] != c2) continue;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("\\");
                    stringBuilder.append(c2);
                    stringBuffer.append(stringBuilder.toString());
                    break block5;
                }
                n2 = 0;
            }
            if (n2 != 0) continue;
            stringBuffer.append(c2);
        }
        return new String(stringBuffer);
    }

    public static boolean d(String string) {
        return j.e(string).startsWith("image");
    }

    public static String e(String string) {
        String string2 = j.f(string);
        String string3 = (String)f.get((Object)string2);
        if (string3 == null) {
            string3 = "";
        }
        return string3;
    }

    private static String f(String string) {
        int n2;
        if (TextUtils.isEmpty((CharSequence)string)) {
            return "";
        }
        String string2 = Uri.parse((String)string).getPath();
        if (string2 != null && (n2 = string2.lastIndexOf(".")) != -1) {
            return string2.substring(n2 + 1);
        }
        return "";
    }
}

