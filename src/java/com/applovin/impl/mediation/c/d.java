/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.net.Uri$Builder
 *  com.applovin.impl.sdk.c.a
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.network.j
 *  com.applovin.impl.sdk.network.j$a
 *  com.applovin.impl.sdk.network.k
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.MaxError
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation.c;

import android.net.Uri;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.a.f;
import com.applovin.impl.sdk.c.a;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.network.j;
import com.applovin.impl.sdk.network.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.w;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.adapter.MaxAdapterError;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

public class d
extends com.applovin.impl.sdk.e.d {
    private final String a;
    private final String b;
    private final f c;
    private final Map<String, String> d;
    private final Map<String, String> e;
    private final MaxError i;

    public d(String string2, Map<String, String> map, MaxError maxError, f f2, o o2, boolean bl) {
        super("TaskFireMediationPostbacks", o2);
        this.a = string2;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append("_urls");
        this.b = stringBuilder.toString();
        this.d = w.a(map, (o)o2);
        Object object = maxError != null ? maxError : new MaxErrorImpl(-1);
        this.i = object;
        this.c = f2;
        HashMap hashMap = new HashMap(7);
        hashMap.put((Object)"AppLovin-Event-Type", (Object)string2);
        if (bl) {
            hashMap.put((Object)"AppLovin-Ad-Network-Name", (Object)f2.ac());
        }
        if (f2 instanceof com.applovin.impl.mediation.a.a) {
            com.applovin.impl.mediation.a.a a2 = (com.applovin.impl.mediation.a.a)f2;
            hashMap.put((Object)"AppLovin-Ad-Unit-Id", (Object)a2.getAdUnitId());
            hashMap.put((Object)"AppLovin-Ad-Format", (Object)a2.getFormat().getLabel());
            if (bl) {
                hashMap.put((Object)"AppLovin-Third-Party-Ad-Placement-ID", (Object)a2.x());
            }
        }
        if (maxError != null) {
            hashMap.put((Object)"AppLovin-Error-Code", (Object)String.valueOf((int)maxError.getCode()));
            hashMap.put((Object)"AppLovin-Error-Message", (Object)maxError.getMessage());
        }
        this.e = hashMap;
    }

    private String a(String string2, MaxError maxError) {
        int n2;
        String string3;
        if (maxError instanceof MaxAdapterError) {
            MaxAdapterError maxAdapterError = (MaxAdapterError)maxError;
            n2 = maxAdapterError.getMediatedNetworkErrorCode();
            string3 = maxAdapterError.getMediatedNetworkErrorMessage();
        } else {
            n2 = 0;
            string3 = "";
        }
        return string2.replace((CharSequence)"{ERROR_CODE}", (CharSequence)String.valueOf((int)maxError.getCode())).replace((CharSequence)"{ERROR_MESSAGE}", (CharSequence)StringUtils.encodeUriString(maxError.getMessage())).replace((CharSequence)"{THIRD_PARTY_SDK_ERROR_CODE}", (CharSequence)String.valueOf((int)n2)).replace((CharSequence)"{THIRD_PARTY_SDK_ERROR_MESSAGE}", (CharSequence)StringUtils.encodeUriString(string3));
    }

    private Map<String, String> a() {
        String string2 = (String)this.f.a(a.i);
        try {
            Map<String, String> map = JsonUtils.toStringMap(new JSONObject(string2));
            return map;
        }
        catch (JSONException jSONException) {
            return Collections.EMPTY_MAP;
        }
    }

    private void a(String string2, Map<String, Object> map) {
        j j2 = j.p().c(string2).b("POST").b(this.e).a(false).c(map).b(((Boolean)this.f.a(a.ab)).booleanValue()).a();
        this.d().ai().a(j2);
    }

    private String b(String string2, Map<String, String> map) {
        for (String string3 : map.keySet()) {
            string2 = string2.replace((CharSequence)string3, (CharSequence)StringUtils.emptyIfNull((String)map.get((Object)string3)));
        }
        return string2;
    }

    public void run() {
        List<String> list = this.c.g(this.b);
        Map<String, String> map = this.a();
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            Uri uri = Uri.parse((String)this.a(this.b((String)iterator.next(), this.d), this.i));
            Uri.Builder builder = uri.buildUpon().clearQuery();
            HashMap hashMap = new HashMap(map.size());
            for (String string2 : uri.getQueryParameterNames()) {
                String string3 = uri.getQueryParameter(string2);
                if (map.containsKey((Object)string3)) {
                    hashMap.put((Object)string2, (Object)this.c.h((String)map.get((Object)string3)));
                    continue;
                }
                builder.appendQueryParameter(string2, string3);
            }
            this.a(builder.build().toString(), (Map<String, Object>)hashMap);
        }
    }
}

