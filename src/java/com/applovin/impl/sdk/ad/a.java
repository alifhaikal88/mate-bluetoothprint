/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.applovin.impl.adview.j
 *  com.applovin.impl.adview.j$a
 *  com.applovin.impl.sdk.o
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.ad;

import android.net.Uri;
import com.applovin.impl.adview.j;
import com.applovin.impl.sdk.a.b;
import com.applovin.impl.sdk.a.c;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONArray;
import org.json.JSONObject;

public final class a
extends e {
    private final String a = this.b();
    private final String b = this.i();
    private final String c = this.aT();
    private final c d = new c(this);

    public a(JSONObject jSONObject, JSONObject jSONObject2, com.applovin.impl.sdk.ad.b b2, o o2) {
        super(jSONObject, jSONObject2, b2, o2);
    }

    private String aT() {
        return this.getStringFromAdObject("stream_url", "");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a() {
        Object object;
        Object object2 = object = this.adObjectLock;
        synchronized (object2) {
            JsonUtils.putString(this.adObject, "html", this.a);
            JsonUtils.putString(this.adObject, "stream_url", this.c);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Uri uri) {
        Object object;
        Object object2 = object = this.adObjectLock;
        synchronized (object2) {
            JsonUtils.putString(this.adObject, "video", uri.toString());
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(String string2) {
        Object object;
        Object object2 = object = this.adObjectLock;
        synchronized (object2) {
            JsonUtils.putString(this.adObject, "html", string2);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String b() {
        Object object;
        Object object2 = object = this.adObjectLock;
        synchronized (object2) {
            return JsonUtils.getString(this.adObject, "html", "");
        }
    }

    public c c() {
        return this.d;
    }

    @Override
    public String d() {
        return this.b;
    }

    public String e() {
        return this.c;
    }

    @Override
    public boolean f() {
        return this.adObject.has("stream_url");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void g() {
        Object object;
        Object object2 = object = this.adObjectLock;
        synchronized (object2) {
            this.adObject.remove("stream_url");
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public JSONObject getOriginalFullResponse() {
        Object object;
        JSONObject jSONObject;
        Object object2 = object = this.fullResponseLock;
        synchronized (object2) {
            jSONObject = JsonUtils.deepCopy(this.fullResponse);
        }
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "ads", new JSONArray());
        if (jSONArray.length() > 0) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArray, 0, new JSONObject());
            JsonUtils.putString(jSONObject2, "html", this.a);
            JsonUtils.putString(jSONObject2, "video", this.b);
            JsonUtils.putString(jSONObject2, "stream_url", this.c);
        }
        return jSONObject;
    }

    @Override
    public Uri h() {
        String string2 = this.aT();
        if (StringUtils.isValidString(string2)) {
            return Uri.parse((String)string2);
        }
        String string3 = this.i();
        if (StringUtils.isValidString(string3)) {
            return Uri.parse((String)string3);
        }
        return null;
    }

    @Override
    public boolean hasVideoUrl() {
        return this.h() != null;
    }

    public String i() {
        return this.getStringFromAdObject("video", "");
    }

    @Override
    public boolean isOpenMeasurementEnabled() {
        return this.getBooleanFromAdObject("omsdk_enabled", false);
    }

    @Override
    public Uri j() {
        String string2 = this.getStringFromAdObject("click_url", "");
        if (StringUtils.isValidString(string2)) {
            return Uri.parse((String)string2);
        }
        return null;
    }

    @Override
    public Uri k() {
        String string2 = this.getStringFromAdObject("video_click_url", "");
        if (StringUtils.isValidString(string2)) {
            return Uri.parse((String)string2);
        }
        return this.j();
    }

    public float l() {
        return this.getFloatFromAdObject("mraid_close_delay_graphic", 0.0f);
    }

    public boolean m() {
        if (this.adObject.has("close_button_expandable_hidden")) {
            return this.getBooleanFromAdObject("close_button_expandable_hidden", false);
        }
        return true;
    }

    public j.a n() {
        return this.a(this.getIntFromAdObject("expandable_style", j.a.c.a()));
    }

    @Override
    public /* synthetic */ b o() {
        return this.c();
    }
}

