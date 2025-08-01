/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.net.Uri
 *  android.text.TextUtils
 *  com.mbridge.msdk.c.a
 *  com.mbridge.msdk.c.b
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.e.d
 *  com.mbridge.msdk.foundation.same.report.h
 *  com.mbridge.msdk.foundation.same.report.i
 *  com.mbridge.msdk.foundation.same.report.t
 *  com.mbridge.msdk.foundation.same.report.u
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.same.net.f;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.c.c;
import com.mbridge.msdk.e.a.a.g;
import com.mbridge.msdk.e.o;
import com.mbridge.msdk.e.t;
import com.mbridge.msdk.e.v;
import com.mbridge.msdk.e.w;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.report.h;
import com.mbridge.msdk.foundation.same.report.i;
import com.mbridge.msdk.foundation.same.report.u;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

public final class d {
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;
    public String F;
    public String G;
    public String H;
    public String I;
    public String J;
    public String K;
    public String L;
    public int M;
    public int N;
    public boolean O;
    public ArrayList<String> P;
    public ArrayList<String> Q;
    private final String R = "RequestUrlUtil";
    private boolean S = true;
    private int T = 0;
    private String U = "/batchPaidEvent";
    private String V = "";
    private String W;
    private String X;
    private String Y;
    private String Z;
    public String a;
    private String aa;
    private String ab;
    private String ac;
    private String ad;
    private String ae;
    private String af;
    private String ag;
    private String ah;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public int q;
    public String r;
    public String s;
    public String t;
    public String u;
    public String v;
    public String w;
    public String x;
    public String y;
    public String z;

    private d() {
        this.W = DomainNameUtils.getInstance().DEFAULT_HB_HOST;
        this.a = DomainNameUtils.getInstance().DEFAULT_HOST_ANALYTICS;
        this.b = DomainNameUtils.getInstance().DEFAULT_HOST_REVENUE_DEFAULT;
        this.c = DomainNameUtils.getInstance().DEFAULT_HOST_MONITOR_DEFAULT;
        this.d = DomainNameUtils.getInstance().DEFAULT_HOST_API;
        this.e = DomainNameUtils.getInstance().DEFAULT_HOST_SETTING;
        this.f = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_SETTING;
        this.g = DomainNameUtils.getInstance().DEFAULT_HOST_APPLETS;
        this.h = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_ANALYTICS;
        this.i = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_REVENUE;
        this.j = DomainNameUtils.getInstance().DEFAULT_HOST_PRIVACY;
        this.k = DomainNameUtils.getInstance().DEFAULT_HOST_TCP_MONITOR;
        this.l = 9377;
        this.m = 9988;
        this.n = 9377;
        this.o = 9377;
        this.p = false;
        this.q = 1;
        this.X = "/bid";
        this.Y = "/load";
        this.Z = "/openapi/ad/v3";
        this.aa = "/openapi/ad/v4";
        this.ab = "/openapi/ad/v5";
        this.ac = "/image";
        this.ad = "/mapping";
        this.ae = "/setting";
        this.af = "/sdk/customid";
        this.ag = "/rewardsetting";
        this.ah = "/appwall/setting";
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.W);
        stringBuilder.append(this.X);
        this.r = stringBuilder.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(this.W);
        stringBuilder2.append(this.Y);
        this.s = stringBuilder2.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(this.d);
        stringBuilder3.append(this.Z);
        this.t = stringBuilder3.toString();
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append(this.d);
        stringBuilder4.append(this.aa);
        this.u = stringBuilder4.toString();
        StringBuilder stringBuilder5 = new StringBuilder();
        stringBuilder5.append(this.d);
        stringBuilder5.append(this.ab);
        this.v = stringBuilder5.toString();
        StringBuilder stringBuilder6 = new StringBuilder();
        stringBuilder6.append(this.d);
        stringBuilder6.append(this.ac);
        this.w = stringBuilder6.toString();
        StringBuilder stringBuilder7 = new StringBuilder();
        stringBuilder7.append(this.e);
        stringBuilder7.append(this.ae);
        this.x = stringBuilder7.toString();
        StringBuilder stringBuilder8 = new StringBuilder();
        stringBuilder8.append(this.e);
        stringBuilder8.append(this.af);
        this.y = stringBuilder8.toString();
        StringBuilder stringBuilder9 = new StringBuilder();
        stringBuilder9.append(this.e);
        stringBuilder9.append(this.ag);
        this.z = stringBuilder9.toString();
        StringBuilder stringBuilder10 = new StringBuilder();
        stringBuilder10.append(this.e);
        stringBuilder10.append(this.ad);
        this.A = stringBuilder10.toString();
        StringBuilder stringBuilder11 = new StringBuilder();
        stringBuilder11.append(this.e);
        stringBuilder11.append(this.ah);
        this.B = stringBuilder11.toString();
        StringBuilder stringBuilder12 = new StringBuilder();
        stringBuilder12.append(this.f);
        stringBuilder12.append(this.ae);
        this.C = stringBuilder12.toString();
        StringBuilder stringBuilder13 = new StringBuilder();
        stringBuilder13.append(this.f);
        stringBuilder13.append(this.af);
        this.D = stringBuilder13.toString();
        StringBuilder stringBuilder14 = new StringBuilder();
        stringBuilder14.append(this.f);
        stringBuilder14.append(this.ag);
        this.E = stringBuilder14.toString();
        StringBuilder stringBuilder15 = new StringBuilder();
        stringBuilder15.append(this.f);
        stringBuilder15.append(this.ad);
        this.F = stringBuilder15.toString();
        StringBuilder stringBuilder16 = new StringBuilder();
        stringBuilder16.append(this.f);
        stringBuilder16.append(this.ah);
        this.G = stringBuilder16.toString();
        StringBuilder stringBuilder17 = new StringBuilder();
        stringBuilder17.append(this.b);
        stringBuilder17.append(this.U);
        this.H = stringBuilder17.toString();
        StringBuilder stringBuilder18 = new StringBuilder();
        stringBuilder18.append(this.b);
        stringBuilder18.append(this.V);
        this.I = stringBuilder18.toString();
        this.J = DomainNameUtils.getInstance().DEFAULT_URL_ROVER_OFFER;
        this.K = DomainNameUtils.getInstance().DEFAULT_URL_ROVER_REPORT;
        this.L = DomainNameUtils.getInstance().DEFAULT_CDN_SPARE_SETTING_URL;
        this.M = 0;
        this.N = 0;
        this.O = false;
        this.P = DomainNameUtils.getInstance().SPARE_SETTING_HOST;
        this.Q = DomainNameUtils.getInstance().SPARE_TCP_SETTING_HOST;
    }

    public static d a() {
        return a.a;
    }

    private boolean a(String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return false;
        }
        return Pattern.compile((String)"(https|http)://[-A-Za-z0-9{}+&@#/%?=~_|!:,.;]+[-A-Za-z0-9+&@#/%=~_|]").matcher((CharSequence)string2.trim()).matches();
    }

    private String b(String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return "";
        }
        try {
            String string3 = Uri.parse((String)string2).getHost();
            return string3;
        }
        catch (Throwable throwable) {
            aa.d("RequestUrlUtil", throwable.getMessage());
            return "";
        }
    }

    public final String a(String string2, int n2) {
        try {
            if (!TextUtils.isEmpty((CharSequence)string2)) {
                String[] arrstring = string2.split("_");
                if (arrstring.length > 1) {
                    return this.a(true, arrstring[1]);
                }
                String string3 = this.a(true, "");
                return string3;
            }
        }
        catch (Exception exception) {
            aa.d("RequestUrlUtil", exception.getMessage());
        }
        if (n2 % 2 == 0) {
            return this.v;
        }
        return this.t;
    }

    public final String a(boolean bl, String string2) {
        if (bl) {
            if (this.s.contains((CharSequence)"{}") && !TextUtils.isEmpty((CharSequence)string2)) {
                String string3 = this.s;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append("-");
                return string3.replace((CharSequence)"{}", (CharSequence)stringBuilder.toString());
            }
            return this.s.replace((CharSequence)"{}", (CharSequence)"");
        }
        return this.r.replace((CharSequence)"{}", (CharSequence)"");
    }

    public final void a(int n2) {
        this.T = n2;
    }

    public final int b() {
        return this.T;
    }

    public final void c() {
        c c2 = com.mbridge.msdk.c.d.a().b(b.d().h());
        if (c2 != null) {
            String string2;
            HashMap hashMap;
            com.mbridge.msdk.c.b b2;
            String string3;
            com.mbridge.msdk.c.a a2 = c2.h();
            if (a2 != null) {
                this.i = a2.c();
                this.m = a2.d();
                this.b = a2.b();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.b);
                stringBuilder.append(this.U);
                this.H = stringBuilder.toString();
            }
            if ((b2 = c2.g()) != null) {
                com.mbridge.msdk.c.b b3;
                this.k = b2.b();
                this.o = b2.c();
                this.c = b2.a();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.c);
                stringBuilder.append(this.V);
                this.I = stringBuilder.toString();
                if (c2 != null && (b3 = c2.g()) != null && b3.e() != 1) {
                    int n2 = ac.a().a("monitor", "type", ac.a().a("t_r_t", 0));
                    if (n2 != 0 && n2 != 1) {
                        n2 = 0;
                    }
                    w.a a3 = new w.a().a((com.mbridge.msdk.e.d)new i()).a((v)new u());
                    o o2 = n2 == 1 ? new o((com.mbridge.msdk.e.a.a.a)new com.mbridge.msdk.foundation.same.report.t(2), a.a().k, a.a().o) : new o(new g(), a.a().I, 0);
                    w w2 = a3.a(n2, o2).e(ac.a().a("t_m_e_t", 604800000)).a(ac.a().a("t_m_e_s", 50)).d(ac.a().a("t_m_r_c", 50)).b(ac.a().a("t_m_t", 15000)).c(ac.a().a("t_m_r_t_s", 2)).a();
                    t.a().a(b.d().g(), w2, 1000 * b3.d(), h.c());
                }
            }
            boolean bl = c2.aK() == 2;
            this.p = bl;
            this.q = c2.aK();
            this.S = true ^ c2.i(2);
            if (c2.aE() != null && c2.aE().size() > 0 && (hashMap = c2.aE()) != null && hashMap.size() > 0) {
                if (hashMap.containsKey((Object)"v") && !TextUtils.isEmpty((CharSequence)((CharSequence)hashMap.get((Object)"v"))) && this.a((String)hashMap.get((Object)"v"))) {
                    this.d = (String)hashMap.get((Object)"v");
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(this.d);
                    stringBuilder.append(this.Z);
                    this.t = stringBuilder.toString();
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(this.d);
                    stringBuilder2.append(this.aa);
                    this.u = stringBuilder2.toString();
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(this.d);
                    stringBuilder3.append(this.ab);
                    this.v = stringBuilder3.toString();
                    StringBuilder stringBuilder4 = new StringBuilder();
                    stringBuilder4.append(this.d);
                    stringBuilder4.append(this.ac);
                    this.w = stringBuilder4.toString();
                }
                if (hashMap.containsKey((Object)"hb") && !TextUtils.isEmpty((CharSequence)((CharSequence)hashMap.get((Object)"hb"))) && this.a((String)hashMap.get((Object)"hb"))) {
                    this.W = (String)hashMap.get((Object)"hb");
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(this.W);
                    stringBuilder.append(this.X);
                    this.r = stringBuilder.toString();
                    StringBuilder stringBuilder5 = new StringBuilder();
                    stringBuilder5.append(this.W);
                    stringBuilder5.append(this.Y);
                    this.s = stringBuilder5.toString();
                }
                if (hashMap.containsKey((Object)"lg") && !TextUtils.isEmpty((CharSequence)((CharSequence)hashMap.get((Object)"lg")))) {
                    String string4 = (String)hashMap.get((Object)"lg");
                    if (this.a(string4)) {
                        this.a = string4;
                    } else {
                        this.h = string4;
                    }
                }
                if (hashMap.containsKey((Object)"lgt") && !TextUtils.isEmpty((CharSequence)((CharSequence)hashMap.get((Object)"lgt")))) {
                    String string5 = (String)hashMap.get((Object)"lgt");
                    if (this.a(string5)) {
                        String string6 = this.b(string5);
                        if (!TextUtils.isEmpty((CharSequence)string6)) {
                            this.h = string6;
                        }
                    } else {
                        this.h = string5;
                    }
                }
                if (hashMap.containsKey((Object)"dr") && !TextUtils.isEmpty((CharSequence)((CharSequence)hashMap.get((Object)"dr"))) && this.a((String)hashMap.get((Object)"dr"))) {
                    this.K = (String)hashMap.get((Object)"dr");
                }
                if (hashMap.containsKey((Object)"df") && !TextUtils.isEmpty((CharSequence)((CharSequence)hashMap.get((Object)"df"))) && this.a((String)hashMap.get((Object)"df"))) {
                    this.J = (String)hashMap.get((Object)"df");
                }
            }
            if (!TextUtils.isEmpty((CharSequence)(string3 = c2.E()))) {
                this.e = string3;
                this.e();
                this.P.add(0, (Object)string3);
            }
            if (!TextUtils.isEmpty((CharSequence)(string2 = c2.F()))) {
                this.f = string2;
                this.f();
                this.Q.add(0, (Object)string2);
            }
        }
    }

    public final boolean d() {
        block10 : {
            block9 : {
                ArrayList<String> arrayList;
                try {
                    if (this.p) break block9;
                    arrayList = this.P;
                    if (arrayList == null) break block10;
                }
                catch (Throwable throwable) {
                    aa.a("RequestUrlUtil", throwable.getMessage());
                    return false;
                }
                if (this.M <= arrayList.size() - 1) {
                    this.e = (String)this.P.get(this.M);
                    this.e();
                    return true;
                }
                break block10;
            }
            ArrayList<String> arrayList = this.Q;
            if (arrayList == null) break block10;
            if (this.N > arrayList.size() - 1) break block10;
            if (!this.a((String)this.Q.get(this.N))) {
                this.f = (String)this.Q.get(this.N);
                this.f();
                return true;
            }
        }
        if (this.O) {
            this.M = 0;
            this.N = 0;
        }
        return false;
        return true;
    }

    public final void e() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.e);
        stringBuilder.append(this.ae);
        this.x = stringBuilder.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(this.e);
        stringBuilder2.append(this.af);
        this.y = stringBuilder2.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(this.e);
        stringBuilder3.append(this.ag);
        this.z = stringBuilder3.toString();
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append(this.e);
        stringBuilder4.append(this.ad);
        this.A = stringBuilder4.toString();
        StringBuilder stringBuilder5 = new StringBuilder();
        stringBuilder5.append(this.e);
        stringBuilder5.append(this.ah);
        this.B = stringBuilder5.toString();
    }

    public final void f() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.f);
        stringBuilder.append(this.ae);
        this.C = stringBuilder.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(this.f);
        stringBuilder2.append(this.af);
        this.D = stringBuilder2.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(this.f);
        stringBuilder3.append(this.ag);
        this.E = stringBuilder3.toString();
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append(this.f);
        stringBuilder4.append(this.ad);
        this.F = stringBuilder4.toString();
        StringBuilder stringBuilder5 = new StringBuilder();
        stringBuilder5.append(this.f);
        stringBuilder5.append(this.ah);
        this.G = stringBuilder5.toString();
    }

    private static final class a {
        private static final d a = new d();
    }

}

