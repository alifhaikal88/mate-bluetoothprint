/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Map
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.bytedance.sdk.openadsdk.n.a;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.n.a.b;
import com.bytedance.sdk.openadsdk.n.a.g;
import com.bytedance.sdk.openadsdk.utils.ac;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class e {
    private static final Map<Integer, b> a = new ConcurrentHashMap();

    private static b a(View view, q q2, boolean bl, int n2) {
        if (view != null && q2 != null && q2.Y() != null) {
            Map<Integer, b> map = a;
            Integer n3 = e.b(q2);
            if (map.containsKey((Object)n3)) {
                b b2 = (b)map.get((Object)n3);
                if (b2 != null) {
                    b2.a(view);
                }
                return b2;
            }
            b b3 = b.a(bl, n3, view, q2, n2);
            map.put((Object)n3, (Object)b3);
            return b3;
        }
        return null;
    }

    public static b a(Integer n2) {
        return (b)a.get((Object)n2);
    }

    public static void a(View view, q q2, int n2) {
        if (view != null && q2 != null) {
            if (q2.aB()) {
                return;
            }
            boolean bl = e.c(q2);
            if (t.b(q2)) {
                n2 = -1;
            }
            e.a(e.a(view, q2, bl, n2));
        }
    }

    public static void a(q q2) {
        if (q2 != null) {
            if (q2.Y() == null) {
                return;
            }
            Map<Integer, b> map = a;
            Integer n2 = e.b(q2);
            b b2 = (b)map.get((Object)n2);
            if (b2 != null) {
                b2.j();
            }
            e.b(n2);
            if (map.size() <= 0) {
                g.a();
            }
        }
    }

    public static void a(q q2, int n2) {
        if (q2 != null) {
            if (q2.Y() == null) {
                return;
            }
            Integer n3 = e.b(q2);
            e.a((b)a.get((Object)n3), n2);
        }
    }

    private static void a(b b2) {
        if (b2 == null) {
            return;
        }
        b2.a();
    }

    public static void a(b b2, int n2) {
        if (b2 == null) {
            return;
        }
        b2.a(n2);
    }

    public static Integer b(q q2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(q2.bc());
        stringBuilder.append(q2.Y());
        return stringBuilder.toString().hashCode();
    }

    public static void b(Integer n2) {
        a.remove((Object)n2);
    }

    private static boolean c(q q2) {
        if (q2 == null) {
            return false;
        }
        String string = ac.a(q2);
        boolean bl = "open_ad".equals((Object)string) || "fullscreen_interstitial_ad".equals((Object)string) || "rewarded_video".equals((Object)string);
        boolean bl2 = bl && !t.b(q2);
        boolean bl3 = bl2 && q2.o() != 5;
        boolean bl4 = false;
        if (bl3) {
            boolean bl5 = q.c(q2);
            bl4 = false;
            if (bl5) {
                com.bykv.vk.openvk.component.video.api.c.b b2 = q2.K();
                bl4 = false;
                if (b2 != null) {
                    bl4 = true;
                }
            }
        }
        return bl4;
    }
}

