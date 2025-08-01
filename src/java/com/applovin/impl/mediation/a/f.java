/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  com.applovin.impl.sdk.c.a
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.o
 *  java.lang.Boolean
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation.a;

import android.os.Bundle;
import com.applovin.impl.sdk.c.a;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkSettings;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public class f {
    private final JSONObject a;
    protected final o b;
    private final JSONObject c;
    private final Map<String, Object> d;
    private final Object e = new Object();
    private final Object f = new Object();
    private String g;
    private String h;

    public f(Map<String, Object> map, JSONObject jSONObject, JSONObject jSONObject2, o o2) {
        if (o2 != null) {
            if (jSONObject2 != null) {
                if (jSONObject != null) {
                    this.b = o2;
                    this.a = jSONObject2;
                    this.c = jSONObject;
                    this.d = map;
                    return;
                }
                throw new IllegalArgumentException("No ad object specified");
            }
            throw new IllegalArgumentException("No full response specified");
        }
        throw new IllegalArgumentException("No sdk specified");
    }

    private int a() {
        return this.b("mute_state", this.a("mute_state", (Integer)this.b.a(a.K)));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public JSONObject Z() {
        Object object;
        Object object2 = object = this.f;
        synchronized (object2) {
            return this.a;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected float a(String string2, float f2) {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            return JsonUtils.getFloat(this.c, string2, f2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected int a(String string2, int n2) {
        Object object;
        Object object2 = object = this.f;
        synchronized (object2) {
            return JsonUtils.getInt(this.a, string2, n2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected long a(String string2, long l2) {
        Object object;
        Object object2 = object = this.f;
        synchronized (object2) {
            return JsonUtils.getLong(this.a, string2, l2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected Boolean a(String string2, Boolean bl) {
        Object object;
        Object object2 = object = this.f;
        synchronized (object2) {
            return JsonUtils.getBoolean(this.a, string2, bl);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected String a(String string2, String string3) {
        Object object;
        Object object2 = object = this.f;
        synchronized (object2) {
            return JsonUtils.getString(this.a, string2, string3);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected JSONArray a(String string2, JSONArray jSONArray) {
        Object object;
        Object object2 = object = this.f;
        synchronized (object2) {
            return JsonUtils.getJSONArray(this.a, string2, jSONArray);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected JSONObject a(String string2, JSONObject jSONObject) {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            return JsonUtils.getJSONObject(this.c, string2, jSONObject);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void a(String string2, Object object) {
        Object object2;
        Object object3 = object2 = this.e;
        synchronized (object3) {
            JsonUtils.putObject(this.c, string2, object);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected JSONObject aa() {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            return this.c;
        }
    }

    public String ab() {
        return this.b("class", (String)null);
    }

    public String ac() {
        return this.b("name", (String)null);
    }

    public String ad() {
        return this.ac().split("_")[0];
    }

    public boolean ae() {
        return this.b("is_testing", false);
    }

    public Boolean af() {
        String string2 = (String)this.b.ay().getExtraParameters().get((Object)"huc");
        if (StringUtils.isValidString(string2)) {
            return Boolean.valueOf((String)string2);
        }
        if (this.c("huc")) {
            return this.b("huc", false);
        }
        return this.a("huc", (Boolean)null);
    }

    public Boolean ag() {
        String string2 = (String)this.b.ay().getExtraParameters().get((Object)"aru");
        if (StringUtils.isValidString(string2)) {
            return Boolean.valueOf((String)string2);
        }
        if (this.c("aru")) {
            return this.b("aru", false);
        }
        return this.a("aru", (Boolean)null);
    }

    public Boolean ah() {
        String string2 = (String)this.b.ay().getExtraParameters().get((Object)"dns");
        if (StringUtils.isValidString(string2)) {
            return Boolean.valueOf((String)string2);
        }
        if (this.c("dns")) {
            return this.b("dns", false);
        }
        return this.a("dns", (Boolean)null);
    }

    public String ai() {
        if (this.c("consent_string")) {
            return this.b("consent_string", (String)null);
        }
        return this.a("consent_string", (String)null);
    }

    public boolean aj() {
        return this.b("run_on_ui_thread", true);
    }

    public Map<String, Object> ak() {
        return this.d;
    }

    public Bundle al() {
        Bundle bundle = this.d("server_parameters") instanceof JSONObject ? JsonUtils.toBundle(this.a("server_parameters", (JSONObject)null)) : new Bundle();
        int n2 = this.a();
        if (n2 != -1) {
            if (n2 == 2) {
                bundle.putBoolean("is_muted", this.b.ay().isMuted());
            } else {
                boolean bl = n2 == 0;
                bundle.putBoolean("is_muted", bl);
            }
        }
        if (!bundle.containsKey("amount")) {
            bundle.putLong("amount", this.a("amount", 0L));
        }
        if (!bundle.containsKey("currency")) {
            bundle.putString("currency", this.a("currency", ""));
        }
        return bundle;
    }

    public Bundle am() {
        return BundleUtils.getBundle("custom_parameters", new Bundle(), this.al());
    }

    public long an() {
        return this.b("adapter_timeout_ms", (Long)this.b.a(a.k));
    }

    public long ao() {
        return this.b("init_completion_delay_ms", -1L);
    }

    public long ap() {
        return this.b("auto_init_delay_ms", 0L);
    }

    public String aq() {
        return this.h;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected double b(String string2, float f2) {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            return JsonUtils.getDouble(this.c, string2, f2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected int b(String string2, int n2) {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            return JsonUtils.getInt(this.c, string2, n2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected long b(String string2, long l2) {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            return JsonUtils.getLong(this.c, string2, l2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected Boolean b(String string2, Boolean bl) {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            return JsonUtils.getBoolean(this.c, string2, bl);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected String b(String string2, String string3) {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            return JsonUtils.getString(this.c, string2, string3);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected JSONArray b(String string2, JSONArray jSONArray) {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            return JsonUtils.getJSONArray(this.c, string2, jSONArray);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void c(String string2, int n2) {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            JsonUtils.putInt(this.c, string2, n2);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void c(String string2, long l2) {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            JsonUtils.putLong(this.c, string2, l2);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void c(String string2, String string3) {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            JsonUtils.putString(this.c, string2, string3);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected boolean c(String string2) {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            return this.c.has(string2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected Object d(String string2) {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            return this.c.opt(string2);
        }
    }

    public void e(String string2) {
        this.g = string2;
    }

    public void f(String string2) {
        this.h = string2;
    }

    public List<String> g(String string2) {
        if (string2 != null) {
            List list = JsonUtils.optList(this.a(string2, new JSONArray()), Collections.EMPTY_LIST);
            List list2 = JsonUtils.optList(this.b(string2, new JSONArray()), Collections.EMPTY_LIST);
            ArrayList arrayList = new ArrayList(list.size() + list2.size());
            arrayList.addAll(list);
            arrayList.addAll(list2);
            return arrayList;
        }
        throw new IllegalArgumentException("No key specified");
    }

    public String getAdUnitId() {
        return this.a("ad_unit_id", "");
    }

    public String getPlacement() {
        return this.g;
    }

    public String h(String string2) {
        String string3 = this.b(string2, "");
        if (StringUtils.isValidString(string3)) {
            return string3;
        }
        return this.a(string2, "");
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MediationAdapterSpec{adapterClass='");
        stringBuilder.append(this.ab());
        stringBuilder.append("', adapterName='");
        stringBuilder.append(this.ac());
        stringBuilder.append("', isTesting=");
        stringBuilder.append(this.ae());
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

