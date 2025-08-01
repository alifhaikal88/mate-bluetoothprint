/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.bytedance.sdk.openadsdk.utils.z
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 *  java.util.Set
 */
package com.bytedance.sdk.openadsdk.e;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.e.a;
import com.bytedance.sdk.openadsdk.e.b;
import com.bytedance.sdk.openadsdk.e.c;
import com.bytedance.sdk.openadsdk.utils.z;
import java.util.Map;
import java.util.Set;

public final class d
extends a {
    public static c a;

    public static String a(com.bytedance.sdk.component.f.b.c c2, String string) {
        Map map;
        if (!z.c()) {
            return string;
        }
        c c3 = b.a("net");
        if (c3 == null) {
            return string;
        }
        Map map2 = (Map)c3.a(1, string);
        if (map2 == null) {
            return string;
        }
        String string2 = (String)map2.get((Object)"url");
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            string = string2;
        }
        if ((map = (Map)map2.get((Object)"header")) != null) {
            for (String string3 : map.keySet()) {
                c2.b(string3, (String)map.get((Object)string3));
            }
        }
        return string;
    }

    @Override
    public String a() {
        return "net";
    }
}

