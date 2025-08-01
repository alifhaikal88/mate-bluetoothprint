/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import com.bytedance.sdk.component.adexpress.d;
import com.bytedance.sdk.component.adexpress.dynamic.b.g;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.interact.a;
import com.bytedance.sdk.component.adexpress.dynamic.interact.b;
import com.bytedance.sdk.component.adexpress.dynamic.interact.c;
import com.bytedance.sdk.component.adexpress.dynamic.interact.e;
import com.bytedance.sdk.component.adexpress.dynamic.interact.f;
import com.bytedance.sdk.component.adexpress.dynamic.interact.i;
import com.bytedance.sdk.component.adexpress.dynamic.interact.j;
import com.bytedance.sdk.component.adexpress.dynamic.interact.k;
import com.bytedance.sdk.component.adexpress.dynamic.interact.l;
import com.bytedance.sdk.component.adexpress.dynamic.interact.m;
import com.bytedance.sdk.component.adexpress.dynamic.interact.n;
import com.bytedance.sdk.component.adexpress.dynamic.interact.o;
import com.bytedance.sdk.component.adexpress.dynamic.interact.p;
import com.bytedance.sdk.component.adexpress.dynamic.interact.q;

public class h {
    public static f a(Context context, DynamicBaseWidget dynamicBaseWidget, g g2, int n2, int n3, int n4, int n5) {
        com.bytedance.sdk.component.adexpress.dynamic.interact.d d2 = null;
        if (context != null) {
            d2 = null;
            if (dynamicBaseWidget != null) {
                if (g2 == null) {
                    return null;
                }
                String string = g2.K();
                string.hashCode();
                int n6 = -1;
                switch (string.hashCode()) {
                    default: {
                        break;
                    }
                    case 1607: {
                        if (!string.equals((Object)"29")) break;
                        n6 = 18;
                        break;
                    }
                    case 1602: {
                        if (!string.equals((Object)"24")) break;
                        n6 = 17;
                        break;
                    }
                    case 1600: {
                        if (!string.equals((Object)"22")) break;
                        n6 = 16;
                        break;
                    }
                    case 1598: {
                        if (!string.equals((Object)"20")) break;
                        n6 = 15;
                        break;
                    }
                    case 1575: {
                        if (!string.equals((Object)"18")) break;
                        n6 = 14;
                        break;
                    }
                    case 1574: {
                        if (!string.equals((Object)"17")) break;
                        n6 = 13;
                        break;
                    }
                    case 1573: {
                        if (!string.equals((Object)"16")) break;
                        n6 = 12;
                        break;
                    }
                    case 1571: {
                        if (!string.equals((Object)"14")) break;
                        n6 = 11;
                        break;
                    }
                    case 1570: {
                        if (!string.equals((Object)"13")) break;
                        n6 = 10;
                        break;
                    }
                    case 1569: {
                        if (!string.equals((Object)"12")) break;
                        n6 = 9;
                        break;
                    }
                    case 1568: {
                        if (!string.equals((Object)"11")) break;
                        n6 = 8;
                        break;
                    }
                    case 1567: {
                        if (!string.equals((Object)"10")) break;
                        n6 = 7;
                        break;
                    }
                    case 57: {
                        if (!string.equals((Object)"9")) break;
                        n6 = 6;
                        break;
                    }
                    case 56: {
                        if (!string.equals((Object)"8")) break;
                        n6 = 5;
                        break;
                    }
                    case 55: {
                        if (!string.equals((Object)"7")) break;
                        n6 = 4;
                        break;
                    }
                    case 54: {
                        if (!string.equals((Object)"6")) break;
                        n6 = 3;
                        break;
                    }
                    case 53: {
                        if (!string.equals((Object)"5")) break;
                        n6 = 2;
                        break;
                    }
                    case 50: {
                        if (!string.equals((Object)"2")) break;
                        n6 = 1;
                        break;
                    }
                    case 48: {
                        if (!string.equals((Object)"0")) break;
                        n6 = 0;
                    }
                }
                switch (n6) {
                    default: {
                        return null;
                    }
                    case 18: {
                        e e2 = new e(context, dynamicBaseWidget, g2, n2, n3, n5);
                        return e2;
                    }
                    case 17: {
                        return new n(context, dynamicBaseWidget, g2);
                    }
                    case 16: {
                        if (d.b()) {
                            return new n(context, dynamicBaseWidget, g2);
                        }
                        return new p(context, dynamicBaseWidget, g2);
                    }
                    case 15: {
                        return new a(context, dynamicBaseWidget, g2);
                    }
                    case 13: 
                    case 14: {
                        q q2 = new q(context, dynamicBaseWidget, g2, string, n4);
                        return q2;
                    }
                    case 10: {
                        return new o(context, dynamicBaseWidget, g2);
                    }
                    case 9: {
                        return new m(context, dynamicBaseWidget, g2);
                    }
                    case 7: {
                        return new c(context, dynamicBaseWidget, g2);
                    }
                    case 6: 
                    case 12: {
                        l l2 = new l(context, dynamicBaseWidget, g2, string, n2, n3, n5);
                        return l2;
                    }
                    case 5: {
                        return new j(context, dynamicBaseWidget, g2);
                    }
                    case 4: 
                    case 11: {
                        return new i(context, dynamicBaseWidget, g2);
                    }
                    case 3: 
                    case 8: {
                        return new k(context, dynamicBaseWidget, g2);
                    }
                    case 2: {
                        if (g2.L() == 1) {
                            return new o(context, dynamicBaseWidget, g2, g2.X());
                        }
                        return new m(context, dynamicBaseWidget, g2);
                    }
                    case 1: {
                        return new b(context, dynamicBaseWidget, g2);
                    }
                    case 0: 
                }
                d2 = new com.bytedance.sdk.component.adexpress.dynamic.interact.d(context, dynamicBaseWidget, g2);
            }
        }
        return d2;
    }
}

