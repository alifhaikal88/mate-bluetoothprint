/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package com.mbridge.msdk.foundation.same.net.f;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.net.g.d;
import com.mbridge.msdk.foundation.tools.ak;
import java.util.List;

public class b {
    private static final String a = "b";

    public static String a(List<com.mbridge.msdk.foundation.same.net.c.b> list) {
        String string2;
        com.mbridge.msdk.foundation.same.net.c.b b2 = b.b(list, "Content-Type");
        if (b2 != null && !TextUtils.isEmpty((CharSequence)(string2 = b2.b()))) {
            String[] arrstring = string2.split(";");
            for (int i2 = 1; i2 < arrstring.length; ++i2) {
                String[] arrstring2 = arrstring[i2].trim().split("=");
                if (arrstring2.length != 2 || !arrstring2[0].equals((Object)"charset")) continue;
                return arrstring2[1];
            }
        }
        return "UTF-8";
    }

    public static String a(List<com.mbridge.msdk.foundation.same.net.c.b> list, String string2) {
        com.mbridge.msdk.foundation.same.net.c.b b2 = b.b(list, string2);
        if (b2 != null) {
            return b2.b();
        }
        return "";
    }

    public static void a(d d2, String string2, String string3) {
        if (d2 != null) {
            try {
                if (!ak.a(string2)) {
                    if (ak.a(string3)) {
                        return;
                    }
                    d2.a(string2, string3);
                    return;
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    private static com.mbridge.msdk.foundation.same.net.c.b b(List<com.mbridge.msdk.foundation.same.net.c.b> list, String string2) {
        if (list != null) {
            for (int i2 = 0; i2 < list.size(); ++i2) {
                com.mbridge.msdk.foundation.same.net.c.b b2 = (com.mbridge.msdk.foundation.same.net.c.b)list.get(i2);
                if (b2 == null || !string2.equals((Object)b2.a())) continue;
                return b2;
            }
        }
        return null;
    }

    public static boolean b(List<com.mbridge.msdk.foundation.same.net.c.b> list) {
        return TextUtils.equals((CharSequence)b.a(list, "Content-Encoding"), (CharSequence)"gzip");
    }
}

