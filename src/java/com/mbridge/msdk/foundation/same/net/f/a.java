/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.mbridge.msdk.foundation.same.net.f;

import com.mbridge.msdk.foundation.same.net.e.c;

public final class a {
    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String a(com.mbridge.msdk.foundation.same.net.a.a a2) {
        int n2;
        int n3;
        if (a2 == null) {
            return "Network error,Load failed";
        }
        try {
            n3 = a2.a;
            c c2 = a2.b;
            n2 = 0;
            if (c2 != null) {
                n2 = a2.b.a;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return "Network error,Load failed";
        }
        if (n3 == -2) return "Network is canceled";
        switch (n3) {
            case 13: {
                if (a2.b == null) return "Unknown socket exception";
                byte[] arrby = a2.b.b;
                if (arrby == null) return "Socket exception message is NULL";
                return new String(arrby);
            }
            case 7: {
                if (n2 == 0) return "The server returns an exception ";
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("The server returns an exception state code ");
                stringBuilder.append(n2);
                return stringBuilder.toString();
            }
            case 6: {
                if (n2 == 0) return "Network error,please check ";
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Network error,please check state code ");
                stringBuilder.append(n2);
                return stringBuilder.toString();
            }
            case 1: {
                return "Network error,Load failed";
            }
            default: {
                return "Network error,unknown";
            }
            case 15: {
                return "Network error,I/O exception contents null";
            }
            case 14: {
                return "Network error,I/O exception response null";
            }
            case 12: {
                return "Network error,ConnectException";
            }
            case 11: {
                return "Network error\uff0csslp exception";
            }
            case 10: {
                return "Network error,socket timeout exception";
            }
            case 9: {
                return "Network error,UnknownHostException";
            }
            case 8: {
                return "Cast exception, return data can not be casted correctly";
            }
            case 5: {
                return "Network error\uff0chttps is not work,please check your phone time";
            }
            case 4: {
                return "Network unknown error";
            }
            case 3: {
                return "Network error,timeout exception";
            }
            case 2: 
        }
        return "Network error,I/O exception";
    }
}

