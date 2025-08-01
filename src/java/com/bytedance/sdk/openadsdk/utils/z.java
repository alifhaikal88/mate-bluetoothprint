/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.net.Uri$Builder
 *  android.text.TextUtils
 *  android.util.Base64
 *  android.util.Log
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.bytedance.sdk.openadsdk.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.h;

public class z {
    private static String a;

    public static String a(String string) {
        String string2;
        block5 : {
            block4 : {
                try {
                    if (z.a()) break block4;
                    return string;
                }
                catch (Throwable throwable) {}
            }
            string2 = h.b().s();
            if (!TextUtils.isEmpty((CharSequence)string2)) break block5;
            return string;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AnyDoorId=");
        stringBuilder.append(string2);
        Log.d((String)"TestHelperUtils", (String)stringBuilder.toString());
        string = Uri.parse((String)string).buildUpon().appendQueryParameter(z.b(), string2).appendQueryParameter("aid", "5001121").toString();
        return string;
    }

    public static boolean a() {
        if (!l.d()) {
            return false;
        }
        boolean bl = h.b().q();
        boolean bl2 = false;
        if (bl) {
            boolean bl3 = h.b().r();
            bl2 = false;
            if (bl3) {
                bl2 = true;
            }
        }
        return bl2;
    }

    public static String b() {
        if (TextUtils.isEmpty((CharSequence)a)) {
            a = new String(Base64.decode((String)"ZGV2aWNlX2lk", (int)0));
        }
        return a;
    }

    public static boolean c() {
        return false;
    }
}

