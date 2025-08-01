/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.bykv.vk.openvk.component.video.api.c.b
 *  com.bytedance.sdk.component.utils.l
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.api.c.b;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.model.q;
import org.json.JSONException;
import org.json.JSONObject;

public class t {
    private int a;
    private int b;
    private boolean c;
    private int d;
    private String e;
    private String f;
    private int g;

    public t(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObject2 = jSONObject.optJSONObject("playable");
        if (jSONObject2 != null) {
            this.f = jSONObject2.optString("playable_url", "");
            this.g = jSONObject2.optInt("playable_orientation", 0);
            this.b = jSONObject2.optInt("new_style", 0);
            this.a = jSONObject2.optInt("close_2_app", 0);
        }
        this.c = jSONObject.optBoolean("is_playable");
        this.d = jSONObject.optInt("playable_type", 0);
        this.e = jSONObject.optString("playable_style");
    }

    public static int a(q q2) {
        t t2 = q2.n();
        if (t2 == null) {
            return 0;
        }
        int n2 = t2.a;
        if (n2 >= 0) {
            if (n2 > 100) {
                return 0;
            }
            return n2;
        }
        return 0;
    }

    public static boolean b(q q2) {
        t t2 = t.m(q2);
        if (t2 == null) {
            return false;
        }
        boolean bl = t2.c;
        boolean bl2 = false;
        if (bl) {
            boolean bl3 = TextUtils.isEmpty((CharSequence)t.f(q2));
            bl2 = false;
            if (!bl3) {
                bl2 = true;
            }
        }
        return bl2;
    }

    public static boolean c(q q2) {
        t t2 = q2.n();
        if (t2 == null) {
            return false;
        }
        boolean bl = t2.c;
        boolean bl2 = false;
        if (bl) {
            int n2 = t2.b;
            bl2 = false;
            if (n2 == 1) {
                bl2 = true;
            }
        }
        return bl2;
    }

    public static String d(q q2) {
        t t2 = t.m(q2);
        if (t2 == null) {
            return null;
        }
        return t2.e;
    }

    public static String e(q q2) {
        t t2 = t.m(q2);
        if (t2 == null) {
            return null;
        }
        return t2.f;
    }

    public static String f(q q2) {
        String string;
        if (q2 == null) {
            return null;
        }
        t t2 = q2.n();
        if (t2 != null && t2.c && !TextUtils.isEmpty((CharSequence)(string = t2.f))) {
            return string;
        }
        if (q2.o() == 20) {
            return q2.P();
        }
        b b2 = q2.K();
        String string2 = null;
        if (b2 != null) {
            string2 = q2.K().l();
        }
        return string2;
    }

    public static boolean g(q q2) {
        return false;
    }

    public static boolean h(q q2) {
        int n2 = q2 != null && q2.K() != null ? q2.K().t() : 0;
        boolean bl = false;
        if (n2 != 1) {
            bl = true;
        }
        return bl;
    }

    public static boolean i(q q2) {
        b b2 = q2.K();
        if (b2 == null) {
            return false;
        }
        int n2 = b2.t();
        boolean bl = false;
        if (n2 == 1) {
            bl = true;
        }
        return bl;
    }

    public static int j(q q2) {
        t t2 = t.m(q2);
        if (t2 == null) {
            return 0;
        }
        return t2.g;
    }

    public static boolean k(q q2) {
        return t.b(q2) && t.n(q2) == 1;
    }

    public static boolean l(q q2) {
        return t.b(q2) && t.n(q2) == 0;
    }

    private static t m(q q2) {
        if (q2 == null) {
            return null;
        }
        return q2.n();
    }

    private static int n(q q2) {
        t t2 = t.m(q2);
        if (t2 == null) {
            return 0;
        }
        return t2.d;
    }

    public void a(JSONObject jSONObject) {
        try {
            jSONObject.put("is_playable", this.c);
        }
        catch (JSONException jSONException) {
            l.e((String)"PlayableModel", (String)jSONException.getMessage());
        }
        if (!TextUtils.isEmpty((CharSequence)this.f)) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("playable_url", (Object)this.f);
                jSONObject2.put("playable_orientation", this.g);
                jSONObject2.put("new_style", this.b);
                jSONObject2.put("close_2_app", this.a);
                jSONObject.put("playable", (Object)jSONObject2);
            }
            catch (Exception exception) {
                l.e((String)"PlayableModel", (String)exception.getMessage());
            }
        }
        try {
            jSONObject.put("playable_type", this.d);
        }
        catch (JSONException jSONException) {
            l.e((String)"PlayableModel", (String)jSONException.getMessage());
        }
        try {
            jSONObject.put("playable_style", (Object)this.e);
            return;
        }
        catch (JSONException jSONException) {
            l.e((String)"PlayableModel", (String)jSONException.getMessage());
            return;
        }
    }
}

