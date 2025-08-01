/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Math
 *  java.lang.Object
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 */
package com.bytedance.sdk.component.adexpress.dynamic.c;

import com.bytedance.sdk.component.adexpress.dynamic.c.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class i {
    public static float a(float f2) {
        return (float)Math.ceil((double)(f2 * 16.0f / 16.0f));
    }

    public static List<a.a> a(float f2, List<a.a> list) {
        ArrayList arrayList = new ArrayList();
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            arrayList.add((Object)((a.a)((a.a)iterator.next()).clone()));
        }
        Iterator iterator2 = arrayList.iterator();
        int n2 = 0;
        boolean bl = true;
        int n3 = 0;
        int n4 = 0;
        while (iterator2.hasNext()) {
            a.a a2 = (a.a)iterator2.next();
            if (a2.b) {
                n3 = (int)((float)n3 + a2.a);
                continue;
            }
            n4 = (int)((float)n4 + a2.a);
            bl = false;
        }
        if (bl && f2 > (float)n3) {
            return arrayList;
        }
        float f3 = n3;
        float f4 = f2 < f3 ? f2 / f3 : 1.0f;
        float f5 = f2 > f3 ? (f2 - f3) / (float)n4 : 0.0f;
        if (f5 > 1.0f) {
            ArrayList arrayList2 = new ArrayList();
            Iterator iterator3 = arrayList.iterator();
            boolean bl2 = false;
            while (iterator3.hasNext()) {
                a.a a3 = (a.a)iterator3.next();
                if (!a3.b && a3.c != 0.0f && f5 * a3.a > a3.c) {
                    a3.a = a3.c;
                    a3.b = true;
                    bl2 = true;
                }
                arrayList2.add((Object)a3);
            }
            if (bl2) {
                return i.a(f2, (List<a.a>)arrayList2);
            }
        }
        Iterator iterator4 = arrayList.iterator();
        int n5 = 0;
        while (iterator4.hasNext()) {
            a.a a4 = (a.a)iterator4.next();
            a4.a = a4.b ? i.a(f4 * a4.a) : i.a(f5 * a4.a);
            n5 = (int)((float)n5 + a4.a);
        }
        float f6 = n5;
        if (f6 < f2) {
            float f7 = f2 - f6;
            while (n2 < arrayList.size() && f7 > 0.0f) {
                a.a a5 = (a.a)arrayList.get(n2);
                if (f2 < f3 && a5.b || f2 > f3 && !a5.b) {
                    a5.a = 0.0625f + a5.a;
                    f7 -= 0.0625f;
                }
                n2 = (n2 + 1) % arrayList.size();
            }
        }
        return arrayList;
    }
}

