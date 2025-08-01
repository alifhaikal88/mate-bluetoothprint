/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.component.video.api.c.b
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.component.widget.b.a
 *  com.bytedance.sdk.openadsdk.AdSlot
 *  com.bytedance.sdk.openadsdk.FilterWord
 *  com.bytedance.sdk.openadsdk.core.model.d
 *  com.bytedance.sdk.openadsdk.utils.ab
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.model;

import com.bykv.vk.openvk.component.video.api.c.b;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.model.a;
import com.bytedance.sdk.openadsdk.core.model.c;
import com.bytedance.sdk.openadsdk.core.model.d;
import com.bytedance.sdk.openadsdk.core.model.h;
import com.bytedance.sdk.openadsdk.core.model.j;
import com.bytedance.sdk.openadsdk.core.model.k;
import com.bytedance.sdk.openadsdk.core.model.l;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.p;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.utils.ab;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public class r
extends q {
    private final a a;
    private q b;
    private boolean c;

    public r(a a2) {
        this.a = a2;
        this.b = a2.e();
    }

    @Override
    public int A() {
        return this.b.A();
    }

    @Override
    public void A(int n2) {
        this.b.A(n2);
    }

    @Override
    public int B() {
        return this.b.B();
    }

    @Override
    public void B(int n2) {
        this.b.B(n2);
    }

    @Override
    public h C() {
        return this.b.C();
    }

    @Override
    public void C(int n2) {
        this.b.C(n2);
    }

    @Override
    public AdSlot D() {
        return this.b.D();
    }

    @Override
    public void D(int n2) {
        this.b.D(n2);
    }

    @Override
    public int E() {
        return this.b.E();
    }

    @Override
    public void E(int n2) {
        this.b.E(n2);
    }

    @Override
    public String F() {
        return this.b.F();
    }

    @Override
    public void F(int n2) {
        this.b.F(n2);
    }

    @Override
    public void G(int n2) {
        this.b.G(n2);
    }

    @Override
    public boolean G() {
        return this.b.G();
    }

    @Override
    public int H() {
        return this.b.H();
    }

    @Override
    public void H(int n2) {
        this.b.H(n2);
    }

    @Override
    public q.a I() {
        return this.b.I();
    }

    @Override
    public void I(int n2) {
        this.b.I(n2);
    }

    @Override
    public int J() {
        return this.b.J();
    }

    @Override
    public void J(int n2) {
        this.b.J(n2);
    }

    @Override
    public b K() {
        return this.b.K();
    }

    public void K(int n2) {
        List<q> list = this.a.c();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("chooseAd: ");
        stringBuilder.append(n2);
        stringBuilder.append(", ");
        stringBuilder.append(list.size());
        com.bytedance.sdk.component.utils.l.b((String)"MixedMaterialMeta", (String)stringBuilder.toString());
        if (n2 >= list.size()) {
            n2 = 0;
        } else if (n2 < 0) {
            return;
        }
        this.b = (q)list.get(n2);
        this.c = true;
    }

    @Override
    public String L() {
        return this.b.L();
    }

    @Override
    public int M() {
        return this.b.M();
    }

    @Override
    public n N() {
        return this.b.N();
    }

    @Override
    public n O() {
        return this.b.O();
    }

    @Override
    public String P() {
        return this.b.P();
    }

    @Override
    public List<n> Q() {
        return this.b.Q();
    }

    @Override
    public String R() {
        return this.b.R();
    }

    @Override
    public List<String> S() {
        return this.b.S();
    }

    @Override
    public List<String> T() {
        return this.b.T();
    }

    @Override
    public List<String> U() {
        return this.b.U();
    }

    @Override
    public String V() {
        return this.b.V();
    }

    @Override
    public String W() {
        return this.b.W();
    }

    @Override
    public String X() {
        return this.b.X();
    }

    @Override
    public String Y() {
        return this.b.Y();
    }

    @Override
    public String Z() {
        return this.b.Z();
    }

    @Override
    public void a(double d2) {
        this.b.a(d2);
    }

    @Override
    public void a(float f2) {
        this.b.a(f2);
    }

    @Override
    public void a(int n2) {
        this.b.a(n2);
    }

    @Override
    public void a(int n2, int n3) {
        this.b.a(n2, n3);
    }

    @Override
    public void a(b b2) {
        this.b.a(b2);
    }

    @Override
    public void a(AdSlot adSlot) {
        this.b.a(adSlot);
    }

    @Override
    public void a(FilterWord filterWord) {
        this.b.a(filterWord);
    }

    @Override
    public void a(com.bytedance.sdk.openadsdk.core.g.a a2) {
        this.b.a(a2);
    }

    @Override
    public void a(c c2) {
        this.b.a(c2);
    }

    @Override
    public void a(d d2) {
        this.b.a(d2);
    }

    @Override
    public void a(h h2) {
        this.b.a(h2);
    }

    @Override
    public void a(j j2) {
        this.b.a(j2);
    }

    @Override
    public void a(k k2) {
        this.b.a(k2);
    }

    @Override
    public void a(l l2) {
        this.b.a(l2);
    }

    @Override
    public void a(n n2) {
        this.b.a(n2);
    }

    @Override
    public void a(p p2) {
        this.b.a(p2);
    }

    @Override
    public void a(q.a a2) {
        this.b.a(a2);
    }

    @Override
    public void a(t t2) {
        this.b.a(t2);
    }

    @Override
    public void a(Map<String, Object> map) {
        this.b.a(map);
    }

    @Override
    public void a(boolean bl) {
        this.b.a(bl);
    }

    @Override
    public void a(String[] arrstring) {
        this.b.a(arrstring);
    }

    @Override
    public void aA() {
        this.b.aA();
    }

    @Override
    public boolean aB() {
        return this.b.aB();
    }

    @Override
    public int aC() {
        return this.b.aC();
    }

    @Override
    public int aD() {
        return this.b.aD();
    }

    @Override
    public int aE() {
        return this.b.aE();
    }

    @Override
    public String aF() {
        return this.b.aF();
    }

    @Override
    public String[] aG() {
        return this.b.aG();
    }

    @Override
    public l aH() {
        return this.b.aH();
    }

    @Override
    public int aI() {
        return this.b.aI();
    }

    @Override
    public com.bytedance.sdk.component.widget.b.a aJ() {
        return this.b.aJ();
    }

    @Override
    public int aK() {
        return this.b.aK();
    }

    @Override
    public int aL() {
        return this.b.aL();
    }

    @Override
    public b aM() {
        return this.b.aM();
    }

    @Override
    public b aN() {
        return this.b.aN();
    }

    @Override
    public String aO() {
        return this.b.aO();
    }

    @Override
    public int aP() {
        return this.b.aP();
    }

    @Override
    public boolean aQ() {
        return this.b.aQ();
    }

    @Override
    public JSONObject aR() {
        return this.b.aR();
    }

    @Override
    public int aS() {
        return this.b.aS();
    }

    @Override
    public int aT() {
        return this.b.aT();
    }

    @Override
    public long aU() {
        return this.b.aU();
    }

    @Override
    public boolean aV() {
        return this.b.aV();
    }

    @Override
    public boolean aW() {
        return this.b.aW();
    }

    @Override
    public boolean aX() {
        return this.b.aX();
    }

    @Override
    public boolean aY() {
        return this.b.aY();
    }

    @Override
    public int aZ() {
        return this.b.aZ();
    }

    @Override
    public c aa() {
        return this.b.aa();
    }

    @Override
    public j ab() {
        return this.b.ab();
    }

    @Override
    public String ac() {
        return this.b.ac();
    }

    @Override
    public int ad() {
        return this.b.ad();
    }

    @Override
    public List<FilterWord> ae() {
        return this.b.ae();
    }

    @Override
    public String af() {
        return this.b.af();
    }

    @Override
    public long ag() {
        return this.b.ag();
    }

    @Override
    public boolean ah() {
        return this.b.ah();
    }

    @Override
    public Map<String, Object> ai() {
        return this.b.ai();
    }

    @Override
    public JSONObject aj() {
        return this.b.aj();
    }

    @Override
    public int ak() {
        return this.b.ak();
    }

    @Override
    public float al() {
        return this.b.al();
    }

    @Override
    public boolean am() {
        return this.b.am();
    }

    @Override
    public boolean an() {
        return this.b.an();
    }

    @Override
    public JSONObject ao() {
        return this.b.ao();
    }

    @Override
    public int ap() {
        return this.b.ap();
    }

    @Override
    public int aq() {
        return this.b.aq();
    }

    @Override
    public int ar() {
        return this.b.ar();
    }

    @Override
    public int as() {
        return this.b.as();
    }

    @Override
    public boolean at() {
        return this.b.at();
    }

    @Override
    public com.bytedance.sdk.openadsdk.core.g.a au() {
        return this.b.au();
    }

    @Override
    public boolean av() {
        return this.b.av();
    }

    @Override
    public String aw() {
        return this.b.aw();
    }

    @Override
    public int ax() {
        return this.b.ax();
    }

    @Override
    public JSONObject ay() {
        return this.b.ay();
    }

    @Override
    public boolean az() {
        return this.b.az();
    }

    @Override
    public void b(double d2) {
        this.b.b(d2);
    }

    @Override
    public void b(int n2) {
        this.b.b(n2);
    }

    @Override
    public void b(long l2) {
        this.b.b(l2);
    }

    @Override
    public void b(b b2) {
        this.b.b(b2);
    }

    @Override
    public void b(n n2) {
        this.b.b(n2);
    }

    @Override
    public void b(JSONObject jSONObject) {
        this.b.b(jSONObject);
    }

    @Override
    public void b(boolean bl) {
        this.b.b(bl);
    }

    @Override
    public double ba() {
        return this.b.ba();
    }

    @Override
    public String bb() {
        return this.b.bb();
    }

    @Override
    public String bc() {
        return this.b.bc();
    }

    @Override
    public boolean bd() {
        return this.b.bd();
    }

    @Override
    public int be() {
        return this.b.be();
    }

    @Override
    public boolean bf() {
        return this.b.bf();
    }

    @Override
    public boolean bg() {
        return this.b.bg();
    }

    @Override
    public boolean bh() {
        return this.b.bh();
    }

    @Override
    public boolean bi() {
        return this.b.bi();
    }

    @Override
    public boolean bj() {
        return this.b.bj();
    }

    @Override
    public ab bk() {
        return this.b.bk();
    }

    @Override
    public void bl() {
        this.b.bl();
    }

    @Override
    public long bm() {
        return this.b.bm();
    }

    @Override
    public boolean bn() {
        return this.b.bn();
    }

    @Override
    public boolean bo() {
        return this.b.bo();
    }

    @Override
    public String bp() {
        return this.b.bp();
    }

    @Override
    public String bq() {
        return this.b.bq();
    }

    @Override
    public boolean br() {
        return this.b.br();
    }

    @Override
    public String bs() {
        return this.b.bs();
    }

    @Override
    public void bt() {
        this.b.bt();
    }

    @Override
    public boolean bu() {
        return this.b.bu();
    }

    public a bv() {
        return this.a;
    }

    public boolean bw() {
        return this.a.f();
    }

    public a.a bx() {
        return this.a.h();
    }

    public List<q> by() {
        List<q> list = this.a.c();
        if (list != null) {
            return list;
        }
        return new ArrayList();
    }

    public boolean bz() {
        return this.c;
    }

    @Override
    public void c(int n2) {
        this.b.c(n2);
    }

    @Override
    public void c(long l2) {
        this.b.c(l2);
    }

    @Override
    public void c(b b2) {
        this.b.c(b2);
    }

    @Override
    public void c(n n2) {
        this.b.c(n2);
    }

    @Override
    public void c(JSONObject jSONObject) {
        this.b.c(jSONObject);
    }

    @Override
    public void c(boolean bl) {
        this.b.c(bl);
    }

    @Override
    public boolean c() {
        return this.b.c();
    }

    @Override
    public void d(int n2) {
        this.b.d(n2);
    }

    @Override
    public void d(JSONObject jSONObject) {
        this.b.d(jSONObject);
    }

    @Override
    public void d(boolean bl) {
        this.b.d(bl);
    }

    @Override
    public boolean d() {
        return this.b.d();
    }

    @Override
    public void e(int n2) {
        this.b.e(n2);
    }

    @Override
    public void e(String string) {
        this.b.e(string);
    }

    @Override
    public void e(boolean bl) {
        this.b.e(bl);
    }

    @Override
    public boolean e() {
        return this.b.e();
    }

    public boolean equals(Object object) {
        return this.b.equals(object);
    }

    @Override
    public String f() {
        return this.b.f();
    }

    @Override
    public void f(int n2) {
        this.b.f(n2);
    }

    @Override
    public void f(String string) {
        this.b.f(string);
    }

    @Override
    public void f(boolean bl) {
        this.b.f(bl);
    }

    @Override
    public String g() {
        return this.b.g();
    }

    @Override
    public void g(int n2) {
        this.b.g(n2);
    }

    @Override
    public void g(String string) {
        this.b.g(string);
    }

    @Override
    public void h(int n2) {
        this.b.h(n2);
    }

    @Override
    public void h(String string) {
        this.b.h(string);
    }

    @Override
    public boolean h() {
        return this.b.h();
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public p i() {
        return this.b.i();
    }

    @Override
    public void i(int n2) {
        this.b.i(n2);
    }

    @Override
    public void i(String string) {
        this.b.i(string);
    }

    @Override
    public d j() {
        return this.b.j();
    }

    @Override
    public void j(int n2) {
        this.b.j(n2);
    }

    @Override
    public void j(String string) {
        this.b.j(string);
    }

    @Override
    public int k() {
        return this.b.k();
    }

    @Override
    public void k(int n2) {
        this.b.k(n2);
    }

    @Override
    public void k(String string) {
        this.b.k(string);
    }

    @Override
    public int l() {
        return this.b.l();
    }

    @Override
    public void l(int n2) {
        this.b.l(n2);
    }

    @Override
    public void l(String string) {
        this.b.l(string);
    }

    @Override
    public long m() {
        return this.b.m();
    }

    @Override
    public void m(int n2) {
        this.b.m(n2);
    }

    @Override
    public void m(String string) {
        this.b.m(string);
    }

    @Override
    public t n() {
        return this.b.n();
    }

    @Override
    public void n(int n2) {
        this.b.n(n2);
    }

    @Override
    public void n(String string) {
        this.b.n(string);
    }

    @Override
    public int o() {
        return this.b.o();
    }

    @Override
    public void o(int n2) {
        this.b.o(n2);
    }

    @Override
    public void o(String string) {
        this.b.o(string);
    }

    @Override
    public int p() {
        return this.b.p();
    }

    @Override
    public void p(int n2) {
        this.b.p(n2);
    }

    @Override
    public void p(String string) {
        this.b.p(string);
    }

    @Override
    public int q() {
        return this.b.q();
    }

    @Override
    public void q(int n2) {
        this.b.q(n2);
    }

    @Override
    public void q(String string) {
        this.b.q(string);
    }

    @Override
    public int r() {
        return this.b.r();
    }

    @Override
    public void r(int n2) {
        this.b.r(n2);
    }

    @Override
    public void r(String string) {
        this.b.r(string);
    }

    @Override
    public String s() {
        return this.b.s();
    }

    @Override
    public void s(int n2) {
        this.b.s(n2);
    }

    @Override
    public void s(String string) {
        this.b.s(string);
    }

    @Override
    public int t() {
        return this.b.t();
    }

    @Override
    public void t(int n2) {
        this.b.t(n2);
    }

    @Override
    public void t(String string) {
        this.b.t(string);
    }

    @Override
    public int u() {
        return this.b.u();
    }

    @Override
    public void u(int n2) {
        this.b.u(n2);
    }

    @Override
    public void u(String string) {
        this.b.u(string);
    }

    @Override
    public void v(int n2) {
        this.b.v(n2);
    }

    @Override
    public void v(String string) {
        this.b.v(string);
    }

    @Override
    public boolean v() {
        return this.b.v();
    }

    @Override
    public int w() {
        return this.b.w();
    }

    @Override
    public void w(int n2) {
        this.b.w(n2);
    }

    @Override
    public void w(String string) {
        this.b.w(string);
    }

    @Override
    public int x() {
        return this.b.x();
    }

    @Override
    public String x(String string) {
        return this.b.x(string);
    }

    @Override
    public void x(int n2) {
        this.b.x(n2);
    }

    @Override
    public int y() {
        return this.b.y();
    }

    @Override
    public void y(int n2) {
        this.b.y(n2);
    }

    @Override
    public void y(String string) {
        this.b.y(string);
    }

    @Override
    public String z() {
        return this.b.z();
    }

    @Override
    public void z(int n2) {
        this.b.z(n2);
    }

    @Override
    public void z(String string) {
        this.b.z(string);
    }
}

