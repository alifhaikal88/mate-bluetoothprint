/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.net.Uri$Builder
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Set
 */
package com.mbridge.msdk.playercommon.exoplayer2.util;

import android.net.Uri;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public final class UriUtil {
    private static final int FRAGMENT = 3;
    private static final int INDEX_COUNT = 4;
    private static final int PATH = 1;
    private static final int QUERY = 2;
    private static final int SCHEME_COLON;

    private UriUtil() {
    }

    private static int[] getUriIndices(String string2) {
        int n2;
        int n3;
        int n4;
        boolean bl;
        int n5;
        int[] arrn = new int[4];
        if (TextUtils.isEmpty((CharSequence)string2)) {
            arrn[0] = -1;
            return arrn;
        }
        int n6 = string2.length();
        int n7 = string2.indexOf(35);
        if (n7 != -1) {
            n6 = n7;
        }
        int n8 = string2.indexOf(63);
        if (n8 == -1 || n8 > n6) {
            n8 = n6;
        }
        if ((n2 = string2.indexOf(47)) == -1 || n2 > n8) {
            n2 = n8;
        }
        if ((n5 = string2.indexOf(58)) > n2) {
            n5 = -1;
        }
        if (bl = (n4 = n5 + 2) < n8 && string2.charAt(n5 + 1) == '/' && string2.charAt(n4) == '/') {
            n3 = string2.indexOf(47, n5 + 3);
            if (n3 == -1 || n3 > n8) {
                n3 = n8;
            }
        } else {
            n3 = n5 + 1;
        }
        arrn[0] = n5;
        arrn[1] = n3;
        arrn[2] = n8;
        arrn[3] = n6;
        return arrn;
    }

    private static String removeDotSegments(StringBuilder stringBuilder, int n2, int n3) {
        int n4;
        if (n2 >= n3) {
            return stringBuilder.toString();
        }
        if (stringBuilder.charAt(n2) == '/') {
            ++n2;
        }
        int n5 = n4 = n2;
        while (n4 <= n3) {
            block12 : {
                int n6;
                block11 : {
                    block10 : {
                        if (n4 != n3) break block10;
                        n6 = n4;
                        break block11;
                    }
                    if (stringBuilder.charAt(n4) != '/') break block12;
                    n6 = n4 + 1;
                }
                int n7 = n5 + 1;
                if (n4 == n7 && stringBuilder.charAt(n5) == '.') {
                    stringBuilder.delete(n5, n6);
                    n3 -= n6 - n5;
                } else {
                    int n8;
                    if (n4 == n5 + 2 && stringBuilder.charAt(n5) == '.' && stringBuilder.charAt(n7) == '.') {
                        n8 = 1 + stringBuilder.lastIndexOf("/", n5 - 2);
                        int n9 = n8 > n2 ? n8 : n2;
                        stringBuilder.delete(n9, n6);
                        n3 -= n6 - n9;
                    } else {
                        n8 = n4 + 1;
                    }
                    n5 = n8;
                }
                n4 = n5;
                continue;
            }
            ++n4;
        }
        return stringBuilder.toString();
    }

    public static Uri removeQueryParameter(Uri uri, String string2) {
        Uri.Builder builder = uri.buildUpon();
        builder.clearQuery();
        for (String string3 : uri.getQueryParameterNames()) {
            if (string3.equals((Object)string2)) continue;
            Iterator iterator = uri.getQueryParameters(string3).iterator();
            while (iterator.hasNext()) {
                builder.appendQueryParameter(string3, (String)iterator.next());
            }
        }
        return builder.build();
    }

    public static String resolve(String string2, String string3) {
        int[] arrn;
        StringBuilder stringBuilder = new StringBuilder();
        if (string2 == null) {
            string2 = "";
        }
        if (string3 == null) {
            string3 = "";
        }
        if ((arrn = UriUtil.getUriIndices(string3))[0] != -1) {
            stringBuilder.append(string3);
            UriUtil.removeDotSegments(stringBuilder, arrn[1], arrn[2]);
            return stringBuilder.toString();
        }
        int[] arrn2 = UriUtil.getUriIndices(string2);
        if (arrn[3] == 0) {
            stringBuilder.append((CharSequence)string2, 0, arrn2[3]);
            stringBuilder.append(string3);
            return stringBuilder.toString();
        }
        if (arrn[2] == 0) {
            stringBuilder.append((CharSequence)string2, 0, arrn2[2]);
            stringBuilder.append(string3);
            return stringBuilder.toString();
        }
        if (arrn[1] != 0) {
            int n2 = 1 + arrn2[0];
            stringBuilder.append((CharSequence)string2, 0, n2);
            stringBuilder.append(string3);
            return UriUtil.removeDotSegments(stringBuilder, n2 + arrn[1], n2 + arrn[2]);
        }
        if (string3.charAt(arrn[1]) == '/') {
            stringBuilder.append((CharSequence)string2, 0, arrn2[1]);
            stringBuilder.append(string3);
            return UriUtil.removeDotSegments(stringBuilder, arrn2[1], arrn2[1] + arrn[2]);
        }
        if (2 + arrn2[0] < arrn2[1] && arrn2[1] == arrn2[2]) {
            stringBuilder.append((CharSequence)string2, 0, arrn2[1]);
            stringBuilder.append('/');
            stringBuilder.append(string3);
            return UriUtil.removeDotSegments(stringBuilder, arrn2[1], 1 + (arrn2[1] + arrn[2]));
        }
        int n3 = string2.lastIndexOf(47, arrn2[2] - 1);
        int n4 = n3 == -1 ? arrn2[1] : n3 + 1;
        stringBuilder.append((CharSequence)string2, 0, n4);
        stringBuilder.append(string3);
        return UriUtil.removeDotSegments(stringBuilder, arrn2[1], n4 + arrn[2]);
    }

    public static Uri resolveToUri(String string2, String string3) {
        return Uri.parse((String)UriUtil.resolve(string2, string3));
    }
}

