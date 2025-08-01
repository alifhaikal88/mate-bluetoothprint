/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.sdk.AppLovinSdk
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.reflect.Constructor
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Set
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation;

import android.text.TextUtils;
import com.applovin.impl.mediation.g;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapters.MediationAdapterBase;
import com.applovin.sdk.AppLovinSdk;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

public class f {
    private final Map<String, g> a = Collections.synchronizedMap((Map)new HashMap(16));
    private final o b;
    private final y c;
    private final Object d = new Object();
    private final Map<String, Class<? extends MaxAdapter>> e = new HashMap();
    private final Set<String> f = new HashSet();
    private final Object g = new Object();
    private final Set<a> h = new HashSet();

    public f(o o2) {
        if (o2 != null) {
            this.b = o2;
            this.c = o2.F();
            return;
        }
        throw new IllegalArgumentException("No sdk specified");
    }

    private g a(com.applovin.impl.mediation.a.f f2, Class<? extends MaxAdapter> class_, boolean bl) {
        try {
            Constructor constructor = class_.getConstructor(new Class[]{AppLovinSdk.class});
            Object[] arrobject = new Object[]{this.b.aA()};
            g g2 = new g(f2, (MediationAdapterBase)constructor.newInstance(arrobject), bl, this.b);
            return g2;
        }
        catch (Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to load adapter: ");
            stringBuilder.append((Object)f2);
            y.c("MediationAdapterManager", stringBuilder.toString(), throwable);
            return null;
        }
    }

    private Class<? extends MaxAdapter> a(String string2) {
        try {
            Class class_ = Class.forName((String)string2);
            if (MaxAdapter.class.isAssignableFrom(class_)) {
                return class_.asSubclass(MaxAdapter.class);
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" error: not an instance of '");
            stringBuilder.append(MaxAdapter.class.getName());
            stringBuilder.append("'.");
            y.j("MediationAdapterManager", stringBuilder.toString());
        }
        catch (Throwable throwable) {}
        return null;
    }

    g a(com.applovin.impl.mediation.a.f f2) {
        return this.a(f2, false);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    g a(com.applovin.impl.mediation.a.f f2, boolean bl) {
        g g2;
        Object object;
        if (f2 == null) {
            throw new IllegalArgumentException("No adapter spec specified");
        }
        String string2 = f2.ac();
        String string3 = f2.ab();
        if (TextUtils.isEmpty((CharSequence)string2)) {
            if (y.a()) {
                y y2 = this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("No adapter name provided for ");
                stringBuilder.append(string3);
                stringBuilder.append(", not loading the adapter ");
                y2.e("MediationAdapterManager", stringBuilder.toString());
            }
            return null;
        }
        if (TextUtils.isEmpty((CharSequence)string3)) {
            if (y.a()) {
                y y3 = this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to find default className for '");
                stringBuilder.append(string2);
                stringBuilder.append("'");
                y3.e("MediationAdapterManager", stringBuilder.toString());
            }
            return null;
        }
        if (bl && (g2 = (g)this.a.get((Object)string3)) != null) {
            return g2;
        }
        Object object2 = object = this.d;
        synchronized (object2) {
            if (!this.f.contains((Object)string3)) {
                Class class_;
                if (this.e.containsKey((Object)string3)) {
                    class_ = (Class)this.e.get((Object)string3);
                } else {
                    class_ = this.a(string3);
                    if (class_ == null) {
                        this.f.add((Object)string3);
                        return null;
                    }
                }
                g g3 = this.a(f2, (Class<? extends MaxAdapter>)class_, bl);
                if (g3 != null) {
                    if (y.a()) {
                        y y4 = this.c;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Loaded ");
                        stringBuilder.append(string2);
                        y4.b("MediationAdapterManager", stringBuilder.toString());
                    }
                    this.e.put((Object)string3, (Object)class_);
                    if (bl) {
                        this.a.put((Object)f2.ab(), (Object)g3);
                    }
                    return g3;
                }
                if (y.a()) {
                    y y5 = this.c;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Failed to load ");
                    stringBuilder.append(string2);
                    y5.e("MediationAdapterManager", stringBuilder.toString());
                }
                this.f.add((Object)string3);
                return null;
            }
            if (y.a()) {
                y y6 = this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Not attempting to load ");
                stringBuilder.append(string2);
                stringBuilder.append(" due to prior errors");
                y6.b("MediationAdapterManager", stringBuilder.toString());
            }
            return null;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Collection<String> a() {
        Object object;
        Object object2 = object = this.d;
        synchronized (object2) {
            HashSet hashSet = new HashSet(this.e.size());
            Iterator iterator = this.e.values().iterator();
            do {
                if (!iterator.hasNext()) {
                    return Collections.unmodifiableSet((Set)hashSet);
                }
                hashSet.add((Object)((Class)iterator.next()).getName());
            } while (true);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(String string2, String string3, com.applovin.impl.mediation.a.a a2) {
        Object object;
        Object object2 = object = this.g;
        synchronized (object2) {
            this.b.F();
            if (y.a()) {
                y y2 = this.b.F();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Adding ");
                stringBuilder.append(string2);
                stringBuilder.append(" to list of disabled adapters.");
                y2.e("MediationAdapterManager", stringBuilder.toString());
            }
            a a3 = new a(string2, string3, a2, this.b);
            this.h.add((Object)a3);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Collection<String> b() {
        Object object;
        Object object2 = object = this.d;
        synchronized (object2) {
            return Collections.unmodifiableSet(this.f);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Collection<JSONObject> c() {
        Object object;
        Object object2 = object = this.g;
        synchronized (object2) {
            ArrayList arrayList = new ArrayList(this.h.size());
            Iterator iterator = this.h.iterator();
            while (iterator.hasNext()) {
                arrayList.add((Object)((a)iterator.next()).a());
            }
            return arrayList;
        }
    }

    private static class a {
        private final String a;
        private final String b;
        private final MaxAdFormat c;
        private final JSONObject d;

        a(String string2, String string3, com.applovin.impl.mediation.a.a a2, o o2) {
            JSONObject jSONObject;
            this.a = string2;
            this.b = string3;
            this.d = jSONObject = new JSONObject();
            JsonUtils.putString(jSONObject, "class", string2);
            JsonUtils.putString(jSONObject, "operation", string3);
            if (a2 != null) {
                this.c = a2.getFormat();
                JsonUtils.putString(jSONObject, "format", a2.getFormat().getLabel());
                return;
            }
            this.c = null;
        }

        JSONObject a() {
            return this.d;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object != null) {
                if (this.getClass() != object.getClass()) {
                    return false;
                }
                a a2 = (a)object;
                if (!this.a.equals((Object)a2.a)) {
                    return false;
                }
                if (!this.b.equals((Object)a2.b)) {
                    return false;
                }
                MaxAdFormat maxAdFormat = this.c;
                MaxAdFormat maxAdFormat2 = a2.c;
                return !(maxAdFormat != null ? !maxAdFormat.equals((Object)maxAdFormat2) : maxAdFormat2 != null);
            }
            return false;
        }

        public int hashCode() {
            int n2 = 31 * (31 * this.a.hashCode() + this.b.hashCode());
            MaxAdFormat maxAdFormat = this.c;
            int n3 = maxAdFormat != null ? maxAdFormat.hashCode() : 0;
            return n2 + n3;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("DisabledAdapterInfo{className='");
            stringBuilder.append(this.a);
            stringBuilder.append('\'');
            stringBuilder.append(", operationTag='");
            stringBuilder.append(this.b);
            stringBuilder.append('\'');
            stringBuilder.append(", format=");
            stringBuilder.append((Object)this.c);
            stringBuilder.append('}');
            return stringBuilder.toString();
        }
    }

}

