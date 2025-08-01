/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.pm.PackageInfo
 *  android.content.pm.PackageManager
 *  android.content.pm.Signature
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.security.MessageDigest
 *  java.util.ArrayList
 *  java.util.HashMap
 */
package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import com.bytedance.sdk.component.utils.l;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;

public class c {
    private static HashMap<String, ArrayList<String>> a = new HashMap();

    public static String a(Context context) {
        StringBuilder stringBuilder = new StringBuilder();
        ArrayList<String> arrayList = c.a(context, "SHA1");
        if (arrayList != null && arrayList.size() != 0) {
            for (int i2 = 0; i2 < arrayList.size(); ++i2) {
                stringBuilder.append((String)arrayList.get(i2));
                if (i2 >= -1 + arrayList.size()) continue;
                stringBuilder.append(",");
            }
        }
        return stringBuilder.toString();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static String a(Signature signature, String string) {
        byte[] arrby = signature.toByteArray();
        MessageDigest messageDigest = MessageDigest.getInstance((String)string);
        if (messageDigest == null) return "error!";
        byte[] arrby2 = messageDigest.digest(arrby);
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = arrby2.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            stringBuilder.append(Integer.toHexString((int)(256 | 255 & arrby2[i2])).substring(1, 3).toUpperCase());
            stringBuilder.append(":");
        }
        try {
            return stringBuilder.substring(0, stringBuilder.length() - 1).toString();
        }
        catch (Exception exception) {
            l.d(exception.toString());
        }
        return "error!";
    }

    public static ArrayList<String> a(Context context, String string) {
        ArrayList arrayList = null;
        if (context != null) {
            if (string == null) {
                return null;
            }
            String string2 = context.getPackageName();
            if (string2 == null) {
                return null;
            }
            if (a.get((Object)string) != null) {
                return (ArrayList)a.get((Object)string);
            }
            arrayList = new ArrayList();
            Signature[] arrsignature = c.b(context, string2);
            int n2 = arrsignature.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                Signature signature = arrsignature[i2];
                String string3 = "error!";
                try {
                    if ("MD5".equals((Object)string)) {
                        string3 = c.a(signature, "MD5");
                    } else if ("SHA1".equals((Object)string)) {
                        string3 = c.a(signature, "SHA1");
                    } else if ("SHA256".equals((Object)string)) {
                        string3 = c.a(signature, "SHA256");
                    }
                    arrayList.add((Object)string3);
                }
                catch (Exception exception) {
                    l.d(exception.toString());
                    break;
                }
                continue;
            }
            a.put((Object)string, (Object)arrayList);
        }
        return arrayList;
    }

    private static Signature[] b(Context context, String string) {
        try {
            Signature[] arrsignature = context.getPackageManager().getPackageInfo((String)string, (int)64).signatures;
            return arrsignature;
        }
        catch (Exception exception) {
            l.d(exception.toString());
            return null;
        }
    }
}

