/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.InterruptedException
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation.c;

import android.content.Context;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.a.g;
import com.applovin.impl.mediation.a.h;
import com.applovin.impl.mediation.c.b;
import com.applovin.impl.sdk.c.d;
import com.applovin.impl.sdk.e.o;
import com.applovin.impl.sdk.e.z;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.w;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class b
extends com.applovin.impl.sdk.e.a {
    private static String a;
    private final MaxAdFormat c;
    private final Map<String, Object> d;
    private final Context e;
    private final a f;

    static {
        try {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put((Object)b.a("APPLOVIN_NETWORK", "com.applovin.mediation.adapters.AppLovinMediationAdapter"));
            b.a("FACEBOOK_NETWORK", "com.applovin.mediation.adapters.FacebookMediationAdapter").put("run_on_ui_thread", false);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("signal_providers", (Object)jSONArray);
            a = jSONObject.toString();
        }
        catch (JSONException jSONException) {}
    }

    public b(MaxAdFormat maxAdFormat, Map<String, Object> map, Context context, n n2, a a2) {
        super("TaskCollectSignals", n2);
        this.c = maxAdFormat;
        this.d = map;
        this.e = context;
        this.f = a2;
    }

    static /* synthetic */ MaxAdFormat a(b b2) {
        return b2.c;
    }

    private static JSONObject a(String string2, String string3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", (Object)string2);
        jSONObject.put("class", (Object)string3);
        jSONObject.put("adapter_timeout_ms", 30000);
        jSONObject.put("max_signal_length", 32768);
        jSONObject.put("scode", (Object)"");
        return jSONObject;
    }

    private void a(h h2, g.a a2) {
        if (h2.R()) {
            AppLovinSdkUtils.runOnUiThread(new Runnable(this, h2, a2){
                final /* synthetic */ h a;
                final /* synthetic */ g.a b;
                final /* synthetic */ b c;
                {
                    this.c = b2;
                    this.a = h2;
                    this.b = a2;
                }

                public void run() {
                    b.c(this.c).E().collectSignal(b.a(this.c), this.a, b.b(this.c), this.b);
                }
            });
            return;
        }
        this.b.E().collectSignal(this.c, h2, this.e, a2);
    }

    private void a(JSONArray jSONArray, JSONObject jSONObject) throws JSONException, InterruptedException {
        b b2 = new b(jSONArray.length(), this.f, this.b.A());
        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
            this.a(new h(this.d, jSONObject2, jSONObject, this.b), b2);
        }
        this.b.S().a(new z(this.b, b2), o.a.a, this.b.a(com.applovin.impl.sdk.c.a.k));
    }

    static /* synthetic */ Context b(b b2) {
        return b2.e;
    }

    private void b(String string2, Throwable throwable) {
        a a2;
        if (w.a()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("No signals collected: ");
            stringBuilder.append(string2);
            this.a(stringBuilder.toString(), throwable);
        }
        if ((a2 = this.f) != null) {
            a2.a(new JSONArray());
        }
    }

    static /* synthetic */ n c(b b2) {
        return b2.b;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void run() {
        void var2_6;
        String string2;
        try {
            JSONObject jSONObject = new JSONObject(this.b.b(d.x, a));
            JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "signal_providers", null);
            if (jSONArray != null && jSONArray.length() != 0) {
                this.a(jSONArray, jSONObject);
                return;
            }
            this.b("No signal providers found", null);
            return;
        }
        catch (Throwable throwable) {
            string2 = "Failed to collect signals";
        }
        catch (InterruptedException interruptedException) {
            string2 = "Failed to wait for signals";
        }
        catch (JSONException jSONException) {
            string2 = "Failed to parse signals JSON";
        }
        this.b(string2, (Throwable)var2_6);
    }

    private static class b
    implements g.a,
    Runnable {
        private final a a;
        private final Object b;
        private int c;
        private final AtomicBoolean d;
        private final Collection<g> e;
        private final w f;

        private b(int n2, a a2, w w2) {
            this.c = n2;
            this.a = a2;
            this.f = w2;
            this.b = new Object();
            this.e = new ArrayList(n2);
            this.d = new AtomicBoolean();
        }

        /*
         * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
         * Loose catch block
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Converted monitor instructions to comments
         * Lifted jumps to return sites
         */
        private void a() {
            Object object;
            Object object2 = object = this.b;
            // MONITORENTER : object2
            ArrayList arrayList = new ArrayList(this.e);
            // MONITOREXIT : object2
            JSONArray jSONArray = new JSONArray();
            Iterator iterator = arrayList.iterator();
            do {
                if (!iterator.hasNext()) {
                    this.a(jSONArray);
                    return;
                }
                g g2 = (g)iterator.next();
                try {
                    String string3;
                    String string2;
                    JSONObject jSONObject = new JSONObject();
                    h h2 = g2.a();
                    jSONObject.put("name", (Object)h2.L());
                    jSONObject.put("class", (Object)h2.K());
                    jSONObject.put("adapter_version", (Object)g2.c());
                    jSONObject.put("sdk_version", (Object)g2.b());
                    JSONObject jSONObject2 = new JSONObject();
                    if (StringUtils.isValidString(g2.e())) {
                        string2 = "error_message";
                        string3 = g2.e();
                    } else {
                        string2 = "signal";
                        string3 = g2.d();
                    }
                    jSONObject2.put(string2, (Object)string3);
                    jSONObject.put("data", (Object)jSONObject2);
                    jSONArray.put((Object)jSONObject);
                    if (!w.a()) continue;
                    w w2 = this.f;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Collected signal from ");
                    stringBuilder.append((Object)h2);
                    w2.b("TaskCollectSignals", stringBuilder.toString());
                }
                catch (JSONException jSONException) {
                    if (!w.a()) continue;
                    this.f.b("TaskCollectSignals", "Failed to create signal data", jSONException);
                }
            } while (true);
            {
                catch (Throwable throwable) {}
                {
                    // MONITOREXIT : object2
                    throw throwable;
                }
            }
        }

        private void a(JSONArray jSONArray) {
            a a2 = this.a;
            if (a2 != null) {
                a2.a(jSONArray);
            }
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        @Override
        public void a(g g2) {
            boolean bl;
            Object object;
            Object object2 = object = this.b;
            synchronized (object2) {
                this.e.add((Object)g2);
                --this.c;
                if (this.c >= 1) return;
                bl = true;
            }
            if (!bl) return;
            if (!this.d.compareAndSet(false, true)) return;
            this.a();
        }

        public void run() {
            if (this.d.compareAndSet(false, true)) {
                this.a();
            }
        }
    }

}

