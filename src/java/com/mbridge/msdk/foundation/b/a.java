/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.same.report.m
 *  java.lang.CharSequence
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.Comparator
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.b;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.b.b;
import com.mbridge.msdk.foundation.b.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.j;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.al;
import com.mbridge.msdk.foundation.tools.u;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

public class a {
    private static String b = "BaseCandidateCache";
    protected com.mbridge.msdk.foundation.db.c a;
    private String c;
    private JSONArray d;

    private String a(String string2, int n2, String string3, String string4) {
        if (!(TextUtils.isEmpty((CharSequence)string2) || string2.contains((CharSequence)"ca_sce") || string2.contains((CharSequence)"real_rid") || string2.contains((CharSequence)"real_bp"))) {
            if (al.b(string2) > 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append("&ca_sce=");
                stringBuilder.append(n2);
                stringBuilder.append("&real_rid=");
                stringBuilder.append(string3);
                stringBuilder.append("&real_bp=");
                stringBuilder.append(string4);
                return stringBuilder.toString();
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append("?ca_sce=");
            stringBuilder.append(n2);
            stringBuilder.append("&real_rid=");
            stringBuilder.append(string3);
            stringBuilder.append("&real_bp=");
            stringBuilder.append(string4);
            string2 = stringBuilder.toString();
        }
        return string2;
    }

    private String a(Map<Integer, String> map, int n2, String string2, String string3) {
        if (map != null) {
            if (map.size() == 0) {
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            try {
                for (Map.Entry entry : map.entrySet()) {
                    String string4 = (String)entry.getValue();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("sec", entry.getKey());
                    jSONObject.put("url", (Object)this.a(string4, n2, string2, string3));
                    jSONArray.put((Object)jSONObject);
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            if (jSONArray.length() == 0) {
                return null;
            }
            return jSONArray.toString();
        }
        return null;
    }

    private List<Map<Integer, String>> a(List<Map<Integer, String>> list, int n2, String string2, String string3) {
        if (list != null) {
            if (list.size() == 0) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < list.size(); ++i2) {
                Map map = (Map)list.get(i2);
                if (map == null || map.size() <= 0) continue;
                for (Map.Entry entry : map.entrySet()) {
                    String string4 = (String)entry.getValue();
                    map.put(entry.getKey(), (Object)this.a(string4, n2, string2, string3));
                }
                arrayList.add((Object)map);
            }
            return arrayList;
        }
        return list;
    }

    private String[] a(String[] arrstring, int n2, String string2, String string3) {
        if (arrstring != null) {
            if (arrstring.length == 0) {
                return arrstring;
            }
            String[] arrstring2 = new String[arrstring.length];
            for (int i2 = 0; i2 < arrstring.length; ++i2) {
                arrstring2[i2] = this.a(arrstring[i2], n2, string2, string3);
            }
            return arrstring2;
        }
        return arrstring;
    }

    private List<String> b(List<String> list, int n2, String string2, String string3) {
        if (list != null) {
            if (list.size() == 0) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < list.size(); ++i2) {
                arrayList.add((Object)this.a((String)list.get(i2), n2, string2, string3));
            }
            return arrayList;
        }
        return list;
    }

    public final c a() {
        c c2;
        block5 : {
            c2 = new c();
            JSONArray jSONArray = this.d;
            if (jSONArray == null) break block5;
            if (jSONArray.length() == 0) break block5;
            if (this.a == null) {
                c2.a("db error");
                c2.a(c.d);
                return c2;
            }
        }
        try {
            c2.a("setting config is null");
            c2.a(c.b);
            return c2;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return c2;
    }

    public final List<b> a(int n2) {
        com.mbridge.msdk.foundation.db.c c2;
        com.mbridge.msdk.foundation.db.c c3;
        if (n2 >= 0 && (c2 = this.a) != null) {
            c2.a(this.c, n2);
        }
        if ((c3 = this.a) != null) {
            return c3.a(this.c);
        }
        return null;
    }

    public final void a(String string2) {
        this.c = string2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(String string2, String string3, int n2, String string4) {
        try {
            if (this.a == null) {
                return;
            }
            if (TextUtils.isEmpty((CharSequence)string4)) {
                return;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
        if (n2 == 1) {
            this.a.a(string3, string2, this.c, n2);
            return;
        }
        if (n2 == 2) {
            this.a.a(this.c, string3, string2);
            return;
        }
        if (n2 == 3) {
            this.a.b(string3, string2, this.c);
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void a(List<a> list, int n2) {
        int n3;
        List list2;
        if (list == null) return;
        if (list.size() <= 0) return;
        Collections.sort(list, (Comparator)new Comparator<a>(){

            public final /* synthetic */ int compare(Object object, Object object2) {
                a a2 = (a)object;
                a a3 = (a)object2;
                return Double.compare((double)a2.a, (double)a3.a);
            }
        });
        int n4 = list.size() - n2;
        if (n4 <= 0) return;
        try {
            list2 = list.subList(0, n4);
            if (this.a == null) return;
            int n5 = list2.size();
            n3 = 0;
            if (n5 <= 0) return;
        }
        catch (Exception exception) {
            aa.a(b, exception);
        }
        do {
            if (n3 >= list2.size()) return;
            b b2 = ((a)list2.get(n3)).b;
            this.a.a(this.c, b2.a(), b2.b());
            ++n3;
        } while (true);
    }

    public final void a(List<CampaignEx> list, String string2) {
        if (list != null) {
            com.mbridge.msdk.foundation.db.c c2;
            double d2;
            if (list.size() == 0) {
                return;
            }
            String string3 = ((CampaignEx)list.get(0)).getEcppv();
            if (TextUtils.isEmpty((CharSequence)string3)) {
                return;
            }
            String string4 = u.b(string3);
            if (TextUtils.isEmpty((CharSequence)string4)) {
                return;
            }
            try {
                d2 = Double.parseDouble((String)string4);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            if (d2 <= 0.0) {
                return;
            }
            JSONObject jSONObject = this.e(this.b(string2));
            int n2 = 20;
            if (jSONObject != null) {
                n2 = jSONObject.optInt("max_cache_num", n2);
            }
            if ((c2 = this.a) != null && n2 > 0) {
                c2.a(list, this.c);
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(List<CampaignEx> list, String string2, String string3, int n2, String string4, int n3, double d2) {
        if (list == null) return;
        {
            try {
                if (list.size() <= 0) return;
                {
                    for (int i2 = 0; i2 < list.size(); ++i2) {
                        CampaignEx campaignEx = (CampaignEx)list.get(i2);
                        campaignEx.setReadyState(0);
                        campaignEx.setNLRid(string2);
                        campaignEx.setNRid(string3);
                        campaignEx.setErrReasonByDefaultAd(string4);
                        campaignEx.setErrTypeByDefaultAd(n2);
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(d2);
                        stringBuilder.append("");
                        String string5 = u.a(stringBuilder.toString());
                        campaignEx.setNoticeUrl(this.a(campaignEx.getNoticeUrl(), n3, string3, string5));
                        campaignEx.setClickURL(this.a(campaignEx.getClickURL(), n3, string3, string5));
                        campaignEx.setImpressionURL(this.a(campaignEx.getImpressionURL(), n3, string3, string5));
                        campaignEx.setOnlyImpressionURL(this.a(campaignEx.getOnlyImpressionURL(), n3, string3, string5));
                        campaignEx.setAdvImp(this.a((Map<Integer, String>)campaignEx.getAdvImpList(), n3, string3, string5));
                        j j2 = campaignEx.getNativeVideoTracking();
                        if (j2 != null) {
                            j2.k(this.a(j2.l(), n3, string3, string5));
                            j2.c(this.a(j2.c(), n3, string3, string5));
                            j2.o(this.a(j2.p(), n3, string3, string5));
                            j2.s(this.a(j2.t(), n3, string3, string5));
                            j2.a(this.a(j2.a(), n3, string3, string5));
                            j2.b(this.a(j2.b(), n3, string3, string5));
                            j2.r(this.a(j2.s(), n3, string3, string5));
                            j2.u(this.a(j2.v(), n3, string3, string5));
                            j2.t(this.a(j2.v(), n3, string3, string5));
                            j2.v(this.a(j2.w(), n3, string3, string5));
                            j2.h(this.a(j2.h(), n3, string3, string5));
                            j2.p(this.a(j2.q(), n3, string3, string5));
                            j2.q(this.a(j2.r(), n3, string3, string5));
                            j2.n(this.a(j2.o(), n3, string3, string5));
                            j2.e(this.a(j2.e(), n3, string3, string5));
                            j2.f(this.a(j2.f(), n3, string3, string5));
                            j2.g(this.a(j2.g(), n3, string3, string5));
                            j2.i(this.a(j2.j(), n3, string3, string5));
                            j2.j(this.a(j2.k(), n3, string3, string5));
                            j2.l(this.a(j2.m(), n3, string3, string5));
                            j2.a(this.a(j2.i(), n3, string3, string5));
                            j2.d(this.a(j2.d(), n3, string3, string5));
                            j2.m(this.a(j2.n(), n3, string3, string5));
                            campaignEx.setNativeVideoTracking(j2);
                            campaignEx.setNativeVideoTrackingString(CampaignEx.object2TrackingStr((j)j2));
                        }
                        campaignEx.setPv_urls(this.b((List<String>)campaignEx.getPv_urls(), n3, string3, string5));
                    }
                    if (list.size() == 1) {
                        m.a().a((CampaignEx)list.get(0));
                        return;
                    }
                    m.a().b(list);
                    return;
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public final void a(JSONArray jSONArray) {
        this.d = jSONArray;
    }

    public final String b(String string2) {
        c c2 = this.d(string2);
        if (c2 != null && c2.a() != c.d) {
            if (c2.a() == c.b) {
                return "";
            }
            String[] arrstring = u.b(string2.split("_")[3]).split("\\|");
            if (arrstring.length > 1) {
                return arrstring[1];
            }
        }
        return "";
    }

    public final double c(String string2) {
        c c2 = this.d(string2);
        if (c2 != null && c2.a() != c.d) {
            if (c2.a() == c.b) {
                return -1.0;
            }
            try {
                String[] arrstring = u.b(string2.split("_")[3]).split("\\|");
                if (arrstring.length > 0) {
                    double d2 = Double.parseDouble((String)arrstring[0]);
                    return d2;
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        return -1.0;
    }

    public final c d(String string2) {
        c c2 = new c();
        if (!TextUtils.isEmpty((CharSequence)string2) && string2.split("_").length > 3 && !TextUtils.isEmpty((CharSequence)string2.split("_")[3])) {
            JSONArray jSONArray = this.d;
            if (jSONArray != null && jSONArray.length() != 0) {
                String string3 = u.b(string2.split("_")[3]);
                if (TextUtils.isEmpty((CharSequence)string3)) {
                    c2.a("bid token exception:decode error");
                    c2.a(c.b);
                    return c2;
                }
                if (string3.split("\\|").length == 0) {
                    c2.a("bid token can not get bid price");
                    c2.a(c.b);
                    return c2;
                }
                if (TextUtils.isEmpty((CharSequence)this.c)) {
                    c2.a("unitId is empty");
                    c2.a(c.d);
                }
                return c2;
            }
            c2.a("config is empty");
            c2.a(c.b);
            return c2;
        }
        c2.a("bid token exception");
        c2.a(c.b);
        return c2;
    }

    public final JSONObject e(String string2) {
        JSONArray jSONArray = this.d;
        if (jSONArray != null) {
            if (jSONArray.length() > 1) {
                boolean bl = TextUtils.isEmpty((CharSequence)string2);
                if (!bl) {
                    for (int i2 = 0; i2 < this.d.length(); ++i2) {
                        JSONObject jSONObject = this.d.optJSONObject(i2);
                        if (jSONObject == null) continue;
                        try {
                            boolean bl2 = string2.equals((Object)jSONObject.getString("g"));
                            if (!bl2) continue;
                            return jSONObject;
                        }
                        catch (Exception exception) {
                            exception.printStackTrace();
                        }
                    }
                }
            } else {
                return this.d.optJSONObject(0);
            }
        }
        return null;
    }

    public static final class a {
        private double a;
        private b b;

        public a(double d2, b b2) {
            this.a = d2;
            this.b = b2;
        }

        public final b a() {
            return this.b;
        }
    }

}

