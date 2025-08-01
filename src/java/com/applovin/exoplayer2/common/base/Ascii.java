/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.common.base.Preconditions
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.exoplayer2.common.base;

import com.applovin.exoplayer2.common.base.Preconditions;

public final class Ascii {
    public static final byte ACK = 6;
    public static final byte BEL = 7;
    public static final byte BS = 8;
    public static final byte CAN = 24;
    private static final char CASE_MASK = ' ';
    public static final byte CR = 13;
    public static final byte DC1 = 17;
    public static final byte DC2 = 18;
    public static final byte DC3 = 19;
    public static final byte DC4 = 20;
    public static final byte DEL = 127;
    public static final byte DLE = 16;
    public static final byte EM = 25;
    public static final byte ENQ = 5;
    public static final byte EOT = 4;
    public static final byte ESC = 27;
    public static final byte ETB = 23;
    public static final byte ETX = 3;
    public static final byte FF = 12;
    public static final byte FS = 28;
    public static final byte GS = 29;
    public static final byte HT = 9;
    public static final byte LF = 10;
    public static final char MAX = '';
    public static final char MIN = '\u0000';
    public static final byte NAK = 21;
    public static final byte NL = 10;
    public static final byte NUL = 0;
    public static final byte RS = 30;
    public static final byte SI = 15;
    public static final byte SO = 14;
    public static final byte SOH = 1;
    public static final byte SP = 32;
    public static final byte SPACE = 32;
    public static final byte STX = 2;
    public static final byte SUB = 26;
    public static final byte SYN = 22;
    public static final byte US = 31;
    public static final byte VT = 11;
    public static final byte XOFF = 19;
    public static final byte XON = 17;

    private Ascii() {
    }

    public static boolean equalsIgnoreCase(CharSequence charSequence, CharSequence charSequence2) {
        int n2 = charSequence.length();
        if (charSequence == charSequence2) {
            return true;
        }
        if (n2 != charSequence2.length()) {
            return false;
        }
        for (int i2 = 0; i2 < n2; ++i2) {
            char c2;
            int n3;
            char c3 = charSequence.charAt(i2);
            if (c3 == (c2 = charSequence2.charAt(i2)) || (n3 = Ascii.getAlphaIndex(c3)) < 26 && n3 == Ascii.getAlphaIndex(c2)) {
                continue;
            }
            return false;
        }
        return true;
    }

    private static int getAlphaIndex(char c2) {
        return (char)(-97 + (c2 | 32));
    }

    public static boolean isLowerCase(char c2) {
        return c2 >= 'a' && c2 <= 'z';
    }

    public static boolean isUpperCase(char c2) {
        return c2 >= 'A' && c2 <= 'Z';
    }

    public static char toLowerCase(char c2) {
        if (Ascii.isUpperCase(c2)) {
            c2 = (char)(c2 ^ 32);
        }
        return c2;
    }

    public static String toLowerCase(CharSequence charSequence) {
        if (charSequence instanceof String) {
            return Ascii.toLowerCase((String)charSequence);
        }
        int n2 = charSequence.length();
        char[] arrc = new char[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            arrc[i2] = Ascii.toLowerCase(charSequence.charAt(i2));
        }
        return String.valueOf((char[])arrc);
    }

    public static String toLowerCase(String string) {
        int n2 = string.length();
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!Ascii.isUpperCase(string.charAt(i2))) continue;
            char[] arrc = string.toCharArray();
            while (i2 < n2) {
                char c2 = arrc[i2];
                if (Ascii.isUpperCase(c2)) {
                    arrc[i2] = (char)(c2 ^ 32);
                }
                ++i2;
            }
            return String.valueOf((char[])arrc);
        }
        return string;
    }

    public static char toUpperCase(char c2) {
        if (Ascii.isLowerCase(c2)) {
            c2 = (char)(c2 ^ 32);
        }
        return c2;
    }

    public static String toUpperCase(CharSequence charSequence) {
        if (charSequence instanceof String) {
            return Ascii.toUpperCase((String)charSequence);
        }
        int n2 = charSequence.length();
        char[] arrc = new char[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            arrc[i2] = Ascii.toUpperCase(charSequence.charAt(i2));
        }
        return String.valueOf((char[])arrc);
    }

    public static String toUpperCase(String string) {
        int n2 = string.length();
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!Ascii.isLowerCase(string.charAt(i2))) continue;
            char[] arrc = string.toCharArray();
            while (i2 < n2) {
                char c2 = arrc[i2];
                if (Ascii.isLowerCase(c2)) {
                    arrc[i2] = (char)(c2 ^ 32);
                }
                ++i2;
            }
            return String.valueOf((char[])arrc);
        }
        return string;
    }

    public static String truncate(CharSequence charSequence, int n2, String string) {
        Preconditions.checkNotNull((Object)charSequence);
        int n3 = n2 - string.length();
        boolean bl = n3 >= 0;
        Preconditions.checkArgument((boolean)bl, (String)"maxLength (%s) must be >= length of the truncation indicator (%s)", (int)n2, (int)string.length());
        if (charSequence.length() <= n2 && (charSequence = charSequence.toString()).length() <= n2) {
            return charSequence;
        }
        StringBuilder stringBuilder = new StringBuilder(n2);
        stringBuilder.append(charSequence, 0, n3);
        stringBuilder.append(string);
        return stringBuilder.toString();
    }
}

