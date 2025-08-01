/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$raw
 *  java.lang.CharSequence
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.applovin.impl.b.a;

import android.content.Context;
import android.text.TextUtils;
import com.applovin.impl.b.a.d;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.w;
import com.applovin.sdk.R;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class j {
    private static List<d> a(int n2, o o2) {
        IllegalStateException illegalStateException;
        String string = w.a((int)n2, (Context)o.au(), (o)o2);
        if (!TextUtils.isEmpty((CharSequence)string)) {
            JSONObject jSONObject = JsonUtils.jsonObjectFromJsonString(string, null);
            if (jSONObject != null) {
                JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "states", new JSONArray());
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                    arrayList.add((Object)d.a(JsonUtils.getJSONObject(jSONArray, i2, new JSONObject()), o2));
                }
                return arrayList;
            }
            throw new IllegalStateException("Unable to parse consent flow data! Please ensure that the AppLovin SDK resources are bundled correctly!");
        }
        illegalStateException = new IllegalStateException("Unable to retrieve consent flow data! Please ensure that the AppLovin SDK resources are bundled correctly!");
        throw illegalStateException;
    }

    public static List<d> a(o o2) {
        return j.a(R.raw.applovin_consent_flow_privacy_policy, o2);
    }

    public static List<d> b(o o2) {
        return j.a(R.raw.applovin_consent_flow_terms_of_service_and_privacy_policy, o2);
    }

    public static List<d> c(o o2) {
        return j.a(R.raw.applovin_consent_flow_gdpr, o2);
    }
}

