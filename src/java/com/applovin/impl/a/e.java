/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.utils.r
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.List
 *  org.json.JSONObject
 */
package com.applovin.impl.a;

import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.Utils;
import com.applovin.impl.sdk.utils.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

public class e {
    private static final List<String> c = Arrays.asList((Object[])new String[]{"video/mp4", "video/webm", "video/3gpp", "video/x-matroska"});
    protected List<r> a;
    private final n b;
    private final JSONObject d;
    private final JSONObject e;
    private final b f;
    private final long g;

    public e(JSONObject jSONObject, JSONObject jSONObject2, b b2, n n2) {
        this.b = n2;
        this.d = jSONObject;
        this.e = jSONObject2;
        this.f = b2;
        this.a = new ArrayList();
        this.g = System.currentTimeMillis();
    }

    public int a() {
        return this.a.size();
    }

    public List<r> b() {
        return this.a;
    }

    public JSONObject c() {
        return this.d;
    }

    public JSONObject d() {
        return this.e;
    }

    public b e() {
        return this.f;
    }

    public long f() {
        return this.g;
    }

    public List<String> g() {
        List<String> list = CollectionUtils.explode(JsonUtils.getString(this.d, "vast_preferred_video_types", null));
        if (!list.isEmpty()) {
            return list;
        }
        return c;
    }

    public int h() {
        return Utils.getVideoCompletionPercent(this.d);
    }
}

