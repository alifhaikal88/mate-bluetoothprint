/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.e.a;

public class c {
    public static void a(Object object, String string) {
        if (object == null) {
            c.a(string);
        }
    }

    public static void a(String string) {
        throw new IllegalArgumentException(string);
    }
}

