/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  android.util.Base64
 *  com.bytedance.sdk.component.utils.l
 *  java.lang.CharSequence
 *  java.lang.Deprecated
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.security.Key
 *  java.security.spec.AlgorithmParameterSpec
 *  javax.crypto.Cipher
 *  javax.crypto.spec.IvParameterSpec
 *  javax.crypto.spec.SecretKeySpec
 */
package com.bytedance.sdk.component.c;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.sdk.component.utils.l;
import java.security.Key;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class a {
    private static String a;

    public static String a(String string2) {
        int[] arrn = new int[string2.length()];
        arrn[4] = 6;
        arrn[5] = 1;
        arrn[6] = 1;
        return new String(a.a(string2.getBytes(), arrn));
    }

    @Deprecated
    public static String a(String string2, String string3) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(string3.getBytes(), "AES");
            if (TextUtils.isEmpty((CharSequence)a)) {
                a = a.a("AES/CBC/PKCS5Padding");
            }
            Cipher cipher = Cipher.getInstance((String)a);
            cipher.init(1, (Key)secretKeySpec);
            String string4 = Base64.encodeToString((byte[])cipher.doFinal(string2.getBytes("utf-8")), (int)0);
            return string4;
        }
        catch (Throwable throwable) {
            l.b((String)throwable.getMessage());
            return null;
        }
    }

    public static String a(String string2, String string3, String string4) {
        SecretKeySpec secretKeySpec = new SecretKeySpec(string4.getBytes(), "AES");
        try {
            Cipher cipher = Cipher.getInstance((String)"AES/CBC/PKCS5Padding");
            cipher.init(1, (Key)secretKeySpec, (AlgorithmParameterSpec)new IvParameterSpec(string3.getBytes()));
            String string5 = Base64.encodeToString((byte[])cipher.doFinal(string2.getBytes("utf-8")), (int)0);
            return string5;
        }
        catch (Throwable throwable) {
            l.d((String)throwable.getMessage());
            return null;
        }
    }

    public static byte[] a(byte[] arrby, int[] arrn) {
        if (arrby != null && arrby.length != 0 && arrn != null) {
            if (arrn.length == 0) {
                return arrby;
            }
            byte[] arrby2 = new byte[arrby.length];
            for (int i2 = 0; i2 < arrby.length; ++i2) {
                arrby2[i2] = (byte)(arrby[i2] ^ arrn[i2 % arrn.length]);
            }
            return arrby2;
        }
        return arrby;
    }

    @Deprecated
    public static String b(String string2, String string3) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return null;
        }
        try {
            byte[] arrby = Base64.decode((String)string2, (int)0);
            SecretKeySpec secretKeySpec = new SecretKeySpec(string3.getBytes(), "AES");
            if (TextUtils.isEmpty((CharSequence)a)) {
                a = a.a("AES/CBC/PKCS5Padding");
            }
            Cipher cipher = Cipher.getInstance((String)a);
            cipher.init(2, (Key)secretKeySpec);
            String string4 = new String(cipher.doFinal(arrby));
            return string4;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public static String b(String string2, String string3, String string4) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return null;
        }
        try {
            byte[] arrby = Base64.decode((String)string2, (int)0);
            SecretKeySpec secretKeySpec = new SecretKeySpec(string4.getBytes(), "AES");
            Cipher cipher = Cipher.getInstance((String)"AES/CBC/PKCS5Padding");
            cipher.init(2, (Key)secretKeySpec, (AlgorithmParameterSpec)new IvParameterSpec(string3.getBytes()));
            String string5 = new String(cipher.doFinal(arrby));
            return string5;
        }
        catch (Throwable throwable) {
            l.d((String)throwable.getMessage());
            return null;
        }
    }
}

