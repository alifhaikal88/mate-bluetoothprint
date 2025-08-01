/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.String
 *  java.text.SimpleDateFormat
 *  java.util.Locale
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.b;

import com.bytedance.sdk.openadsdk.b.a;
import java.text.SimpleDateFormat;
import java.util.Locale;
import org.json.JSONObject;

public class f
extends a {
    public static final SimpleDateFormat c = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);

    public f(String string, JSONObject jSONObject) {
        super(string, jSONObject);
    }

    @Override
    public JSONObject c() {
        return this.b;
    }
}

