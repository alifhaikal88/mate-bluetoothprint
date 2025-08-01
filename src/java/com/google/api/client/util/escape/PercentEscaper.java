/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.util.escape.UnicodeEscaper
 *  java.lang.CharSequence
 *  java.lang.Deprecated
 *  java.lang.IllegalArgumentException
 *  java.lang.Math
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.google.api.client.util.escape;

import com.google.api.client.util.escape.UnicodeEscaper;

public class PercentEscaper
extends UnicodeEscaper {
    public static final String SAFECHARS_URLENCODER = "-_.*";
    public static final String SAFEPATHCHARS_URLENCODER = "-_.!~*'()@:$&,;=+";
    public static final String SAFEQUERYSTRINGCHARS_URLENCODER = "-_.!~*'()@:$,;/?:";
    public static final String SAFEUSERINFOCHARS_URLENCODER = "-_.!~*'():$&,;=";
    public static final String SAFE_PLUS_RESERVED_CHARS_URLENCODER = "-_.!~*'()@:$&,;=+/?";
    private static final char[] UPPER_HEX_DIGITS;
    private static final char[] URI_ESCAPED_SPACE;
    private final boolean plusForSpace;
    private final boolean[] safeOctets;

    static {
        URI_ESCAPED_SPACE = new char[]{'+'};
        UPPER_HEX_DIGITS = "0123456789ABCDEF".toCharArray();
    }

    public PercentEscaper(String string) {
        this(string, false);
    }

    @Deprecated
    public PercentEscaper(String string, boolean bl) {
        if (!string.matches(".*[0-9A-Za-z].*")) {
            if (bl && string.contains((CharSequence)" ")) {
                throw new IllegalArgumentException("plusForSpace cannot be specified when space is a 'safe' character");
            }
            if (!string.contains((CharSequence)"%")) {
                this.plusForSpace = bl;
                this.safeOctets = PercentEscaper.createSafeOctets(string);
                return;
            }
            throw new IllegalArgumentException("The '%' character cannot be specified as 'safe'");
        }
        throw new IllegalArgumentException("Alphanumeric ASCII characters are always 'safe' and should not be escaped.");
    }

    private static boolean[] createSafeOctets(String string) {
        char[] arrc = string.toCharArray();
        int n2 = arrc.length;
        int n3 = 0;
        int n4 = 122;
        for (int i2 = 0; i2 < n2; ++i2) {
            n4 = Math.max((int)arrc[i2], (int)n4);
        }
        boolean[] arrbl = new boolean[n4 + 1];
        for (int i3 = 48; i3 <= 57; ++i3) {
            arrbl[i3] = true;
        }
        for (int i4 = 65; i4 <= 90; ++i4) {
            arrbl[i4] = true;
        }
        for (int i5 = 97; i5 <= 122; ++i5) {
            arrbl[i5] = true;
        }
        int n5 = arrc.length;
        while (n3 < n5) {
            arrbl[arrc[n3]] = true;
            ++n3;
        }
        return arrbl;
    }

    public String escape(String string) {
        int n2 = string.length();
        for (int i2 = 0; i2 < n2; ++i2) {
            boolean[] arrbl;
            char c2 = string.charAt(i2);
            if (c2 < (arrbl = this.safeOctets).length && arrbl[c2]) {
                continue;
            }
            string = this.escapeSlow(string, i2);
            break;
        }
        return string;
    }

    protected char[] escape(int n2) {
        boolean[] arrbl = this.safeOctets;
        if (n2 < arrbl.length && arrbl[n2]) {
            return null;
        }
        if (n2 == 32 && this.plusForSpace) {
            return URI_ESCAPED_SPACE;
        }
        if (n2 <= 127) {
            char[] arrc = new char[3];
            arrc[0] = 37;
            char[] arrc2 = UPPER_HEX_DIGITS;
            arrc[2] = arrc2[n2 & 15];
            arrc[1] = arrc2[n2 >>> 4];
            return arrc;
        }
        if (n2 <= 2047) {
            char[] arrc = new char[6];
            arrc[0] = 37;
            arrc[3] = 37;
            char[] arrc3 = UPPER_HEX_DIGITS;
            arrc[5] = arrc3[n2 & 15];
            int n3 = n2 >>> 4;
            arrc[4] = arrc3[8 | n3 & 3];
            int n4 = n3 >>> 2;
            arrc[2] = arrc3[n4 & 15];
            arrc[1] = arrc3[12 | n4 >>> 4];
            return arrc;
        }
        if (n2 <= 65535) {
            char[] arrc = new char[9];
            arrc[0] = 37;
            arrc[1] = 69;
            arrc[3] = 37;
            arrc[6] = 37;
            char[] arrc4 = UPPER_HEX_DIGITS;
            arrc[8] = arrc4[n2 & 15];
            int n5 = n2 >>> 4;
            arrc[7] = arrc4[8 | n5 & 3];
            int n6 = n5 >>> 2;
            arrc[5] = arrc4[n6 & 15];
            int n7 = n6 >>> 4;
            arrc[4] = arrc4[8 | n7 & 3];
            arrc[2] = arrc4[n7 >>> 2];
            return arrc;
        }
        if (n2 <= 1114111) {
            char[] arrc = new char[12];
            arrc[0] = 37;
            arrc[1] = 70;
            arrc[3] = 37;
            arrc[6] = 37;
            arrc[9] = 37;
            char[] arrc5 = UPPER_HEX_DIGITS;
            arrc[11] = arrc5[n2 & 15];
            int n8 = n2 >>> 4;
            arrc[10] = arrc5[8 | n8 & 3];
            int n9 = n8 >>> 2;
            arrc[8] = arrc5[n9 & 15];
            int n10 = n9 >>> 4;
            arrc[7] = arrc5[8 | n10 & 3];
            int n11 = n10 >>> 2;
            arrc[5] = arrc5[n11 & 15];
            int n12 = n11 >>> 4;
            arrc[4] = arrc5[8 | n12 & 3];
            arrc[2] = arrc5[7 & n12 >>> 2];
            return arrc;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid unicode character value ");
        stringBuilder.append(n2);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    protected int nextEscapeIndex(CharSequence charSequence, int n2, int n3) {
        boolean[] arrbl;
        char c2;
        while (n2 < n3 && (c2 = charSequence.charAt(n2)) < (arrbl = this.safeOctets).length) {
            if (!arrbl[c2]) {
                return n2;
            }
            ++n2;
        }
        return n2;
    }
}

