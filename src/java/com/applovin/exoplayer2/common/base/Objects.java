/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.util.Arrays
 */
package com.applovin.exoplayer2.common.base;

import com.applovin.exoplayer2.common.base.c;
import java.util.Arrays;

public final class Objects
extends c {
    private Objects() {
    }

    public static boolean equal(Object object, Object object2) {
        return object == object2 || object != null && object.equals(object2);
        {
        }
    }

    public static /* varargs */ int hashCode(Object ... arrobject) {
        return Arrays.hashCode((Object[])arrobject);
    }
}

