/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$OnSharedPreferenceChangeListener
 *  android.preference.PreferenceManager
 *  com.applovin.impl.sdk.c.d
 *  com.applovin.impl.sdk.c.e
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.CollectionUtils
 *  com.applovin.impl.sdk.utils.StringUtils
 *  com.applovin.impl.sdk.y
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Iterator
 *  java.util.List
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.applovin.impl.b.b;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.applovin.impl.b.b.b;
import com.applovin.impl.b.b.c;
import com.applovin.impl.sdk.c.d;
import com.applovin.impl.sdk.c.e;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

public class a
implements SharedPreferences.OnSharedPreferenceChangeListener {
    private final o a;
    private Integer b;
    private Integer c;
    private String d;
    private final List<c> e;

    public a(o o2) {
        ArrayList arrayList;
        this.e = arrayList = new ArrayList();
        this.a = o2;
        e e2 = o2.N();
        SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences((Context)o.au());
        sharedPreferences.registerOnSharedPreferenceChangeListener((SharedPreferences.OnSharedPreferenceChangeListener)this);
        this.b = (Integer)e2.b(d.w, null, sharedPreferences);
        this.d = (String)e2.b(d.x, null, sharedPreferences);
        this.c = (Integer)e.a((String)d.y.a(), null, Integer.class, (SharedPreferences)sharedPreferences);
        arrayList.add((Object)new c(this.f()));
    }

    private String a(Integer n2) {
        if (n2 == null) {
            return null;
        }
        int n3 = n2;
        if (n3 != 2) {
            if (n3 != 3) {
                if (n3 != 5) {
                    if (n3 != 6) {
                        if (n3 != 7) {
                            switch (n3) {
                                default: {
                                    return null;
                                }
                                case 348: {
                                    return "Outfit7 CMP";
                                }
                                case 309: {
                                    return "Kleinanzeigen CMP";
                                }
                                case 306: {
                                    return "mobile.de CMP";
                                }
                                case 303: {
                                    return "Impala CMP";
                                }
                                case 300: {
                                    return "Google consent management solutions";
                                }
                                case 123: {
                                    return "Iubenda CMP";
                                }
                                case 90: {
                                    return "Commanders ACT CMP";
                                }
                                case 76: {
                                    return "Sibbo CMP";
                                }
                                case 31: {
                                    return "Consentmanager CMP";
                                }
                                case 28: {
                                    return "Onetrust / Cookiepro CMP";
                                }
                                case 21: {
                                    return "Traffective CMP";
                                }
                                case 10: 
                            }
                            return "Quantcast Choices CMP";
                        }
                        return "Didomi CMP";
                    }
                    return "Sourcepoint Dialogue CMP";
                }
                return "Usercentrics CMP";
            }
            return "Liveramp CMP";
        }
        return "SFBX CMP";
    }

    private String a(String string2, String string3) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\n");
        stringBuilder.append(string2);
        stringBuilder.append(" - ");
        stringBuilder.append(string3);
        return stringBuilder.toString();
    }

    private JSONObject f() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", 755);
            jSONObject.put("name", (Object)"Google Advertising Products\n(AdMob / Google Ad Manager)");
            Object[] arrobject = new Integer[]{1, 3, 4};
            jSONObject.put("purposes", (Object)CollectionUtils.toJSONArray((List)Arrays.asList((Object[])arrobject)));
            Object[] arrobject2 = new Integer[]{2, 7, 9, 10};
            jSONObject.put("legIntPurposes", (Object)CollectionUtils.toJSONArray((List)Arrays.asList((Object[])arrobject2)));
            Object[] arrobject3 = new Integer[]{2, 7, 9, 10};
            jSONObject.put("flexiblePurposes", (Object)CollectionUtils.toJSONArray((List)Arrays.asList((Object[])arrobject3)));
            Object[] arrobject4 = new Integer[]{1, 2, 3, 4, 7, 9, 10};
            jSONObject.put("personalizedAdPurposes", (Object)CollectionUtils.toJSONArray((List)Arrays.asList((Object[])arrobject4)));
            Object[] arrobject5 = new Integer[]{1, 2, 7, 9, 10};
            jSONObject.put("nonPersonalizedAdPurposes", (Object)CollectionUtils.toJSONArray((List)Arrays.asList((Object[])arrobject5)));
            Object[] arrobject6 = new Integer[]{2, 7, 9, 10};
            jSONObject.put("limitedAdPurposes", (Object)CollectionUtils.toJSONArray((List)Arrays.asList((Object[])arrobject6)));
            return jSONObject;
        }
        catch (JSONException jSONException) {
            return new JSONObject();
        }
    }

    private void g() {
        this.b = null;
        this.c = null;
        this.d = null;
        Iterator iterator = this.e.iterator();
        while (iterator.hasNext()) {
            ((c)iterator.next()).b();
        }
    }

    public String a() {
        return this.a(this.b);
    }

    public String b() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.a("CMP Name", this.a()));
        stringBuilder.append(this.a("IABTCF_TCString", this.d));
        stringBuilder.append(this.a("IABTCF_gdprApplies", String.valueOf((Object)this.c)));
        return stringBuilder.toString();
    }

    public Integer c() {
        return this.c;
    }

    public String d() {
        return this.d;
    }

    public List<c> e() {
        return this.e;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String string2) {
        String string3;
        if (string2 == null) {
            this.a.F();
            if (y.a()) {
                this.a.F().b("TcfManager", "SharedPreferences are cleared - setting all stored TC data to null");
            }
            this.g();
            return;
        }
        if (string2.equals((Object)d.w.a())) {
            Integer n2;
            this.b = n2 = (Integer)e.a((String)string2, null, Integer.class, (SharedPreferences)sharedPreferences);
            string3 = String.valueOf((Object)n2);
        } else if (string2.equals((Object)d.y.a())) {
            Integer n3;
            this.c = n3 = (Integer)e.a((String)string2, null, Integer.class, (SharedPreferences)sharedPreferences);
            string3 = String.valueOf((Object)n3);
        } else if (string2.equals((Object)d.x.a())) {
            this.d = string3 = (String)e.a((String)string2, null, String.class, (SharedPreferences)sharedPreferences);
        } else if (string2.equals((Object)d.A.a())) {
            string3 = (String)e.a((String)string2, null, String.class, (SharedPreferences)sharedPreferences);
            Iterator iterator = this.e.iterator();
            while (iterator.hasNext()) {
                ((c)iterator.next()).a(string3);
            }
        } else if (string2.equals((Object)d.B.a())) {
            string3 = (String)e.a((String)string2, null, String.class, (SharedPreferences)sharedPreferences);
            Iterator iterator = this.e.iterator();
            while (iterator.hasNext()) {
                ((c)iterator.next()).b(string3);
            }
        } else if (string2.equals((Object)d.C.a())) {
            string3 = (String)e.a((String)string2, null, String.class, (SharedPreferences)sharedPreferences);
            Iterator iterator = this.e.iterator();
            while (iterator.hasNext()) {
                ((c)iterator.next()).c(string3);
            }
        } else if (string2.equals((Object)d.D.a())) {
            string3 = (String)e.a((String)string2, null, String.class, (SharedPreferences)sharedPreferences);
            Iterator iterator = this.e.iterator();
            while (iterator.hasNext()) {
                ((c)iterator.next()).d(string3);
            }
        } else {
            int n4;
            if (!string2.contains((CharSequence)"IABTCF_PublisherRestrictions")) return;
            string3 = (String)e.a((String)string2, null, String.class, (SharedPreferences)sharedPreferences);
            String string4 = string2.replace((CharSequence)"IABTCF_PublisherRestrictions", (CharSequence)"");
            if (StringUtils.isNumeric((String)string4) && b.b.a.l <= (n4 = Integer.parseInt((String)string4)) && n4 <= b.b.values().length) {
                Iterator iterator = this.e.iterator();
                while (iterator.hasNext()) {
                    ((c)iterator.next()).a(n4, string3);
                }
            }
        }
        this.a.F();
        if (y.a()) {
            y y2 = this.a.F();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("SharedPreference entry updated - key: ");
            stringBuilder.append(string2);
            stringBuilder.append(", value: ");
            stringBuilder.append(string3);
            y2.b("TcfManager", stringBuilder.toString());
        }
        this.a.k();
    }
}

