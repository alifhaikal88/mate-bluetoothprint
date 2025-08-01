/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.SystemClock
 *  android.text.TextUtils
 *  com.bykv.vk.openvk.component.video.a.a.b.a
 *  com.bykv.vk.openvk.component.video.api.c.c
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.openadsdk.AdSlot
 *  com.bytedance.sdk.openadsdk.b.d.a.a
 *  com.bytedance.sdk.openadsdk.b.d.b.a
 *  com.bytedance.sdk.openadsdk.b.d.b.c
 *  com.bytedance.sdk.openadsdk.b.d.b.i
 *  com.bytedance.sdk.openadsdk.b.d.b.j
 *  com.bytedance.sdk.openadsdk.b.d.b.k
 *  com.bytedance.sdk.openadsdk.b.d.b.l
 *  com.bytedance.sdk.openadsdk.core.o
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.video.d;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.api.e.a;
import com.bytedance.sdk.component.b.a.g;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.b.d.b.c;
import com.bytedance.sdk.openadsdk.b.d.b.i;
import com.bytedance.sdk.openadsdk.b.d.b.j;
import com.bytedance.sdk.openadsdk.b.d.b.k;
import com.bytedance.sdk.openadsdk.b.d.b.l;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.ac;
import org.json.JSONObject;

public class a {
    public static final com.bykv.vk.openvk.component.video.api.e.a a = new com.bykv.vk.openvk.component.video.a.a.b.a();

    public static void a(final com.bykv.vk.openvk.component.video.api.c.c c2, final a.a a2) {
        int n2;
        int n3;
        if ((c2.c() > 0 || c2.j()) && c2.o() != -2 && (n2 = c2.o()) != (n3 = 1)) {
            AdSlot adSlot;
            c2.d(6000);
            c2.e(6000);
            c2.f(6000);
            boolean bl = c2.e("material_meta") != null && c2.e("material_meta") instanceof q;
            if (c2.e("ad_slot") == null || !(c2.e("ad_slot") instanceof AdSlot)) {
                n3 = 0;
            }
            final q q2 = null;
            if (bl && n3 != 0) {
                q2 = (q)c2.e("material_meta");
                adSlot = (AdSlot)c2.e("ad_slot");
                a.b(c2, q2, adSlot);
            } else {
                adSlot = null;
            }
            final long l2 = SystemClock.elapsedRealtime();
            a.a a3 = new a.a(){

                @Override
                public void a(com.bykv.vk.openvk.component.video.api.c.c c22, int n2) {
                    a.a a22 = a2;
                    if (a22 != null) {
                        a22.a(c22, n2);
                    }
                    if (q2 != null && adSlot != null) {
                        long l22 = SystemClock.elapsedRealtime() - l2;
                        a.b(c2, q2, adSlot, l22);
                    }
                }

                @Override
                public void a(com.bykv.vk.openvk.component.video.api.c.c c22, int n2, String string) {
                    a.a a22 = a2;
                    if (a22 != null) {
                        a22.a(c22, n2, string);
                    }
                    if (q2 != null && adSlot != null) {
                        long l22 = SystemClock.elapsedRealtime() - l2;
                        a.b(c2, q2, adSlot, l22, n2, string);
                    }
                }

                @Override
                public void b(com.bykv.vk.openvk.component.video.api.c.c c22, int n2) {
                    q q22;
                    AdSlot adSlot2;
                    a.a a22 = a2;
                    if (a22 != null) {
                        a22.a(c22, n2);
                    }
                    if ((q22 = q2) != null && (adSlot2 = adSlot) != null) {
                        a.c(c2, q22, adSlot2);
                    }
                    Object[] arrobject = new Object[]{"cancel: ", c2.n()};
                    com.bytedance.sdk.component.utils.l.b((String)"VideoPreloadUtils", (Object[])arrobject);
                }
            };
            if (!a.a(c2.m())) {
                if (a2 != null) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("unexpected url: ");
                    stringBuilder.append(c2.m());
                    a2.a(c2, 404, stringBuilder.toString());
                }
                long l3 = SystemClock.elapsedRealtime() - l2;
                a.b(c2, q2, adSlot, l3, -1, "video url is invalid");
                return;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                try {
                    a.a(o.a(), c2, a3);
                    return;
                }
                catch (Exception exception) {
                    com.bytedance.sdk.component.utils.l.d((String)"VideoPreloadUtils", (String)exception.getMessage());
                    return;
                }
            }
            com.bykv.vk.openvk.component.video.a.b.f.a.a().a(c2);
            return;
        }
        if (a2 != null) {
            a2.a(c2, 100);
        }
    }

    private static boolean a(com.bykv.vk.openvk.component.video.api.c.c c2) {
        return Build.VERSION.SDK_INT >= 23 || c2.o() != 0;
        {
        }
    }

    public static boolean a(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return false;
        }
        if (string.regionMatches(true, 0, "ws:", 0, 3)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("http:");
            stringBuilder.append(string.substring(3));
            string = stringBuilder.toString();
        } else if (string.regionMatches(true, 0, "wss:", 0, 4)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("https:");
            stringBuilder.append(string.substring(4));
            string = stringBuilder.toString();
        }
        g g2 = g.c(string);
        boolean bl = false;
        if (g2 != null) {
            bl = true;
        }
        return bl;
    }

    private static void b(com.bykv.vk.openvk.component.video.api.c.c c2, q q2, AdSlot adSlot) {
        if (!a.a(c2)) {
            return;
        }
        long l2 = c2.j() ? c2.i() : (long)c2.c();
        com.bytedance.sdk.openadsdk.b.d.a.a.a((com.bytedance.sdk.openadsdk.b.d.b.a)new com.bytedance.sdk.openadsdk.b.d.b.a(q2, ac.c(adSlot.getDurationSlotType()), com.bytedance.sdk.openadsdk.b.d.a.a.a((q)q2, null, (int)-1, (com.bykv.vk.openvk.component.video.api.c.c)c2), (c)new k(c2.m(), l2)));
    }

    private static void b(com.bykv.vk.openvk.component.video.api.c.c c2, q q2, AdSlot adSlot, long l2) {
        if (!a.a(c2)) {
            return;
        }
        String string = ac.c(adSlot.getDurationSlotType());
        JSONObject jSONObject = com.bytedance.sdk.openadsdk.b.d.a.a.a((q)q2, null, (int)-1, (com.bykv.vk.openvk.component.video.api.c.c)c2);
        l l3 = new l();
        l3.a(c2.m());
        l3.a((long)c2.c());
        l3.b(l2);
        if (c2.s() == 1) {
            l3.c(1L);
        } else {
            l3.c(0L);
        }
        com.bytedance.sdk.openadsdk.b.d.a.a.b((com.bytedance.sdk.openadsdk.b.d.b.a)new com.bytedance.sdk.openadsdk.b.d.b.a(q2, string, jSONObject, (c)l3));
    }

    private static void b(com.bykv.vk.openvk.component.video.api.c.c c2, q q2, AdSlot adSlot, long l2, int n2, String string) {
        if (!a.a(c2)) {
            return;
        }
        String string2 = ac.c(adSlot.getDurationSlotType());
        JSONObject jSONObject = com.bytedance.sdk.openadsdk.b.d.a.a.a((q)q2, null, (int)-1, (com.bykv.vk.openvk.component.video.api.c.c)c2);
        j j2 = new j();
        j2.a(c2.m());
        j2.a((long)c2.c());
        j2.b(l2);
        j2.a(n2);
        if (TextUtils.isEmpty((CharSequence)string)) {
            string = "";
        }
        j2.b(string);
        j2.c("");
        com.bytedance.sdk.openadsdk.b.d.a.a.c((com.bytedance.sdk.openadsdk.b.d.b.a)new com.bytedance.sdk.openadsdk.b.d.b.a(q2, string2, jSONObject, (c)j2));
    }

    private static void c(com.bykv.vk.openvk.component.video.api.c.c c2, q q2, AdSlot adSlot) {
        if (!a.a(c2)) {
            return;
        }
        com.bytedance.sdk.openadsdk.b.d.a.a.d((com.bytedance.sdk.openadsdk.b.d.b.a)new com.bytedance.sdk.openadsdk.b.d.b.a(q2, ac.c(adSlot.getDurationSlotType()), com.bytedance.sdk.openadsdk.b.d.a.a.a((q)q2, null, (int)-1, (com.bykv.vk.openvk.component.video.api.c.c)c2), (c)new i(c2.m(), (long)c2.c())));
    }

}

