/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  android.text.TextUtils
 *  com.applovin.impl.sdk.c.d
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.p
 *  com.applovin.impl.sdk.e.p$a
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.JsonUtils
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.applovin.sdk.AppLovinVariableService
 *  com.applovin.sdk.AppLovinVariableService$OnVariablesUpdateListener
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Deprecated
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk;

import android.os.Bundle;
import android.text.TextUtils;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.p;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinVariableService;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class VariableServiceImpl
implements AppLovinVariableService {
    private final o a;
    private final AtomicBoolean b = new AtomicBoolean();
    private final AtomicBoolean c = new AtomicBoolean();
    private AppLovinVariableService.OnVariablesUpdateListener d;
    private Bundle e;
    private final Object f = new Object();

    VariableServiceImpl(o o2) {
        this.a = o2;
        String string = (String)o2.a(com.applovin.impl.sdk.c.d.m);
        if (StringUtils.isValidString(string)) {
            this.updateVariables(JsonUtils.deserialize((String)string));
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Object a(String string, Object object, Class<?> class_) {
        Object object2;
        if (TextUtils.isEmpty((CharSequence)string)) {
            y.j("AppLovinVariableService", "Unable to retrieve variable value for empty name");
            return object;
        }
        if (!this.a.d()) {
            y.h("AppLovinSdk", "Attempted to retrieve variable before SDK initialization. Please wait until after the SDK has initialized, e.g. AppLovinSdk.initializeSdk(Context, SdkInitializationListener).");
        }
        Object object3 = object2 = this.f;
        synchronized (object3) {
            if (this.e == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to retrieve variable value for name \"");
                stringBuilder.append(string);
                stringBuilder.append("\". No variables returned by the server.");
                y.j("AppLovinVariableService", stringBuilder.toString());
                return object;
            }
            if (class_.equals(String.class)) {
                return this.e.getString(string, (String)object);
            }
            if (class_.equals(Boolean.class)) {
                return this.e.getBoolean(string, ((Boolean)object).booleanValue());
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to retrieve variable value for ");
            stringBuilder.append(string);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a() {
        Object object;
        Object object2 = object = this.f;
        synchronized (object2) {
            Bundle bundle;
            if (this.d != null && (bundle = this.e) != null) {
                AppLovinSdkUtils.runOnUiThread((boolean)true, (Runnable)new Runnable((Bundle)bundle.clone()){
                    final /* synthetic */ Bundle a;
                    {
                        this.a = bundle;
                    }

                    public void run() {
                        VariableServiceImpl.this.d.onVariablesUpdate(this.a);
                    }
                });
                return;
            }
            return;
        }
    }

    public boolean getBoolean(String string) {
        return this.getBoolean(string, false);
    }

    public boolean getBoolean(String string, boolean bl) {
        return (Boolean)this.a(string, bl, Boolean.class);
    }

    public String getString(String string) {
        return this.getString(string, null);
    }

    public String getString(String string, String string2) {
        return (String)this.a(string, string2, String.class);
    }

    @Deprecated
    public void loadVariables() {
        if (this.a.d()) {
            if (this.b.compareAndSet(false, true)) {
                p p2 = new p(this.a, new p.a(){

                    public void a() {
                        VariableServiceImpl.this.b.set(false);
                    }
                });
                this.a.G().a((d)p2, r.b.c);
                return;
            }
            y.j("AppLovinVariableService", "Ignored explicit variables load. Service is already in the process of retrieving the latest set of variables.");
            return;
        }
        y.j("AppLovinVariableService", "The AppLovin SDK is waiting for the initial variables to be returned upon completing initialization.");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Deprecated
    public void setOnVariablesUpdateListener(AppLovinVariableService.OnVariablesUpdateListener onVariablesUpdateListener) {
        Object object;
        this.d = onVariablesUpdateListener;
        Object object2 = object = this.f;
        synchronized (object2) {
            if (onVariablesUpdateListener != null && this.e != null && this.c.compareAndSet(false, true)) {
                this.a.F();
                if (y.a()) {
                    this.a.F().b("AppLovinVariableService", "Setting initial listener");
                }
                this.a();
            }
            return;
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VariableService{variables=");
        stringBuilder.append((Object)this.e);
        stringBuilder.append(", listener=");
        stringBuilder.append((Object)this.d);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void updateVariables(JSONObject jSONObject) {
        Object object;
        this.a.F();
        if (y.a()) {
            y y2 = this.a.F();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Updating variables: ");
            stringBuilder.append((Object)jSONObject);
            stringBuilder.append("...");
            y2.b("AppLovinVariableService", stringBuilder.toString());
        }
        Object object2 = object = this.f;
        synchronized (object2) {
            this.e = JsonUtils.toBundle((JSONObject)jSONObject);
            this.a();
            this.a.a(com.applovin.impl.sdk.c.d.m, (Object)jSONObject.toString());
            return;
        }
    }

}

