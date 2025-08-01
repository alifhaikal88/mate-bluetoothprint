/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.openadsdk.core.g
 *  com.bytedance.sdk.openadsdk.j.b
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.core.nativeexpress;

import com.bytedance.sdk.openadsdk.core.g;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.j.b;

public class i {
    private static int a(String string) {
        string.hashCode();
        int n2 = string.hashCode();
        int n3 = -1;
        switch (n2) {
            default: {
                break;
            }
            case 1844104722: {
                if (!string.equals((Object)"interaction")) break;
                n3 = 4;
                break;
            }
            case -764631662: {
                if (!string.equals((Object)"fullscreen_interstitial_ad")) break;
                n3 = 3;
                break;
            }
            case -1263194568: {
                if (!string.equals((Object)"open_ad")) break;
                n3 = 2;
                break;
            }
            case -1364000502: {
                if (!string.equals((Object)"rewarded_video")) break;
                n3 = 1;
                break;
            }
            case -1695837674: {
                if (!string.equals((Object)"banner_ad")) break;
                n3 = 0;
            }
        }
        switch (n3) {
            default: {
                return 5;
            }
            case 4: {
                return 2;
            }
            case 3: {
                return 8;
            }
            case 2: {
                return 3;
            }
            case 1: {
                return 7;
            }
            case 0: 
        }
        return 1;
    }

    public static void a(int n2, String string, String string2, q q2) {
        Object t2 = com.bytedance.sdk.openadsdk.j.a.b.b().a(i.a(string)).c(string2);
        String string3 = q2 != null ? q2.bc() : "";
        Object t3 = ((com.bytedance.sdk.openadsdk.j.a.b)((com.bytedance.sdk.openadsdk.j.a.b)((com.bytedance.sdk.openadsdk.j.a.b)t2).e(string3)).b(n2)).f(g.a((int)n2));
        b.a().a(t3);
    }
}

