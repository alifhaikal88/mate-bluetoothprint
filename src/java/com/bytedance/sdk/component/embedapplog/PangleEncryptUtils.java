/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.lang.UnsatisfiedLinkError
 */
package com.bytedance.sdk.component.embedapplog;

import android.util.Log;

public class PangleEncryptUtils {
    static {
        try {
            System.loadLibrary((String)"tobEmbedPagEncrypt");
        }
        catch (UnsatisfiedLinkError unsatisfiedLinkError) {
            Log.e((String)"pangle-encrypt", (String)unsatisfiedLinkError.getMessage());
        }
    }

    public static byte[] decrypt(byte[] arrby, int n2) {
        try {
            byte[] arrby2 = PangleEncryptUtils.ttDecrypt(arrby, n2);
            return arrby2;
        }
        catch (Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("decrypt exception ");
            stringBuilder.append(throwable.getMessage());
            Log.e((String)"pangle-encrypt", (String)stringBuilder.toString());
            return null;
        }
    }

    public static byte[] encrypt(byte[] arrby, int n2) {
        try {
            byte[] arrby2 = PangleEncryptUtils.ttEncrypt(arrby, n2);
            return arrby2;
        }
        catch (Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("encrypt exception ");
            stringBuilder.append(throwable.getMessage());
            Log.e((String)"pangle-encrypt", (String)stringBuilder.toString());
            return null;
        }
    }

    private static native byte[] ttDecrypt(byte[] var0, int var1);

    private static native byte[] ttEncrypt(byte[] var0, int var1);
}

