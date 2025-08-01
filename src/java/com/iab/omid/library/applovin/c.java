/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  I
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.reflect.Array
 *  java.util.ArrayList
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 */
package com.iab.omid.library.applovin;

import com.iab.omid.library.applovin.utils.g;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class c {
    private static final Pattern a = Pattern.compile((String)"<(head)( [^>]*)?>", (int)2);
    private static final Pattern b = Pattern.compile((String)"<(head)( [^>]*)?/>", (int)2);
    private static final Pattern c = Pattern.compile((String)"<(body)( [^>]*?)?>", (int)2);
    private static final Pattern d = Pattern.compile((String)"<(body)( [^>]*?)?/>", (int)2);
    private static final Pattern e = Pattern.compile((String)"<(html)( [^>]*?)?>", (int)2);
    private static final Pattern f = Pattern.compile((String)"<(html)( [^>]*?)?/>", (int)2);
    private static final Pattern g = Pattern.compile((String)"<!DOCTYPE [^>]*>", (int)2);

    static String a(String string, String string2) {
        g.a(string, "HTML is null or empty");
        int[][] arrn = c.a(string);
        StringBuilder stringBuilder = new StringBuilder(16 + (string.length() + string2.length()));
        if (c.b(string, stringBuilder, b, string2, arrn)) {
            return stringBuilder.toString();
        }
        if (c.a(string, stringBuilder, a, string2, arrn)) {
            return stringBuilder.toString();
        }
        if (c.b(string, stringBuilder, d, string2, arrn)) {
            return stringBuilder.toString();
        }
        if (c.a(string, stringBuilder, c, string2, arrn)) {
            return stringBuilder.toString();
        }
        if (c.b(string, stringBuilder, f, string2, arrn)) {
            return stringBuilder.toString();
        }
        if (c.a(string, stringBuilder, e, string2, arrn)) {
            return stringBuilder.toString();
        }
        if (c.a(string, stringBuilder, g, string2, arrn)) {
            return stringBuilder.toString();
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(string2);
        stringBuilder2.append(string);
        return stringBuilder2.toString();
    }

    private static boolean a(int n, int[][] arrn) {
        if (arrn != null) {
            for (int[] arrn2 : arrn) {
                if (n < arrn2[0] || n > arrn2[1]) continue;
                return true;
            }
        }
        return false;
    }

    private static boolean a(String string, StringBuilder stringBuilder, Pattern pattern, String string2, int[][] arrn) {
        Matcher matcher = pattern.matcher((CharSequence)string);
        int n = 0;
        while (matcher.find(n)) {
            int n2 = matcher.start();
            int n3 = matcher.end();
            if (!c.a(n2, arrn)) {
                stringBuilder.append(string.substring(0, matcher.end()));
                stringBuilder.append(string2);
                stringBuilder.append(string.substring(matcher.end()));
                return true;
            }
            n = n3;
        }
        return false;
    }

    private static int[][] a(String string) {
        ArrayList arrayList = new ArrayList();
        int n = string.length();
        int n2 = 0;
        while (n2 < n) {
            int n3 = string.indexOf("<!--", n2);
            if (n3 >= 0) {
                int n4 = string.indexOf("-->", n3);
                int[] arrn = new int[2];
                if (n4 >= 0) {
                    arrn[0] = n3;
                    arrn[1] = n4;
                    arrayList.add((Object)arrn);
                    n2 = n4 + 3;
                    continue;
                }
                arrn[0] = n3;
                arrn[1] = n;
                arrayList.add((Object)arrn);
            }
            n2 = n;
        }
        return (int[][])arrayList.toArray((Object[])((int[][])Array.newInstance(I.class, (int[])new int[]{0, 2})));
    }

    static String b(String string, String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("<script type=\"text/javascript\">");
        stringBuilder.append(string);
        stringBuilder.append("</script>");
        return c.a(string2, stringBuilder.toString());
    }

    private static boolean b(String string, StringBuilder stringBuilder, Pattern pattern, String string2, int[][] arrn) {
        Matcher matcher = pattern.matcher((CharSequence)string);
        int n = 0;
        while (matcher.find(n)) {
            int n2 = matcher.start();
            int n3 = matcher.end();
            if (!c.a(n2, arrn)) {
                stringBuilder.append(string.substring(0, -2 + matcher.end()));
                stringBuilder.append(">");
                stringBuilder.append(string2);
                stringBuilder.append("</");
                stringBuilder.append(matcher.group(1));
                stringBuilder.append(">");
                stringBuilder.append(string.substring(matcher.end()));
                return true;
            }
            n = n3;
        }
        return false;
    }
}

