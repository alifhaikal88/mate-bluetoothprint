/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.sdk.utils.IronSourceStorageUtils
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Iterator
 *  org.json.JSONObject
 */
package com.ironsource.sdk.h;

import com.ironsource.sdk.h.c;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

public final class d {
    private String a;

    public d(String string) {
        this.a = string;
    }

    private boolean a(JSONObject jSONObject) {
        return IronSourceStorageUtils.saveFile((byte[])jSONObject.toString().getBytes(), (String)this.b().getPath()) != 0;
    }

    private c b() {
        c c2 = new c(this.a, "metadata.json");
        if (!c2.exists()) {
            IronSourceStorageUtils.saveFile((byte[])new JSONObject().toString().getBytes(), (String)c2.getPath());
        }
        return c2;
    }

    public final JSONObject a() {
        d d2 = this;
        synchronized (d2) {
            JSONObject jSONObject = new JSONObject(IronSourceStorageUtils.readFile((c)this.b()));
            return jSONObject;
        }
    }

    public final boolean a(String string) {
        d d2 = this;
        synchronized (d2) {
            JSONObject jSONObject;
            block4 : {
                jSONObject = this.a();
                boolean bl = jSONObject.has(string);
                if (bl) break block4;
                return true;
            }
            jSONObject.remove(string);
            boolean bl = this.a(jSONObject);
            return bl;
        }
    }

    final boolean a(String string, JSONObject jSONObject) {
        d d2 = this;
        synchronized (d2) {
            JSONObject jSONObject2 = this.a();
            jSONObject2.put(string, (Object)jSONObject);
            boolean bl = this.a(jSONObject2);
            return bl;
        }
    }

    public final boolean a(ArrayList<c> arrayList) {
        Iterator iterator = arrayList.iterator();
        boolean bl = true;
        while (iterator.hasNext()) {
            if (this.a(((c)((Object)iterator.next())).getName())) continue;
            bl = false;
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean b(String string, JSONObject jSONObject) {
        d d2 = this;
        synchronized (d2) {
            JSONObject jSONObject2 = this.a();
            JSONObject jSONObject3 = jSONObject2.optJSONObject(string);
            if (jSONObject3 != null) {
                Iterator iterator = jSONObject.keys();
                while (iterator.hasNext()) {
                    String string2 = (String)iterator.next();
                    jSONObject3.putOpt(string2, jSONObject.opt(string2));
                }
                return this.a(jSONObject2);
            }
            jSONObject2.putOpt(string, (Object)jSONObject);
            return this.a(jSONObject2);
        }
    }
}

