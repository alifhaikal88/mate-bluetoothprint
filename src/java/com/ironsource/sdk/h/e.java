/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.ironsource.sdk.h;

import org.json.JSONObject;

public final class e {
    public final JSONObject a;

    public e(JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        this.a = jSONObject;
    }

    public final boolean a() {
        return this.a.optBoolean("useCacheDir", false);
    }
}

