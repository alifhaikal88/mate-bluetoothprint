/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package io.opencensus.internal;

public final class StringUtils {
    private StringUtils() {
    }

    private static boolean isPrintableChar(char c) {
        return c >= ' ' && c <= '~';
    }

    public static boolean isPrintableString(String string2) {
        for (int i = 0; i < string2.length(); ++i) {
            if (StringUtils.isPrintableChar(string2.charAt(i))) continue;
            return false;
        }
        return true;
    }
}

