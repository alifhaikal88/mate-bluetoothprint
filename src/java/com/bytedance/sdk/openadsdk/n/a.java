/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.net.URLEncoder
 *  java.security.SecureRandom
 *  java.util.ArrayList
 *  java.util.List
 */
package com.bytedance.sdk.openadsdk.n;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.j;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.ac;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;

public class a {
    private static int a(int n2) {
        int n3 = 2;
        if (n2 != n3 && n2 != (n3 = 3) && n2 != (n3 = 4) && n2 != (n3 = 5) && n2 != 15) {
            return -1;
        }
        return n3;
    }

    private static String a(String string) {
        if (!TextUtils.isEmpty((CharSequence)string)) {
            try {
                string = string.replace((CharSequence)"[ss_random]", (CharSequence)String.valueOf((long)new SecureRandom().nextLong()));
                String string2 = string.replace((CharSequence)"[ss_timestamp]", (CharSequence)String.valueOf((long)System.currentTimeMillis()));
                return string2;
            }
            catch (Exception exception) {
                l.e("TrackAdUrlUtils", exception.getMessage());
            }
        }
        return string;
    }

    public static List<String> a(List<String> list, boolean bl) {
        String string = j.a(o.a());
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (String string2 : list) {
            if (string2.contains((CharSequence)"{TS}") || string2.contains((CharSequence)"__TS__")) {
                long l2 = System.currentTimeMillis();
                string2 = string2.replace((CharSequence)"{TS}", (CharSequence)String.valueOf((long)l2)).replace((CharSequence)"__TS__", (CharSequence)String.valueOf((long)l2));
            }
            if ((string2.contains((CharSequence)"{UID}") || string2.contains((CharSequence)"__UID__")) && !TextUtils.isEmpty((CharSequence)string)) {
                string2 = string2.replace((CharSequence)"{UID}", (CharSequence)string).replace((CharSequence)"__UID__", (CharSequence)string);
            }
            if (bl) {
                string2 = a.a(string2);
            }
            arrayList.add((Object)string2);
        }
        return arrayList;
    }

    public static List<String> a(List<String> list, boolean bl, q q2) {
        String string = j.a(o.a());
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (String string2 : list) {
            if (string2.contains((CharSequence)"{TS}") || string2.contains((CharSequence)"__TS__")) {
                long l2 = System.currentTimeMillis();
                string2 = string2.replace((CharSequence)"{TS}", (CharSequence)String.valueOf((long)l2)).replace((CharSequence)"__TS__", (CharSequence)String.valueOf((long)l2));
            }
            if ((string2.contains((CharSequence)"{UID}") || string2.contains((CharSequence)"__UID__")) && !TextUtils.isEmpty((CharSequence)string)) {
                string2 = string2.replace((CharSequence)"{UID}", (CharSequence)string).replace((CharSequence)"__UID__", (CharSequence)string);
            }
            if (string2.contains((CharSequence)"__CID__") && q2 != null && !TextUtils.isEmpty((CharSequence)q2.Y())) {
                string2 = string2.replace((CharSequence)"__CID__", (CharSequence)q2.Y());
            }
            if (string2.contains((CharSequence)"__CTYPE__") && q2 != null) {
                string2 = string2.replace((CharSequence)"__CTYPE__", (CharSequence)String.valueOf((int)a.a(q2.ad())));
            }
            if (string2.contains((CharSequence)"__GAID__")) {
                string2 = string2.replace((CharSequence)"__GAID__", (CharSequence)com.com.bytedance.overseas.sdk.b.a.a().b());
            }
            if (string2.contains((CharSequence)"__OS__")) {
                string2 = string2.replace((CharSequence)"__OS__", (CharSequence)"0");
            }
            if (string2.contains((CharSequence)"__UA1__")) {
                string2 = string2.replace((CharSequence)"__UA1__", (CharSequence)URLEncoder.encode((String)ac.c()));
            }
            if (bl) {
                string2 = a.a(string2);
            }
            arrayList.add((Object)string2);
        }
        return arrayList;
    }
}

