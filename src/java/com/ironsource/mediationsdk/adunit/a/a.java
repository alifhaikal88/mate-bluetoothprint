/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.impressionData.ImpressionData
 *  com.ironsource.mediationsdk.logger.IronLog
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.List
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.adunit.a;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.d.c;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class a {
    private String a = null;
    private String b = "";
    private JSONObject c = null;
    private String d = "";
    private int e = -1;
    private int f = -1;
    private int g = -1;
    private final List<String> h;
    private final List<String> i;
    private final List<String> j;
    private ImpressionData k;
    private boolean l;

    public a(String string) {
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = null;
        this.l = true;
        this.a = string;
    }

    public a(JSONObject jSONObject) {
        this(jSONObject, -1, null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public a(JSONObject jSONObject, int n2, JSONObject jSONObject2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        this.h = arrayList3 = new ArrayList();
        this.i = arrayList = new ArrayList();
        this.j = arrayList2 = new ArrayList();
        this.k = null;
        this.l = true;
        try {
            block10 : {
                String string;
                block9 : {
                    block8 : {
                        if (jSONObject.has("instance")) {
                            this.a = jSONObject.getString("instance");
                        }
                        if (!jSONObject.has("adMarkup")) break block8;
                        string = jSONObject.getString("adMarkup");
                        break block9;
                    }
                    if (!jSONObject.has("serverData")) break block10;
                    string = jSONObject.getJSONObject("serverData").toString();
                }
                this.b = string;
            }
            this.c = jSONObject.optJSONObject("adData");
            this.d = jSONObject.optString("price", "0");
            if (jSONObject.has("notifications")) {
                JSONObject jSONObject3 = jSONObject.getJSONObject("notifications");
                a.a(jSONObject3, "burl", (List<String>)arrayList3);
                a.a(jSONObject3, "lurl", (List<String>)arrayList);
                a.a(jSONObject3, "nurl", (List<String>)arrayList2);
            }
            this.k = new ImpressionData(c.a(jSONObject2, jSONObject.optJSONObject("armData")));
            JSONObject jSONObject4 = jSONObject.optJSONObject("order");
            this.e = n2;
            this.f = n2;
            this.g = n2;
            if (jSONObject4 != null) {
                int n3;
                this.f = n3 = jSONObject4.optInt("show", n2);
                this.g = jSONObject4.optInt("price", n3);
            }
            return;
        }
        catch (Exception exception) {
            this.l = false;
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder("exception ");
            stringBuilder.append(exception.getMessage());
            ironLog.error(stringBuilder.toString());
            return;
        }
    }

    public static int a(IronSource.AD_UNIT aD_UNIT) {
        if (aD_UNIT == IronSource.AD_UNIT.REWARDED_VIDEO) {
            return 1040;
        }
        if (aD_UNIT == IronSource.AD_UNIT.INTERSTITIAL) {
            return 1041;
        }
        if (aD_UNIT == IronSource.AD_UNIT.BANNER) {
            return 612;
        }
        if (aD_UNIT == IronSource.AD_UNIT.NATIVE_AD) {
            return 712;
        }
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("ad unit not supported - ");
        stringBuilder.append((Object)aD_UNIT);
        ironLog.warning(stringBuilder.toString());
        return 510;
    }

    private static void a(JSONObject jSONObject, String string, List<String> list) {
        if (jSONObject.has(string)) {
            list.addAll(c.a(jSONObject.getJSONArray(string)));
        }
    }

    public static int b(IronSource.AD_UNIT aD_UNIT) {
        if (aD_UNIT == IronSource.AD_UNIT.REWARDED_VIDEO) {
            return 1021;
        }
        if (aD_UNIT == IronSource.AD_UNIT.INTERSTITIAL) {
            return 1020;
        }
        if (aD_UNIT == IronSource.AD_UNIT.BANNER) {
            return 1019;
        }
        if (aD_UNIT == IronSource.AD_UNIT.NATIVE_AD) {
            return 1018;
        }
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("ad unit not supported - ");
        stringBuilder.append((Object)aD_UNIT);
        ironLog.warning(stringBuilder.toString());
        return 510;
    }

    public static int c(IronSource.AD_UNIT aD_UNIT) {
        if (aD_UNIT == IronSource.AD_UNIT.REWARDED_VIDEO) {
            return 1027;
        }
        if (aD_UNIT == IronSource.AD_UNIT.INTERSTITIAL) {
            return 1037;
        }
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("ad unit not supported - ");
        stringBuilder.append((Object)aD_UNIT);
        ironLog.warning(stringBuilder.toString());
        return 510;
    }

    public static int d(IronSource.AD_UNIT aD_UNIT) {
        if (aD_UNIT == IronSource.AD_UNIT.REWARDED_VIDEO) {
            return 1024;
        }
        if (aD_UNIT == IronSource.AD_UNIT.INTERSTITIAL) {
            return 1035;
        }
        if (aD_UNIT == IronSource.AD_UNIT.BANNER) {
            return 1044;
        }
        if (aD_UNIT == IronSource.AD_UNIT.NATIVE_AD) {
            return 1045;
        }
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("ad unit not supported - ");
        stringBuilder.append((Object)aD_UNIT);
        ironLog.warning(stringBuilder.toString());
        return 510;
    }

    public static int e(IronSource.AD_UNIT aD_UNIT) {
        if (aD_UNIT == IronSource.AD_UNIT.REWARDED_VIDEO) {
            return 1042;
        }
        if (aD_UNIT == IronSource.AD_UNIT.INTERSTITIAL) {
            return 1043;
        }
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("ad unit not supported - ");
        stringBuilder.append((Object)aD_UNIT);
        ironLog.warning(stringBuilder.toString());
        return 510;
    }

    public static int f(IronSource.AD_UNIT aD_UNIT) {
        if (aD_UNIT != IronSource.AD_UNIT.INTERSTITIAL && aD_UNIT != IronSource.AD_UNIT.REWARDED_VIDEO) {
            if (aD_UNIT == IronSource.AD_UNIT.BANNER) {
                return 604;
            }
            if (aD_UNIT == IronSource.AD_UNIT.NATIVE_AD) {
                return 704;
            }
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder stringBuilder = new StringBuilder("ad unit not supported - ");
            stringBuilder.append((Object)aD_UNIT);
            ironLog.warning(stringBuilder.toString());
            return 510;
        }
        return 524;
    }

    public ImpressionData a(String string) {
        ImpressionData impressionData = this.k;
        if (impressionData != null) {
            ImpressionData impressionData2 = new ImpressionData(impressionData);
            impressionData2.replaceMacroForPlacementWithValue("${PLACEMENT_NAME}", string);
            return impressionData2;
        }
        return null;
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public JSONObject c() {
        return this.c;
    }

    public String d() {
        return this.d;
    }

    public int e() {
        return this.f;
    }

    public int f() {
        return this.g;
    }

    public List<String> g() {
        return this.h;
    }

    public List<String> h() {
        return this.i;
    }

    public List<String> i() {
        return this.j;
    }

    public boolean j() {
        return this.l;
    }
}

