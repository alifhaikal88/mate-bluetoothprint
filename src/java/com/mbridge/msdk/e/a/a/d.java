/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.e.a.c
 *  com.mbridge.msdk.e.a.m
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.mbridge.msdk.e.a.a;

import com.mbridge.msdk.e.a.c;
import com.mbridge.msdk.e.a.m;

public final class d
implements c {
    public final String a(m<?> m2) {
        String string = m2.h();
        int n2 = m2.f();
        if (n2 == 0) {
            return string;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Integer.toString((int)n2));
        stringBuilder.append('-');
        stringBuilder.append(string);
        return stringBuilder.toString();
    }
}

