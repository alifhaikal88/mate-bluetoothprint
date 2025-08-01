/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.system.NoProGuard
 *  java.io.UnsupportedEncodingException
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.math.BigInteger
 *  java.security.MessageDigest
 *  java.security.NoSuchAlgorithmException
 *  java.util.Locale
 */
package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.system.NoProGuard;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;

public class SameMD5
implements NoProGuard {
    public static final String TAG = "MD5";

    public static String ByteArrayToHexString(byte[] arrby) {
        if (arrby == null) {
            return "";
        }
        if (arrby.length == 0) {
            return "";
        }
        int n2 = 2 * arrby.length;
        byte[] arrby2 = new byte[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            arrby2[i2] = 48;
        }
        byte[] arrby3 = new byte[1 + arrby.length];
        arrby3[0] = 0;
        System.arraycopy((Object)arrby, (int)0, (Object)arrby3, (int)1, (int)arrby.length);
        byte[] arrby4 = new BigInteger(arrby3).toString(16).getBytes();
        System.arraycopy((Object)arrby4, (int)0, (Object)arrby2, (int)(n2 - arrby4.length), (int)arrby4.length);
        return new String(arrby2);
    }

    private static String HexEncode(byte[] arrby) {
        StringBuilder stringBuilder = new StringBuilder(2 * arrby.length);
        for (byte by : arrby) {
            stringBuilder.append(Integer.toHexString((int)((by & 240) >>> 4)));
            stringBuilder.append(Integer.toHexString((int)(by & 15)));
        }
        return stringBuilder.toString().toLowerCase(Locale.US);
    }

    private static String UpHexEncode(byte[] arrby) {
        StringBuilder stringBuilder = new StringBuilder(2 * arrby.length);
        for (byte by : arrby) {
            stringBuilder.append(Integer.toHexString((int)((by & 240) >>> 4)));
            stringBuilder.append(Integer.toHexString((int)(by & 15)));
        }
        return stringBuilder.toString().toUpperCase(Locale.US);
    }

    public static String getMD5(String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return string2;
        }
        try {
            aa.a((String)TAG, (String)string2);
            MessageDigest messageDigest = MessageDigest.getInstance((String)TAG);
            messageDigest.reset();
            messageDigest.update(string2.getBytes());
            String string3 = SameMD5.HexEncode(messageDigest.digest());
            return string3;
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            noSuchAlgorithmException.printStackTrace();
            return "";
        }
    }

    public static String getQftJSMD5(String string2) {
        byte[] arrby = SameMD5.getQftJSMD5Bytes(string2);
        char[] arrc = new char[16];
        arrc[0] = 48;
        arrc[1] = 49;
        arrc[2] = 50;
        arrc[3] = 51;
        arrc[4] = 52;
        arrc[5] = 53;
        arrc[6] = 54;
        arrc[7] = 55;
        arrc[8] = 56;
        arrc[9] = 57;
        arrc[10] = 97;
        arrc[11] = 98;
        arrc[12] = 99;
        arrc[13] = 100;
        arrc[14] = 101;
        arrc[15] = 102;
        MessageDigest messageDigest = MessageDigest.getInstance((String)TAG);
        messageDigest.update(arrby);
        byte[] arrby2 = messageDigest.digest();
        int n2 = arrby2.length;
        char[] arrc2 = new char[n2 * 2];
        int n3 = 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            byte by = arrby2[i2];
            int n4 = n3 + 1;
            arrc2[n3] = arrc[15 & by >>> 4];
            n3 = n4 + 1;
            arrc2[n4] = arrc[by & 15];
        }
        try {
            String string3 = new String(arrc2);
            return string3;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return "";
        }
    }

    public static byte[] getQftJSMD5Bytes(String string2) throws UnsupportedEncodingException {
        int n2 = string2.length();
        byte[] arrby = string2.getBytes("UTF-16LE");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("b = ");
        stringBuilder.append(SameMD5.ByteArrayToHexString(arrby));
        aa.b((String)"----", (String)stringBuilder.toString());
        byte[] arrby2 = new byte[n2];
        int n3 = 0;
        for (int i2 = 0; i2 < arrby.length; i2 += 2) {
            if (arrby[i2] == -1 || arrby[i2] == -2) continue;
            arrby2[n3] = arrby[i2];
            if (++n3 == n2) break;
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("source = ");
        stringBuilder2.append(SameMD5.ByteArrayToHexString(arrby2));
        aa.b((String)"----", (String)stringBuilder2.toString());
        return arrby2;
    }

    public static String getUPMD5(String string2) {
        try {
            aa.a((String)TAG, (String)string2);
            MessageDigest messageDigest = MessageDigest.getInstance((String)TAG);
            messageDigest.reset();
            messageDigest.update(string2.getBytes());
            String string3 = SameMD5.UpHexEncode(messageDigest.digest());
            return string3;
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            noSuchAlgorithmException.printStackTrace();
            return "";
        }
    }
}

