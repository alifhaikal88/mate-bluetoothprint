/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.CharSequence
 *  java.lang.Character
 *  java.lang.Class
 *  java.lang.IllegalArgumentException
 *  java.lang.IndexOutOfBoundsException
 *  java.lang.Math
 *  java.lang.NumberFormatException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.text.ParseException
 *  java.text.ParsePosition
 *  java.util.Date
 *  java.util.GregorianCalendar
 *  java.util.TimeZone
 */
package com.bykv.vk.openvk.preload.a.b.a.a;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

public final class a {
    private static final TimeZone a = TimeZone.getTimeZone((String)"UTC");

    private static int a(String string, int n2) {
        while (n2 < string.length()) {
            char c2 = string.charAt(n2);
            if (c2 >= '0') {
                if (c2 > '9') {
                    return n2;
                }
                ++n2;
                continue;
            }
            return n2;
        }
        return string.length();
    }

    /*
     * Enabled aggressive block sorting
     */
    private static int a(String string, int n2, int n3) throws NumberFormatException {
        if (n2 >= 0 && n3 <= string.length() && n2 <= n3) {
            int n4;
            int n5;
            if (n2 < n3) {
                n4 = n2 + 1;
                int n6 = Character.digit((char)string.charAt(n2), (int)10);
                if (n6 < 0) {
                    StringBuilder stringBuilder = new StringBuilder("Invalid number: ");
                    stringBuilder.append(string.substring(n2, n3));
                    throw new NumberFormatException(stringBuilder.toString());
                }
                n5 = -n6;
            } else {
                n4 = n2;
                n5 = 0;
            }
            while (n4 < n3) {
                int n7 = n4 + 1;
                int n8 = Character.digit((char)string.charAt(n4), (int)10);
                if (n8 < 0) {
                    StringBuilder stringBuilder = new StringBuilder("Invalid number: ");
                    stringBuilder.append(string.substring(n2, n3));
                    throw new NumberFormatException(stringBuilder.toString());
                }
                n5 = n5 * 10 - n8;
                n4 = n7;
            }
            return -n5;
        }
        NumberFormatException numberFormatException = new NumberFormatException(string);
        throw numberFormatException;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Date a(String string, ParsePosition parsePosition) throws ParseException {
        int n2;
        int n3;
        int n4;
        int n5;
        int n6;
        int n7;
        int n8;
        int n9;
        TimeZone timeZone;
        block31 : {
            int n10;
            char c2;
            block30 : {
                String string2;
                void var2_41;
                block33 : {
                    block34 : {
                        block25 : {
                            int n11;
                            int n12;
                            int n13;
                            block28 : {
                                int n14;
                                block29 : {
                                    char c3;
                                    block27 : {
                                        int n15;
                                        block26 : {
                                            int n16;
                                            block24 : {
                                                int n17;
                                                block23 : {
                                                    int n18 = parsePosition.getIndex();
                                                    n17 = n18 + 4;
                                                    n7 = a.a(string, n18, n17);
                                                    if (!a.a(string, n17, '-')) break block23;
                                                    ++n17;
                                                }
                                                n16 = n17 + 2;
                                                n9 = a.a(string, n17, n16);
                                                if (!a.a(string, n16, '-')) break block24;
                                                ++n16;
                                            }
                                            n10 = n16 + 2;
                                            n2 = a.a(string, n16, n10);
                                            boolean bl = a.a(string, n10, 'T');
                                            if (!bl && string.length() <= n10) {
                                                GregorianCalendar gregorianCalendar = new GregorianCalendar(n7, n9 - 1, n2);
                                                parsePosition.setIndex(n10);
                                                return gregorianCalendar.getTime();
                                            }
                                            if (!bl) break block25;
                                            int n19 = n10 + 1;
                                            n15 = n19 + 2;
                                            n13 = a.a(string, n19, n15);
                                            if (!a.a(string, n15, ':')) break block26;
                                            ++n15;
                                        }
                                        n12 = n15 + 2;
                                        n11 = a.a(string, n15, n12);
                                        if (!a.a(string, n12, ':')) break block27;
                                        ++n12;
                                    }
                                    if (string.length() <= n12 || (c3 = string.charAt(n12)) == 'Z' || c3 == '+' || c3 == '-') break block28;
                                    n14 = n12 + 2;
                                    n8 = a.a(string, n12, n14);
                                    if (n8 > 59 && n8 < 63) {
                                        n8 = 59;
                                    }
                                    if (!a.a(string, n14, '.')) break block29;
                                    int n20 = n14 + 1;
                                    int n21 = a.a(string, n20 + 1);
                                    int n22 = Math.min((int)n21, (int)(n20 + 3));
                                    int n23 = a.a(string, n20, n22);
                                    int n24 = n22 - n20;
                                    if (n24 != 1) {
                                        if (n24 == 2) {
                                            n23 *= 10;
                                        }
                                    } else {
                                        n23 *= 100;
                                    }
                                    n6 = n11;
                                    n3 = n23;
                                    n4 = n13;
                                    n10 = n21;
                                    break block33;
                                }
                                n6 = n11;
                                n4 = n13;
                                n10 = n14;
                                n3 = 0;
                                break block33;
                            }
                            n6 = n11;
                            n4 = n13;
                            n10 = n12;
                            break block34;
                        }
                        n4 = 0;
                        n6 = 0;
                    }
                    n3 = 0;
                    n8 = 0;
                }
                try {
                    if (string.length() <= n10) {
                        throw new IllegalArgumentException("No time zone indicator");
                    }
                    c2 = string.charAt(n10);
                    if (c2 != 'Z') break block30;
                    timeZone = a;
                    n5 = n10 + 1;
                    break block31;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                }
                catch (NumberFormatException numberFormatException) {
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                    // empty catch block
                }
                if (string == null) {
                    string2 = null;
                } else {
                    StringBuilder stringBuilder = new StringBuilder("\"");
                    stringBuilder.append(string);
                    stringBuilder.append('\"');
                    string2 = stringBuilder.toString();
                }
                String string3 = var2_41.getMessage();
                if (string3 == null || string3.isEmpty()) {
                    StringBuilder stringBuilder = new StringBuilder("(");
                    stringBuilder.append(var2_41.getClass().getName());
                    stringBuilder.append(")");
                    string3 = stringBuilder.toString();
                }
                StringBuilder stringBuilder = new StringBuilder("Failed to parse date [");
                stringBuilder.append(string2);
                stringBuilder.append("]: ");
                stringBuilder.append(string3);
                ParseException parseException = new ParseException(stringBuilder.toString(), parsePosition.getIndex());
                parseException.initCause((Throwable)var2_41);
                throw parseException;
            }
            if (c2 != '+' && c2 != '-') {
                StringBuilder stringBuilder = new StringBuilder("Invalid time zone indicator '");
                stringBuilder.append(c2);
                stringBuilder.append("'");
                throw new IndexOutOfBoundsException(stringBuilder.toString());
            }
            String string4 = string.substring(n10);
            if (string4.length() < 5) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string4);
                stringBuilder.append("00");
                string4 = stringBuilder.toString();
            }
            n5 = n10 + string4.length();
            if ("+0000".equals((Object)string4) || "+00:00".equals((Object)string4)) {
                timeZone = a;
            } else {
                String string5 = "GMT".concat(String.valueOf((Object)string4));
                TimeZone timeZone2 = TimeZone.getTimeZone((String)string5);
                String string6 = timeZone2.getID();
                if (!string6.equals((Object)string5) && !string6.replace((CharSequence)":", (CharSequence)"").equals((Object)string5)) {
                    StringBuilder stringBuilder = new StringBuilder("Mismatching time zone indicator: ");
                    stringBuilder.append(string5);
                    stringBuilder.append(" given, resolves to ");
                    stringBuilder.append(timeZone2.getID());
                    throw new IndexOutOfBoundsException(stringBuilder.toString());
                }
                timeZone = timeZone2;
            }
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, n7);
        gregorianCalendar.set(2, n9 - 1);
        gregorianCalendar.set(5, n2);
        gregorianCalendar.set(11, n4);
        gregorianCalendar.set(12, n6);
        gregorianCalendar.set(13, n8);
        gregorianCalendar.set(14, n3);
        parsePosition.setIndex(n5);
        return gregorianCalendar.getTime();
    }

    private static boolean a(String string, int n2, char c2) {
        return n2 < string.length() && string.charAt(n2) == c2;
    }
}

