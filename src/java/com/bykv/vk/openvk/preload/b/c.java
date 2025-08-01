/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.List
 */
package com.bykv.vk.openvk.preload.b;

import com.bykv.vk.openvk.preload.b.b;
import com.bykv.vk.openvk.preload.b.d;
import com.bykv.vk.openvk.preload.b.e;
import com.bykv.vk.openvk.preload.b.h;
import com.bykv.vk.openvk.preload.b.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public final class c {
    public static <IN> b<IN> a(List<h> list, e e2, d d2) {
        if (list != null) {
            if (e2 == null) {
                e2 = new e.a();
            }
            return new i((List<h>)Collections.unmodifiableList((List)new ArrayList(list)), 0, e2, d2);
        }
        throw new IllegalArgumentException("interceptors == null !");
    }
}

