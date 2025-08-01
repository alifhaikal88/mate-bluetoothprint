/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.bykv.vk.openvk.component.video.api.c.b
 *  com.bytedance.sdk.component.adexpress.a.c.c
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.component.widget.b.a
 *  com.bytedance.sdk.openadsdk.AdSlot
 *  com.bytedance.sdk.openadsdk.FilterWord
 *  com.bytedance.sdk.openadsdk.core.model.d
 *  com.bytedance.sdk.openadsdk.core.video.a.b
 *  com.bytedance.sdk.openadsdk.utils.ab
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.model.c;
import com.bytedance.sdk.openadsdk.core.model.d;
import com.bytedance.sdk.openadsdk.core.model.h;
import com.bytedance.sdk.openadsdk.core.model.j;
import com.bytedance.sdk.openadsdk.core.model.k;
import com.bytedance.sdk.openadsdk.core.model.l;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.p;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.core.model.u;
import com.bytedance.sdk.openadsdk.core.video.a.b;
import com.bytedance.sdk.openadsdk.utils.ab;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class q {
    private long a = 0L;

    public static int a(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optInt("ut", 0);
        }
        return 0;
    }

    public static long a(String string) {
        return q.e(q.c(string));
    }

    public static b a(String string, q q2) {
        q2.F(0);
        int n2 = q2.aS();
        int n3 = n2 != 3 ? (n2 != 7 ? (n2 != 8 ? 3 : 2) : 1) : 4;
        b b2 = new b(string, q2.aM(), q2.aN(), q2.aK(), q2.aL(), n3);
        return b2;
    }

    public static boolean a(q q2) {
        return q2 != null && q2.K() != null && q2.K().d() != 0;
    }

    public static boolean a(q q2, boolean bl, boolean bl2, boolean bl3) {
        if (q.a(q2)) {
            return false;
        }
        if (!bl3 && q2 != null && q2.K() != null) {
            if (TextUtils.isEmpty((CharSequence)q2.K().l())) {
                return false;
            }
            if (q2.K() != null && q2.K().a() == 1) {
                com.bytedance.sdk.component.utils.l.b((String)"MaterialMeta", (String)"can show end card follow js");
                return bl2;
            }
            com.bytedance.sdk.component.utils.l.b((String)"MaterialMeta", (String)"can show end card follow js WebViewClient");
            return bl;
        }
        return false;
    }

    public static double b(String string) {
        return q.f(q.c(string));
    }

    public static q b() {
        return new u();
    }

    public static boolean b(q q2) {
        boolean bl = false;
        if (q2 != null) {
            if (q2.K() == null) {
                return false;
            }
            int n2 = q2.K().a();
            bl = false;
            if (n2 == 1) {
                bl = true;
            }
        }
        return bl;
    }

    public static JSONObject c(String string) {
        if (!TextUtils.isEmpty((CharSequence)string)) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                return jSONObject;
            }
            catch (JSONException jSONException) {
                com.bytedance.sdk.component.utils.l.e((String)"MaterialMeta", (String)jSONException.getMessage());
            }
        }
        return null;
    }

    public static boolean c(q q2) {
        boolean bl;
        block5 : {
            block4 : {
                if (q2 == null) {
                    return false;
                }
                int n2 = q2.ad();
                if (q2.at() || n2 == 5 || n2 == 15) break block4;
                bl = false;
                if (n2 != 50) break block5;
            }
            bl = true;
        }
        return bl;
    }

    public static int d(String string) {
        return q.a(q.c(string));
    }

    private static long e(JSONObject jSONObject) {
        long l2 = 0L;
        if (jSONObject != null) {
            l2 = jSONObject.optLong("uid", l2);
        }
        return l2;
    }

    private static double f(JSONObject jSONObject) {
        double d2 = 0.0;
        if (jSONObject != null) {
            d2 = jSONObject.optDouble("pack_time", d2);
        }
        return d2;
    }

    public abstract int A();

    public abstract void A(int var1);

    public abstract int B();

    public abstract void B(int var1);

    public abstract h C();

    public abstract void C(int var1);

    public abstract AdSlot D();

    public abstract void D(int var1);

    public abstract int E();

    public abstract void E(int var1);

    public abstract String F();

    public abstract void F(int var1);

    public abstract void G(int var1);

    public abstract boolean G();

    public abstract int H();

    public abstract void H(int var1);

    public abstract a I();

    public abstract void I(int var1);

    public abstract int J();

    public abstract void J(int var1);

    public abstract com.bykv.vk.openvk.component.video.api.c.b K();

    public abstract String L();

    public abstract int M();

    public abstract n N();

    public abstract n O();

    public abstract String P();

    public abstract List<n> Q();

    public abstract String R();

    public abstract List<String> S();

    public abstract List<String> T();

    public abstract List<String> U();

    public abstract String V();

    public abstract String W();

    public abstract String X();

    public abstract String Y();

    public abstract String Z();

    public long a() {
        return this.a;
    }

    public abstract void a(double var1);

    public abstract void a(float var1);

    public abstract void a(int var1);

    public abstract void a(int var1, int var2);

    public void a(long l2) {
        this.a = l2;
    }

    public abstract void a(com.bykv.vk.openvk.component.video.api.c.b var1);

    public abstract void a(AdSlot var1);

    public abstract void a(FilterWord var1);

    public abstract void a(com.bytedance.sdk.openadsdk.core.g.a var1);

    public abstract void a(c var1);

    public abstract void a(d var1);

    public abstract void a(h var1);

    public abstract void a(j var1);

    public abstract void a(k var1);

    public abstract void a(l var1);

    public abstract void a(n var1);

    public abstract void a(p var1);

    public abstract void a(a var1);

    public abstract void a(t var1);

    public abstract void a(Map<String, Object> var1);

    public abstract void a(boolean var1);

    public abstract void a(String[] var1);

    public abstract void aA();

    public abstract boolean aB();

    public abstract int aC();

    public abstract int aD();

    public abstract int aE();

    public abstract String aF();

    public abstract String[] aG();

    public abstract l aH();

    public abstract int aI();

    public abstract com.bytedance.sdk.component.widget.b.a aJ();

    public abstract int aK();

    public abstract int aL();

    public abstract com.bykv.vk.openvk.component.video.api.c.b aM();

    public abstract com.bykv.vk.openvk.component.video.api.c.b aN();

    public abstract String aO();

    public abstract int aP();

    public abstract boolean aQ();

    public abstract JSONObject aR();

    public abstract int aS();

    public abstract int aT();

    public abstract long aU();

    public abstract boolean aV();

    public abstract boolean aW();

    public abstract boolean aX();

    public abstract boolean aY();

    public abstract int aZ();

    public abstract c aa();

    public abstract j ab();

    public abstract String ac();

    public abstract int ad();

    public abstract List<FilterWord> ae();

    public abstract String af();

    public abstract long ag();

    public abstract boolean ah();

    public abstract Map<String, Object> ai();

    public abstract JSONObject aj();

    public abstract int ak();

    public abstract float al();

    public abstract boolean am();

    public abstract boolean an();

    public abstract JSONObject ao();

    public abstract int ap();

    public abstract int aq();

    public abstract int ar();

    public abstract int as();

    public abstract boolean at();

    public abstract com.bytedance.sdk.openadsdk.core.g.a au();

    public abstract boolean av();

    public abstract String aw();

    public abstract int ax();

    public abstract JSONObject ay();

    public abstract boolean az();

    public abstract void b(double var1);

    public abstract void b(int var1);

    public abstract void b(long var1);

    public abstract void b(com.bykv.vk.openvk.component.video.api.c.b var1);

    public abstract void b(n var1);

    public abstract void b(JSONObject var1);

    public abstract void b(boolean var1);

    public abstract double ba();

    public abstract String bb();

    public abstract String bc();

    public abstract boolean bd();

    public abstract int be();

    public abstract boolean bf();

    public abstract boolean bg();

    public abstract boolean bh();

    public abstract boolean bi();

    public abstract boolean bj();

    public abstract ab bk();

    public abstract void bl();

    public abstract long bm();

    public abstract boolean bn();

    public abstract boolean bo();

    public abstract String bp();

    public abstract String bq();

    public abstract boolean br();

    public abstract String bs();

    public abstract void bt();

    public abstract boolean bu();

    public abstract void c(int var1);

    public abstract void c(long var1);

    public abstract void c(com.bykv.vk.openvk.component.video.api.c.b var1);

    public abstract void c(n var1);

    public abstract void c(JSONObject var1);

    public abstract void c(boolean var1);

    public abstract boolean c();

    public abstract void d(int var1);

    public abstract void d(JSONObject var1);

    public abstract void d(boolean var1);

    public abstract boolean d();

    public abstract void e(int var1);

    public abstract void e(String var1);

    public abstract void e(boolean var1);

    public abstract boolean e();

    public abstract String f();

    public abstract void f(int var1);

    public abstract void f(String var1);

    public abstract void f(boolean var1);

    public abstract String g();

    public abstract void g(int var1);

    public abstract void g(String var1);

    public abstract void h(int var1);

    public abstract void h(String var1);

    public boolean h() {
        return !TextUtils.isEmpty((CharSequence)this.f()) && !TextUtils.isEmpty((CharSequence)this.g());
    }

    public abstract p i();

    public abstract void i(int var1);

    public abstract void i(String var1);

    public abstract d j();

    public abstract void j(int var1);

    public abstract void j(String var1);

    public abstract int k();

    public abstract void k(int var1);

    public abstract void k(String var1);

    public abstract int l();

    public abstract void l(int var1);

    public abstract void l(String var1);

    public abstract long m();

    public abstract void m(int var1);

    public abstract void m(String var1);

    public abstract t n();

    public abstract void n(int var1);

    public abstract void n(String var1);

    public abstract int o();

    public abstract void o(int var1);

    public abstract void o(String var1);

    public abstract int p();

    public abstract void p(int var1);

    public abstract void p(String var1);

    public abstract int q();

    public abstract void q(int var1);

    public abstract void q(String var1);

    public abstract int r();

    public abstract void r(int var1);

    public abstract void r(String var1);

    public abstract String s();

    public abstract void s(int var1);

    public abstract void s(String var1);

    public abstract int t();

    public abstract void t(int var1);

    public abstract void t(String var1);

    public abstract int u();

    public abstract void u(int var1);

    public abstract void u(String var1);

    public abstract void v(int var1);

    public abstract void v(String var1);

    public abstract boolean v();

    public abstract int w();

    public abstract void w(int var1);

    public abstract void w(String var1);

    public abstract int x();

    public abstract String x(String var1);

    public abstract void x(int var1);

    public abstract int y();

    public abstract void y(int var1);

    public abstract void y(String var1);

    public abstract String z();

    public abstract void z(int var1);

    public abstract void z(String var1);

    public static class a {
        private String a;
        private String b;
        private String c;
        private String d;
        private String e;
        private String f;
        private String g;
        private List<Integer> h;
        private String i;

        public static com.bytedance.sdk.component.adexpress.a.c.c a(a a2, String string) {
            return com.bytedance.sdk.component.adexpress.a.c.c.a().a(a2.e()).b(a2.f()).c(a2.g()).d(a2.h()).e(a2.d()).f(string);
        }

        public void a(String string) {
            this.f = string;
        }

        public void a(List<Integer> list) {
            this.h = list;
        }

        public void b(String string) {
            this.a = string;
        }

        public List<Integer> c() {
            return this.h;
        }

        public void c(String string) {
            this.b = string;
        }

        public String d() {
            return this.f;
        }

        public void d(String string) {
            this.c = string;
        }

        public String e() {
            return this.a;
        }

        public void e(String string) {
            this.d = string;
        }

        public String f() {
            return this.b;
        }

        public void f(String string) {
            this.e = string;
        }

        public String g() {
            return this.c;
        }

        public void g(String string) {
            this.g = string;
        }

        public String h() {
            return this.d;
        }

        public void h(String string) {
            this.i = string;
        }

        public String i() {
            return this.e;
        }

        public String j() {
            return this.g;
        }

        public String k() {
            return this.i;
        }
    }

}

