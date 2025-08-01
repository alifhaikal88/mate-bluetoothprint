/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.nio.charset.Charset
 *  java.nio.charset.StandardCharsets
 */
package com.google.api.client.util;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public class StringUtils {
    public static final String LINE_SEPARATOR = System.getProperty((String)"line.separator");

    private StringUtils() {
    }

    public static byte[] getBytesUtf8(String string) {
        if (string == null) {
            return null;
        }
        return string.getBytes(StandardCharsets.UTF_8);
    }

    public static String newStringUtf8(byte[] arrby) {
        if (arrby == null) {
            return null;
        }
        return new String(arrby, StandardCharsets.UTF_8);
    }
}

