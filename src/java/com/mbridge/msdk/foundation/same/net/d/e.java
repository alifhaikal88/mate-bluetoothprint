/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.UnsupportedEncodingException
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.foundation.same.net.d;

import com.mbridge.msdk.foundation.same.net.i;
import java.io.UnsupportedEncodingException;

public abstract class e<T>
extends i<T> {
    private static final String c = "e";
    private final String d;

    public e(int n2, String string2, String string3, com.mbridge.msdk.foundation.same.net.e<T> e2) {
        super(n2, string2, e2);
        this.d = string3;
    }

    public e(int n2, String string2, String string3, com.mbridge.msdk.foundation.same.net.e<T> e2, boolean bl) {
        super(n2, string2, e2, bl);
        this.d = string3;
    }

    @Override
    public final byte[] e() {
        byte[] arrby;
        String string2;
        block3 : {
            arrby = null;
            try {
                string2 = this.d;
                if (string2 != null) break block3;
                return null;
            }
            catch (UnsupportedEncodingException unsupportedEncodingException) {}
        }
        arrby = string2.getBytes("utf-8");
        return arrby;
    }
}

