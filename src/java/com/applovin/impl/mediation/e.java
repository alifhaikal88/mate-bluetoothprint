/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  com.applovin.impl.mediation.MaxAdapterParametersImpl
 *  com.applovin.impl.mediation.MediationServiceImpl
 *  com.applovin.impl.mediation.debugger.ui.testmode.c
 *  com.applovin.impl.mediation.f
 *  com.applovin.impl.sdk.c.d
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.o
 *  com.applovin.mediation.adapter.MaxAdapter
 *  com.applovin.mediation.adapter.MaxAdapter$InitializationStatus
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.LinkedHashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation;

import android.app.Activity;
import com.applovin.impl.mediation.MaxAdapterParametersImpl;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.a.f;
import com.applovin.impl.mediation.c.a;
import com.applovin.impl.mediation.debugger.ui.testmode.c;
import com.applovin.impl.mediation.g;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.l;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.sdk.AppLovinSdkSettings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class e {
    private final o a;
    private final y b;
    private final AtomicBoolean c = new AtomicBoolean();
    private final JSONArray d = new JSONArray();
    private final LinkedHashMap<String, Integer> e = new LinkedHashMap();
    private final Object f = new Object();
    private List<f> g;

    public e(o o2) {
        this.a = o2;
        this.b = o2.F();
    }

    private List<f> a(JSONArray jSONArray, JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArray, i2, null);
            arrayList.add((Object)new f((Map<String, Object>)Collections.EMPTY_MAP, jSONObject2, jSONObject, this.a));
        }
        return arrayList;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Activity activity) {
        JSONObject jSONObject;
        String string2;
        block5 : {
            if (this.c.compareAndSet(false, true)) {
                String string3 = (String)this.a.a(com.applovin.impl.sdk.c.d.M);
                if (!StringUtils.isValidString(string3)) {
                    return;
                }
                try {
                    jSONObject = new JSONObject(string3);
                    string2 = this.a.as().a() ? "test_mode_auto_init_adapters" : "auto_init_adapters";
                }
                catch (JSONException jSONException) {
                    if (!y.a()) break block5;
                    this.b.b("MediationAdapterInitializationManager", "Failed to parse auto-init adapters JSON", jSONException);
                }
            }
        }
        return;
        List<f> list = this.a(JsonUtils.getJSONArray(jSONObject, string2, new JSONArray()), jSONObject);
        this.g = list;
        long l2 = StringUtils.parseLong((String)this.a.ay().getExtraParameters().get((Object)"adapter_initialization_delay_ms"), -1L);
        a a2 = new a(list, activity, this.a);
        if (l2 > 0L) {
            this.a.G().a((d)a2, r.b.c, l2);
            return;
        }
        this.a.G().a((d)a2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    void a(f f2, long l2, MaxAdapter.InitializationStatus initializationStatus, String string2) {
        Object object;
        if (initializationStatus == null) return;
        if (initializationStatus == MaxAdapter.InitializationStatus.INITIALIZING) {
            return;
        }
        Object object2 = object = this.f;
        // MONITORENTER : object2
        boolean bl = true ^ this.a(f2);
        if (bl) {
            this.e.put((Object)f2.ab(), (Object)initializationStatus.getCode());
            JSONObject jSONObject = new JSONObject();
            JsonUtils.putString(jSONObject, "class", f2.ab());
            JsonUtils.putString(jSONObject, "init_status", String.valueOf((int)initializationStatus.getCode()));
            JsonUtils.putString(jSONObject, "error_message", JSONObject.quote((String)string2));
            this.d.put((Object)jSONObject);
        }
        // MONITOREXIT : object2
        if (!bl) return;
        this.a.a(f2);
        this.a.am().processAdapterInitializationPostback(f2, l2, initializationStatus, string2);
        this.a.X().a(initializationStatus, f2.ab());
    }

    public void a(f f2, Activity activity) {
        this.a(f2, activity, null);
    }

    public void a(f f2, Activity activity, Runnable runnable) {
        block7 : {
            List<f> list;
            if (this.a.as().a() && (list = this.g) != null) {
                for (f f3 : list) {
                    if (!f3.ab().equals((Object)f2.ab())) continue;
                    f2 = f3;
                    break block7;
                }
                f2 = null;
            }
        }
        if (f2 == null) {
            if (runnable != null) {
                runnable.run();
            }
            return;
        }
        g g2 = this.a.ak().a(f2);
        if (g2 != null) {
            if (y.a()) {
                y y2 = this.b;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Initializing adapter ");
                stringBuilder.append((Object)f2);
                y2.c("MediationAdapterInitializationManager", stringBuilder.toString());
            }
            g2.a((MaxAdapterInitializationParameters)MaxAdapterParametersImpl.a((f)f2), activity, runnable);
            return;
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(MaxAdapter.InitializationStatus initializationStatus) {
        Object object;
        Object object2 = object = this.f;
        synchronized (object2) {
            this.e.put((Object)"com.applovin.mediation.adapters.AppLovinMediationAdapter", (Object)initializationStatus.getCode());
        }
        this.a.X().a(initializationStatus, "com.applovin.mediation.adapters.AppLovinMediationAdapter");
    }

    public boolean a() {
        return this.c.get();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    boolean a(f f2) {
        Object object;
        Object object2 = object = this.f;
        synchronized (object2) {
            return this.e.containsKey((Object)f2.ab());
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public LinkedHashMap<String, Integer> b() {
        Object object;
        Object object2 = object = this.f;
        synchronized (object2) {
            return this.e;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public JSONArray c() {
        Object object;
        Object object2 = object = this.f;
        synchronized (object2) {
            return this.d;
        }
    }
}

