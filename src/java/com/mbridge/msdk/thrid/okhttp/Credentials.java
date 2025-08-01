/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.thrid.okhttp.internal.Util
 *  com.mbridge.msdk.thrid.okio.ByteString
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.nio.charset.Charset
 */
package com.mbridge.msdk.thrid.okhttp;

import com.mbridge.msdk.thrid.okhttp.internal.Util;
import com.mbridge.msdk.thrid.okio.ByteString;
import java.nio.charset.Charset;

public final class Credentials {
    private Credentials() {
    }

    public static String basic(String string, String string2) {
        return Credentials.basic(string, string2, Util.ISO_8859_1);
    }

    public static String basic(String string, String string2, Charset charset) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append(":");
        stringBuilder.append(string2);
        String string3 = ByteString.encodeString((String)stringBuilder.toString(), (Charset)charset).base64();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Basic ");
        stringBuilder2.append(string3);
        return stringBuilder2.toString();
    }
}

