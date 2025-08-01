/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.net.URLEncoder
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Locale
 *  java.util.Map
 *  java.util.concurrent.TimeUnit
 */
package com.bytedance.sdk.openadsdk.core.g.c;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.g.a.a;
import com.bytedance.sdk.openadsdk.core.g.c.b;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class c {
    private final List<String> a;
    private final Map<b, String> b;

    public c(List<String> list) {
        HashMap hashMap;
        this.a = list;
        this.b = hashMap = new HashMap();
        hashMap.put((Object)b.c, (Object)this.b());
    }

    private String b() {
        Locale locale = Locale.US;
        Object[] arrobject = new Object[]{Math.round((double)(1.0E8 * Math.random()))};
        return String.format((Locale)locale, (String)"%08d", (Object[])arrobject);
    }

    private String b(long l2) {
        Locale locale = Locale.getDefault();
        Object[] arrobject = new Object[]{TimeUnit.MILLISECONDS.toHours(l2), TimeUnit.MILLISECONDS.toMinutes(l2) % TimeUnit.HOURS.toMinutes(1L), TimeUnit.MILLISECONDS.toSeconds(l2) % TimeUnit.MINUTES.toSeconds(1L), l2 % 1000L};
        return String.format((Locale)locale, (String)"%02d:%02d:%02d.%03d", (Object[])arrobject);
    }

    public c a(long l2) {
        String string;
        if (l2 >= 0L && !TextUtils.isEmpty((CharSequence)(string = this.b(l2)))) {
            this.b.put((Object)b.b, (Object)string);
        }
        return this;
    }

    public c a(a a2) {
        if (a2 != null) {
            this.b.put((Object)b.a, (Object)a2.a());
        }
        return this;
    }

    public c a(String string) {
        if (!TextUtils.isEmpty((CharSequence)string)) {
            try {
                string = URLEncoder.encode((String)string, (String)"UTF-8");
            }
            catch (Throwable throwable) {}
            this.b.put((Object)b.d, (Object)string);
        }
        return this;
    }

    public List<String> a() {
        ArrayList arrayList = new ArrayList();
        for (String string : this.a) {
            if (TextUtils.isEmpty((CharSequence)string)) continue;
            for (b b2 : b.values()) {
                String string2 = (String)this.b.get((Object)b2);
                if (string2 == null) {
                    string2 = "";
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("\\[");
                stringBuilder.append(b2.name());
                stringBuilder.append("\\]");
                string = string.replaceAll(stringBuilder.toString(), string2);
            }
            arrayList.add((Object)string);
        }
        return arrayList;
    }
}

