/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.UnsupportedEncodingException
 *  java.lang.String
 *  java.util.List
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.same.net.d;

import com.mbridge.msdk.foundation.same.net.a.a;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.same.net.e.c;
import com.mbridge.msdk.foundation.same.net.f.b;
import com.mbridge.msdk.foundation.same.net.k;
import com.mbridge.msdk.foundation.tools.aa;
import java.io.UnsupportedEncodingException;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

public class d
extends com.mbridge.msdk.foundation.same.net.d.e<JSONObject> {
    private static final String c = "d";

    public d(int n2, String string2, String string3, e<JSONObject> e2) {
        super(n2, string2, string3, e2);
    }

    public d(int n2, String string2, String string3, e<JSONObject> e2, boolean bl) {
        super(n2, string2, string3, e2, bl);
    }

    @Override
    protected final k<JSONObject> a(c c2) {
        try {
            String string2 = new String(c2.b, b.a(c2.d));
            if (c2.a == 204) {
                return k.a(new JSONObject(), c2);
            }
            k<JSONObject> k2 = k.a(new JSONObject(string2), c2);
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

