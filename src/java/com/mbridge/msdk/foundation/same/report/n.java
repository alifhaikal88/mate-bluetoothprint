/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Handler
 *  android.os.Looper
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.f.a;
import com.mbridge.msdk.foundation.same.report.k;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.tools.ac;
import com.mbridge.msdk.foundation.tools.w;

public final class n {
    private static Handler a = new Handler(Looper.getMainLooper());

    public static void a(CampaignEx campaignEx, String string2, String string3, String string4) {
        if (campaignEx != null) {
            if (!campaignEx.isMraid()) {
                return;
            }
            boolean bl = true ^ TextUtils.isEmpty((CharSequence)campaignEx.getMraid());
            int n2 = bl ? 1 : 3;
            com.mbridge.msdk.foundation.entity.n n3 = new com.mbridge.msdk.foundation.entity.n("2000043", n2, "0", "", campaignEx.getId(), string3, string2, String.valueOf((int)campaignEx.getKeyIaRst()));
            n3.q(campaignEx.getId());
            n3.m(campaignEx.getRequestId());
            n3.n(campaignEx.getCurrentLRid());
            n3.o(campaignEx.getRequestIdNotice());
            n3.c(campaignEx.getAdSpaceT());
            n3.h(string4);
            n3.d(w.r(b.d().g()));
            int n4 = campaignEx.isMraid() ? com.mbridge.msdk.foundation.entity.n.a : com.mbridge.msdk.foundation.entity.n.b;
            n3.b(n4);
            n.a(n3, string3, campaignEx);
        }
    }

    public static void a(com.mbridge.msdk.foundation.entity.n n2, Context context, String string2) {
        if (n2 != null) {
            n2.r("2000060");
            n2.p(string2);
            n2.d(w.r(context));
            String string3 = com.mbridge.msdk.foundation.entity.n.b(n2);
            if (k.a().c()) {
                k.a().a(string3);
                return;
            }
            n.a(string3, context, string2);
        }
    }

    public static void a(com.mbridge.msdk.foundation.entity.n n2, String string2, CampaignEx campaignEx) {
        if (n2 != null) {
            int n3;
            n2.b(w.a());
            if (campaignEx != null && ((n3 = campaignEx.getAdType()) == 94 || n3 == 287) && ac.a().a("r_l_b_m_t_r_i", true)) {
                m.a().a(n2, campaignEx);
                return;
            }
            String string3 = com.mbridge.msdk.foundation.entity.n.d(n2);
            if (k.a().c()) {
                k.a().a(string3);
                return;
            }
            n.a(string3, b.d().g(), string2);
        }
    }

    private static void a(Runnable runnable) {
        Handler handler = a;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    public static void a(String string2, Context context, String string3) {
        if (context != null && !TextUtils.isEmpty((CharSequence)string2) && !TextUtils.isEmpty((CharSequence)string3)) {
            n.a(new a(string2, string3));
        }
    }

    public static void b(com.mbridge.msdk.foundation.entity.n n2, Context context, String string2) {
        String string3 = com.mbridge.msdk.foundation.entity.n.g(n2);
        if (k.a().c()) {
            k.a().a(string3);
            return;
        }
        n.a(string3, context, string2);
    }

    public static void b(com.mbridge.msdk.foundation.entity.n n2, String string2, CampaignEx campaignEx) {
        if (n2 != null) {
            n2.r("2000059");
            n2.p(string2);
            n2.d(w.r(b.d().g()));
            n2.b(w.a());
            String string3 = com.mbridge.msdk.foundation.entity.n.c(n2);
            if (k.a().c()) {
                k.a().a(string3);
                return;
            }
            n.a(string3, b.d().g(), string2);
        }
    }

    public static void c(com.mbridge.msdk.foundation.entity.n n2, Context context, String string2) {
        String string3 = com.mbridge.msdk.foundation.entity.n.h(n2);
        if (k.a().c()) {
            k.a().a(string3);
            return;
        }
        n.a(string3, context, string2);
    }

    public static void d(com.mbridge.msdk.foundation.entity.n n2, Context context, String string2) {
        if (n2 != null) {
            n2.r("2000063");
            n2.p(string2);
            n2.d(w.r(context));
            String string3 = com.mbridge.msdk.foundation.entity.n.a(n2);
            if (k.a().c()) {
                k.a().a(string3);
                return;
            }
            n.a(string3, context, string2);
        }
    }
}

