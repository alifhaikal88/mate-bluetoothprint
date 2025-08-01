/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.db.g
 *  com.mbridge.msdk.foundation.db.h
 *  com.mbridge.msdk.foundation.db.q
 *  com.mbridge.msdk.foundation.entity.n
 *  com.mbridge.msdk.foundation.same.net.f.d
 *  com.mbridge.msdk.foundation.same.report.q
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 */
package com.mbridge.msdk.mbnative.controller;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.q;
import com.mbridge.msdk.foundation.entity.n;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.same.net.g.d;
import com.mbridge.msdk.foundation.same.report.d.a;
import com.mbridge.msdk.foundation.same.report.d.b;
import com.mbridge.msdk.foundation.tools.aa;
import java.util.List;

public class c {
    private static final String a = "com.mbridge.msdk.mbnative.controller.c";

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void a(Context context, String string) {
        boolean bl;
        if (context == null) return;
        q q2 = q.a((g)h.a((Context)context));
        if (TextUtils.isEmpty((CharSequence)string) || q2 == null) return;
        if (q2.a() <= 0) return;
        List list = q2.a("2000022");
        List list2 = q2.a("2000021");
        List list3 = q2.a("2000043");
        String string2 = n.a((List)list2);
        String string3 = n.b((List)list);
        String string4 = n.c((List)list3);
        StringBuilder stringBuilder = new StringBuilder();
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            stringBuilder.append(string2);
        }
        if (!TextUtils.isEmpty((CharSequence)string3)) {
            stringBuilder.append(string3);
        }
        if (!TextUtils.isEmpty((CharSequence)string4)) {
            stringBuilder.append(string4);
        }
        if (TextUtils.isEmpty((CharSequence)stringBuilder.toString())) return;
        String string5 = stringBuilder.toString();
        if (context == null) return;
        if (TextUtils.isEmpty((CharSequence)string5) || (bl = TextUtils.isEmpty((CharSequence)string))) return;
        try {
            a a2 = new a(context);
            d d2 = com.mbridge.msdk.foundation.same.report.q.a((String)string5, (Context)context, (String)string);
            a2.post(0, com.mbridge.msdk.foundation.same.net.f.d.a().a, d2, new b(){

                @Override
                public final void onFailed(String string) {
                    aa.d(a, string);
                }

                @Override
                public final void onSuccess(String string) {
                    aa.d(a, string);
                }
            });
            return;
        }
        catch (Exception exception) {
            try {
                exception.printStackTrace();
                aa.d(a, exception.getMessage());
                return;
            }
            catch (Exception exception2) {
                exception2.printStackTrace();
            }
        }
    }

}

