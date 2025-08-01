/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.d.c.f
 *  java.lang.Object
 *  java.lang.String
 *  java.util.LinkedList
 *  java.util.List
 *  java.util.Map
 */
package com.bytedance.sdk.component.d.d;

import com.bytedance.sdk.component.d.c.c;
import com.bytedance.sdk.component.d.c.f;
import com.bytedance.sdk.component.d.d.a;
import com.bytedance.sdk.component.d.d.d;
import com.bytedance.sdk.component.d.d.i;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class g
extends a {
    @Override
    public String a() {
        return "check_duplicate";
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(c c2) {
        List list;
        Map map;
        String string = c2.t();
        Map map2 = map = c2.r().f();
        synchronized (map2) {
            list = (List)map.get((Object)string);
            if (list == null) {
                list = new LinkedList();
            }
        }
        List list2 = list;
        synchronized (list2) {
            list.add((Object)c2);
            map.put((Object)string, (Object)list);
            if (list.size() <= 1) {
                c2.a(new d());
            }
            return;
        }
    }
}

