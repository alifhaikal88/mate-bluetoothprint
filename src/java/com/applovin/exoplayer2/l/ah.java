/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Trace
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.exoplayer2.l;

import android.os.Trace;
import com.applovin.exoplayer2.l.ai;

public final class ah {
    public static void a() {
        if (ai.a >= 18) {
            ah.b();
        }
    }

    public static void a(String string) {
        if (ai.a >= 18) {
            ah.b(string);
        }
    }

    private static void b() {
        Trace.endSection();
    }

    private static void b(String string) {
        Trace.beginSection((String)string);
    }
}

