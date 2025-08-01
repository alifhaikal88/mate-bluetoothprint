/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.UnsupportedEncodingException
 *  java.lang.String
 *  java.util.List
 */
package com.mbridge.msdk.foundation.same.net.d;

import com.mbridge.msdk.foundation.same.net.a.a;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.same.net.e.c;
import com.mbridge.msdk.foundation.same.net.f.b;
import com.mbridge.msdk.foundation.same.net.i;
import com.mbridge.msdk.foundation.same.net.k;
import com.mbridge.msdk.foundation.tools.aa;
import java.io.UnsupportedEncodingException;
import java.util.List;

public class f
extends i<String> {
    private static final String c = "f";
    private String d;

    public f(int n2, String string2, String string3, e<String> e2) {
        super(n2, string2, e2);
        this.d = string3;
    }

    @Override
    protected final k<String> a(c c2) {
        try {
            k<String> k2 = k.a(new String(c2.b, b.a(c2.d)), c2);
            return k2;
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            aa.d(c, unsupportedEncodingException.getMessage());
            return k.a(new a(8, c2));
        }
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

