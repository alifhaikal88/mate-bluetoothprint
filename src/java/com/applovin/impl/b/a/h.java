/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.applovin.impl.sdk.o
 *  java.lang.String
 *  java.util.List
 *  org.json.JSONObject
 */
package com.applovin.impl.b.a;

import android.net.Uri;
import com.applovin.impl.b.a.b;
import com.applovin.impl.b.a.d;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.List;
import org.json.JSONObject;

public class h
extends d {
    public h(JSONObject jSONObject, o o2) {
        super(jSONObject, o2);
    }

    public String e() {
        return this.a("main_screen_title");
    }

    public String f() {
        return this.a("applovin_learn_more_screen_title");
    }

    public String g() {
        return StringUtils.join("\n\n", this.a.aa().f());
    }

    public String h() {
        return StringUtils.join("\n\n", this.a.aa().g());
    }
}

