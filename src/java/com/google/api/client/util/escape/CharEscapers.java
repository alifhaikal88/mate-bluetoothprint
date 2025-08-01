/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.UnsupportedEncodingException
 *  java.lang.CharSequence
 *  java.lang.Deprecated
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.Throwable
 *  java.net.URLDecoder
 *  java.nio.charset.Charset
 *  java.nio.charset.StandardCharsets
 */
package com.google.api.client.util.escape;

import com.google.api.client.util.escape.Escaper;
import com.google.api.client.util.escape.PercentEscaper;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public final class CharEscapers {
    private static final Escaper APPLICATION_X_WWW_FORM_URLENCODED = new PercentEscaper("-_.*", true);
    private static final Escaper URI_ESCAPER = new PercentEscaper("-_.*", false);
    private static final Escaper URI_PATH_ESCAPER = new PercentEscaper("-_.!~*'()@:$&,;=+");
    private static final Escaper URI_QUERY_STRING_ESCAPER;
    private static final Escaper URI_RESERVED_ESCAPER;
    private static final Escaper URI_USERINFO_ESCAPER;

    static {
        URI_RESERVED_ESCAPER = new PercentEscaper("-_.!~*'()@:$&,;=+/?");
        URI_USERINFO_ESCAPER = new PercentEscaper("-_.!~*'():$&,;=");
        URI_QUERY_STRING_ESCAPER = new PercentEscaper("-_.!~*'()@:$,;/?:");
    }

    private CharEscapers() {
    }

    public static String decodeUri(String string) {
        try {
            String string2 = URLDecoder.decode((String)string, (String)StandardCharsets.UTF_8.name());
            return string2;
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            throw new RuntimeException((Throwable)unsupportedEncodingException);
        }
    }

    public static String decodeUriPath(String string) {
        if (string == null) {
            return null;
        }
        try {
            String string2 = URLDecoder.decode((String)string.replace((CharSequence)"+", (CharSequence)"%2B"), (String)StandardCharsets.UTF_8.name());
            return string2;
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            throw new RuntimeException((Throwable)unsupportedEncodingException);
        }
    }

    @Deprecated
    public static String escapeUri(String string) {
        return APPLICATION_X_WWW_FORM_URLENCODED.escape(string);
    }

    public static String escapeUriConformant(String string) {
        return URI_ESCAPER.escape(string);
    }

    public static String escapeUriPath(String string) {
        return URI_PATH_ESCAPER.escape(string);
    }

    public static String escapeUriPathWithoutReserved(String string) {
        return URI_RESERVED_ESCAPER.escape(string);
    }

    public static String escapeUriQuery(String string) {
        return URI_QUERY_STRING_ESCAPER.escape(string);
    }

    public static String escapeUriUserInfo(String string) {
        return URI_USERINFO_ESCAPER.escape(string);
    }
}

