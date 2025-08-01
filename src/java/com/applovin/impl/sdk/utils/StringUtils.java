/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.net.Uri$Builder
 *  android.text.Spannable
 *  android.text.SpannableString
 *  android.text.SpannedString
 *  android.text.TextUtils
 *  android.text.style.AbsoluteSizeSpan
 *  android.text.style.ClickableSpan
 *  android.text.style.ForegroundColorSpan
 *  android.text.style.StyleSpan
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Character
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Iterable
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.security.MessageDigest
 *  java.util.ArrayList
 *  java.util.Comparator
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Locale
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.TreeMap
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 */
package com.applovin.impl.sdk.utils;

import android.net.Uri;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringUtils {
    private static final char[] a = "0123456789abcdef".toCharArray();

    private static String a(String string, Integer n2) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return "";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance((String)"SHA-1");
            messageDigest.update(string.getBytes("UTF-8"));
            String string2 = StringUtils.toHexString(messageDigest.digest());
            if (n2 > 0) {
                String string3 = string2.substring(0, Math.min((int)n2, (int)string2.length()));
                return string3;
            }
            return string2;
        }
        catch (Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("SHA-1 for \"");
            stringBuilder.append(string);
            stringBuilder.append("\" failed.");
            throw new RuntimeException(stringBuilder.toString(), throwable);
        }
    }

    public static void addLinks(Spannable spannable, Pattern pattern, ClickableSpan clickableSpan, boolean bl) {
        Matcher matcher = pattern.matcher((CharSequence)spannable);
        while (matcher.find()) {
            int n2 = matcher.start();
            int n3 = matcher.end();
            spannable.setSpan((Object)clickableSpan, n2, n3, 33);
            if (!bl) continue;
            spannable.setSpan((Object)new StyleSpan(1), n2, n3, 256);
        }
    }

    public static String appendQueryParameter(String string, String string2, String string3) {
        if (!TextUtils.isEmpty((CharSequence)string)) {
            if (TextUtils.isEmpty((CharSequence)string2)) {
                return string;
            }
            Uri.Builder builder = Uri.parse((String)string).buildUpon();
            builder.appendQueryParameter(string2, string3);
            string = builder.build().toString();
        }
        return string;
    }

    public static String appendQueryParameters(String string, Map<String, String> treeMap, boolean bl) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return string;
        }
        if (treeMap != null) {
            if (treeMap.isEmpty()) {
                return string;
            }
            if (bl) {
                TreeMap treeMap2 = new TreeMap((Comparator)new Comparator<String>(){

                    public int a(String string, String string2) {
                        return string.compareToIgnoreCase(string2);
                    }

                    public /* synthetic */ int compare(Object object, Object object2) {
                        return this.a((String)object, (String)object2);
                    }
                });
                treeMap2.putAll(treeMap);
                treeMap = treeMap2;
            }
            Uri.Builder builder = Uri.parse((String)string).buildUpon();
            for (Map.Entry entry : treeMap.entrySet()) {
                builder.appendQueryParameter((String)entry.getKey(), (String)entry.getValue());
            }
            string = builder.build().toString();
        }
        return string;
    }

    public static boolean containsAtLeastOneSubstring(String string, List<String> list) {
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            if (!string.contains((CharSequence)((String)iterator.next()))) continue;
            return true;
        }
        return false;
    }

    public static boolean containsIgnoreCase(String string, String string2) {
        return StringUtils.isValidString(string) && StringUtils.isValidString(string2) && string.toLowerCase().contains((CharSequence)string2.toLowerCase());
    }

    public static SpannedString createListItemDetailSpannedString(String string, int n2) {
        return StringUtils.createSpannedString(string, n2, 16);
    }

    public static SpannedString createListItemDetailSubSpannedString(String string, int n2) {
        return StringUtils.createSpannedString(string, n2, 12, 1);
    }

    public static SpannedString createSpannedString(String string, int n2, int n3) {
        return StringUtils.createSpannedString(string, n2, n3, 0);
    }

    public static SpannedString createSpannedString(String string, int n2, int n3, int n4) {
        SpannableString spannableString = new SpannableString((CharSequence)string);
        spannableString.setSpan((Object)new ForegroundColorSpan(n2), 0, spannableString.length(), 33);
        spannableString.setSpan((Object)new AbsoluteSizeSpan(n3, true), 0, spannableString.length(), 33);
        spannableString.setSpan((Object)new StyleSpan(n4), 0, spannableString.length(), 33);
        return new SpannedString((CharSequence)spannableString);
    }

    public static String emptyIfNull(String string) {
        if (string == null) {
            string = "";
        }
        return string;
    }

    public static String encodeUriString(String string) {
        if (StringUtils.isValidString(string)) {
            return Uri.encode((String)string);
        }
        return "";
    }

    public static Boolean endsWith(String string, List<String> list) {
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            if (!string.endsWith((String)iterator.next())) continue;
            return true;
        }
        return false;
    }

    public static String getHost(String string) {
        return Uri.parse((String)string).getHost();
    }

    public static String getHostAndPath(String string) {
        Uri uri = Uri.parse((String)string);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(uri.getHost());
        stringBuilder.append(uri.getPath());
        return stringBuilder.toString();
    }

    public static boolean isAlphaNumeric(String string) {
        if (StringUtils.isValidString(string)) {
            return string.matches("^[a-zA-Z0-9]*$");
        }
        return false;
    }

    public static boolean isNumeric(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return false;
        }
        char c2 = string.charAt(0);
        int n2 = c2 != '-' && c2 != '+' ? 0 : 1;
        int n3 = string.length();
        if (n2 == 1 && n3 == 1) {
            return false;
        }
        while (n2 < n3) {
            if (!Character.isDigit((char)string.charAt(n2))) {
                return false;
            }
            ++n2;
        }
        return true;
    }

    public static boolean isValidString(String string) {
        return true ^ TextUtils.isEmpty((CharSequence)string);
    }

    public static String join(CharSequence charSequence, List<?> list) {
        if (list != null && !list.isEmpty()) {
            StringBuilder stringBuilder = new StringBuilder();
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                stringBuilder.append(iterator.next());
                stringBuilder.append(charSequence);
            }
            stringBuilder.delete(-1 + stringBuilder.length() - charSequence.length(), stringBuilder.length());
            return stringBuilder.toString();
        }
        return "";
    }

    public static int parseInt(String string) {
        return StringUtils.parseInt(string, 0);
    }

    public static int parseInt(String string, int n2) {
        if (StringUtils.isNumeric(string)) {
            n2 = Integer.parseInt((String)string);
        }
        return n2;
    }

    public static long parseLong(String string, long l2) {
        if (StringUtils.isNumeric(string)) {
            l2 = Long.parseLong((String)string);
        }
        return l2;
    }

    public static String prefixToIndex(int n2, String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return string;
        }
        if (n2 > string.length()) {
            n2 = string.length();
        }
        return string.substring(0, n2);
    }

    public static String replace(String string, String string2, String string3) {
        IllegalArgumentException illegalArgumentException;
        if (string3 != null) {
            if (string != null) {
                if (string.length() < 1) {
                    return string;
                }
                if (string2 != null) {
                    if (string2.length() < 1) {
                        return string;
                    }
                    StringBuilder stringBuilder = new StringBuilder(string);
                    int n2 = stringBuilder.indexOf(string2);
                    while (n2 != -1) {
                        stringBuilder.replace(n2, n2 + string2.length(), string3);
                        n2 = stringBuilder.indexOf(string2, n2 + string3.length());
                    }
                    string = stringBuilder.toString();
                }
            }
            return string;
        }
        illegalArgumentException = new IllegalArgumentException("No replacement target specified");
        throw illegalArgumentException;
    }

    public static String replace(String string, Map<String, String> map) {
        if (string != null) {
            if (map == null) {
                return string;
            }
            for (Map.Entry entry : map.entrySet()) {
                string = string.replace((CharSequence)entry.getKey(), (CharSequence)entry.getValue());
            }
        }
        return string;
    }

    public static boolean startsWithAtLeastOnePrefix(String string, List<String> list) {
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            if (!string.startsWith((String)iterator.next())) continue;
            return true;
        }
        return false;
    }

    public static String toDigitsOnlyVersionString(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return "";
        }
        String[] arrstring = string.split("\\.");
        ArrayList arrayList = new ArrayList(arrstring.length);
        for (String string2 : arrstring) {
            String[] arrstring2;
            if (!StringUtils.isValidString(string2) || (arrstring2 = string2.split("[^0-9]+")).length <= 0) continue;
            arrayList.add((Object)arrstring2[0]);
        }
        return TextUtils.join((CharSequence)".", (Iterable)arrayList);
    }

    public static String toFullSHA1Hash(String string) {
        return StringUtils.a(string, -1);
    }

    public static String toHexString(byte[] arrby) {
        IllegalArgumentException illegalArgumentException;
        if (arrby != null) {
            char[] arrc = new char[2 * arrby.length];
            for (int i2 = 0; i2 < arrby.length; ++i2) {
                int n2 = i2 * 2;
                char[] arrc2 = a;
                arrc[n2] = arrc2[(240 & arrby[i2]) >>> 4];
                arrc[n2 + 1] = arrc2[15 & arrby[i2]];
            }
            return new String(arrc);
        }
        illegalArgumentException = new IllegalArgumentException("No data specified");
        throw illegalArgumentException;
    }

    public static String toHumanReadableString(String string) {
        if (!StringUtils.isValidString(string)) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder(string.length());
        for (String string2 : string.split("_")) {
            if (!StringUtils.isValidString(string2)) continue;
            if (string2.equals((Object)"id")) {
                stringBuilder.append(string2.toUpperCase(Locale.ENGLISH));
            } else {
                stringBuilder.append(string2.substring(0, 1).toUpperCase(Locale.ENGLISH));
                stringBuilder.append(string2.substring(1).toLowerCase(Locale.ENGLISH));
            }
            stringBuilder.append(" ");
        }
        return stringBuilder.deleteCharAt(stringBuilder.length() - 1).toString();
    }

    public static String toShortSHA1Hash(String string) {
        return StringUtils.a(string, 16);
    }

}

