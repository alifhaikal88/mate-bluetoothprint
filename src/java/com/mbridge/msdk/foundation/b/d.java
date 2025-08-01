/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.String
 *  org.json.JSONArray
 */
package com.mbridge.msdk.foundation.b;

import android.content.Context;
import com.mbridge.msdk.foundation.b.a;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.db.c;
import com.mbridge.msdk.foundation.db.h;
import org.json.JSONArray;

public final class d
extends a {
    public d(String string2, JSONArray jSONArray) {
        this.a = c.a(h.a(b.d().g()));
        this.a(jSONArray);
        this.a(string2);
    }
}

