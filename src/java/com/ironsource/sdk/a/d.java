/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.ironsource.a.c
 *  com.ironsource.d.a
 *  com.ironsource.sdk.utils.SDKUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 */
package com.ironsource.sdk.a;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.a.c;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.HashMap;
import java.util.Map;

public final class d
implements c {
    private static Map<String, Object> a = new HashMap();

    private d(a a2) {
        Context context = a2.c;
        com.ironsource.sdk.utils.a a3 = com.ironsource.sdk.utils.a.a(context);
        a.put((Object)"deviceos", (Object)SDKUtils.encodeString((String)a3.c));
        a.put((Object)"deviceosversion", (Object)SDKUtils.encodeString((String)a3.d));
        a.put((Object)"deviceapilevel", (Object)a3.e);
        a.put((Object)"deviceoem", (Object)SDKUtils.encodeString((String)a3.a));
        a.put((Object)"devicemodel", (Object)SDKUtils.encodeString((String)a3.b));
        a.put((Object)"bundleid", (Object)SDKUtils.encodeString((String)context.getPackageName()));
        a.put((Object)"applicationkey", (Object)SDKUtils.encodeString((String)a2.b));
        a.put((Object)"sessionid", (Object)SDKUtils.encodeString((String)a2.a));
        a.put((Object)"sdkversion", (Object)SDKUtils.encodeString((String)SDKUtils.getSDKVersion()));
        a.put((Object)"env", (Object)"prod");
        a.put((Object)"origin", (Object)"n");
        if (!TextUtils.isEmpty((CharSequence)a2.d)) {
            a.put((Object)"applicationuserid", (Object)SDKUtils.encodeString((String)a2.d));
        }
        Context context2 = a2.c;
        a.put((Object)"connectiontype", (Object)com.ironsource.d.a.a((Context)context2));
    }

    public /* synthetic */ d(a a2, byte by) {
        this(a2);
    }

    public static void a(String string2) {
        a.put((Object)"connectiontype", (Object)SDKUtils.encodeString((String)string2));
    }

    public final Map<String, Object> a() {
        return a;
    }

    public static final class a {
        public String a;
        public String b;
        public Context c;
        public String d;
    }

}

