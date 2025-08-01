/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.JsonUtils
 *  com.applovin.impl.sdk.y
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.Float
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  org.json.JSONObject
 */
package com.applovin.impl.adview;

import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.y;
import org.json.JSONObject;

public class u {
    private final int a;
    private final int b;
    private final int c;
    private final int d;
    private final boolean e;
    private final int f;
    private final int g;
    private final int h;
    private final float i;
    private final float j;

    public u(JSONObject jSONObject, o o2) {
        o2.F();
        if (y.a()) {
            y y2 = o2.F();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Updating video button properties with JSON = ");
            stringBuilder.append(JsonUtils.maybeConvertToIndentedString((JSONObject)jSONObject));
            y2.c("VideoButtonProperties", stringBuilder.toString());
        }
        this.a = JsonUtils.getInt((JSONObject)jSONObject, (String)"width", (int)64);
        this.b = JsonUtils.getInt((JSONObject)jSONObject, (String)"height", (int)7);
        this.c = JsonUtils.getInt((JSONObject)jSONObject, (String)"margin", (int)20);
        this.d = JsonUtils.getInt((JSONObject)jSONObject, (String)"gravity", (int)85);
        this.e = JsonUtils.getBoolean((JSONObject)jSONObject, (String)"tap_to_fade", (Boolean)false);
        this.f = JsonUtils.getInt((JSONObject)jSONObject, (String)"tap_to_fade_duration_milliseconds", (int)500);
        this.g = JsonUtils.getInt((JSONObject)jSONObject, (String)"fade_in_duration_milliseconds", (int)500);
        this.h = JsonUtils.getInt((JSONObject)jSONObject, (String)"fade_out_duration_milliseconds", (int)500);
        this.i = JsonUtils.getFloat((JSONObject)jSONObject, (String)"fade_in_delay_seconds", (float)1.0f);
        this.j = JsonUtils.getFloat((JSONObject)jSONObject, (String)"fade_out_delay_seconds", (float)6.0f);
    }

    public int a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public int c() {
        return this.c;
    }

    public int d() {
        return this.d;
    }

    public boolean e() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            u u2 = (u)object;
            if (this.a != u2.a) {
                return false;
            }
            if (this.b != u2.b) {
                return false;
            }
            if (this.c != u2.c) {
                return false;
            }
            if (this.d != u2.d) {
                return false;
            }
            if (this.e != u2.e) {
                return false;
            }
            if (this.f != u2.f) {
                return false;
            }
            if (this.g != u2.g) {
                return false;
            }
            if (this.h != u2.h) {
                return false;
            }
            if (Float.compare((float)u2.i, (float)this.i) != 0) {
                return false;
            }
            return Float.compare((float)u2.j, (float)this.j) == 0;
        }
        return false;
    }

    public long f() {
        return this.f;
    }

    public long g() {
        return this.g;
    }

    public long h() {
        return this.h;
    }

    public int hashCode() {
        int n2 = 31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * this.a + this.b) + this.c) + this.d) + this.e) + this.f) + this.g) + this.h);
        float f2 = this.i;
        int n3 = f2 != 0.0f ? Float.floatToIntBits((float)f2) : 0;
        int n4 = 31 * (n2 + n3);
        float f3 = this.j;
        float f4 = f3 FCMPL 0.0f;
        int n5 = 0;
        if (f4 != false) {
            n5 = Float.floatToIntBits((float)f3);
        }
        return n4 + n5;
    }

    public float i() {
        return this.i;
    }

    public float j() {
        return this.j;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VideoButtonProperties{widthPercentOfScreen=");
        stringBuilder.append(this.a);
        stringBuilder.append(", heightPercentOfScreen=");
        stringBuilder.append(this.b);
        stringBuilder.append(", margin=");
        stringBuilder.append(this.c);
        stringBuilder.append(", gravity=");
        stringBuilder.append(this.d);
        stringBuilder.append(", tapToFade=");
        stringBuilder.append(this.e);
        stringBuilder.append(", tapToFadeDurationMillis=");
        stringBuilder.append(this.f);
        stringBuilder.append(", fadeInDurationMillis=");
        stringBuilder.append(this.g);
        stringBuilder.append(", fadeOutDurationMillis=");
        stringBuilder.append(this.h);
        stringBuilder.append(", fadeInDelay=");
        stringBuilder.append(this.i);
        stringBuilder.append(", fadeOutDelay=");
        stringBuilder.append(this.j);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

