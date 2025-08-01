/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.e.a.f
 *  com.bytedance.sdk.component.e.a.i
 *  java.lang.Object
 *  java.util.concurrent.atomic.AtomicLong
 */
package com.bytedance.sdk.component.e.a.c;

import com.bytedance.sdk.component.e.a.f;
import com.bytedance.sdk.component.e.a.i;
import java.util.concurrent.atomic.AtomicLong;

public class b {
    public static void a(AtomicLong atomicLong, int n2) {
        f f2 = i.e().m();
        if (f2 != null && f2.h() && atomicLong != null) {
            atomicLong.getAndAdd((long)n2);
        }
    }
}

