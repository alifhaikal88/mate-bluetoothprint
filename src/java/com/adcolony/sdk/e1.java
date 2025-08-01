/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.adcolony.sdk.f1
 *  java.lang.Class
 *  java.lang.NullPointerException
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.adcolony.sdk;

import com.adcolony.sdk.f1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

class e1 {
    private final JSONArray a;

    e1() {
        this(new JSONArray());
    }

    e1(String string) throws JSONException {
        this(new JSONArray(string));
    }

    e1(JSONArray jSONArray) throws NullPointerException {
        jSONArray.getClass();
        this.a = jSONArray;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    e1 a(f1 f12) {
        JSONArray jSONArray;
        JSONArray jSONArray2 = jSONArray = this.a;
        synchronized (jSONArray2) {
            this.a.put((Object)f12.a());
            return this;
        }
    }

    Object a(int n2) throws JSONException {
        return this.a.get(n2);
    }

    JSONArray a() {
        return this.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    boolean a(String string) {
        JSONArray jSONArray;
        JSONArray jSONArray2 = jSONArray = this.a;
        synchronized (jSONArray2) {
            int n2 = 0;
            do {
                int n3 = this.a.length();
                boolean bl = false;
                if (n2 >= n3) return bl;
                if (this.d(n2).equals((Object)string)) {
                    return true;
                }
                ++n2;
            } while (true);
        }
    }

    int b() {
        return this.a.length();
    }

    int b(int n2) throws JSONException {
        return this.a.getInt(n2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    e1 b(String string) {
        JSONArray jSONArray;
        JSONArray jSONArray2 = jSONArray = this.a;
        synchronized (jSONArray2) {
            this.a.put((Object)string);
            return this;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    f1 c(int n2) {
        JSONArray jSONArray;
        JSONArray jSONArray2 = jSONArray = this.a;
        synchronized (jSONArray2) {
            JSONObject jSONObject = this.a.optJSONObject(n2);
            if (jSONObject == null) return new f1();
            return new f1(jSONObject);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    f1[] c() {
        JSONArray jSONArray;
        JSONArray jSONArray2 = jSONArray = this.a;
        synchronized (jSONArray2) {
            f1[] arrf1 = new f1[this.a.length()];
            for (int i2 = 0; i2 < this.a.length(); ++i2) {
                arrf1[i2] = this.c(i2);
            }
            return arrf1;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    String d(int n2) {
        JSONArray jSONArray;
        JSONArray jSONArray2 = jSONArray = this.a;
        synchronized (jSONArray2) {
            return this.a.optString(n2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    String[] d() {
        JSONArray jSONArray;
        JSONArray jSONArray2 = jSONArray = this.a;
        synchronized (jSONArray2) {
            String[] arrstring = new String[this.a.length()];
            for (int i2 = 0; i2 < this.a.length(); ++i2) {
                arrstring[i2] = this.d(i2);
            }
            return arrstring;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    String e(int n2) {
        JSONArray jSONArray;
        JSONArray jSONArray2 = jSONArray = this.a;
        synchronized (jSONArray2) {
            if (this.a.isNull(n2)) return null;
            Object object = this.a.opt(n2);
            if (object instanceof String) {
                return (String)object;
            }
            if (object == null) return null;
            return String.valueOf((Object)object);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    e1 f(int n2) {
        JSONArray jSONArray;
        JSONArray jSONArray2 = jSONArray = this.a;
        synchronized (jSONArray2) {
            this.a.put(n2);
            return this;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String toString() {
        JSONArray jSONArray;
        JSONArray jSONArray2 = jSONArray = this.a;
        synchronized (jSONArray2) {
            return this.a.toString();
        }
    }
}

