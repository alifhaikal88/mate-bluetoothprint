/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  android.util.Log
 *  com.ironsource.environment.a
 *  com.ironsource.environment.a$1
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Set
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.ironsource.sdk.service;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.environment.a;
import com.ironsource.environment.h;
import com.ironsource.sdk.service.b;
import com.ironsource.sdk.utils.IronSourceQaProperties;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

public final class d {
    private static d b;
    private JSONObject a = new JSONObject();

    private d() {
    }

    public static d a() {
        Class<d> class_ = d.class;
        synchronized (d.class) {
            if (b == null) {
                b = new d();
            }
            d d2 = b;
            // ** MonitorExit[var2] (shouldn't be in output)
            return d2;
        }
    }

    private void a(Activity activity) {
        if (activity == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            this.a(SDKUtils.encodeString("immersiveMode"), h.a(activity));
        }
        this.a("appOrientation", SDKUtils.translateRequestedOrientation(h.m((Context)activity)));
    }

    private void a(Map<String, String> map) {
        if (map == null) {
            Log.d((String)"TokenService", (String)"collectDataFromExternalParams params=null");
            return;
        }
        for (String string2 : map.keySet()) {
            this.a(string2, SDKUtils.encodeString((String)map.get((Object)string2)));
        }
    }

    private static void c() {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"omidVersion", (Object)com.ironsource.sdk.e.a.a.a);
        hashMap.put((Object)"omidPartnerVersion", (Object)"7");
        b.a((Map<String, String>)hashMap);
    }

    private void c(Context context) {
        if (context == null) {
            return;
        }
        try {
            new Thread(new Runnable(this, context){
                private /* synthetic */ Context a;
                private /* synthetic */ d b;
                {
                    this.b = d2;
                    this.a = context;
                }

                public final void run() {
                    try {
                        this.b.a(b.a(this.a));
                        return;
                    }
                    catch (Exception exception) {
                        exception.printStackTrace();
                        return;
                    }
                }
            }).start();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    private void c(String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return;
        }
        try {
            this.a("chinaCDN", new JSONObject(string2).opt("chinaCDN"));
            return;
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
            return;
        }
    }

    private static void d() {
        if (IronSourceQaProperties.isInitialized()) {
            b.a(IronSourceQaProperties.getInstance().getParameters());
        }
    }

    private void d(Context context) {
        if (context == null) {
            return;
        }
        this.a(b.c(context));
        this.a(b.b(context));
    }

    public final String a(Context context) {
        try {
            String string2 = a.1.a((String)this.b(context).toString());
            return string2;
        }
        catch (Exception exception) {
            return a.1.a((String)new JSONObject().toString());
        }
    }

    public final void a(Context context, String string2, String string3) {
        this.c(context);
        if (context instanceof Activity) {
            this.a((Activity)context);
        }
        this.d(context);
        this.a(string3);
        this.b(string2);
    }

    public final void a(String string2) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            this.a("applicationUserId", SDKUtils.encodeString(string2));
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(String string2, Object object) {
        d d2 = this;
        synchronized (d2) {
            try {
                try {
                    this.a.put(string2, object);
                    return;
                }
                catch (JSONException jSONException) {
                    jSONException.printStackTrace();
                    return;
                }
            }
            catch (Throwable throwable2) {}
            throw throwable2;
        }
    }

    public final void a(JSONObject jSONObject) {
        Iterator iterator = jSONObject.keys();
        while (iterator.hasNext()) {
            String string2 = (String)iterator.next();
            this.a(string2, jSONObject.opt(string2));
        }
    }

    public final JSONObject b(Context context) {
        this.b();
        this.d(context);
        try {
            JSONObject jSONObject = new JSONObject(this.a.toString());
            return jSONObject;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return new JSONObject();
        }
    }

    public final void b() {
        this.c(SDKUtils.getControllerConfig());
        this.a(SDKUtils.getInitSDKParams());
        d.d();
        d.c();
    }

    public final void b(String string2) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            this.a("applicationKey", SDKUtils.encodeString(string2));
        }
    }

}

