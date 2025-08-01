/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.UnsupportedEncodingException
 *  java.lang.String
 *  java.util.List
 *  org.json.JSONArray
 *  org.json.JSONException
 */
package com.mbridge.msdk.foundation.same.net.d;

import com.mbridge.msdk.foundation.same.net.a.a;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.same.net.f.b;
import com.mbridge.msdk.foundation.same.net.k;
import com.mbridge.msdk.foundation.tools.aa;
import java.io.UnsupportedEncodingException;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

public class c
extends com.mbridge.msdk.foundation.same.net.d.e<JSONArray> {
    private static final String c = "c";

    public c(int n2, String string2, String string3, e<JSONArray> e2) {
        super(n2, string2, string3, e2);
    }

    @Override
    protected final k<JSONArray> a(com.mbridge.msdk.foundation.same.net.e.c c2) {
        try {
            k<JSONArray> k2 = k.a(new JSONArray(new String(c2.b, b.a(c2.d))), c2);
            return k2;
        }
        catch (JSONException jSONException) {
            aa.d(c, jSONException.getMessage());
            return k.a(new a(8, c2));
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            aa.d(c, unsupportedEncodingException.getMessage());
            return k.a(new a(8, c2));
        }
    }
}

