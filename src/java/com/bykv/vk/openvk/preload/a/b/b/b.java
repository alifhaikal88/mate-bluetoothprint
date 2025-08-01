/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.reflect.AccessibleObject
 */
package com.bykv.vk.openvk.preload.a.b.b;

import com.bykv.vk.openvk.preload.a.b.b.a;
import com.bykv.vk.openvk.preload.a.b.b.c;
import com.bykv.vk.openvk.preload.a.b.e;
import java.lang.reflect.AccessibleObject;

public abstract class b {
    private static final b a;

    static {
        b b2 = e.a() < 9 ? new a() : new c();
        a = b2;
    }

    public static b a() {
        return a;
    }

    public abstract void a(AccessibleObject var1);
}

