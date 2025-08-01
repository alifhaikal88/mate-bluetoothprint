/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  android.util.Base64
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.utils.e
 *  com.ironsource.mediationsdk.utils.g
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.security.Key
 *  java.security.spec.AlgorithmParameterSpec
 *  java.util.Arrays
 *  javax.crypto.Cipher
 *  javax.crypto.spec.IvParameterSpec
 *  javax.crypto.spec.SecretKeySpec
 */
package com.ironsource.mediationsdk.utils;

import android.text.TextUtils;
import android.util.Base64;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.e;
import com.ironsource.mediationsdk.utils.g;
import java.security.Key;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class IronSourceAES {
    private static SecretKeySpec a(String string) {
        int n2 = 32;
        byte[] arrby = new byte[n2];
        Arrays.fill((byte[])arrby, (byte)0);
        byte[] arrby2 = string.getBytes("UTF-8");
        if (arrby2.length < n2) {
            n2 = arrby2.length;
        }
        System.arraycopy((Object)arrby2, (int)0, (Object)arrby, (int)0, (int)n2);
        return new SecretKeySpec(arrby, "AES");
    }

    public static String compressAndEncrypt(String string) {
        Class<IronSourceAES> class_ = IronSourceAES.class;
        synchronized (IronSourceAES.class) {
            String string2 = IronSourceAES.compressAndEncrypt(e.a().b(), string);
            // ** MonitorExit[var3_1] (shouldn't be in output)
            return string2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String compressAndEncrypt(String string, String string2) {
        Class<IronSourceAES> class_ = IronSourceAES.class;
        synchronized (IronSourceAES.class) {
            if (TextUtils.isEmpty((CharSequence)string2)) {
                // ** MonitorExit[var6_2] (shouldn't be in output)
                return "";
            }
            try {
                byte[] arrby = g.a((String)string2, (int)-1);
                if (arrby == null) return "";
                return IronSourceAES.encodeFromBytes(string, arrby);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            return "";
        }
    }

    public static String decode(String string, String string2) {
        Class<IronSourceAES> class_ = IronSourceAES.class;
        synchronized (IronSourceAES.class) {
            block4 : {
                byte[] arrby = IronSourceAES.decodeToBytes(string, string2);
                if (arrby == null) break block4;
                String string3 = new String(arrby);
                // ** MonitorExit[var5_2] (shouldn't be in output)
                return string3;
            }
            // ** MonitorExit[var5_2] (shouldn't be in output)
            return "";
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static byte[] decodeToBytes(String string, String string2) {
        Class<IronSourceAES> class_ = IronSourceAES.class;
        synchronized (IronSourceAES.class) {
            boolean bl = TextUtils.isEmpty((CharSequence)string);
            if (bl) {
                // ** MonitorExit[class_] (shouldn't be in output)
                return null;
            }
            bl = TextUtils.isEmpty((CharSequence)string2);
            if (bl) {
                // ** MonitorExit[class_] (shouldn't be in output)
                return null;
            }
            try {
                SecretKeySpec secretKeySpec = IronSourceAES.a(string);
                byte[] arrby = new byte[16];
                Arrays.fill((byte[])arrby, (byte)0);
                IvParameterSpec ivParameterSpec = new IvParameterSpec(arrby);
                byte[] arrby2 = Base64.decode((String)string2, (int)0);
                Cipher cipher = Cipher.getInstance((String)"AES/CBC/PKCS7Padding");
                cipher.init(2, (Key)secretKeySpec, (AlgorithmParameterSpec)ivParameterSpec);
                return cipher.doFinal(arrby2);
            }
            catch (Exception exception) {
                IronLog ironLog = IronLog.INTERNAL;
                StringBuilder stringBuilder = new StringBuilder("exception on decryption error: ");
                stringBuilder.append(exception.getMessage());
                ironLog.error(stringBuilder.toString());
                exception.printStackTrace();
                // ** MonitorExit[class_] (shouldn't be in output)
                return null;
            }
        }
    }

    public static String decryptAndDecompress(String string) {
        Class<IronSourceAES> class_ = IronSourceAES.class;
        synchronized (IronSourceAES.class) {
            String string2 = IronSourceAES.decryptAndDecompress(e.a().b(), string);
            // ** MonitorExit[var3_1] (shouldn't be in output)
            return string2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String decryptAndDecompress(String string, String string2) {
        Class<IronSourceAES> class_ = IronSourceAES.class;
        synchronized (IronSourceAES.class) {
            if (TextUtils.isEmpty((CharSequence)string2)) {
                // ** MonitorExit[var6_2] (shouldn't be in output)
                return "";
            }
            try {
                byte[] arrby = IronSourceAES.decodeToBytes(string, string2);
                if (arrby == null) return "";
                return g.a((byte[])arrby);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            return "";
        }
    }

    public static String encode(String string, String string2) {
        Class<IronSourceAES> class_ = IronSourceAES.class;
        synchronized (IronSourceAES.class) {
            if (TextUtils.isEmpty((CharSequence)string)) {
                // ** MonitorExit[var5_2] (shouldn't be in output)
                return "";
            }
            if (TextUtils.isEmpty((CharSequence)string2)) {
                // ** MonitorExit[var5_2] (shouldn't be in output)
                return "";
            }
            String string3 = IronSourceAES.encodeFromBytes(string, string2.getBytes("UTF8"));
            // ** MonitorExit[var5_2] (shouldn't be in output)
            return string3;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String encodeFromBytes(String string, byte[] arrby) {
        Class<IronSourceAES> class_ = IronSourceAES.class;
        synchronized (IronSourceAES.class) {
            if (TextUtils.isEmpty((CharSequence)string)) {
                // ** MonitorExit[class_] (shouldn't be in output)
                return "";
            }
            if (arrby == null) {
                // ** MonitorExit[class_] (shouldn't be in output)
                return "";
            }
            try {
                SecretKeySpec secretKeySpec = IronSourceAES.a(string);
                byte[] arrby2 = new byte[16];
                Arrays.fill((byte[])arrby2, (byte)0);
                IvParameterSpec ivParameterSpec = new IvParameterSpec(arrby2);
                Cipher cipher = Cipher.getInstance((String)"AES/CBC/PKCS7Padding");
                cipher.init(1, (Key)secretKeySpec, (AlgorithmParameterSpec)ivParameterSpec);
                return Base64.encodeToString((byte[])cipher.doFinal(arrby), (int)0).replaceAll(System.getProperty((String)"line.separator"), "");
            }
            catch (Exception exception) {
                exception.printStackTrace();
                // ** MonitorExit[class_] (shouldn't be in output)
                return "";
            }
        }
    }

    public static String encrypt(String string) {
        Class<IronSourceAES> class_ = IronSourceAES.class;
        synchronized (IronSourceAES.class) {
            String string2 = IronSourceAES.encode(e.a().b(), string);
            // ** MonitorExit[var3_1] (shouldn't be in output)
            return string2;
        }
    }
}

