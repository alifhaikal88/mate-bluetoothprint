/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.CharSequence
 *  java.lang.Character
 *  java.lang.IllegalArgumentException
 *  java.lang.IndexOutOfBoundsException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 */
package com.google.api.client.util.escape;

import com.google.api.client.util.escape.Escaper;
import com.google.api.client.util.escape.Platform;

public abstract class UnicodeEscaper
extends Escaper {
    private static final int DEST_PAD = 32;

    protected static int codePointAt(CharSequence charSequence, int n2, int n3) {
        if (n2 < n3) {
            int n4 = n2 + 1;
            char c2 = charSequence.charAt(n2);
            if (c2 >= '\ud800') {
                if (c2 > '\udfff') {
                    return c2;
                }
                if (c2 <= '\udbff') {
                    if (n4 == n3) {
                        return -c2;
                    }
                    char c3 = charSequence.charAt(n4);
                    if (Character.isLowSurrogate((char)c3)) {
                        return Character.toCodePoint((char)c2, (char)c3);
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Expected low surrogate but got char '");
                    stringBuilder.append(c3);
                    stringBuilder.append("' with value ");
                    stringBuilder.append((int)c3);
                    stringBuilder.append(" at index ");
                    stringBuilder.append(n4);
                    throw new IllegalArgumentException(stringBuilder.toString());
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unexpected low surrogate character '");
                stringBuilder.append(c2);
                stringBuilder.append("' with value ");
                stringBuilder.append((int)c2);
                stringBuilder.append(" at index ");
                stringBuilder.append(n4 - 1);
                throw new IllegalArgumentException(stringBuilder.toString());
            }
            return c2;
        }
        throw new IndexOutOfBoundsException("Index exceeds specified range");
    }

    private static char[] growBuffer(char[] arrc, int n2, int n3) {
        char[] arrc2 = new char[n3];
        if (n2 > 0) {
            System.arraycopy((Object)arrc, (int)0, (Object)arrc2, (int)0, (int)n2);
        }
        return arrc2;
    }

    @Override
    public abstract String escape(String var1);

    protected abstract char[] escape(int var1);

    protected final String escapeSlow(String string, int n2) {
        int n3 = string.length();
        char[] arrc = Platform.charBufferFromThreadLocal();
        int n4 = 0;
        int n5 = 0;
        while (n2 < n3) {
            int n6 = UnicodeEscaper.codePointAt(string, n2, n3);
            if (n6 >= 0) {
                char[] arrc2 = this.escape(n6);
                int n7 = Character.isSupplementaryCodePoint((int)n6) ? 2 : 1;
                int n8 = n7 + n2;
                if (arrc2 != null) {
                    int n9 = n2 - n4;
                    int n10 = n5 + n9;
                    int n11 = n10 + arrc2.length;
                    if (arrc.length < n11) {
                        arrc = UnicodeEscaper.growBuffer(arrc, n5, 32 + (n11 + n3 - n2));
                    }
                    if (n9 > 0) {
                        string.getChars(n4, n2, arrc, n5);
                        n5 = n10;
                    }
                    if (arrc2.length > 0) {
                        System.arraycopy((Object)arrc2, (int)0, (Object)arrc, (int)n5, (int)arrc2.length);
                        n5 += arrc2.length;
                    }
                    n4 = n8;
                }
                n2 = this.nextEscapeIndex(string, n8, n3);
                continue;
            }
            throw new IllegalArgumentException("Trailing high surrogate at end of input");
        }
        int n12 = n3 - n4;
        if (n12 > 0) {
            int n13 = n12 + n5;
            if (arrc.length < n13) {
                arrc = UnicodeEscaper.growBuffer(arrc, n5, n13);
            }
            string.getChars(n4, n3, arrc, n5);
            n5 = n13;
        }
        return new String(arrc, 0, n5);
    }

    protected abstract int nextEscapeIndex(CharSequence var1, int var2, int var3);
}

