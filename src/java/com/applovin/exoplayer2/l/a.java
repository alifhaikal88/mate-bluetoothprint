/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.IndexOutOfBoundsException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Objects
 */
package com.applovin.exoplayer2.l;

import android.text.TextUtils;
import java.util.Objects;

public final class a {
    public static int a(int n2, int n3, int n4) {
        if (n2 >= n3 && n2 < n4) {
            return n2;
        }
        throw new IndexOutOfBoundsException();
    }

    public static <T> T a(T t2) {
        if (t2 != null) {
            return t2;
        }
        throw new IllegalStateException();
    }

    public static <T> T a(T t2, Object object) {
        if (t2 != null) {
            return t2;
        }
        throw new IllegalStateException(String.valueOf((Object)object));
    }

    public static String a(String string) {
        if (!TextUtils.isEmpty((CharSequence)string)) {
            return string;
        }
        throw new IllegalArgumentException();
    }

    public static void a(boolean bl) {
        if (bl) {
            return;
        }
        throw new IllegalArgumentException();
    }

    public static void a(boolean bl, Object object) {
        if (bl) {
            return;
        }
        throw new IllegalArgumentException(String.valueOf((Object)object));
    }

    public static <T> T b(T t2) {
        Objects.requireNonNull(t2);
        return t2;
    }

    public static void b(boolean bl) {
        if (bl) {
            return;
        }
        throw new IllegalStateException();
    }

    public static void b(boolean bl, Object object) {
        if (bl) {
            return;
        }
        throw new IllegalStateException(String.valueOf((Object)object));
    }
}

