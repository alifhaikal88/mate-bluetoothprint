/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.AlertDialog
 *  android.app.AlertDialog$Builder
 *  android.content.Context
 *  android.content.DialogInterface
 *  android.content.DialogInterface$OnClickListener
 *  android.content.Intent
 *  android.os.Bundle
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.safedk.android.analytics.brandsafety.BrandSafetyUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.ref.WeakReference
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation.debugger;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import com.applovin.impl.mediation.debugger.a;
import com.applovin.impl.mediation.debugger.b.c.b;
import com.applovin.impl.mediation.debugger.c.c;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.network.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.MaxDebuggerActivity;
import com.applovin.sdk.AppLovinSdkSettings;
import com.applovin.sdk.AppLovinSdkUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

public class b
implements b.d<JSONObject> {
    private static WeakReference<MaxDebuggerActivity> a;
    private static final AtomicBoolean b;
    private final o c;
    private final y d;
    private final Context e;
    private final com.applovin.impl.mediation.debugger.ui.b.b f;
    private final Map<String, com.applovin.impl.mediation.debugger.b.c.b> g = new HashMap();
    private final AtomicBoolean h = new AtomicBoolean();
    private boolean i;
    private int j = 2;
    private boolean k;
    private Map<String, List<?>> l;
    private final a m;

    static {
        b = new AtomicBoolean();
    }

    public b(o o2) {
        Context context;
        com.applovin.impl.mediation.debugger.ui.b.b b2;
        this.c = o2;
        this.d = o2.F();
        this.e = context = o.au();
        this.f = b2 = new com.applovin.impl.mediation.debugger.ui.b.b(context);
        this.m = new a(o2, b2);
    }

    private List<com.applovin.impl.mediation.debugger.b.a.a> a(List<com.applovin.impl.mediation.debugger.b.a.a> list, o o2) {
        List<String> list2 = o2.ay().getInitializationAdUnitIds();
        if (list2 != null && !list2.isEmpty()) {
            ArrayList arrayList = new ArrayList(list2.size());
            for (com.applovin.impl.mediation.debugger.b.a.a a2 : list) {
                if (!list2.contains((Object)a2.a())) continue;
                arrayList.add((Object)a2);
            }
            return arrayList;
        }
        return Collections.emptyList();
    }

    private List<com.applovin.impl.mediation.debugger.b.b.b> a(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        for (String string2 : JsonUtils.getList(jSONObject, "required_app_ads_txt_entries", (List)new ArrayList())) {
            com.applovin.impl.mediation.debugger.b.b.b b2 = new com.applovin.impl.mediation.debugger.b.b.b(string2);
            if (b2.h()) {
                arrayList.add((Object)b2);
                continue;
            }
            if (!y.a()) continue;
            y y2 = this.d;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("app-ads.txt entry passed down for validation is misformatted: ");
            stringBuilder.append(string2);
            y2.e("MediationDebuggerService", stringBuilder.toString());
        }
        return arrayList;
    }

    private List<com.applovin.impl.mediation.debugger.b.c.b> a(JSONObject jSONObject, o o2) {
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "networks", new JSONArray());
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArray, i2, null);
            if (jSONObject2 == null) continue;
            com.applovin.impl.mediation.debugger.b.c.b b2 = new com.applovin.impl.mediation.debugger.b.c.b(jSONObject2, o2);
            arrayList.add((Object)b2);
            this.g.put((Object)b2.m(), (Object)b2);
        }
        Collections.sort((List)arrayList);
        return arrayList;
    }

    private List<com.applovin.impl.mediation.debugger.b.a.a> a(JSONObject jSONObject, List<com.applovin.impl.mediation.debugger.b.c.b> list, o o2) {
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "ad_units", new JSONArray());
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArray, i2, null);
            if (jSONObject2 == null) continue;
            arrayList.add((Object)new com.applovin.impl.mediation.debugger.b.a.a(jSONObject2, this.g, o2));
        }
        Collections.sort((List)arrayList);
        return arrayList;
    }

    private void a(List<com.applovin.impl.mediation.debugger.b.c.b> list) {
        boolean bl;
        block2 : {
            for (com.applovin.impl.mediation.debugger.b.c.b b2 : list) {
                if (!b2.e() || b2.a() != c.b$a.c) continue;
                bl = true;
                break block2;
            }
            bl = false;
        }
        if (bl) {
            AppLovinSdkUtils.runOnUiThreadDelayed((Runnable)new Runnable(){

                public void run() {
                    Activity activity = b.this.c.at();
                    if (activity != null && !activity.isFinishing()) {
                        new AlertDialog.Builder((Context)activity).setTitle((CharSequence)"Review Integration Errors").setMessage((CharSequence)"Looks like MAX Mediation Debugger flagged several errors in your build. Make sure to resolve these before you go live.\n\nNote that this prompt will only be shown in your development builds. Live apps will not be affected.").setPositiveButton((CharSequence)"Show Mediation Debugger", new DialogInterface.OnClickListener(){

                            public void onClick(DialogInterface dialogInterface, int n2) {
                                b.this.c();
                            }
                        }).setNegativeButton((CharSequence)"DISMISS", null).create().show();
                        return;
                    }
                    y.j("AppLovinSdk", "MAX Mediation Debugger has flagged several errors in your build. Make sure to resolve these before you go live.\n\nNote that this log will only be shown in your development builds. Live apps will not be affected.");
                }

            }, (long)TimeUnit.SECONDS.toMillis(2L));
        }
    }

    private void f() {
        this.c.E().a(new com.applovin.impl.sdk.utils.a(){

            @Override
            public void onActivityCreated(Activity activity, Bundle bundle) {
                if (activity instanceof MaxDebuggerActivity) {
                    y.f("AppLovinSdk", "Started mediation debugger");
                    if (!b.this.g() || a.get() != activity) {
                        MaxDebuggerActivity maxDebuggerActivity = (MaxDebuggerActivity)activity;
                        a = new WeakReference((Object)maxDebuggerActivity);
                        maxDebuggerActivity.setListAdapter(b.this.f, b.this.c.E());
                    }
                    b.set(false);
                }
            }

            @Override
            public void onActivityDestroyed(Activity activity) {
                if (activity instanceof MaxDebuggerActivity) {
                    y.f("AppLovinSdk", "Mediation debugger destroyed");
                    a = null;
                }
            }
        });
    }

    private boolean g() {
        WeakReference<MaxDebuggerActivity> weakReference = a;
        return weakReference != null && weakReference.get() != null;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context context, Intent intent) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick((Intent)intent, (String)"com.applovin");
        context.startActivity(intent);
    }

    public List<?> a(String string2) {
        Map<String, List<?>> map = this.l;
        if (map != null && !map.isEmpty()) {
            return (List)this.l.get((Object)string2);
        }
        return null;
    }

    public void a() {
        if (this.h.compareAndSet(false, true)) {
            c c2 = new c(this, this.c);
            this.c.G().a(c2, r.b.k);
        }
    }

    @Override
    public void a(int n2, String string2, JSONObject jSONObject) {
        if (y.a()) {
            y y2 = this.d;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to fetch mediation debugger info: server returned ");
            stringBuilder.append(n2);
            y2.e("MediationDebuggerService", stringBuilder.toString());
        }
        y.j("AppLovinSdk", "Unable to show mediation debugger.");
        this.f.a(null, null, null, null, null, null, null, null, this.c);
        this.h.set(false);
    }

    public void a(Map<String, List<?>> map) {
        this.l = map;
        this.a();
        if (!this.g() && b.compareAndSet(false, true)) {
            if (!this.k) {
                this.f();
                this.k = true;
            }
            Intent intent = new Intent(this.e, MaxDebuggerActivity.class);
            intent.setFlags(268435456);
            y.f("AppLovinSdk", "Starting mediation debugger...");
            b.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.e, intent);
            return;
        }
        y.j("AppLovinSdk", "Mediation debugger is already showing");
    }

    @Override
    public void a(JSONObject jSONObject, int n2) {
        List<com.applovin.impl.mediation.debugger.b.c.b> list = this.a(jSONObject, this.c);
        List<com.applovin.impl.mediation.debugger.b.a.a> list2 = this.a(jSONObject, list, this.c);
        List<com.applovin.impl.mediation.debugger.b.a.a> list3 = this.a(list2, this.c);
        List<com.applovin.impl.mediation.debugger.b.b.b> list4 = this.a(jSONObject);
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "alert", null);
        String string2 = JsonUtils.getString(jSONObject2, "title", null);
        String string3 = JsonUtils.getString(jSONObject2, "message", null);
        String string4 = JsonUtils.getString(jSONObject, "account_id", null);
        Boolean bl = JsonUtils.getBoolean(jSONObject, "complies_with_google_families_policy", null);
        this.f.a(list, list2, list3, list4, string2, string3, string4, bl, this.c);
        if (!list4.isEmpty()) {
            this.m.a();
        }
        if (this.b()) {
            AppLovinSdkUtils.runOnUiThreadDelayed((Runnable)new Runnable(){

                public void run() {
                    b.this.c();
                }
            }, (long)TimeUnit.SECONDS.toMillis((long)this.j));
            return;
        }
        this.a(list);
    }

    @Override
    public void a(boolean bl, int n2) {
        this.i = bl;
        this.j = n2;
    }

    public boolean b() {
        return this.i;
    }

    public void c() {
        this.a((Map<String, List<?>>)null);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MediationDebuggerService{, listAdapter=");
        stringBuilder.append((Object)this.f);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

}

