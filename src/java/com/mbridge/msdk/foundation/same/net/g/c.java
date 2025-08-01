/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.same.net.f.a
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.same.net.g;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.net.a.a;
import com.mbridge.msdk.foundation.same.net.f;
import com.mbridge.msdk.foundation.same.net.k;
import org.json.JSONObject;

public abstract class c
extends f<JSONObject> {
    private static final String a = "c";

    private void a(k<JSONObject> k2) {
        if (k2.a == null) {
            this.a("response result is null");
            return;
        }
        int n2 = ((JSONObject)k2.a).optInt("status", -9999);
        if (n2 == -9999) {
            this.a((JSONObject)k2.a);
            return;
        }
        if (n2 != 1 && n2 != 200) {
            String string = ((JSONObject)k2.a).optString("msg");
            if (TextUtils.isEmpty((CharSequence)string)) {
                string = "error message is null";
            }
            this.a(string);
            return;
        }
        this.a(((JSONObject)k2.a).optJSONObject("data"));
    }

    public abstract void a(String var1);

    public abstract void a(JSONObject var1);

    @Override
    public void onError(a a2) {
        this.a(com.mbridge.msdk.foundation.same.net.f.a.a((a)a2));
    }

    @Override
    public void onSuccess(k<JSONObject> k2) {
        if (k2 == null) {
            this.a("response is null");
            return;
        }
        if (k2.c == null) {
            this.a(k2);
            return;
        }
        if (k2.c.a == 204) {
            this.a(new JSONObject());
            return;
        }
        this.a(k2);
    }
}

