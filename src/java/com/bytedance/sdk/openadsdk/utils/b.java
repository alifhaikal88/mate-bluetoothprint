/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.ref.SoftReference
 */
package com.bytedance.sdk.openadsdk.utils;

import com.bytedance.sdk.openadsdk.core.model.q;
import java.lang.ref.SoftReference;

public class b {
    public static SoftReference<q> a;

    public static q a() {
        SoftReference<q> softReference = a;
        if (softReference != null) {
            return (q)softReference.get();
        }
        return null;
    }

    public static void a(q q2) {
        if (q2 == null) {
            return;
        }
        a = new SoftReference((Object)q2);
    }
}

