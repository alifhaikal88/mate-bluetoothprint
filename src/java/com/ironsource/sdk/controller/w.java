/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.sdk.utils.c
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.security.MessageDigest
 */
package com.ironsource.sdk.controller;

import com.ironsource.sdk.utils.c;
import java.security.MessageDigest;

final class w {
    String a;

    w(String string) {
        this.a = string;
    }

    private String a(String string) {
        try {
            String string2 = c.a((String)string);
            return string2;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return this.b(string);
        }
    }

    private String b(String string) {
        MessageDigest messageDigest = MessageDigest.getInstance((String)"MD5");
        messageDigest.update(string.getBytes());
        byte[] arrby = messageDigest.digest();
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = arrby.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            String string2 = Integer.toHexString((int)(255 & arrby[i2]));
            if (string2.length() < 2) {
                StringBuilder stringBuilder2 = new StringBuilder("0");
                stringBuilder2.append(string2);
                string2 = stringBuilder2.toString();
            }
            stringBuilder.append(string2);
        }
        try {
            String string3 = stringBuilder.toString();
            return string3;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return "";
        }
    }

    final boolean a(String string, String string2, String string3) {
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string);
            stringBuilder.append(string2);
            stringBuilder.append(this.a);
            boolean bl = string3.equalsIgnoreCase(this.a(stringBuilder.toString()));
            return bl;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return false;
        }
    }
}

