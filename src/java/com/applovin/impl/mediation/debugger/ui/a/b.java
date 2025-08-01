/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.SpannedString
 *  android.text.TextUtils
 *  com.applovin.impl.mediation.debugger.b.a.a
 *  com.applovin.impl.mediation.debugger.b.a.b
 *  com.applovin.impl.mediation.debugger.b.a.c
 *  com.applovin.impl.mediation.debugger.b.a.d
 *  com.applovin.impl.mediation.debugger.b.a.e
 *  com.applovin.impl.mediation.debugger.b.c.b
 *  com.applovin.impl.mediation.debugger.ui.b.a.a
 *  java.lang.CharSequence
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package com.applovin.impl.mediation.debugger.ui.a;

import android.content.Context;
import android.text.SpannedString;
import android.text.TextUtils;
import com.applovin.impl.mediation.debugger.b.a.c;
import com.applovin.impl.mediation.debugger.b.a.d;
import com.applovin.impl.mediation.debugger.b.a.e;
import com.applovin.impl.mediation.debugger.ui.d.c;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.List;

class b
extends com.applovin.impl.mediation.debugger.ui.d.d {
    private final com.applovin.impl.mediation.debugger.b.a.a a;
    private final com.applovin.impl.mediation.debugger.b.a.b b;
    private final e d;
    private final String e;
    private final List<com.applovin.impl.mediation.debugger.ui.d.c> f;
    private final List<com.applovin.impl.mediation.debugger.ui.d.c> g;
    private final List<com.applovin.impl.mediation.debugger.ui.d.c> h;

    b(com.applovin.impl.mediation.debugger.b.a.a a2, com.applovin.impl.mediation.debugger.b.a.b b2, e e2, Context context) {
        super(context);
        this.a = a2;
        this.d = e2;
        com.applovin.impl.mediation.debugger.b.a.b b3 = b2 != null ? b2 : a2.e();
        this.b = b3;
        String string2 = b2 != null ? b2.a() : a2.b();
        this.e = string2;
        this.f = this.c();
        this.g = this.d();
        this.h = this.f();
        this.notifyDataSetChanged();
    }

    private List<com.applovin.impl.mediation.debugger.ui.d.c> c() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add((Object)this.g());
        arrayList.add((Object)this.h());
        if (this.b.b() != null) {
            arrayList.add((Object)this.i());
        }
        if (this.d != null) {
            arrayList.add((Object)this.j());
        }
        return arrayList;
    }

    private List<com.applovin.impl.mediation.debugger.ui.d.c> d() {
        e e2 = this.d;
        if (e2 != null && !e2.c()) {
            return new ArrayList();
        }
        List list = this.b.d();
        ArrayList arrayList = new ArrayList(list.size());
        for (e e3 : list) {
            e e4 = this.d;
            if (e4 != null && !e4.a().a().equals((Object)e3.a().a())) continue;
            String string2 = e3.b() != null ? e3.b().a() : "";
            boolean bl = this.d == null;
            arrayList.add((Object)new b(e3, string2, bl));
        }
        return arrayList;
    }

    private List<com.applovin.impl.mediation.debugger.ui.d.c> f() {
        e e2 = this.d;
        if (e2 != null && e2.c()) {
            return new ArrayList();
        }
        List list = this.b.e();
        ArrayList arrayList = new ArrayList(list.size());
        for (e e3 : list) {
            e e4 = this.d;
            if (e4 != null && !e4.a().a().equals((Object)e3.a().a())) continue;
            boolean bl = this.d == null;
            arrayList.add((Object)new b(e3, null, bl));
            for (d d2 : e3.d()) {
                arrayList.add((Object)com.applovin.impl.mediation.debugger.ui.d.c.p().a(d2.a()).b(d2.b()).b(true).a());
            }
        }
        return arrayList;
    }

    private com.applovin.impl.mediation.debugger.ui.d.c g() {
        return com.applovin.impl.mediation.debugger.ui.d.c.p().a("ID").b(this.a.a()).a();
    }

    private com.applovin.impl.mediation.debugger.ui.d.c h() {
        return com.applovin.impl.mediation.debugger.ui.d.c.p().a("Ad Format").b(this.a.c()).a();
    }

    private com.applovin.impl.mediation.debugger.ui.d.c i() {
        return com.applovin.impl.mediation.debugger.ui.d.c.p().a("AB Test Experiment Name").b(this.b().b()).a();
    }

    private com.applovin.impl.mediation.debugger.ui.d.c j() {
        return com.applovin.impl.mediation.debugger.ui.d.c.p().a("Selected Network").b(this.d.a().b()).a();
    }

    @Override
    protected int a(int n2) {
        if (n2 == a.a.ordinal()) {
            return this.f.size();
        }
        if (n2 == a.b.ordinal()) {
            return this.g.size();
        }
        return this.h.size();
    }

    public String a() {
        return this.e;
    }

    public com.applovin.impl.mediation.debugger.b.a.b b() {
        return this.b;
    }

    @Override
    protected com.applovin.impl.mediation.debugger.ui.d.c b(int n2) {
        if (n2 == a.a.ordinal()) {
            return new com.applovin.impl.mediation.debugger.ui.d.e("INFO");
        }
        if (n2 == a.b.ordinal()) {
            return new com.applovin.impl.mediation.debugger.ui.d.e("BIDDERS");
        }
        return new com.applovin.impl.mediation.debugger.ui.d.e("WATERFALL");
    }

    @Override
    protected List<com.applovin.impl.mediation.debugger.ui.d.c> c(int n2) {
        if (n2 == a.a.ordinal()) {
            return this.f;
        }
        if (n2 == a.b.ordinal()) {
            return this.g;
        }
        return this.h;
    }

    @Override
    protected int e() {
        return a.d.ordinal();
    }

    static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        public static final /* enum */ a c;
        public static final /* enum */ a d;
        private static final /* synthetic */ a[] e;

        static {
            a a2;
            a a3;
            a a4;
            a a5;
            a = a3 = new a();
            b = a4 = new a();
            c = a5 = new a();
            d = a2 = new a();
            e = new a[]{a3, a4, a5, a2};
        }

        public static a valueOf(String string2) {
            return (a)Enum.valueOf(a.class, (String)string2);
        }

        public static a[] values() {
            return (a[])e.clone();
        }
    }

    class b
    extends com.applovin.impl.mediation.debugger.ui.b.a.a {
        private final e o;

        b(e e2, String string2, boolean bl) {
            super(e2.a().c(), b.this.c);
            this.o = e2;
            this.d = StringUtils.createSpannedString(e2.a().b(), -16777216, 18, 1);
            SpannedString spannedString = !TextUtils.isEmpty((CharSequence)string2) ? new SpannedString((CharSequence)string2) : null;
            this.e = spannedString;
            this.c = bl;
        }

        public boolean c() {
            return this.c;
        }

        public int e() {
            return -12303292;
        }

        public e i_() {
            return this.o;
        }
    }

}

