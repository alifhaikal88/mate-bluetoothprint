/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.nio.charset.Charset
 *  java.security.MessageDigest
 *  java.security.NoSuchAlgorithmException
 */
package com.bykv.vk.openvk.component.video.api.f;

import android.text.TextUtils;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class b {
    private static final MessageDigest a = b.a();
    private static final char[] b = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    private b() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String a(String string2) {
        MessageDigest messageDigest = a;
        if (messageDigest == null) return "";
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return "";
        }
        byte[] arrby = string2.getBytes(Charset.forName((String)"UTF-8"));
        Class<b> class_ = b.class;
        synchronized (b.class) {
            byte[] arrby2 = messageDigest.digest(arrby);
            // ** MonitorExit[var5_3] (shouldn't be in output)
            return b.a(arrby2);
        }
    }

    public static String a(byte[] arrby) {
        if (arrby != null && arrby.length != 0) {
            char[] arrc = new char[arrby.length << 1];
            int n2 = arrby.length;
            int n3 = 0;
            for (int i2 = 0; i2 < n2; ++i2) {
                byte by = arrby[i2];
                int n4 = n3 + 1;
                char[] arrc2 = b;
                arrc[n3] = arrc2[(by & 240) >> 4];
                n3 = n4 + 1;
                arrc[n4] = arrc2[by & 15];
            }
            return new String(arrc);
        }
        return null;
    }

    private static MessageDigest a() {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance((String)"md5");
            return messageDigest;
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            return null;
        }
    }
}

