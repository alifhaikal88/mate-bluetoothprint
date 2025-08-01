/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.UnsupportedEncodingException
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.net.URLDecoder
 *  java.net.URLEncoder
 *  java.util.Locale
 */
package com.ironsource.environment;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Locale;

public class StringUtils {
    public static String decodeURI(String string) {
        try {
            String string2 = URLDecoder.decode((String)string, (String)"UTF-8");
            return string2;
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            return "";
        }
    }

    public static String encodeURI(String string) {
        try {
            String string2 = URLEncoder.encode((String)string, (String)"UTF-8").replace((CharSequence)"+", (CharSequence)"%20");
            return string2;
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            return "";
        }
    }

    public static String toLowerCase(String string) {
        if (string == null) {
            return "";
        }
        return string.toLowerCase(Locale.ENGLISH);
    }

    public static String toUpperCase(String string) {
        if (string == null) {
            return "";
        }
        return string.toUpperCase(Locale.ENGLISH);
    }
}

